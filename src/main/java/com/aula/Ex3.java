package com.aula;

import com.aula.classes.BinarySearchTree;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Ex3 {

  private static <T> String getInOrderString(BinarySearchTree<T> tree) {
    List<T> result = new ArrayList<>();

    Consumer<T> action = result::add;
    tree.inOrder(action);
    return result.toString();
  }

  public static void main(String[] args) {

    BinarySearchTree<Integer> treeMirror = new BinarySearchTree<>();
    treeMirror.add(50);
    treeMirror.add(30);
    treeMirror.add(70);
    treeMirror.add(20);
    treeMirror.add(40);
    treeMirror.add(75);

    System.out.println("==================================================");
    System.out.println("     Demonstração do Espelhamento (Requisito 3)");
    System.out.println("==================================================");

    System.out.println("ESTADO INICIAL:");
    String inOrderBefore = getInOrderString(treeMirror);
    System.out.println("1. Caminhamento Central (In-Order): " + inOrderBefore);
    System.out.println("2. Estrutura Original:");
    treeMirror.printArvore(0);

    System.out.println("\n----------------- EXECUTANDO mirror() -----------------");

    treeMirror.mirror();

    System.out.println("\nESTADO APÓS ESPELHAMENTO:");
    String inOrderAfter = getInOrderString(treeMirror);
    System.out.println("1. Caminhamento Central (In-Order): " + inOrderAfter);

    System.out.println("2. Estrutura Espelhada:");
    treeMirror.printArvore(0);
    System.out.println("==================================================");
  }
}