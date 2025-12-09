package com.aula.classes;

import java.util.*;
import java.util.function.Consumer;

public class BinarySearchTree<T> implements Iterable<T> {

    private TreeNode<T> root;
    private int size;
    private final Comparator<? super T> cmp;

    public BinarySearchTree() {
        this(null);
    }

    public BinarySearchTree(Comparator<? super T> cmp) {
        this.cmp = cmp;
    }

    public boolean add(T value) {
        Objects.requireNonNull(value, "Valor não pode ser nulo!");
        int anterior = size;
        root = insert(root, value);
        return size > anterior;
    }

    public boolean contains(T value) {
        Objects.requireNonNull(value, "Valor não pode ser nulo!");
        return findNode(root, value) != null;
    }

    public boolean remove(T value) {
        int anterior = size;
        root = delete(root, value);
        return size < anterior;
    }

    public void clear() {
        root = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int height() {
        return nodeHeight(root);
    }

    public Optional<T> min() {
        if (root == null)
            return Optional.empty();
        TreeNode<T> n = root;
        while (n.left != null)
            n = n.left;
        return Optional.of(n.value);
    }

    public Optional<T> max() {
        if (root == null)
            return Optional.empty();
        TreeNode<T> n = root;
        while (n.right != null)
            n = n.right;
        return Optional.of(n.value);
    }

    public boolean validate() {
        List<T> in = new ArrayList<>();
        inOrder(v -> in.add(v));
        for (int i = 1; i < in.size(); i++) {
            if (compare(in.get(i - 1), in.get(i)) >= 0)
                return false;
        }
        return true;
    }

    public TreeNode<T> findNode(TreeNode<T> n, T value) {
        while (n != null) {
            int c = compare(value, n.value);
            if (c == 0)
                return n;
            n = (c < 0) ? n.left : n.right;
        }
        return null;
    }

    private TreeNode<T> insert(TreeNode<T> n, T value) {
        if (n == null) {
            size++;
            return new TreeNode<>(value);
        }
        int c = compare(value, n.value);
        if (c < 0) {
            n.left = insert(n.left, value);
        } else if (c > 0) {
            n.right = insert(n.right, value);
        } else {
            return n;
        }
        recompute(n);
        return n;
    }

    private TreeNode<T> delete(TreeNode<T> n, T value) {
        if (n == null)
            return null;

        int c = compare(value, n.value);
        if (c < 0) {
            n.left = delete(n.left, value);
        } else if (c > 0) {
            n.right = delete(n.right, value);
        } else {
            // Caso 1: Sem Filhos
            if (n.left == null && n.right == null) {
                size--;
                return null;
                // Caso 2: 1 filho
            } else if (n.left == null || n.right == null) {
                size--;
                return n.right != null ? n.right : n.left;
                // Caso 3: 2 filhos
            } else {
                TreeNode<T> succ = n.right;
                while (succ.left != null)
                    succ = succ.left;
                n.value = succ.value;
                n.right = delete(n.right, succ.value);
            }
        }
        recompute(n);
        return n;
    }

    @SuppressWarnings("unchecked")
    private int compare(T a, T b) {
        if (cmp != null)
            return cmp.compare(a, b);
        return ((Comparable<? super T>) a).compareTo(b);
    }

    private void recompute(TreeNode<T> n) {
        n.height = Math.max(nodeHeight(n.left), nodeHeight(n.right)) + 1;
    }

    private int nodeHeight(TreeNode<T> n) {
        return (n == null) ? 0 : n.height;
    }

    public void preOrder(TreeNode<T> n, Consumer<T> act) {
        if (n == null)
            return;
        act.accept(n.value);
        preOrder(n.left, act);
        preOrder(n.right, act);
    }

    public void preOrder(Consumer<T> act) {
        Objects.requireNonNull(act);
        preOrder(root, act);
    }

    public void inOrder(TreeNode<T> n, Consumer<T> act) {
        if (n == null)
            return;
        inOrder(n.left, act);
        act.accept(n.value);
        inOrder(n.right, act);
    }

    public void inOrder(Consumer<T> act) {
        Objects.requireNonNull(act);
        inOrder(root, act);
    }

    public void postOrder(TreeNode<T> n, Consumer<T> act) {
        if (n == null)
            return;
        postOrder(n.left, act);
        postOrder(n.right, act);
        act.accept(n.value);
    }

    public void postOrder(Consumer<T> act) {
        Objects.requireNonNull(act);
        postOrder(root, act);
    }

    public void levelOrder(Consumer<T> act) {
        Objects.requireNonNull(act);
        if (root == null)
            return;
        Queue<TreeNode<T>> q = new ArrayDeque<>();
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode<T> n = q.remove();
            act.accept(n.value);
            if (n.left != null)
                q.add(n.left);
            if (n.right != null)
                q.add(n.right);
        }
    }

