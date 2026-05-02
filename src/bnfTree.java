
import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;

public class bnfTree {

    public void treeFactory(String[] args) {
        // Exemple d'expression : 3 + 4 * (2 + 1)
        String expr = "3 + 4 * (2 + 1)";

        // Création de la racine de l'arbre
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("<expr>");

        // Construction de l'arbre à partir de l'expression
        buildExprTree(root, expr);

        // Création du JTree
        JTree tree = new JTree(root);

        // Création de la fenêtre
        JFrame frame = new JFrame("Arbre BNF");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new JScrollPane(tree));
        frame.setSize(400, 300);
        frame.setVisible(true);
    }

    // Fonction récursive pour construire l'arbre
    private static void buildExprTree(DefaultMutableTreeNode node, String expr) {
        expr = expr.trim();

        // Vérifier si c'est un terme avec '+'
        int plusIndex = findOperatorOutsideParentheses(expr, '+');
        if (plusIndex != -1) {
            node.add(new DefaultMutableTreeNode("+"));
            DefaultMutableTreeNode left = new DefaultMutableTreeNode("<expr>");
            DefaultMutableTreeNode right = new DefaultMutableTreeNode("<term>");
            node.add(left);
            node.add(right);
            buildExprTree(left, expr.substring(0, plusIndex));
            buildTermTree(right, expr.substring(plusIndex + 1));
        } else {
            // Sinon, c'est juste un terme
            buildTermTree(node, expr);
        }
    }

    private static void buildTermTree(DefaultMutableTreeNode node, String expr) {
        expr = expr.trim();

        // Vérifier si c'est un factor avec '*'
        int mulIndex = findOperatorOutsideParentheses(expr, '*');
        if (mulIndex != -1) {
            node.add(new DefaultMutableTreeNode("*"));
            DefaultMutableTreeNode left = new DefaultMutableTreeNode("<term>");
            DefaultMutableTreeNode right = new DefaultMutableTreeNode("<factor>");
            node.add(left);
            node.add(right);
            buildTermTree(left, expr.substring(0, mulIndex));
            buildFactorTree(right, expr.substring(mulIndex + 1));
        } else {
            // Sinon, c'est juste un factor
            buildFactorTree(node, expr);
        }
    }

    private static void buildFactorTree(DefaultMutableTreeNode node, String expr) {
        expr = expr.trim();
        if (expr.startsWith("(") && expr.endsWith(")")) {
            node.add(new DefaultMutableTreeNode("("));
            DefaultMutableTreeNode child = new DefaultMutableTreeNode("<expr>");
            node.add(child);
            buildExprTree(child, expr.substring(1, expr.length() - 1));
            node.add(new DefaultMutableTreeNode(")"));
        } else {
            node.add(new DefaultMutableTreeNode("NUMBER: " + expr));
        }
    }

    // Trouver l'opérateur qui n'est pas à l'intérieur de parenthèses
    private static int findOperatorOutsideParentheses(String expr, char op) {
        int depth = 0;
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (c == '(') depth++;
            else if (c == ')') depth--;
            else if (c == op && depth == 0) return i;
        }
        return -1;
    }
}
