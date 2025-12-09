package com.aula;

import com.aula.classes.BinarySearchTree;

public class Ex2 {

  public static void main(String[] args) {

    BinarySearchTree<Integer> tree1 = new BinarySearchTree<>();
    tree1.add(50);
    tree1.add(30);
    tree1.add(70);
    tree1.add(20);
    tree1.add(40);
    tree1.add(60);
    tree1.add(80);

    System.out.println("====================================================");
    System.out.println("           TESTE 1: ÁRVORE ESTÁVEL (50 a 80)");
    System.out.println("====================================================");

    int h1 = tree1.calculateHeightRecursively();
    System.out.println("1. Altura Calculada Recursivamente: " + h1 + " (Esperado: 3)");

    boolean sb1 = tree1.isStrictlyBinary();
    System.out.println("2. É Estritamente Binária (0 ou 2 filhos)? " + sb1 + " (Esperado: true)");

    boolean c1 = tree1.isComplete();
    System.out.println("3. É Completa? " + c1 + " (Esperado: true)");

    System.out.println("----------------------------------------------------");

    BinarySearchTree<Integer> tree2 = new BinarySearchTree<>();
    tree2.add(50);
    tree2.add(30);
    tree2.add(20);
    tree2.add(25);

    System.out.println("====================================================");
    System.out.println("           TESTE 2: ÁRVORE DESBALANCEADA");
    System.out.println("====================================================");

    int h2 = tree2.calculateHeightRecursively();
    System.out.println("1. Altura Calculada Recursivamente: " + h2 + " (Esperado: 4)");

    boolean sb2 = tree2.isStrictlyBinary();
    System.out.println("2. É Estritamente Binária (0 ou 2 filhos)? " + sb2 + " (Esperado: false)");

    boolean c2 = tree2.isComplete();
    System.out.println("3. É Completa? " + c2 + " (Esperado: false)");

    System.out.println("----------------------------------------------------");

    BinarySearchTree<Integer> tree3 = new BinarySearchTree<>();
    tree3.add(50);
    tree3.add(30);
    tree3.add(70);
    tree3.add(20);
    tree3.add(40);
    tree3.add(60);

    System.out.println("====================================================");
    System.out.println("        TESTE 3: ÁRVORE QUASE COMPLETA/BALANCEADA");
    System.out.println("====================================================");

    int h3 = tree3.calculateHeightRecursively();
    System.out.println("1. Altura Calculada Recursivamente: " + h3 + " (Esperado: 3)");

    boolean sb3 = tree3.isStrictlyBinary();
    System.out.println("2. É Estritamente Binária (0 ou 2 filhos)? " + sb3 + " (Esperado: false)");

    boolean c3 = tree3.isComplete();
    System.out.println("3. É Completa? " + c3 + " (Esperado: true)");

    System.out.println("====================================================");
  }
}