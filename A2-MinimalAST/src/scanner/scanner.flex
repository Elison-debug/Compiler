package lang.ast; // The generated scanner will belong to the package lang.ast

import lang.ast.LangParser.Terminals; // The terminals are implicitly defined in the parser
import lang.ast.LangParser.SyntaxError;

%%

// define the signature for the generated scanner
%public
%final
%class LangScanner
%extends beaver.Scanner

// the interface between the scanner and the parser is the nextToken() method
%type beaver.Symbol 
%function nextToken 

// store line and column information in the tokens
%line
%column

// this code will be inlined in the body of the generated scanner class
%{
  private beaver.Symbol sym(short id) {
    return new beaver.Symbol(id, yyline + 1, yycolumn + 1, yylength(), yytext());
  }
%}

// macros
WhiteSpace = [ ] | \t | \f | \n | \r
ID = [a-zA-Z]+
INT = [0-9]+
%%

// discard whitespace information
{WhiteSpace}  { }

// token definitions
/* keywords */
"int"           { return sym(sym.KW_INT);    }
"if"            { return sym(sym.KW_IF);     }
"else"          { return sym(sym.KW_ELSE);   }
"while"         { return sym(sym.KW_WHILE);  }
"return"        { return sym(sym.KW_RETURN); }

/* comparison expressions */
"=="            { return sym(sym.EQ); }
"!="            { return sym(sym.NE); }
"<="            { return sym(sym.LE); }
">="            { return sym(sym.GE); }

/* single-char tokens */
"("             { return sym(sym.LPAREN); }
")"             { return sym(sym.RPAREN); }
"{"             { return sym(sym.LBRACE); }
"}"             { return sym(sym.RBRACE); }
";"             { return sym(sym.SEMI);   }
","             { return sym(sym.COMMA);  }
"="             { return sym(sym.ASSIGN); }

"+"             { return sym(sym.PLUS);  }
"-"             { return sym(sym.MINUS); }
"*"             { return sym(sym.STAR);  }
"/"             { return sym(sym.SLASH); }
"%"             { return sym(sym.MOD);   }

"<"             { return sym(sym.LT); }
">"             { return sym(sym.GT); }

/* literals & identifiers */
{ID}          { return sym(Terminals.ID);  }
{INT}         { return sym(Terminals.INT); }

<<EOF>>       { return sym(Terminals.EOF); }

/* error fallback */
[^]           { throw new SyntaxError("Illegal character <"+yytext()+">"); }
