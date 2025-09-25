# Minimal AST Diagram

```mermaid
classDiagram
direction TB

class Program {
  +Function[] functions
}

class Function {
  +IdDecl name
  +Param[] params
  +Block body
}

class Block {
  +Stmt[] stmts
}

class IdDecl {
  +String id
}

%% ---------- Statements ----------
class Stmt

class VarDecl {
  +IdDecl name
  +Expr? init
}
class Assign {
  +IdUse lhs
  +Expr rhs
}
class If {
  +Expr cond
  +Block thenBlk
  +Block? elseBlk
}
class While {
  +Expr cond
  +Block body
}
class Return {
  +Expr? value
}
class ExprStmt {
  +Expr expr
}

Stmt <|-- VarDecl
Stmt <|-- Assign
Stmt <|-- If
Stmt <|-- While
Stmt <|-- Return
Stmt <|-- ExprStmt

%% ---------- Expressions ----------
class Expr

class Binary {
  +Expr left
  +Expr right
  +String op  // "+", "-", "*", "/", "%", "==", "!=", "<", "<=", ">", ">="
}
class Unary {
  +Expr expr
  +String op  // "-"
}
class IntLit {
  +int value
}
class IdUse {
  +String id
}
class Call {
  +IdUse callee
  +Arg[] args
}
class Arg {
  +Expr expr
}

Expr <|-- Binary
Expr <|-- Unary
Expr <|-- IntLit
Expr <|-- IdUse
Expr <|-- Call

%% ---------- Params ----------
class Param {
  +IdDecl name
}

%% ---------- Aggregations ----------
Program --> "0..*" Function : functions
Function --> IdDecl : name
Function --> "0..*" Param : params
Function --> Block : body
Block --> "0..*" Stmt : stmts

VarDecl --> IdDecl : name
VarDecl --> "0..1" Expr : init
Assign  --> IdUse : lhs
Assign  --> Expr : rhs
If --> Expr : cond
If --> Block : thenBlk
If --> "0..1" Block : elseBlk
While --> Expr : cond
While --> Block : body
Return --> "0..1" Expr : value
ExprStmt --> Expr : expr

Binary --> Expr : left
Binary --> Expr : right
Unary  --> Expr : expr
Call   --> IdUse : callee
Call   --> "0..*" Arg : args
Arg    --> Expr : expr

```