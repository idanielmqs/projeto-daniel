package br.genco.gestao.domain.vo;
import java.time.LocalDate;
public final class Periodo {
private final LocalDate inicio; private final LocalDate fimPrevisto;
public Periodo(LocalDate inicio, LocalDate fimPrevisto){
if (inicio==null || fimPrevisto==null || fimPrevisto.isBefore(inicio))
throw new IllegalArgumentException("Período inválido");
this.inicio=inicio; this.fimPrevisto=fimPrevisto;
}
public LocalDate inicio(){ return inicio; }
public LocalDate fimPrevisto(){ return fimPrevisto; }
}