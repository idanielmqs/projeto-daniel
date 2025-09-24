package br.genco.gestao.domain;
import java.time.LocalDate;
public class Tarefa {
private Long id; private final Long projetoId; private final Long equipeId; private final String titulo; private final String descricao; private final Long responsavelId; private final LocalDate prazo; private StatusTarefa status;
public Tarefa(Long projetoId, Long equipeId, String titulo, String descricao, Long responsavelId, LocalDate prazo){
if (projetoId==null) throw new IllegalArgumentException("Projeto obrigatório");
if (titulo==null || titulo.isBlank()) throw new IllegalArgumentException("Título obrigatório");
if (responsavelId==null) throw new IllegalArgumentException("Responsável obrigatório");
this.projetoId=projetoId; this.equipeId=equipeId; this.titulo=titulo; this.descricao=descricao; this.responsavelId=responsavelId; this.prazo=prazo; this.status=StatusTarefa.A_FAZER;
}
public Long getId(){ return id; } public void setId(Long id){ this.id=id; }
public Long getProjetoId(){ return projetoId; }
public Long getEquipeId(){ return equipeId; }
public String getTitulo(){ return titulo; }
public String getDescricao(){ return descricao; }
public Long getResponsavelId(){ return responsavelId; }
public LocalDate getPrazo(){ return prazo; }
public StatusTarefa getStatus(){ return status; } public void setStatus(StatusTarefa s){ this.status=s; }
}