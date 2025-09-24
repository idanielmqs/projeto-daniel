package br.genco.gestao.infrastructure.sqlite;

import br.genco.gestao.domain.Equipe;
import br.genco.gestao.domain.Perfil;
import br.genco.gestao.domain.Usuario;
import br.genco.gestao.domain.vo.CPF;
import br.genco.gestao.domain.vo.Email;
import br.genco.gestao.repo.EquipeRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SqliteEquipeRepository implements EquipeRepository {

  @Override public Equipe salvar(Equipe e){
    try (Connection c = ConnectionFactory.get()){
      if (e.getId()==null){
        var ps = c.prepareStatement("INSERT INTO equipes(nome,descricao) VALUES(?,?)", Statement.RETURN_GENERATED_KEYS);
        ps.setString(1,e.getNome()); ps.setString(2,e.getDescricao()); ps.executeUpdate();
        var rs = ps.getGeneratedKeys(); if (rs.next()) e.setId(rs.getLong(1));
      } else {
        var ps = c.prepareStatement("UPDATE equipes SET nome=?, descricao=? WHERE id=?");
        ps.setString(1,e.getNome()); ps.setString(2,e.getDescricao()); ps.setLong(3,e.getId()); ps.executeUpdate();
      }
      return e;
    } catch (SQLException ex){ throw new RuntimeException(ex); }
  }

  @Override public Optional<Equipe> buscarPorNome(String nome){
    try (Connection c = ConnectionFactory.get()){
      var ps = c.prepareStatement("SELECT * FROM equipes WHERE nome=?"); ps.setString(1,nome);
      var rs = ps.executeQuery(); return rs.next()? Optional.of(mapEquipe(rs)) : Optional.empty();
    } catch (SQLException ex){ throw new RuntimeException(ex); }
  }

  @Override public List<Equipe> listarTodas(){
    try (Connection c = ConnectionFactory.get()){
      var rs = c.createStatement().executeQuery("SELECT * FROM equipes ORDER BY id DESC");
      var out = new ArrayList<Equipe>(); while (rs.next()) out.add(mapEquipe(rs)); return out;
    } catch (SQLException ex){ throw new RuntimeException(ex); }
  }

  @Override public void remover(Long id){
    try (Connection c = ConnectionFactory.get()){
      c.createStatement().executeUpdate("DELETE FROM equipe_membros WHERE equipe_id="+id);
      c.createStatement().executeUpdate("DELETE FROM equipe_projetos WHERE equipe_id="+id);
      var ps = c.prepareStatement("DELETE FROM equipes WHERE id=?"); ps.setLong(1,id); ps.executeUpdate();
    } catch (SQLException ex){ throw new RuntimeException(ex); }
  }

  @Override public void adicionarMembro(Long equipeId, Long usuarioId){
    try (Connection c = ConnectionFactory.get()){
      var ps = c.prepareStatement("INSERT OR IGNORE INTO equipe_membros(equipe_id,usuario_id) VALUES(?,?)");
      ps.setLong(1,equipeId); ps.setLong(2,usuarioId); ps.executeUpdate();
    } catch (SQLException ex){ throw new RuntimeException(ex); }
  }

  @Override public void removerMembro(Long equipeId, Long usuarioId){
    try (Connection c = ConnectionFactory.get()){
      var ps = c.prepareStatement("DELETE FROM equipe_membros WHERE equipe_id=? AND usuario_id=?");
      ps.setLong(1,equipeId); ps.setLong(2,usuarioId); ps.executeUpdate();
    } catch (SQLException ex){ throw new RuntimeException(ex); }
  }

  @Override public List<Usuario> listarMembros(Long equipeId){
    try (Connection c = ConnectionFactory.get()){
      var ps = c.prepareStatement(
        "SELECT u.* FROM usuarios u JOIN equipe_membros em ON em.usuario_id=u.id WHERE em.equipe_id=? ORDER BY u.nome");
      ps.setLong(1,equipeId);
      var rs = ps.executeQuery(); var out = new ArrayList<Usuario>();
      while (rs.next()) out.add(mapUsuario(rs)); return out;
    } catch (SQLException ex){ throw new RuntimeException(ex); }
  }

  @Override public void alocarEmProjeto(Long equipeId, Long projetoId){
    try (Connection c = ConnectionFactory.get()){
      var ps = c.prepareStatement("INSERT OR IGNORE INTO equipe_projetos(equipe_id,projeto_id) VALUES(?,?)");
      ps.setLong(1,equipeId); ps.setLong(2,projetoId); ps.executeUpdate();
    } catch (SQLException ex){ throw new RuntimeException(ex); }
  }

  @Override public void desalocarDeProjeto(Long equipeId, Long projetoId){
    try (Connection c = ConnectionFactory.get()){
      var ps = c.prepareStatement("DELETE FROM equipe_projetos WHERE equipe_id=? AND projeto_id=?");
      ps.setLong(1,equipeId); ps.setLong(2,projetoId); ps.executeUpdate();
    } catch (SQLException ex){ throw new RuntimeException(ex); }
  }

  @Override public List<Equipe> listarPorProjeto(Long projetoId){
    try (Connection c = ConnectionFactory.get()){
      var ps = c.prepareStatement(
        "SELECT e.* FROM equipes e JOIN equipe_projetos ep ON ep.equipe_id=e.id WHERE ep.projeto_id=? ORDER BY e.nome");
      ps.setLong(1,projetoId);
      var rs = ps.executeQuery(); var out = new ArrayList<Equipe>();
      while (rs.next()) out.add(mapEquipe(rs)); return out;
    } catch (SQLException ex){ throw new RuntimeException(ex); }
  }

  private Equipe mapEquipe(ResultSet rs) throws SQLException {
    var e = new Equipe(rs.getString("nome"), rs.getString("descricao"));
    e.setId(rs.getLong("id"));
    return e;
  }

  private Usuario mapUsuario(ResultSet rs) throws SQLException {
    var u = new Usuario(
      rs.getString("nome"),
      new CPF(rs.getString("cpf")),
      new Email(rs.getString("email")),
      rs.getString("cargo"),
      rs.getString("login"),
      rs.getString("senha_hash"),
      Perfil.valueOf(rs.getString("perfil"))
    );
    u.setId(rs.getLong("id"));
    return u;
  }
}
