package br.genco.gestao.infrastructure.sqlite;
import br.genco.gestao.domain.*; import br.genco.gestao.domain.vo.Periodo; import br.genco.gestao.repo.ProjetoRepository;
import java.sql.*; import java.time.LocalDate; import java.util.*;
public class SqliteProjetoRepository implements ProjetoRepository {
@Override public Projeto salvar(Projeto p){
try (Connection c = ConnectionFactory.get()){
if (p.getId()==null){
var ps = c.prepareStatement("INSERT INTO projetos(nome,descricao,data_inicio,data_fim_prevista,status,gerente_id) VALUES(?,?,?,?,?,?)", Statement.RETURN_GENERATED_KEYS);
ps.setString(1,p.getNome()); ps.setString(2,p.getDescricao());
ps.setString(3,p.getPeriodo().inicio().toString()); ps.setString(4,p.getPeriodo().fimPrevisto().toString());
ps.setString(5,p.getStatus().name()); ps.setLong(6,p.getGerenteId());
ps.executeUpdate(); var rs = ps.getGeneratedKeys(); if (rs.next()) p.setId(rs.getLong(1));
} else {
var ps = c.prepareStatement("UPDATE projetos SET descricao=?, data_inicio=?, data_fim_prevista=?, status=?, gerente_id=? WHERE id=?");
ps.setString(1,p.getDescricao()); ps.setString(2,p.getPeriodo().inicio().toString()); ps.setString(3,p.getPeriodo().fimPrevisto().toString());
ps.setString(4,p.getStatus().name()); ps.setLong(5,p.getGerenteId()); ps.setLong(6,p.getId());
ps.executeUpdate();
}
return p;
} catch (SQLException e){ throw new RuntimeException(e); }
}
@Override public Optional<Projeto> buscarPorId(Long id){
try (Connection c = ConnectionFactory.get()){
var ps = c.prepareStatement("SELECT * FROM projetos WHERE id=?"); ps.setLong(1,id); var rs = ps.executeQuery();
return rs.next()? Optional.of(map(rs)) : Optional.empty();
} catch (SQLException e){ throw new RuntimeException(e); }
}
@Override public Optional<Projeto> buscarPorNome(String nome){
try (Connection c = ConnectionFactory.get()){
var ps = c.prepareStatement("SELECT * FROM projetos WHERE nome=?"); ps.setString(1,nome); var rs = ps.executeQuery();
return rs.next()? Optional.of(map(rs)) : Optional.empty();
} catch (SQLException e){ throw new RuntimeException(e); }
}
@Override public List<Projeto> listarTodos(){
try (Connection c = ConnectionFactory.get()){
var rs = c.createStatement().executeQuery("SELECT * FROM projetos ORDER BY id DESC");
var out = new ArrayList<Projeto>(); while (rs.next()) out.add(map(rs)); return out;
} catch (SQLException e){ throw new RuntimeException(e); }
}
@Override public List<Projeto> listarPorStatus(StatusProjeto status){
try (Connection c = ConnectionFactory.get()){
var ps = c.prepareStatement("SELECT * FROM projetos WHERE status=? ORDER BY id DESC"); ps.setString(1,status.name()); var rs = ps.executeQuery();
var out = new ArrayList<Projeto>(); while (rs.next()) out.add(map(rs)); return out;
} catch (SQLException e){ throw new RuntimeException(e); }
}
@Override public void atualizarStatus(Long id, StatusProjeto status){
try (Connection c = ConnectionFactory.get()){
var ps = c.prepareStatement("UPDATE projetos SET status=? WHERE id=?"); ps.setString(1,status.name()); ps.setLong(2,id); ps.executeUpdate();
} catch (SQLException e){ throw new RuntimeException(e); }
}
@Override public void remover(Long id){
try (Connection c = ConnectionFactory.get()){
var ps = c.prepareStatement("DELETE FROM projetos WHERE id=?"); ps.setLong(1,id); ps.executeUpdate();
} catch (SQLException e){ throw new RuntimeException(e); }
}
private Projeto map(ResultSet rs) throws SQLException {
var nome = rs.getString("nome"); var desc = rs.getString("descricao");
var ini = LocalDate.parse(rs.getString("data_inicio")); var fim = LocalDate.parse(rs.getString("data_fim_prevista"));
var status = StatusProjeto.valueOf(rs.getString("status")); var gerente = rs.getLong("gerente_id");
var p = new Projeto(nome, desc, new Periodo(ini, fim), gerente); p.setId(rs.getLong("id")); p.setStatus(status); return p;
}
}