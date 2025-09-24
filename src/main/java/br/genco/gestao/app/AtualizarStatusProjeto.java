package br.genco.gestao.app;

import br.genco.gestao.domain.StatusProjeto;
import br.genco.gestao.repo.ProjetoRepository;

public class AtualizarStatusProjeto {
  private final ProjetoRepository repo;
  public AtualizarStatusProjeto(ProjetoRepository repo){ this.repo = repo; }
  public void executar(Long id, StatusProjeto novo){ repo.atualizarStatus(id, novo); }
}
