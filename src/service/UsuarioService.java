package service;
import java.util.List;
import java.util.ArrayList;
import model.Usuario;
import repository.UsuarioRepository;

public class UsuarioService {
    private UsuarioRepository usuarioRepository;

    public UsuarioService() {
        this.usuarioRepository = new UsuarioRepository();
    }

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario cadastrar(Usuario usuario) {
    	
    	if (usuario == null) throw new RuntimeException("Usuário não pode ser nulo");
        if (usuario.getId() <= 0) throw new RuntimeException("ID deve ser maior que 0");
        if (usuario.getNome() == null || usuario.getNome().trim().isEmpty()) {
            throw new RuntimeException("Nome do usuário é obrigatório");
        }

        if (usuarioRepository.buscarPorCpf(usuario.getCpf()) != null) {
            throw new RuntimeException("CPF já cadastrado no sistema");
        }

        if (usuarioRepository.buscarPorEmail(usuario.getEmail()) != null) {
            throw new RuntimeException("Email já cadastrado no sistema");
        }

        usuarioRepository.salvar(usuario);
        return usuario;
    }

    public Usuario buscarPorId(int id) {
    	
    	if (id <= 0) throw new RuntimeException("ID inválido");
        
        Usuario usuario = usuarioRepository.buscarPorId(id);
        if (usuario == null) throw new RuntimeException("Usuário não encontrado");
        
        return usuario;
    }

    public Usuario buscarPorCpf(String cpf) {
    	
    	if (cpf == null || cpf.trim().isEmpty()) throw new RuntimeException("CPF inválido");
        
        Usuario usuario = usuarioRepository.buscarPorCpf(cpf);
        if (usuario == null) throw new RuntimeException("Nenhum usuário encontrado com este CPF");
        
        return usuario;
    }
      
    public Usuario buscarPorEmail(String email) {

    	if (email == null || email.trim().isEmpty()) throw new RuntimeException("Email inválido");
        
        Usuario usuario = usuarioRepository.buscarPorEmail(email);
        if (usuario == null) throw new RuntimeException("Nenhum usuário encontrado com este Email");
        
        return usuario;
    }
    
    public List<Usuario> buscarPorNome(String nome) {
        
    	if (nome == null || nome.trim().isEmpty()) throw new RuntimeException("Nome inválido");

        List<Usuario> resultado = new ArrayList<>();
        for (Usuario u : usuarioRepository.listarTodos()) {
            if (u.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(u);
            }
        }
        return resultado;
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.listarTodos();
    }

    public void alterar(Usuario usuario) {
    	if (usuario == null || usuario.getId() <= 0) throw new RuntimeException("Dados inválidos para alteração");

        Usuario existente = usuarioRepository.buscarPorId(usuario.getId());
        if (existente == null) throw new RuntimeException("Usuário não encontrado para alteração");
        
        usuarioRepository.atualizar(usuario);
    }

    public void remover(int id) {
    	
    	if (id <= 0) throw new RuntimeException("ID inválido");

        Usuario existente = usuarioRepository.buscarPorId(id);
        if (existente == null) throw new RuntimeException("Usuário não encontrado para exclusão");

        usuarioRepository.deletar(id);
    }
}
