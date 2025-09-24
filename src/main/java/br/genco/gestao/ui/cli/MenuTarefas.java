package br.genco.gestao.ui.cli;
import br.genco.gestao.app.*; import br.genco.gestao.domain.*; import br.genco.gestao.repo.*; import br.genco.gestao.infrastructure.sqlite.*; import java.time.LocalDate; import java.time.format.DateTimeParseException; import java.util.*;
public class MenuTarefas {
private final Scanner in = new Scanner(System.in);
private final TarefaRepository tarefas = new SqliteTarefaRepository();
private final ProjetoRepository projetos = new SqliteProjetoRepository();
private final EquipeRepository equipes = new SqliteEquipeRepository();
private final UsuarioRepository usuarios = new SqliteUsuarioRepository();


public void mostrar(){
while(true){
System.out.println("-- Tarefas --");
System.out.println("1) Cadastrar 2) Listar por projeto 3) Listar por equipe 4) Listar por responsável 5) Atualizar status 6) Remover 0) Voltar");
String op = in.nextLine();
try {
switch (op){
case "1" -> cadastrar();
case "2" -> listarPorProjeto();
case "3" -> listarPorEquipe();
case "4" -> listarPorResponsavel();
case "5" -> atualizarStatus();
case "6" -> remover();
case "0" -> { return; }
default -> System.out.println("Opção inválida");
}
} catch (Exception e){ System.out.println("Erro: "+e.getMessage()); }
}
}


private void cadastrar(){
Long projetoId = lerLong("ID do projeto: "); if (projetos.buscarPorId(projetoId).isEmpty()) throw new IllegalArgumentException("Projeto não encontrado");
System.out.print("ID da equipe (vazio = sem equipe): "); String eq = in.nextLine(); Long equipeId = (eq==null || eq.isBlank())? null : Long.parseLong(eq);
System.out.print("Título: "); String titulo = in.nextLine();
System.out.print("Descrição: "); String desc = in.nextLine();
System.out.print("Login do responsável: "); String login = in.nextLine(); var user = usuarios.buscarPorLogin(login).orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
LocalDate prazo = lerDataOpcional("Prazo (AAAA-MM-DD, vazio = sem prazo): ");
var use = new CriarTarefa(tarefas); var t = use.executar(projetoId, equipeId, titulo, desc, user.getId(), prazo);
System.out.println("Criada id="+t.getId());
}


private void listarPorProjeto(){ Long id = lerLong("ID do projeto: "); tarefas.listarPorProjeto(id).forEach(this::print); }
private void listarPorEquipe(){ Long id = lerLong("ID da equipe: "); tarefas.listarPorEquipe(id).forEach(this::print); }
private void listarPorResponsavel(){ System.out.print("Login do resp.: "); String login=in.nextLine(); var u=usuarios.buscarPorLogin(login).orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado")); tarefas.listarPorResponsavel(u.getId()).forEach(this::print); }


private void atualizarStatus(){ Long id = lerLong("ID da tarefa: "); StatusTarefa s = lerStatus("Novo status (A_FAZER/EM_ANDAMENTO/CONCLUIDA/CANCELADA): "); new AtualizarStatusTarefa(tarefas).executar(id, s); System.out.println("Status atualizado."); }
private void remover(){ Long id = lerLong("ID da tarefa: "); new RemoverTarefa(tarefas).executar(id); System.out.println("Removida (se existia)."); }


private void print(Tarefa t){ System.out.println(t.getId()+" - ["+t.getStatus()+"] "+t.getTitulo()+" (proj="+t.getProjetoId()+", eq="+t.getEquipeId()+", resp="+t.getResponsavelId()+", prazo="+t.getPrazo()+")"); }
private Long lerLong(String label){ System.out.print(label); return Long.parseLong(in.nextLine()); }
private LocalDate lerDataOpcional(String label){ System.out.print(label); String l=in.nextLine(); if (l==null || l.isBlank()) return null; try { return LocalDate.parse(l); } catch (DateTimeParseException e){ throw new IllegalArgumentException("Data inválida"); } }
private StatusTarefa lerStatus(String label){ System.out.print(label); return StatusTarefa.valueOf(in.nextLine().toUpperCase()); }
}