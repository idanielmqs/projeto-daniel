package br.genco.gestao.ui.cli;

import br.genco.gestao.app.CriarProjeto;
import br.genco.gestao.app.AtualizarStatusProjeto;
import br.genco.gestao.app.RemoverProjeto;
import br.genco.gestao.domain.Perfil;
import br.genco.gestao.domain.StatusProjeto;
import br.genco.gestao.repo.ProjetoRepository;
import br.genco.gestao.repo.UsuarioRepository;
import br.genco.gestao.infrastructure.sqlite.SqliteProjetoRepository;
import br.genco.gestao.infrastructure.sqlite.SqliteUsuarioRepository;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.stream.Collectors;

public class MenuProjetos {
  private final Scanner in = new Scanner(System.in);
  private final ProjetoRepository projetos = new SqliteProjetoRepository();
  private final UsuarioRepository usuarios = new SqliteUsuarioRepository();

  public void mostrar() {
    while (true) {
      System.out.println("-- Projetos --");
      System.out.println("1) Cadastrar  2) Listar todos  3) Listar por status  4) Atualizar status  5) Remover  0) Voltar");
      String op = in.nextLine();
      try {
        switch (op) {
          case "1" -> cadastrar();
          case "2" -> listarTodos();
          case "3" -> listarPorStatus();
          case "4" -> atualizarStatus();
          case "5" -> remover();
          case "0" -> { return; }
          default -> System.out.println("Opção inválida");
        }
      } catch (Exception e) {
        System.out.println("Erro: " + e.getMessage());
      }
    }
  }

  private void cadastrar() {
    System.out.print("Nome: "); String nome = in.nextLine();
    System.out.print("Descrição: "); String desc = in.nextLine();
    LocalDate ini = lerData("Data início (AAAA-MM-DD): ");
    LocalDate fim = lerData("Data fim prevista (AAAA-MM-DD): ");
    Long gerenteId = escolherGerenteId();
    var use = new CriarProjeto(projetos);
    var p = use.executar(nome, desc, ini, fim, gerenteId);
    System.out.println("Criado id=" + p.getId());
  }

  private void listarTodos() {
    projetos.listarTodos().forEach(p ->
      System.out.println(p.getId() + " - " + p.getNome() + " (" + p.getStatus() + ") gerente=" + p.getGerenteId())
    );
  }

  private void listarPorStatus() {
    StatusProjeto s = lerStatus("Status (PLANEJADO/EM_ANDAMENTO/CONCLUIDO/CANCELADO): ");
    projetos.listarPorStatus(s).forEach(p ->
      System.out.println(p.getId() + " - " + p.getNome() + " (" + p.getStatus() + ")")
    );
  }

  private void atualizarStatus() {
    System.out.print("ID do projeto: "); Long id = Long.parseLong(in.nextLine());
    StatusProjeto s = lerStatus("Novo status: ");
    new AtualizarStatusProjeto(projetos).executar(id, s);
    System.out.println("Status atualizado.");
  }

  private void remover() {
    System.out.print("ID do projeto: "); Long id = Long.parseLong(in.nextLine());
    new RemoverProjeto(projetos).executar(id);
    System.out.println("Removido (se existia).");
  }

  private Long escolherGerenteId() {
    var lista = usuarios.listarTodos().stream()
      .filter(u -> u.getPerfil()==Perfil.GERENTE || u.getPerfil()==Perfil.ADMIN)
      .collect(Collectors.toList());
    if (lista.isEmpty()) throw new IllegalStateException("Cadastre um GERENTE/ADMIN primeiro em Usuários");
    for (int i = 0; i < lista.size(); i++)
      System.out.println((i+1) + ") " + lista.get(i).getId() + " - " + lista.get(i).getNomeCompleto());
    System.out.print("Selecione o gerente: ");
    int idx = Integer.parseInt(in.nextLine()) - 1;
    return lista.get(idx).getId();
  }

  private LocalDate lerData(String label) {
    while (true) {
      try { System.out.print(label); return LocalDate.parse(in.nextLine()); }
      catch (DateTimeParseException e) { System.out.println("Data inválida. Formato AAAA-MM-DD."); }
    }
  }

  private StatusProjeto lerStatus(String label) {
    while (true) {
      System.out.print(label);
      try { return StatusProjeto.valueOf(in.nextLine().toUpperCase()); }
      catch (IllegalArgumentException e) { System.out.println("Status inválido."); }
    }
  }
}
