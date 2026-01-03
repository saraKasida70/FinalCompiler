package tests;

import AST.Program;
import SymbolTable.Symbol;
import SymbolTable.SymbolTable;
import Visitor.ProjectVisitor;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;


public class TestDisplayProducts {
    public static void main(String[] args) throws Exception {
        // قراءة كود Python
        String pythonCode = Files.readString(Paths.get("tests/displayProducts.py"));

        // قراءة قالب HTML
        String templateCode = Files.readString(Paths.get("tests/template1.html"));

        // بناء AST
        ProjectVisitor visitor = new ProjectVisitor();
        Program program = visitor.visitFlaskProject(pythonCode, Arrays.asList(templateCode));

        // طباعة AST
        visitor.printProgramAST(program);

        // طباعة Symbol Table
        SymbolTable globalScope = new SymbolTable();

        globalScope.addSymbol(new Symbol("products", "variable", "global",1));
        globalScope.print();
    }
}
