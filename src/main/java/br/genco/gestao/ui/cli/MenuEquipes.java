package br.genco.gestao.ui.cli;

import br.genco.gestao.domain.Equipe;
import br.genco.gestao.repo.EquipeRepository;
import br.genco.gestao.repo.ProjetoRepository;
import br.genco.gestao.repo.UsuarioRepository;
import br.genco.gestao.infrastructure.sqlite.SqliteEquipeRepository;
import br.genco.gestao.infrastructure.sqlite.SqliteProjetoRepository;
import br.genco.gestao.infrastructure.sqlite.SqliteUsuarioRepository;

import java.util.Scanner;

public class MenuEquipes {
  private final Scanner in = new Scanner(System.in);
  private final EquipeRepository equipes = new SqliteEquipeRepository();
  private final UsuarioRepository usuarios = new SqliteUsuarioRepository();
  private final ProjetoRepository projetos = new SqliteProjetoRepository();

  public void mostrar(){
    while(true){
      System.out.println("-- Equipes --");
      System.out.println("1) Criar  2) Listar  3) Remover  4) Adicionar membro  5) Remover membro  6) Listar membros  7) Alocar em projeto  8) Desalocar de projeto  9) Listar por projeto  0) Voltar");
      String op = in.nextLine();
      try {
        switch (op){
          case "1" -> criar();
          case "2" -> listar();
          case "3" -> remover();
          case "4" -> addMembro();
          case "5" -> rmMembro();
          case "6" -> listarMembros();
          case "7" -> alocarProjeto();
          case "8" -> desalocarProjeto();
          case "9" -> listarPorProjeto();
          case "0" -> { return; }
          default -> System.out.println("Opção inválida");
        }
      } catch (Exception e){ System.out.println("Erro: "+e.getMessage()); }
    }
  }

  private void criar(){
    System.out.print("Nome da equipe: "); String nome = in.nextLine();
    System.out.print("Descrição: "); String desc = in.nextLine();
    var e = equipes.salvar(new Equipe(nome, desc));
    System.out.println("Criada id="+e.getId());
  }

  private void listar(){
    equipes.listarTodas().forEach(e -> System.out.println(e.getId()+" - "+e.getNome()));
  }

  private void remover(){
    System.out.print("ID da equipe: "); Long id = Long.parseLong(in.nextLine());
    equipes.remover(id);
    System.out.println("Removida (se existia).");
  }

  private void addMembro(){
    System.out.print("ID da equipe: "); Long idEq = Long.parseLong(in.nextLine());
    System.out.print("Login do usuário: "); String login = in.nextLine();
    var user = usuarios.buscarPorLogin(login).orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
    equipes.adicionarMembro(idEq, user.getId());
    System.out.println("Adicionado.");
  }

  private void rmMembro(){
    System.out.print("ID da equipe: "); Long idEq = Long.parseLong(in.nextLine());
    System.out.print("Login do usuário: "); String login = in.nextLine();
    var user = usuarios.buscarPorLogin(login).orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
    equipes.removerMembro(idEq, user.getId());
    System.out.println("Removido.");
  }

  private void listarMembros(){
    System.out.print("ID da equipe: "); Long idEq = Long.parseLong(in.nextLine());
    var membros = equipes.listarMembros(idEq);
    if (membros.isEmpty()){ System.out.println("Sem membros"); return; }
    membros.forEach(u -> System.out.println(u.getId()+" - "+u.getLogin()+" ("+u.getPerfil()+")"));
  }

  private void alocarProjeto(){
    System.out.print("ID da equipe: "); Long idEq = Long.parseLong(in.nextLine());
    System.out.print("ID do projeto: "); Long idPr = Long.parseLong(in.nextLine());
    if (projetos.buscarPorId(idPr).isEmpty()) throw new IllegalArgumentException("Projeto não encontrado");
    equipes.alocarEmProjeto(idEq, idPr);
    System.out.println("Alocada.");
  }

  private void desalocarProjeto(){
    System.out.print("ID da equipe: "); Long idEq = Long.parseLong(in.nextLine());
    System.out.print("ID do projeto: "); Long idPr = Long.parseLong(in.nextLine());
    equipes.desalocarDeProjeto(idEq, idPr);
    System.out.println("Desalocada.");
  }

  private void listarPorProjeto(){
    System.out.print("ID do projeto: "); Long idPr = Long.parseLong(in.nextLine());
    var lista = equipes.listarPorProjeto(idPr);
    if (lista.isEmpty()){ System.out.println("Sem equipes"); return; }
    lista.forEach(e -> System.out.println(e.getId()+" - "+e.getNome()));
  }
}
