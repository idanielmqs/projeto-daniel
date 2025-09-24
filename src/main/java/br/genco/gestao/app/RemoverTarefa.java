package br.genco.gestao.app;
import br.genco.gestao.repo.TarefaRepository;
public class RemoverTarefa {
private final TarefaRepository repo;
public RemoverTarefa(TarefaRepository repo){ this.repo = repo; }
public void executar(Long id){ repo.remover(id); }
}