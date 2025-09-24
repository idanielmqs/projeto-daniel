package br.genco.gestao.ui.cli;

import br.genco.gestao.app.CriarUsuario;
import br.genco.gestao.domain.*; 
import br.genco.gestao.repo.UsuarioRepository;
import br.genco.gestao.infrastructure.sqlite.SqliteUsuarioRepository;

import java.util.Scanner;

public class MenuUsuarios {
  private final Scanner in = new Scanner(System.in);
  private final UsuarioRepository usuarios = new SqliteUsuarioRepository();

  public void mostrar() {
    while (true) {
      System.out.println("-- Usuários --");
      System.out.println("1) Cadastrar  2) Listar  3) Remover por login  0) Voltar");
      String op = in.nextLine();
      try {
        switch (op) {
          case "1" -> cadastrar();
          case "2" -> listar();
          case "3" -> remover();
          case "0" -> { return; }
          default -> System.out.println("Opção inválida");
        }
      } catch (Exception e) {
        System.out.println("Erro: " + e.getMessage());
      }
    }
  }

  private void cadastrar() {
    System.out.print("Nome: ");   String nome = in.nextLine();
    System.out.print("CPF (11 dígitos): "); String cpf = in.nextLine();
    System.out.print("Email: ");  String email = in.nextLine();
    System.out.print("Cargo: ");  String cargo = in.nextLine();
    System.out.print("Login: ");  String login = in.nextLine();
    System.out.print("Senha: ");  String senha = in.nextLine();
    System.out.print("Perfil (ADMIN/GERENTE/COLABORADOR): ");
    Perfil perfil = Perfil.valueOf(in.nextLine().toUpperCase());

    var use = new CriarUsuario(usuarios);
    var u = use.executar(nome, cpf, email, cargo, login, senha, perfil);
    System.out.println("Criado id=" + u.getId());
  }

  private void listar() {
    usuarios.listarTodos().forEach(u ->
      System.out.println(u.getId() + " - " + u.getLogin() + " (" + u.getPerfil() + ")")
    );
  }

  private void remover() {
    System.out.print("Login do usuário a remover: ");
    String login = in.nextLine();
    usuarios.removerPorLogin(login);
    System.out.println("Removido (se existia).");
  }
}
