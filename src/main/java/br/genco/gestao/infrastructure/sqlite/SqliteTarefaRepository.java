package br.genco.gestao.infrastructure.sqlite;

import br.genco.gestao.domain.Tarefa;
import br.genco.gestao.domain.StatusTarefa;
import br.genco.gestao.repo.TarefaRepository;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SqliteTarefaRepository implements TarefaRepository {

  @Override public Tarefa salvar(Tarefa t){
    try (Connection c = ConnectionFactory.get()){
      if (t.getId()==null){
        var ps = c.prepareStatement(
          "INSERT INTO tarefas(projeto_id,equipe_id,titulo,descricao,responsavel_id,prazo,status) VALUES(?,?,?,?,?,?,?)",
          Statement.RETURN_GENERATED_KEYS);
        ps.setLong(1, t.getProjetoId());
        if (t.getEquipeId()==null) ps.setNull(2, Types.INTEGER); else ps.setLong(2, t.getEquipeId());
        ps.setString(3, t.getTitulo());
        ps.setString(4, t.getDescricao());
        ps.setLong(5, t.getResponsavelId());
        ps.setString(6, t.getPrazo()==null ? null : t.getPrazo().toString());
        ps.setString(7, t.getStatus().name());
        ps.executeUpdate();
        var rs = ps.getGeneratedKeys(); if (rs.next()) t.setId(rs.getLong(1));
      } else {
        var ps = c.prepareStatement(
          "UPDATE tarefas SET projeto_id=?, equipe_id=?, titulo=?, descricao=?, responsavel_id=?, prazo=?, status=? WHERE id=?");
        ps.setLong(1, t.getProjetoId());
        if (t.getEquipeId()==null) ps.setNull(2, Types.INTEGER); else ps.setLong(2, t.getEquipeId());
        ps.setString(3, t.getTitulo());
        ps.setString(4, t.getDescricao());
        ps.setLong(5, t.getResponsavelId());
        ps.setString(6, t.getPrazo()==null ? null : t.getPrazo().toString());
        ps.setString(7, t.getStatus().name());
        ps.setLong(8, t.getId());
        ps.executeUpdate();
      }
      return t;
    } catch (SQLException e){ throw new RuntimeException(e); }
  }

  @Override public Optional<Tarefa> buscarPorId(Long id){
    try (Connection c = ConnectionFactory.get()){
      var ps = c.prepareStatement("SELECT * FROM tarefas WHERE id=?");
      ps.setLong(1,id);
      var rs = ps.executeQuery();
      return rs.next()? Optional.of(map(rs)) : Optional.empty();
    } catch (SQLException e){ throw new RuntimeException(e); }
  }

  @Override public List<Tarefa> listarTodas(){
    try (Connection c = ConnectionFactory.get()){
      var rs = c.createStatement().executeQuery("SELECT * FROM tarefas ORDER BY id DESC");
      var out = new ArrayList<Tarefa>();
      while (rs.next()) out.add(map(rs));
      return out;
    } catch (SQLException e){ throw new RuntimeException(e); }
  }

  @Override public List<Tarefa> listarPorProjeto(Long projetoId){
    try (Connection c = ConnectionFactory.get()){
      var ps = c.prepareStatement("SELECT * FROM tarefas WHERE projeto_id=? ORDER BY id DESC");
      ps.setLong(1,projetoId);
      var rs = ps.executeQuery();
      var out = new ArrayList<Tarefa>();
      while (rs.next()) out.add(map(rs));
      return out;
    } catch (SQLException e){ throw new RuntimeException(e); }
  }

  @Override public List<Tarefa> listarPorEquipe(Long equipeId){
    try (Connection c = ConnectionFactory.get()){
      var ps = c.prepareStatement("SELECT * FROM tarefas WHERE equipe_id=? ORDER BY id DESC");
      ps.setLong(1,equipeId);
      var rs = ps.executeQuery();
      var out = new ArrayList<Tarefa>();
      while (rs.next()) out.add(map(rs));
      return out;
    } catch (SQLException e){ throw new RuntimeException(e); }
  }

  @Override public List<Tarefa> listarPorResponsavel(Long responsavelId){
    try (Connection c = ConnectionFactory.get()){
      var ps = c.prepareStatement("SELECT * FROM tarefas WHERE responsavel_id=? ORDER BY id DESC");
      ps.setLong(1,responsavelId);
      var rs = ps.executeQuery();
      var out = new ArrayList<Tarefa>();
      while (rs.next()) out.add(map(rs));
      return out;
    } catch (SQLException e){ throw new RuntimeException(e); }
  }

  @Override public void atualizarStatus(Long id, StatusTarefa status){
    try (Connection c = ConnectionFactory.get()){
      var ps = c.prepareStatement("UPDATE tarefas SET status=? WHERE id=?");
      ps.setString(1,status.name());
      ps.setLong(2,id);
      ps.executeUpdate();
    } catch (SQLException e){ throw new RuntimeException(e); }
  }

  @Override public void remover(Long id){
    try (Connection c = ConnectionFactory.get()){
      var ps = c.prepareStatement("DELETE FROM tarefas WHERE id=?");
      ps.setLong(1,id);
      ps.executeUpdate();
    } catch (SQLException e){ throw new RuntimeException(e); }
  }

  private Tarefa map(ResultSet rs) throws SQLException {
    Long equipeId = rs.getObject("equipe_id") == null ? null : rs.getLong("equipe_id");
    String prazoStr = rs.getString("prazo");
    Tarefa t = new Tarefa(
      rs.getLong("projeto_id"),
      equipeId,
      rs.getString("titulo"),
      rs.getString("descricao"),
      rs.getLong("responsavel_id"),
      prazoStr==null ? null : LocalDate.parse(prazoStr)
    );
    t.setId(rs.getLong("id"));
    t.setStatus(StatusTarefa.valueOf(rs.getString("status")));
    return t;
  }
}
