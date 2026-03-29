package service;
import java.util.ArrayList;
import java.util.List;

import model.Livro;
import repository.LivroRepository;

public class LivroService {
    private LivroRepository livroRepository;

    public LivroService() {
        this.livroRepository = new LivroRepository();
    }

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public Livro cadastrar(Livro livro) { 
    	
    	if (livro == null) {
            throw new RuntimeException("Livro não pode ser nulo");
        }

        if (livro.getId() <= 0) {
            throw new RuntimeException("ID deve ser maior que 0");
        }

        if (livro.getNome() == null || livro.getNome().trim().isEmpty()) {
            throw new RuntimeException("Nome do livro é obrigatório");
        }

        livroRepository.salvar(livro);
        return livro;
    }
    
    public Livro buscarPorId(int id) {
    	
    	if (id <= 0) {
            throw new RuntimeException("ID inválido");
        }

        Livro livro = livroRepository.buscarPorId(id);

        if (livro == null) {
            throw new RuntimeException("Livro não encontrado");
        }

        return livro;
    }
       
    public List<Livro> buscarPorNome(String nome) {
    	
    	if (nome == null || nome.trim().isEmpty()) {
            throw new RuntimeException("Nome inválido");
        }

        List<Livro> resultado = new ArrayList<>();

        for (Livro l : livroRepository.listarTodos()) {
            if (l.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(l);
            }
        }

        return resultado;
    }

    public List<Livro> listarTodos() {
        return livroRepository.listarTodos();
     }

    public void alterar(Livro livro) {
    	
    	if (livro == null) {
            throw new RuntimeException("Livro não pode ser nulo");
        }

        if (livro.getId() <= 0) {
            throw new RuntimeException("ID inválido");
        }

        if (livro.getNome() == null || livro.getNome().trim().isEmpty()) {
            throw new RuntimeException("Nome obrigatório");
        }

        Livro existente = livroRepository.buscarPorId(livro.getId());

        if (existente == null) {
            throw new RuntimeException("Livro não encontrado");
        }

        livroRepository.atualizar(livro);
    }

    
    public void remover(int id) {
    	
    	if (id <= 0) {
            throw new RuntimeException("ID inválido");
        }

        Livro existente = livroRepository.buscarPorId(id);

        if (existente == null) {
            throw new RuntimeException("Livro não encontrado");
        }

        livroRepository.deletar(id);	
    }
}
