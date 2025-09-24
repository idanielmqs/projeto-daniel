package br.genco.gestao.app;

import br.genco.gestao.repo.ProjetoRepository;

public class RemoverProjeto {
  private final ProjetoRepository repo;
  public RemoverProjeto(ProjetoRepository repo){ this.repo = repo; }
  public void executar(Long id){ repo.remover(id); }
}
