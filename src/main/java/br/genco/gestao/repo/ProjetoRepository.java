package br.genco.gestao.repo;
import br.genco.gestao.domain.*; import java.util.*;
public interface ProjetoRepository {
Projeto salvar(Projeto p);
Optional<Projeto> buscarPorId(Long id);
Optional<Projeto> buscarPorNome(String nome);
java.util.List<Projeto> listarTodos();
java.util.List<Projeto> listarPorStatus(StatusProjeto status);
void atualizarStatus(Long id, StatusProjeto status);
void remover(Long id);
}