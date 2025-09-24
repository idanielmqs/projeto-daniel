package br.genco.gestao.infrastructure.security;
import java.security.*; import java.util.Base64;
public final class PasswordHasher {
  public static String hashComSal(String senha){
    try {
      byte[] sal = new byte[16]; new SecureRandom().nextBytes(sal);
      MessageDigest md = MessageDigest.getInstance("SHA-256"); md.update(sal);
      byte[] hash = md.digest(senha.getBytes());
      return Base64.getEncoder().encodeToString(sal) + ":" + Base64.getEncoder().encodeToString(hash);
    } catch (Exception e) { throw new RuntimeException(e); }
  }
}
