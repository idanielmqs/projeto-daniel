package br.genco.gestao.app;

import br.genco.gestao.domain.Usuario;
import br.genco.gestao.domain.Perfil;
import br.genco.gestao.domain.vo.CPF;
import br.genco.gestao.domain.vo.Email;
import br.genco.gestao.infrastructure.security.PasswordHasher;
import br.genco.gestao.repo.UsuarioRepository;

public class CriarUsuario {
  private final UsuarioRepository repo;
  public CriarUsuario(UsuarioRepository repo){ this.repo = repo; }
  public Usuario executar(String nome, String cpf, String email, String cargo, String login, String senha, Perfil perfil){
    var u = new Usuario(nome, new CPF(cpf), new Email(email), cargo, login, PasswordHasher.hashComSal(senha), perfil);
    return repo.salvar(u);
  }
}
