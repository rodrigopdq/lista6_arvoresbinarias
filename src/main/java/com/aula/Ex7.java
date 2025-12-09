package com.aula;

import com.aula.classes.BinarySearchTree;

public class Ex7 {

  public static void main(String[] args) {

    System.out.println("==================================================");
    System.out.println("     Verificação de Identidade (Requisito 7)");
    System.out.println("==================================================");

    BinarySearchTree<Integer> treeA = new BinarySearchTree<>();
    treeA.add(50);
    treeA.add(30);
    treeA.add(70);
    treeA.add(20);

    BinarySearchTree<Integer> treeB = new BinarySearchTree<>();
    treeB.add(50);
    treeB.add(30);
    treeB.add(70);
    treeB.add(20);

    BinarySearchTree<Integer> treeC = new BinarySearchTree<>();
    treeC.add(50);
    treeC.add(30);
    treeC.add(70);
    treeC.add(25); // Valor diferente

    BinarySearchTree<Integer> treeD2 = new BinarySearchTree<>();
    treeD2.add(50);
    treeD2.add(30);

    BinarySearchTree<Integer> emptyTree = new BinarySearchTree<>();

    int result1 = BinarySearchTree.areIdentical(treeA.getRoot(), treeB.getRoot());
    System.out.println("Teste 1: A vs B (Idênticas - Forma e Valores): " + result1 + " (Esperado: 1)");

    int result2 = BinarySearchTree.areIdentical(treeA.getRoot(), treeC.getRoot());
    System.out.println("Teste 2: A vs C (Valores Diferentes): " + result2 + " (Esperado: 0)");

    int result3 = BinarySearchTree.areIdentical(treeA.getRoot(), treeD2.getRoot());
    System.out.println("Teste 3: A vs D2 (Forma Diferente/Tamanho): " + result3 + " (Esperado: 0)");

    int result4 = BinarySearchTree.areIdentical(treeA.getRoot(), emptyTree.getRoot());
    System.out.println("Teste 4: A vs Vazia (Uma Vazia): " + result4 + " (Esperado: 0)");

    System.out.println("==================================================");
  }
}