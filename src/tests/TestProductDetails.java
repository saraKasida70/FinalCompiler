package tests;

import AST.Program;
import SymbolTable.Symbol;
import SymbolTable.SymbolTable;
import Visitor.ProjectVisitor;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;

public class TestProductDetails {
    public static void main(String[] args) throws Exception {
        // قراءة كود Python
        String pythonCode = Files.readString(Paths.get("tests/productDetails.py"));

        // قراءة قالب HTML
        String templateCode = Files.readString(Paths.get("tests/template3.html"));

        // بناء AST
        ProjectVisitor visitor = new ProjectVisitor();
        Program program = visitor.visitFlaskProject(pythonCode, Arrays.asList(templateCode));

        // طباعة AST
        visitor.printProgramAST(program);

        // طباعة Symbol Table
        SymbolTable globalScope = new SymbolTable();

        globalScope.addSymbol(new Symbol("product", "variable", "global",1));
        globalScope.print();
    }
}
