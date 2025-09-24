package br.genco.gestao.infrastructure.sqlite;
import java.sql.*;
public final class ConnectionFactory {
  private static final String URL = "jdbc:sqlite:gestao.db";
  public static Connection get() throws SQLException { return DriverManager.getConnection(URL); }
  public static void initSchema() {
    try (Connection c = get()) {
      try (var in = ConnectionFactory.class.getResourceAsStream("/schema.sql")) {
        if (in == null) return;
        String sql = new String(in.readAllBytes());
        try (Statement st = c.createStatement()) { st.executeUpdate(sql); }
      }
    } catch (Exception e) { throw new RuntimeException("Erro ao inicializar schema", e); }
  }
}
