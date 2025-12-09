package com.aula;

import com.aula.classes.BinarySearchTree;

import java.util.List;

public class Ex1 {

  public static void Main(String[] args) {

    BinarySearchTree<Integer> tree = new BinarySearchTree<>();

    System.out.println("--- Construindo a Árvore Binária de Busca ---");
    tree.add(50);
    tree.add(30);
    tree.add(70);
    tree.add(20);
    tree.add(45);
    tree.add(75);
    tree.add(40);

    System.out.println("Estrutura visual da Árvore (topo é 75):");
    tree.printArvore(0);
    System.out.println("---------------------------------------------");

    System.out.println("1. Nós Folhas em Ordem Crescente:");
    List<Integer> leaves = tree.getLeafNodesSorted();

    System.out.println("Resultado: " + leaves);

    System.out.println("---------------------------------------------");

    System.out.println("2. Contagem de Nós com Exatamente Um Filho:");

    int countOneChild = tree.countNodesWithOneChild();
    System.out.println("Resultado: " + countOneChild);

    System.out.println("---------------------------------------------");

    System.out.println("3. Nós no Nível K (Raiz = 0):");

    int levelK1 = 2;
    List<Integer> nodesK1 = tree.getNodesAtLevel(levelK1);
    System.out.println("Nível " + levelK1 + ": " + nodesK1);

    int levelK2 = 1;
    List<Integer> nodesK2 = tree.getNodesAtLevel(levelK2);
    System.out.println("Nível " + levelK2 + ": " + nodesK2);

    int levelK3 = 3;
    List<Integer> nodesK3 = tree.getNodesAtLevel(levelK3);
    System.out.println("Nível " + levelK3 + ": " + nodesK3);

    int levelK4 = 4;
    List<Integer> nodesK4 = tree.getNodesAtLevel(levelK4);
    System.out.println("Nível " + levelK4 + ": " + nodesK4);
  }
}