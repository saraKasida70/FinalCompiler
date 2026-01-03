package AST;

public interface Expression extends AstNode {
    String getNodeName();
    int getLineNumber();

    String toString(CustomStringBuilder sb);
}