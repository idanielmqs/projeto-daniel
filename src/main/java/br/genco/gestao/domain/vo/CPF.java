package br.genco.gestao.domain.vo;
import java.util.Objects;
public final class CPF {
  private final String valor;
  public CPF(String valor){
    if (valor == null || !valor.matches("\\d{11}")) throw new IllegalArgumentException("CPF inválido");
    this.valor = valor;
  }
  public String valor(){ return valor; }
  @Override public boolean equals(Object o){ return o instanceof CPF c && c.valor.equals(valor); }
  @Override public int hashCode(){ return Objects.hash(valor); }
  @Override public String toString(){ return valor; }
}
