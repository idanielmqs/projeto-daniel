package br.genco.gestao.repo;
import br.genco.gestao.domain.Usuario;
import java.util.*;
public interface UsuarioRepository {
  Usuario salvar(Usuario u);
  Optional<Usuario> buscarPorLogin(String login);
  java.util.List<Usuario> listarTodos();
  void removerPorLogin(String login);
}
