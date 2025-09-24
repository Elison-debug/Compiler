package lang;
import lang.ast.LangParser;
import lang.ast.LangScanner;
import static lang.ast.LangParser.Terminals.*;

import java.io.FileNotFoundException;
import java.io.FileReader;




public class RecursiveDescentCompiler extends RDPTemplate {

    public static void main(String args[]) {
        if (args.length != 1) {
            System.err.println("You must specify a source file on the command line!");
            System.exit(1);
        }

        try {
            LangScanner sc = new LangScanner(new FileReader(args[0]));
            new RecursiveDescentCompiler().parse(sc);
        } catch (FileNotFoundException e) {
            System.err.println(e.getMessage());
        }
    }

    @Override
    protected void parseProgram() {
            parseStmt();
            System.err.println("test passed");
    }
    protected void parseStmt() {
      switch (peek()) {
        case FOR: parseFor(); break;
        case IF:  parseIf();  break;
        case ID:  parseAssign(); break;
        default: error("statement expected");
      }
    }
    private void parseFor() {
      accept(FOR); accept(ID); accept(ASSIGN);
      parseExpr(); accept(UNTIL); parseExpr();
      accept(DO); parseStmt(); accept(OD);
    }
    private void parseIf() {
      accept(IF); parseExpr(); accept(THEN); parseStmt(); accept(FI);
    }
    private void parseAssign() {
      accept(ID); accept(ASSIGN); parseExpr();
    }
    private void parseExpr() {
      if (peek()==NOT)     { accept(NOT); parseExpr(); return; }//what if it's NOT numeral ???
      if (peek()==ID)      { accept(ID); return; }
      if (peek()==NUMERAL) { accept(NUMERAL); return; }
      error("expr expected");
    }
}
