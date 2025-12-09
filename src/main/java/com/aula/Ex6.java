package com.aula;

import com.aula.classes.ExpressionTree;
import java.util.HashMap;
import java.util.Map;

public class Ex6 {

  public static void main(String[] args) {

    String expression1 = "((A+B)*(C-D))";

    String expression2 = "(2*(7-3))";

    System.out.println("==================================================");
    System.out.println("       Árvore de Expressão (Requisito 6)");
    System.out.println("==================================================");

    System.out.println("--- Teste 1: " + expression1 + " ---");
    ExpressionTree tree1 = new ExpressionTree(expression1);

    String infix1 = tree1.displayInfix();
    System.out.println("1. Expressão Infixa Reconstruída: " + infix1);

    Map<String, Integer> vars1 = new HashMap<>();
    vars1.put("A", 2);
    vars1.put("B", 3);
    vars1.put("C", 10);
    vars1.put("D", 5);

    int result1 = tree1.calculate(vars1);
    System.out.println("2. Cálculo (A=2, B=3, C=10, D=5): " + result1 + " (Esperado: 25)");

    System.out.println("\n--------------------------------------------------");

    System.out.println("--- Teste 2: " + expression2 + " ---");
    ExpressionTree tree2 = new ExpressionTree(expression2);

    String infix2 = tree2.displayInfix();
    System.out.println("1. Expressão Infixa Reconstruída: " + infix2);

    int result2 = tree2.calculate(new HashMap<>());
    System.out.println("2. Cálculo: " + result2 + " (Esperado: 8)");

    System.out.println("==================================================");
  }
}