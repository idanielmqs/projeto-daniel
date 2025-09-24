package br.genco.gestao.domain;
import br.genco.gestao.domain.vo.CPF;
import br.genco.gestao.domain.vo.Email;

public class Usuario {
  private Long id;
  private final String nomeCompleto;
  private final CPF cpf;
  private Email email;
  private final String cargo;
  private final String login;
  private String senhaHash;
  private Perfil perfil;

  public Usuario(String nomeCompleto, CPF cpf, Email email, String cargo, String login, String senhaHash, Perfil perfil){
    if (nomeCompleto == null || nomeCompleto.isBlank()) throw new IllegalArgumentException("Nome obrigatório");
    if (login == null || login.isBlank()) throw new IllegalArgumentException("Login obrigatório");
    this.nomeCompleto = nomeCompleto; this.cpf = cpf; this.email = email;
    this.cargo = cargo; this.login = login; this.senhaHash = senhaHash; this.perfil = perfil;
  }
  public Long getId(){ return id; } public void setId(Long id){ this.id = id; }
  public String getNomeCompleto(){ return nomeCompleto; }
  public CPF getCpf(){ return cpf; }
  public Email getEmail(){ return email; }
  public String getCargo(){ return cargo; }
  public String getLogin(){ return login; }
  public Perfil getPerfil(){ return perfil; }
  public String getSenhaHash(){ return senhaHash; }
}
