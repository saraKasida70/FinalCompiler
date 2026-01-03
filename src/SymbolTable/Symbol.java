package SymbolTable;

public class Symbol {
    private String name;
    private String kind;     // "variable", "function", "parameter"
    private String type;     // "unknown" أو نوع لو عايز تضيف
    private int lineNumber;

    public Symbol(String name, String kind, String type, int lineNumber) {
        this.name = name;
        this.kind = kind;
        this.type = type != null ? type : "unknown";
        this.lineNumber = lineNumber;
    }

    public String getName() { return name; }
    public String getKind() { return kind; }
    public String getType() { return type; }
    public int getLineNumber() { return lineNumber; }

    @Override
    public String toString() {
        return "[" + kind + "] " + name + " (" + type + ") at line " + lineNumber;
    }
}