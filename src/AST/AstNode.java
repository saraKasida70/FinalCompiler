package AST;

public interface AstNode {
    // اسم العقدة
    default String getNodeName() {
        return this.getClass().getSimpleName();
    }

    default int getLineNumber() {
        return -1;
    }

    String toString(CustomStringBuilder sb);
}
