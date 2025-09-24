package br.genco.gestao.app;
import br.genco.gestao.domain.*; import br.genco.gestao.repo.TarefaRepository; import java.time.LocalDate;
public class CriarTarefa {
private final TarefaRepository repo;
public CriarTarefa(TarefaRepository repo){ this.repo = repo; }
public Tarefa executar(Long projetoId, Long equipeId, String titulo, String descricao, Long responsavelId, LocalDate prazo){
return repo.salvar(new Tarefa(projetoId, equipeId, titulo, descricao, responsavelId, prazo));
}
}