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
LineComment = "//".*
BlockComment = "/*" ([^*] | \*+[^*/])* \*+ "/"

ID = [a-zA-Z_][a-zA-Z0-9_]*
Numeral = [0-9]+
%%

// discard whitespace information
{WhiteSpace}    { /* skip */ }
{LineComment}   { /* skip */ }
{BlockComment}  { /* skip */ }
// token definitions
/* keywords */
"int"           { return sym(Terminals.KW_INT);    }
"if"            { return sym(Terminals.KW_IF);     }
"else"          { return sym(Terminals.KW_ELSE);   }
"while"         { return sym(Terminals.KW_WHILE);  }
"return"        { return sym(Terminals.KW_RETURN); }

/* comparison expressions */
"=="            { return sym(Terminals.EQ); }
"!="            { return sym(Terminals.NE); }
"<="            { return sym(Terminals.LE); }
">="            { return sym(Terminals.GE); }
"<"             { return sym(Terminals.LT); }
">"             { return sym(Terminals.GT); }

/* single-char tokens */
"("             { return sym(Terminals.LPAREN); }
")"             { return sym(Terminals.RPAREN); }
"{"             { return sym(Terminals.LBRACE); }
"}"             { return sym(Terminals.RBRACE); }
";"             { return sym(Terminals.SEMI);   }
","             { return sym(Terminals.COMMA);  }
"="             { return sym(Terminals.ASSIGN); }

/* common binary arithmetic */
"+"             { return sym(Terminals.PLUS);  }
"-"             { return sym(Terminals.MINUS); }
"*"             { return sym(Terminals.STAR);  }
"/"             { return sym(Terminals.SLASH); }
"%"             { return sym(Terminals.MOD);   }



/* literals & identifiers */
{ID}          { return sym(Terminals.ID); }
{Numeral}     { return sym(Terminals.NUMERAL); }

<<EOF>>       { return sym(Terminals.EOF); }

/* error fallback */
[^]           { throw new SyntaxError("Illegal character <"+yytext()+">"); }
