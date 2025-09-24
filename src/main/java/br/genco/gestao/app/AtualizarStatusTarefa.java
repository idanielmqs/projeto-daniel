package br.genco.gestao.app;
import br.genco.gestao.domain.StatusTarefa; import br.genco.gestao.repo.TarefaRepository;
public class AtualizarStatusTarefa {
private final TarefaRepository repo;
public AtualizarStatusTarefa(TarefaRepository repo){ this.repo = repo; }
public void executar(Long id, StatusTarefa novo){ repo.atualizarStatus(id, novo); }
}