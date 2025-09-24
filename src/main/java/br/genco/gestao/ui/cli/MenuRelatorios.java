package br.genco.gestao.ui.cli;

import br.genco.gestao.domain.StatusTarefa;
import br.genco.gestao.infrastructure.sqlite.ConnectionFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.EnumMap;
import java.util.Map;
import java.util.Scanner;

public class MenuRelatorios {
  private final Scanner in = new Scanner(System.in);

  public void mostrar() {
    while (true) {
      System.out.println("-- Relatórios --");
      System.out.println("1) Projetos por status");
      System.out.println("2) Projetos por gerente");
      System.out.println("3) Tarefas por projeto (resumo)");
      System.out.println("4) Tarefas por equipe (resumo)");
      System.out.println("0) Voltar");
      String op = in.nextLine();
      try {
        switch (op) {
          case "1" -> projetosPorStatus();
          case "2" -> projetosPorGerente();
          case "3" -> tarefasPorProjeto();
          case "4" -> tarefasPorEquipe();
          case "0" -> { return; }
          default -> System.out.println("Opção inválida");
        }
      } catch (Exception e) { System.out.println("Erro: " + e.getMessage()); }
    }
  }

  private void projetosPorStatus() throws Exception {
    String sql = "SELECT status, COUNT(*) total FROM projetos GROUP BY status ORDER BY status";
    try (Connection c = ConnectionFactory.get(); var st = c.createStatement(); var rs = st.executeQuery(sql)) {
      System.out.println("Status\t\tTotal");
      while (rs.next()) System.out.println(rs.getString("status") + "\t\t" + rs.getInt("total"));
    }
  }

  private void projetosPorGerente() throws Exception {
    String sql = """
      SELECT u.id AS gerente_id, u.nome AS gerente_nome, COUNT(p.id) AS total
      FROM usuarios u
      LEFT JOIN projetos p ON p.gerente_id = u.id
      WHERE u.perfil IN ('GERENTE','ADMIN')
      GROUP BY u.id, u.nome
      ORDER BY total DESC, u.nome
      """;
    try (Connection c = ConnectionFactory.get(); var st = c.createStatement(); var rs = st.executeQuery(sql)) {
      System.out.println("Gerente\t\tProjetos");
      while (rs.next()) System.out.println(rs.getLong("gerente_id") + " - " + rs.getString("gerente_nome") + "\t" + rs.getInt("total"));
    }
  }

  private void tarefasPorProjeto() throws Exception {
    String sql = """
      SELECT p.id pid, p.nome pnome, t.status, COUNT(t.id) total
      FROM projetos p
      LEFT JOIN tarefas t ON t.projeto_id = p.id
      GROUP BY p.id, p.nome, t.status
      ORDER BY p.id
      """;
    try (Connection c = ConnectionFactory.get(); var st = c.createStatement(); var rs = st.executeQuery(sql)) {
      long atual = -1; String pnome = null; Map<StatusTarefa,Integer> cont = new EnumMap<>(StatusTarefa.class);
      while (rs.next()) {
        long pid = rs.getLong("pid");
        if (pid != atual && atual != -1) { imprimeProjeto(atual, pnome, cont); cont.clear(); }
        atual = pid; pnome = rs.getString("pnome");
        String stt = rs.getString("status");
        if (stt != null) cont.merge(StatusTarefa.valueOf(stt), rs.getInt("total"), Integer::sum);
      }
      if (atual != -1) imprimeProjeto(atual, pnome, cont);
    }
  }

  private void tarefasPorEquipe() throws Exception {
    String sql = """
      SELECT e.id eid, e.nome enome, t.status, COUNT(t.id) total
      FROM equipes e
      LEFT JOIN tarefas t ON t.equipe_id = e.id
      GROUP BY e.id, e.nome, t.status
      ORDER BY e.id
      """;
    try (Connection c = ConnectionFactory.get(); var st = c.createStatement(); var rs = st.executeQuery(sql)) {
      long atual = -1; String enome = null; Map<StatusTarefa,Integer> cont = new EnumMap<>(StatusTarefa.class);
      while (rs.next()) {
        long eid = rs.getLong("eid");
        if (eid != atual && atual != -1) { imprimeEquipe(atual, enome, cont); cont.clear(); }
        atual = eid; enome = rs.getString("enome");
        String stt = rs.getString("status");
        if (stt != null) cont.merge(StatusTarefa.valueOf(stt), rs.getInt("total"), Integer::sum);
      }
      if (atual != -1) imprimeEquipe(atual, enome, cont);

      // bloco “Sem equipe”
      String sqlSem = "SELECT status, COUNT(*) total FROM tarefas WHERE equipe_id IS NULL GROUP BY status";
      try (var rs2 = c.createStatement().executeQuery(sqlSem)) {
        Map<StatusTarefa,Integer> sem = new EnumMap<>(StatusTarefa.class);
        while (rs2.next()) sem.merge(StatusTarefa.valueOf(rs2.getString("status")), rs2.getInt("total"), Integer::sum);
        if (!sem.isEmpty()) imprimeEquipe(0L, "(Sem equipe)", sem);
      }
    }
  }

  private void imprimeProjeto(long id, String nome, Map<StatusTarefa,Integer> m) {
    System.out.printf("%d - %s => AF:%d EM:%d OK:%d CX:%d%n", id, nome,
      m.getOrDefault(StatusTarefa.A_FAZER,0),
      m.getOrDefault(StatusTarefa.EM_ANDAMENTO,0),
      m.getOrDefault(StatusTarefa.CONCLUIDA,0),
      m.getOrDefault(StatusTarefa.CANCELADA,0));
  }
  private void imprimeEquipe(long id, String nome, Map<StatusTarefa,Integer> m) {
    System.out.printf("%d - %s => AF:%d EM:%d OK:%d CX:%d%n", id, nome,
      m.getOrDefault(StatusTarefa.A_FAZER,0),
      m.getOrDefault(StatusTarefa.EM_ANDAMENTO,0),
      m.getOrDefault(StatusTarefa.CONCLUIDA,0),
      m.getOrDefault(StatusTarefa.CANCELADA,0));
  }
}
