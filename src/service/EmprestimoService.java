package service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.Emprestimo;
import model.Livro;
import model.Usuario;
import repository.EmprestimoRepository;
import repository.LivroRepository;
import repository.UsuarioRepository;

public class EmprestimoService {
    private EmprestimoRepository emprestimoRepository;
    private UsuarioRepository usuarioRepository;
    private LivroRepository livroRepository;
    private static int proximoId = 1;

    public EmprestimoService() {
        this.emprestimoRepository = new EmprestimoRepository();
        this.usuarioRepository = new UsuarioRepository();
        this.livroRepository = new LivroRepository();
    }

    public EmprestimoService(EmprestimoRepository emprestimoRepository, 
                            UsuarioRepository usuarioRepository, 
                            LivroRepository livroRepository) {
        this.emprestimoRepository = emprestimoRepository;
        this.usuarioRepository = usuarioRepository;
        this.livroRepository = livroRepository;
    }

    public Emprestimo realizarEmprestimo(int usuarioId, int livroId, int diasEmprestimo) {
    	Usuario usuario = usuarioRepository.buscarPorId(usuarioId);
    	
    	if (usuarioId <= 0 || livroId <= 0) {
            throw new RuntimeException("IDs inválidos: devem ser maiores que zero");
        }
    	
    	
        if (usuario == null) {
            throw new RuntimeException("Usuário não encontrado");
        }
        
        Livro livro = livroRepository.buscarPorId(livroId);
        if (livro == null) {
            throw new RuntimeException("Livro não encontrado");
        }
        
        if (livro.getQuantidade() <= 0) {
            throw new RuntimeException("Livro indisponível");
        }
        
        List<Emprestimo> todos = emprestimoRepository.listarTodos();
        for (Emprestimo e : todos) {
            if (e.getUsuarioId() == usuarioId &&
                e.getLivroId() == livroId &&
                e.isAtivo()) {
                throw new RuntimeException("Usuário já possui esse livro emprestado");
            }
        }
        
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setId(proximoId++);
        emprestimo.setUsuarioId(usuarioId);
        emprestimo.setLivroId(livroId);

        LocalDate hoje = LocalDate.now();
        emprestimo.setDataEmprestimo(hoje);
        emprestimo.setDataDevolucaoPrevista(hoje.plusDays(diasEmprestimo));
        emprestimo.setAtivo(true);
        
        livro.setQuantidade(livro.getQuantidade() - 1);
        livroRepository.atualizar(livro);
        
        emprestimoRepository.salvar(emprestimo);

        return emprestimo;
    }

    public void devolverLivro(int emprestimoId) {
    	Emprestimo emprestimo = emprestimoRepository.buscarPorId(emprestimoId);

        if (emprestimo == null) {
            throw new RuntimeException("Empréstimo não encontrado");
        }

        if (!emprestimo.isAtivo()) {
            throw new RuntimeException("Empréstimo já finalizado");
        }

        emprestimo.setAtivo(false);
        emprestimo.setDataDevolucaoReal(LocalDate.now());

        Livro livro = livroRepository.buscarPorId(emprestimo.getLivroId());
        livro.setQuantidade(livro.getQuantidade() + 1);
        livroRepository.atualizar(livro);

        emprestimoRepository.atualizar(emprestimo);
    }
    

    public List<Emprestimo> buscarEmprestimosDoUsuario(int usuarioId) {
    	List<Emprestimo> resultado = new ArrayList<>();

        for (Emprestimo e : emprestimoRepository.listarTodos()) {
            if (e.getUsuarioId() == usuarioId) {
                resultado.add(e);
            }
        }

        return resultado;
    }
    
    public List<Emprestimo> buscarEmprestimosAtivosDoUsuario(int usuarioId) {
    	List<Emprestimo> resultado = new ArrayList<>();

        for (Emprestimo e : emprestimoRepository.listarTodos()) {
            if (e.getUsuarioId() == usuarioId && e.isAtivo()) {
                resultado.add(e);
            }
        }

        return resultado;
    }

    public List<Emprestimo> listarTodosEmprestimos() {
        return emprestimoRepository.listarTodos();
    }

    public List<Emprestimo> listarEmprestimosAtivos() {
    	List<Emprestimo> ativos = new ArrayList<>();

        for (Emprestimo e : emprestimoRepository.listarTodos()) {
            if (e.isAtivo()) {
                ativos.add(e);
            }
        }
        
        return ativos;
    }

    public Emprestimo buscarPorId(int id) {
        return emprestimoRepository.buscarPorId(id);
    }

    public boolean verificarAtraso(int emprestimoId) {
    	   Emprestimo emprestimo = emprestimoRepository.buscarPorId(emprestimoId);

           if (emprestimo == null) {
               throw new RuntimeException("Empréstimo não encontrado");
           }

           if (!emprestimo.isAtivo()) {
               return false;
           }
           
        return LocalDate.now().isAfter(emprestimo.getDataDevolucaoPrevista());
    }
}
