package SymbolTable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SymbolTable {
    private final List<Map<String, Symbol>> scopes = new ArrayList<>();
    private int currentLevel = 0;

    public SymbolTable() {
        enterScope(); // Global scope
    }

    public void enterScope() {
        scopes.add(new HashMap<>());
        currentLevel++;
    }

    public void exitScope() {
        if (currentLevel > 0) {
            scopes.remove(scopes.size() - 1);
            currentLevel--;
        }
    }

    public boolean addSymbol(Symbol symbol) {
        Map<String, Symbol> current = scopes.get(scopes.size() - 1);
        if (current.containsKey(symbol.getName())) {
            System.out.println("تحذير: تكرار اسم '" + symbol.getName() + "' في السكوب الحالي (سطر " + symbol.getLineNumber() + ")");
            return false;
        }
        current.put(symbol.getName(), symbol);
        return true;
    }

    public Symbol lookup(String name) {
        for (int i = scopes.size() - 1; i >= 0; i--) {
            Symbol sym = scopes.get(i).get(name);
            if (sym != null) return sym;
        }
        return null;
    }

    public void print(String indent) {
        System.out.println(indent + "Symbol Table (Level " + currentLevel + ") {");
        for (int i = 0; i < scopes.size(); i++) {
            Map<String, Symbol> scope = scopes.get(i);
            System.out.println(indent + "  Scope " + i + " {");
            for (Symbol sym : scope.values()) {
                System.out.println(indent + "    " + sym);
            }
            System.out.println(indent + "  }");
        }
        System.out.println(indent + "}");
    }

    public void print() {
        print("");
    }
}