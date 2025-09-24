package br.genco.gestao.domain;
import br.genco.gestao.domain.vo.Periodo;
public class Projeto {
private Long id; private final String nome; private final String descricao; private final Periodo periodo; private StatusProjeto status; private final Long gerenteId;
public Projeto(String nome, String descricao, Periodo periodo, Long gerenteId){
if (nome==null || nome.isBlank()) throw new IllegalArgumentException("Nome do projeto obrigatório");
if (gerenteId==null) throw new IllegalArgumentException("Projeto requer gerente");
this.nome=nome; this.descricao=descricao; this.periodo=periodo; this.gerenteId=gerenteId; this.status=StatusProjeto.PLANEJADO;
}
public Long getId(){ return id; } public void setId(Long id){ this.id=id; }
public String getNome(){ return nome; }
public String getDescricao(){ return descricao; }
public Periodo getPeriodo(){ return periodo; }
public StatusProjeto getStatus(){ return status; } public void setStatus(StatusProjeto s){ this.status=s; }
public Long getGerenteId(){ return gerenteId; }
}