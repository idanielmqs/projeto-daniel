package br.genco.gestao.domain.vo;
import java.util.Objects;
public final class Email {
  private final String valor;
  public Email(String valor){
    if (valor == null || !valor.matches("^[^@]+@[^@]+\\.[^@]+$")) throw new IllegalArgumentException("Email inválido");
    this.valor = valor;
  }
  public String valor(){ return valor; }
  @Override public boolean equals(Object o){ return o instanceof Email e && e.valor.equals(valor); }
  @Override public int hashCode(){ return Objects.hash(valor); }
  @Override public String toString(){ return valor; }
}
