package com.aula.classes;

import java.util.Stack;

public class ExpressionTree {
  private ExpressionNode root;

  public ExpressionTree(String expression) {
    this.root = buildExpressionTree(expression);
  }

  private boolean isOperator(String s) {
    return s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/");
  }

  private ExpressionNode buildExpressionTree(String expression) {
    Stack<ExpressionNode> operandStack = new Stack<>();
    Stack<String> operatorStack = new Stack<>();

    for (int i = 0; i < expression.length(); i++) {
      char c = expression.charAt(i);
      String token = String.valueOf(c);

      if (token.isBlank()) {
        continue;
      } else if (token.equals("(")) {

        continue;
      } else if (isOperator(token)) {
        operatorStack.push(token);
      } else if (token.equals(")")) {

        if (operatorStack.isEmpty())
          continue;

        String op = operatorStack.pop();
        ExpressionNode right = operandStack.pop();
        ExpressionNode left = operandStack.pop();

        ExpressionNode newNode = new ExpressionNode(op);
        newNode.left = left;
        newNode.right = right;

        operandStack.push(newNode);
      } else {

        StringBuilder operand = new StringBuilder();
        while (i < expression.length() && Character.isLetterOrDigit(expression.charAt(i))) {
          operand.append(expression.charAt(i));
          i++;
        }
        i--;

        operandStack.push(new ExpressionNode(operand.toString()));
      }
    }

    return operandStack.pop();
  }

  public String displayInfix() {
    if (root == null)
      return "";
    return _displayInfixRecursive(root);
  }

  private String _displayInfixRecursive(ExpressionNode node) {
    if (node == null) {
      return "";
    }

    if (node.left == null && node.right == null) {
      return node.value;
    }

    return "(" + _displayInfixRecursive(node.left) +
        node.value +
        _displayInfixRecursive(node.right) + ")";
  }

  public int calculate(java.util.Map<String, Integer> variableValues) {
    if (root == null)
      return 0;
    return _calculateRecursive(root, variableValues);
  }

  private int _calculateRecursive(ExpressionNode node, java.util.Map<String, Integer> variableValues) {

    if (node.left == null && node.right == null) {
      try {
        return Integer.parseInt(node.value);
      } catch (NumberFormatException e) {
        if (variableValues.containsKey(node.value)) {
          return variableValues.get(node.value);
        } else {
          throw new IllegalArgumentException("Valor não fornecido para a variável: " + node.value);
        }
      }
    }

    int leftVal = _calculateRecursive(node.left, variableValues);
    int rightVal = _calculateRecursive(node.right, variableValues);

    switch (node.value) {
      case "+":
        return leftVal + rightVal;
      case "-":
        return leftVal - rightVal;
      case "*":
        return leftVal * rightVal;
      case "/":
        if (rightVal == 0)
          throw new ArithmeticException("Divisão por zero.");
        return leftVal / rightVal;
      default:
        throw new IllegalArgumentException("Operador desconhecido: " + node.value);
    }
  }
}