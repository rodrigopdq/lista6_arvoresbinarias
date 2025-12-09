package com.aula;

import com.aula.classes.BinarySearchTree;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.function.Consumer;

public class Ex5 {

  private static <T> String getPostOrderString(BinarySearchTree<T> tree) {
    List<T> result = new ArrayList<>();
    Consumer<T> action = result::add;
    tree.postOrder(action);
    return result.toString();
  }

  public static void main(String[] args) {

    List<Integer> preOrder = Arrays.asList(50, 30, 20, 40, 70, 60, 80);

    List<Integer> inOrder = Arrays.asList(20, 30, 40, 50, 60, 70, 80);

    System.out.println("==================================================");
    System.out.println("     Reconstrução da Árvore (Requisito 5)");
    System.out.println("==================================================");
    System.out.println("Prefixado (Entrada): " + preOrder);
    System.out.println("Central (Entrada):   " + inOrder);
    System.out.println("--------------------------------------------------");

    BinarySearchTree<Integer> reconstructedTree = BinarySearchTree.buildTreeFromTraversals(preOrder, inOrder);

    String postOrderResult = getPostOrderString(reconstructedTree);

    System.out.println("Caminhamento Pós-fixado (SAÍDA): " + postOrderResult);
    System.out.println("\nEstrutura Reconstruída:");
    reconstructedTree.printArvore(0);
    System.out.println("==================================================");
  }
}