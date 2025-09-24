package br.genco.gestao.app;

import br.genco.gestao.domain.Projeto;
import br.genco.gestao.domain.vo.Periodo;
import br.genco.gestao.repo.ProjetoRepository;

import java.time.LocalDate;

public class CriarProjeto {
  private final ProjetoRepository repo;
  public CriarProjeto(ProjetoRepository repo){ this.repo = repo; }
  public Projeto executar(String nome, String descricao, LocalDate inicio, LocalDate fimPrevisto, Long gerenteId){
    var p = new Projeto(nome, descricao, new Periodo(inicio, fimPrevisto), gerenteId);
    return repo.salvar(p);
  }
}
