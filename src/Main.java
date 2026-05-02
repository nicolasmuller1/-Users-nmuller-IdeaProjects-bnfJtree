//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import javax.swing.*;

void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    String[] fill = new String[2];
    IO.println(String.format("Hello and welcome!"));
    bnfTree bn = new bnfTree();
    bn.treeFactory(fill);
}
