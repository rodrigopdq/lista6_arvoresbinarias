package com.aula;

import com.aula.classes.BinarySearchTree;

public class Ex4 {

  public static void main(String[] args) {

    BinarySearchTree<Integer> treeCalc = new BinarySearchTree<>();
    treeCalc.add(50);
    treeCalc.add(30);
    treeCalc.add(70);
    treeCalc.add(10);
    treeCalc.add(40);
    treeCalc.add(60);
    treeCalc.add(80);

    System.out.println("==================================================");
    System.out.println("     Demonstração dos Cálculos (Requisito 4)");
    System.out.println("==================================================");

    long totalSum = treeCalc.sumAllValues();
    System.out.println("1. Soma de Todos os Valores: " + totalSum + " (Esperado: 340)");

    long leafSum = treeCalc.sumLeafValues();
    System.out.println("2. Soma dos Nós Folha: " + leafSum + " (Esperado: 190)");

    long difference = treeCalc.differenceBetweenSubtreeSums();
    System.out.println("3. Diferença (Soma Esquerda - Soma Direita): " + difference + " (Esperado: -130)");

    System.out.println("==================================================");
  }
}