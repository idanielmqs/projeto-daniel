package br.genco.gestao.repo;
import br.genco.gestao.domain.Equipe; import br.genco.gestao.domain.Usuario; import java.util.*;
public interface EquipeRepository {
Equipe salvar(Equipe e);
Optional<Equipe> buscarPorNome(String nome);
List<Equipe> listarTodas();
void remover(Long id);


void adicionarMembro(Long equipeId, Long usuarioId);
void removerMembro(Long equipeId, Long usuarioId);
List<Usuario> listarMembros(Long equipeId);


void alocarEmProjeto(Long equipeId, Long projetoId);
void desalocarDeProjeto(Long equipeId, Long projetoId);
List<Equipe> listarPorProjeto(Long projetoId);
}