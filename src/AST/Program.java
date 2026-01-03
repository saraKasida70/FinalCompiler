package AST;

import java.util.ArrayList;
import java.util.List;

public class Program implements AstNode {
    public String nodeName;
    public int lineNumber;

    public PythonFile pythonFile = new PythonFile();
    public List<Template> templates = new ArrayList<>();

    public Program() {
        this.nodeName = "Program";
        this.lineNumber = 0;
    }

    @Override
    public String getNodeName() {
        return nodeName;
    }

    @Override
    public int getLineNumber() {
        return lineNumber;
    }

    @Override
    public String toString(CustomStringBuilder sb) {
        sb.appendLine("[" + nodeName + " | line " + lineNumber + "] {");
        sb.append(pythonFile);
        sb.append(templates);
        sb.appendLine("}");
        return sb.toString();
    }

    @Override
    public String toString() {
        return toString(new CustomStringBuilder());
    }
}
