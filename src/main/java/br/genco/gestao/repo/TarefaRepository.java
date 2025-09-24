package br.genco.gestao.repo;
import br.genco.gestao.domain.*; import java.util.*;
public interface TarefaRepository {
Tarefa salvar(Tarefa t);
Optional<Tarefa> buscarPorId(Long id);
java.util.List<Tarefa> listarTodas();
java.util.List<Tarefa> listarPorProjeto(Long projetoId);
java.util.List<Tarefa> listarPorEquipe(Long equipeId);
java.util.List<Tarefa> listarPorResponsavel(Long responsavelId);
void atualizarStatus(Long id, StatusTarefa status);
void remover(Long id);
}
