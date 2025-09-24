package br.genco.gestao.infrastructure.sqlite;
import br.genco.gestao.domain.*; import br.genco.gestao.domain.vo.*; import br.genco.gestao.repo.UsuarioRepository;
import java.sql.*; import java.util.*;

public class SqliteUsuarioRepository implements UsuarioRepository {
  @Override public Usuario salvar(Usuario u){
    try (Connection c = ConnectionFactory.get()){
      if (u.getId()==null){
        var ps = c.prepareStatement(
          "INSERT INTO usuarios(nome,cpf,email,cargo,login,senha_hash,perfil) VALUES(?,?,?,?,?,?,?)",
          Statement.RETURN_GENERATED_KEYS);
        ps.setString(1,u.getNomeCompleto()); ps.setString(2,u.getCpf().valor()); ps.setString(3,u.getEmail().valor());
        ps.setString(4,u.getCargo()); ps.setString(5,u.getLogin()); ps.setString(6,u.getSenhaHash()); ps.setString(7,u.getPerfil().name());
        ps.executeUpdate(); var rs = ps.getGeneratedKeys(); if (rs.next()) u.setId(rs.getLong(1));
      } else {
        var ps = c.prepareStatement("UPDATE usuarios SET email=?, cargo=?, senha_hash=?, perfil=? WHERE id=?");
        ps.setString(1,u.getEmail().valor()); ps.setString(2,u.getCargo()); ps.setString(3,u.getSenhaHash());
        ps.setString(4,u.getPerfil().name()); ps.setLong(5,u.getId()); ps.executeUpdate();
      }
      return u;
    } catch (SQLException e){ throw new RuntimeException(e); }
  }

  @Override public Optional<Usuario> buscarPorLogin(String login){
    try (Connection c = ConnectionFactory.get()){
      var ps = c.prepareStatement("SELECT * FROM usuarios WHERE login=?"); ps.setString(1, login);
      var rs = ps.executeQuery(); return rs.next()? Optional.of(map(rs)) : Optional.empty();
    } catch (SQLException e){ throw new RuntimeException(e); }
  }

  @Override public List<Usuario> listarTodos(){
    try (Connection c = ConnectionFactory.get()){
      var rs = c.createStatement().executeQuery("SELECT * FROM usuarios ORDER BY id DESC");
      var out = new ArrayList<Usuario>(); while (rs.next()) out.add(map(rs)); return out;
    } catch (SQLException e){ throw new RuntimeException(e); }
  }

  @Override public void removerPorLogin(String login){
    try (Connection c = ConnectionFactory.get()){
      var ps = c.prepareStatement("DELETE FROM usuarios WHERE login=?"); ps.setString(1, login); ps.executeUpdate();
    } catch (SQLException e){ throw new RuntimeException(e); }
  }

  private Usuario map(ResultSet rs) throws SQLException {
    var u = new Usuario(
      rs.getString("nome"), new CPF(rs.getString("cpf")), new Email(rs.getString("email")),
      rs.getString("cargo"), rs.getString("login"), rs.getString("senha_hash"), Perfil.valueOf(rs.getString("perfil"))
    );
    u.setId(rs.getLong("id")); return u;
  }
}
