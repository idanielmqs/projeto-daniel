package br.genco.gestao.domain;
public class Equipe {
private Long id; private final String nome; private final String descricao;
public Equipe(String nome, String descricao){
if (nome==null || nome.isBlank()) throw new IllegalArgumentException("Nome da equipe obrigatório");
this.nome=nome; this.descricao=descricao;
}
public Long getId(){ return id; } public void setId(Long id){ this.id=id; }
public String getNome(){ return nome; }
public String getDescricao(){ return descricao; }
}