package br.genco.gestao.ui.cli;
import br.genco.gestao.infrastructure.sqlite.ConnectionFactory; import java.util.Scanner;
public class MenuPrincipal {
private final Scanner in = new Scanner(System.in);
public void iniciar(){
ConnectionFactory.initSchema();
while(true){
System.out.println("=== Sistema de Gestão ===");
System.out.println("1) Usuários  2) Projetos  3) Equipes  4) Tarefas  5) Relatórios  0) Sair");
String op = in.nextLine();
switch (op){
case "1" -> new MenuUsuarios().mostrar();
case "2" -> new MenuProjetos().mostrar();
case "3" -> new MenuEquipes().mostrar();
case "4" -> new MenuTarefas().mostrar();
case "5" -> new MenuRelatorios().mostrar();
case "0" -> { System.out.println("Até mais!"); return; }
default -> System.out.println("Opção inválida");
}
}
}
}