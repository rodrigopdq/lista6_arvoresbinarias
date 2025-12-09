package com.aula.classes;

public class ExpressionNode {
  String value; // Pode ser operador (+, *) ou operando (A, 5)
  ExpressionNode left;
  ExpressionNode right;

  ExpressionNode(String value) {
    this.value = value;
    this.left = null;
    this.right = null;
  }
}