    public void printArvore(int nivel) {
        imprime_estrutura(root, nivel);
    }

    private void imprime_estrutura(TreeNode<T> A, int nivel) {
        if (A == null)
            return;
        imprime_estrutura(A.right, nivel + 1);
        for (int i = 0; i < nivel; ++i)
            System.out.print("\t");
        System.out.println(A.value);
        imprime_estrutura(A.left, nivel + 1);
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private final Deque<TreeNode<T>> stack = init();

            private Deque<TreeNode<T>> init() {
                Deque<TreeNode<T>> s = new ArrayDeque<>();
                pushLeft(root, s);
                return s;
            }

            private void pushLeft(TreeNode<T> n, Deque<TreeNode<T>> s) {
                while (n != null) {
                    s.push(n);
                    n = n.left;
                }
            }

            @Override
            public boolean hasNext() {
                return !stack.isEmpty();
            }

            @Override
            public T next() {
                if (!hasNext())
                    throw new NoSuchElementException();
                TreeNode<T> n = stack.pop();
                if (n.right != null)
                    pushLeft(n.right, stack);
                return n.value;
            }
        };
    }

    @Override
    public void forEach(Consumer<? super T> action) {
        Iterable.super.forEach(action);
    }

    @Override
    public Spliterator<T> spliterator() {
        return Iterable.super.spliterator();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        boolean[] first = { true };
        inOrder(v -> {
            if (!first[0])
                sb.append(", ");
            sb.append(v);
            first[0] = false;
        });
        return sb.append("]").toString();
    }

    public List<T> getLeafNodesSorted() {
        List<T> leaves = new ArrayList<>();
        findLeavesInOrder(root, leaves);
        return leaves;
    }

    private void findLeavesInOrder(TreeNode<T> node, List<T> leavesList) {
        if (node == null) {
            return;
        }

        findLeavesInOrder(node.left, leavesList);

        if (node.left == null && node.right == null) {
            leavesList.add(node.value);
        }

        findLeavesInOrder(node.right, leavesList);
    }

    public int countNodesWithOneChild() {
        return countOneChildRecursive(root);
    }

    private int countOneChildRecursive(TreeNode<T> node) {
        if (node == null) {
            return 0;
        }

        int count = 0;
        boolean leftExists = node.left != null;
        boolean rightExists = node.right != null;

        if (leftExists ^ rightExists) {
            count = 1;
        }

        count += countOneChildRecursive(node.left);
        count += countOneChildRecursive(node.right);

        return count;
    }

    public List<T> getNodesAtLevel(int k) {
        if (k < 0)
            return Collections.emptyList();
        List<T> nodesAtLevel = new ArrayList<>();
        findNodesAtLevelRecursive(root, k, 0, nodesAtLevel);
        return nodesAtLevel;
    }

    private void findNodesAtLevelRecursive(TreeNode<T> node, int targetLevel, int currentLevel, List<T> nodesList) {
        if (node == null || currentLevel > targetLevel) {
            return;
        }

        if (currentLevel == targetLevel) {
            nodesList.add(node.value);
            return;
        }

        findNodesAtLevelRecursive(node.left, targetLevel, currentLevel + 1, nodesList);
        findNodesAtLevelRecursive(node.right, targetLevel, currentLevel + 1, nodesList);
    }

    public int calculateHeightRecursively() {
        return _calculateHeightRecursive(root);
    }

    private int _calculateHeightRecursive(TreeNode<T> node) {
        if (node == null) {
            return 0;
        }

        int leftHeight = _calculateHeightRecursive(node.left);
        int rightHeight = _calculateHeightRecursive(node.right);

        return 1 + Math.max(leftHeight, rightHeight);
    }

    public boolean isStrictlyBinary() {
        return _isStrictlyBinaryRecursive(root);
    }

    private boolean _isStrictlyBinaryRecursive(TreeNode<T> node) {
        if (node == null) {

            return true;
        }

        if (node.left == null && node.right == null) {
            return true;
        }

        if (node.left == null || node.right == null) {
            return false;
        }

        return _isStrictlyBinaryRecursive(node.left) && _isStrictlyBinaryRecursive(node.right);
    }

    public boolean isComplete() {
        if (root == null) {
            return true;
        }

        Queue<TreeNode<T>> queue = new ArrayDeque<>();
        queue.add(root);

        boolean isNullFound = false;

        while (!queue.isEmpty()) {
            TreeNode<T> tempNode = queue.remove();

            if (tempNode.left != null) {

                if (isNullFound) {
                    return false;
                }
                queue.add(tempNode.left);
            } else {

                isNullFound = true;
            }

            if (tempNode.right != null) {

                if (isNullFound) {
                    return false;
                }
                queue.add(tempNode.right);
            } else {

                isNullFound = true;
            }
        }

        return true;
    }

    public void mirror() {
        this.root = mirrorRecursive(this.root);
    }

    private TreeNode<T> mirrorRecursive(TreeNode<T> node) {
        if (node == null) {
            return null;
        }

        TreeNode<T> leftMirror = mirrorRecursive(node.left);
        TreeNode<T> rightMirror = mirrorRecursive(node.right);

        node.left = rightMirror;
        node.right = leftMirror;

        return node;
    }

    public long sumAllValues() {

        if (root != null && !(root.value instanceof Integer)) {
            throw new UnsupportedOperationException("A soma só é suportada para árvores com tipo Integer.");
        }
        return sumAllValuesRecursive(root);
    }

    private long sumAllValuesRecursive(TreeNode<T> node) {
        if (node == null) {
            return 0;
        }

        long currentValue = (long) ((Integer) node.value);

        long leftSum = sumAllValuesRecursive(node.left);
        long rightSum = sumAllValuesRecursive(node.right);

        return currentValue + leftSum + rightSum;
    }

    public long sumLeafValues() {
        if (root != null && !(root.value instanceof Integer)) {
            throw new UnsupportedOperationException("A soma só é suportada para árvores com tipo Integer.");
        }
        return sumLeafValuesRecursive(root);
    }

    private long sumLeafValuesRecursive(TreeNode<T> node) {
        if (node == null) {
            return 0;
        }

        if (node.left == null && node.right == null) {
            return (long) ((Integer) node.value);
        }

        return sumLeafValuesRecursive(node.left) + sumLeafValuesRecursive(node.right);
    }

    public long differenceBetweenSubtreeSums() {
        if (root == null) {
            return 0;
        }

        long leftSubtreeSum = sumAllValuesRecursive(root.left);

        long rightSubtreeSum = sumAllValuesRecursive(root.right);

        return leftSubtreeSum - rightSubtreeSum;
    }

    public static BinarySearchTree<Integer> buildTreeFromTraversals(List<Integer> preorder, List<Integer> inorder) {
        if (preorder == null || inorder == null || preorder.size() != inorder.size()) {
            throw new IllegalArgumentException("As listas de caminhamento são inválidas.");
        }

        // Cria um mapa para acesso O(1) à posição do nó no InOrder,
        // acelerando a busca do ponto de divisão.
        Map<Integer, Integer> inOrderMap = new HashMap<>();
        for (int i = 0; i < inorder.size(); i++) {
            inOrderMap.put(inorder.get(i), i);
        }

        TreeNode<Integer> newRoot = buildTreeRecursive(preorder, 0, preorder.size() - 1,
                inorder, 0, inorder.size() - 1,
                inOrderMap);

        // Cria uma nova instância da BST (apenas para encapsular a raiz)
        BinarySearchTree<Integer> newTree = new BinarySearchTree<>();
        newTree.root = newRoot;
        return newTree;
    }

    private static TreeNode<Integer> buildTreeRecursive(List<Integer> preorder, int preStart, int preEnd,
            List<Integer> inorder, int inStart, int inEnd,
            Map<Integer, Integer> inOrderMap) {

        if (preStart > preEnd || inStart > inEnd) {
            return null;
        }

        Integer rootValue = preorder.get(preStart);
        TreeNode<Integer> root = new TreeNode<>(rootValue);

        int rootIndexInInOrder = inOrderMap.get(rootValue);

        int numLeftNodes = rootIndexInInOrder - inStart;

        root.left = buildTreeRecursive(preorder, preStart + 1, preStart + numLeftNodes,
                inorder, inStart, rootIndexInInOrder - 1,
                inOrderMap);

        root.right = buildTreeRecursive(preorder, preStart + numLeftNodes + 1, preEnd,
                inorder, rootIndexInInOrder + 1, inEnd,
                inOrderMap);

        return root;
    }

    public static <T> int areIdentical(TreeNode<T> root1, TreeNode<T> root2) {
        if (_areIdenticalRecursive(root1, root2)) {
            return 1;
        } else {
            return 0;
        }
    }

    private static <T> boolean _areIdenticalRecursive(TreeNode<T> n1, TreeNode<T> n2) {

        if (n1 == null && n2 == null) {
            return true;
        }

        if (n1 == null || n2 == null) {
            return false;
        }

        boolean valuesMatch = Objects.equals(n1.value, n2.value);

        return (valuesMatch &&
                _areIdenticalRecursive(n1.left, n2.left) &&
                _areIdenticalRecursive(n1.right, n2.right));
    }

    public TreeNode<T> getRoot() {
        return root;
    }
}
