/* This file was generated with JastAdd2 (http://jastadd.org) version 2.3.6 */
package lang.ast;
import java.io.PrintStream;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.InvocationTargetException;
/**
 * @ast node
 * @declaredat E:\\course\\master\\compiler\\A2-MinimalAST\\src\\jastadd\\SimpliC.ast:34
 * @astdecl Unary : Expr ::= Expr <OP:String>;
 * @production Unary : {@link Expr} ::= <span class="component">{@link Expr}</span> <span class="component">&lt;OP:{@link String}&gt;</span>;

 */
public class Unary extends Expr implements Cloneable {
  /**
   * @declaredat ASTNode:1
   */
  public Unary() {
    super();
  }
  /**
   * Initializes the child array to the correct size.
   * Initializes List and Opt nta children.
   * @apilevel internal
   * @ast method
   * @declaredat ASTNode:10
   */
  public void init$Children() {
    children = new ASTNode[1];
  }
  /**
   * @declaredat ASTNode:13
   */
  @ASTNodeAnnotation.Constructor(
    name = {"Expr", "OP"},
    type = {"Expr", "String"},
    kind = {"Child", "Token"}
  )
  public Unary(Expr p0, String p1) {
    setChild(p0, 0);
    setOP(p1);
  }
  /**
   * @declaredat ASTNode:22
   */
  public Unary(Expr p0, beaver.Symbol p1) {
    setChild(p0, 0);
    setOP(p1);
  }
  /** @apilevel low-level 
   * @declaredat ASTNode:27
   */
  protected int numChildren() {
    return 1;
  }
  /** @apilevel internal 
   * @declaredat ASTNode:31
   */
  public void flushAttrCache() {
    super.flushAttrCache();

  }
  /** @apilevel internal 
   * @declaredat ASTNode:36
   */
  public void flushCollectionCache() {
    super.flushCollectionCache();

  }
  /** @apilevel internal 
   * @declaredat ASTNode:41
   */
  public Unary clone() throws CloneNotSupportedException {
    Unary node = (Unary) super.clone();
    return node;
  }
  /** @apilevel internal 
   * @declaredat ASTNode:46
   */
  public Unary copy() {
    try {
      Unary node = (Unary) clone();
      node.parent = null;
      if (children != null) {
        node.children = (ASTNode[]) children.clone();
      }
      return node;
    } catch (CloneNotSupportedException e) {
      throw new Error("Error: clone not supported for " + getClass().getName());
    }
  }
  /**
   * Create a deep copy of the AST subtree at this node.
   * The copy is dangling, i.e. has no parent.
   * @return dangling copy of the subtree at this node
   * @apilevel low-level
   * @deprecated Please use treeCopy or treeCopyNoTransform instead
   * @declaredat ASTNode:65
   */
  @Deprecated
  public Unary fullCopy() {
    return treeCopyNoTransform();
  }
  /**
   * Create a deep copy of the AST subtree at this node.
   * The copy is dangling, i.e. has no parent.
   * @return dangling copy of the subtree at this node
   * @apilevel low-level
   * @declaredat ASTNode:75
   */
  public Unary treeCopyNoTransform() {
    Unary tree = (Unary) copy();
    if (children != null) {
      for (int i = 0; i < children.length; ++i) {
        ASTNode child = (ASTNode) children[i];
        if (child != null) {
          child = child.treeCopyNoTransform();
          tree.setChild(child, i);
        }
      }
    }
    return tree;
  }
  /**
   * Create a deep copy of the AST subtree at this node.
   * The subtree of this node is traversed to trigger rewrites before copy.
   * The copy is dangling, i.e. has no parent.
   * @return dangling copy of the subtree at this node
   * @apilevel low-level
   * @declaredat ASTNode:95
   */
  public Unary treeCopy() {
    Unary tree = (Unary) copy();
    if (children != null) {
      for (int i = 0; i < children.length; ++i) {
        ASTNode child = (ASTNode) getChild(i);
        if (child != null) {
          child = child.treeCopy();
          tree.setChild(child, i);
        }
      }
    }
    return tree;
  }
  /**
   * Replaces the Expr child.
   * @param node The new node to replace the Expr child.
   * @apilevel high-level
   */
  public Unary setExpr(Expr node) {
    setChild(node, 0);
    return this;
  }
  /**
   * Retrieves the Expr child.
   * @return The current node used as the Expr child.
   * @apilevel high-level
   */
  @ASTNodeAnnotation.Child(name="Expr")
  public Expr getExpr() {
    return (Expr) getChild(0);
  }
  /**
   * Retrieves the Expr child.
   * <p><em>This method does not invoke AST transformations.</em></p>
   * @return The current node used as the Expr child.
   * @apilevel low-level
   */
  public Expr getExprNoTransform() {
    return (Expr) getChildNoTransform(0);
  }
  /**
   * Replaces the lexeme OP.
   * @param value The new value for the lexeme OP.
   * @apilevel high-level
   */
  public Unary setOP(String value) {
    tokenString_OP = value;
    return this;
  }
  /** @apilevel internal 
   */
  protected String tokenString_OP;
  /**
   */
  public int OPstart;
  /**
   */
  public int OPend;
  /**
   * JastAdd-internal setter for lexeme OP using the Beaver parser.
   * @param symbol Symbol containing the new value for the lexeme OP
   * @apilevel internal
   */
  public Unary setOP(beaver.Symbol symbol) {
    if (symbol.value != null && !(symbol.value instanceof String))
    throw new UnsupportedOperationException("setOP is only valid for String lexemes");
    tokenString_OP = (String)symbol.value;
    OPstart = symbol.getStart();
    OPend = symbol.getEnd();
    return this;
  }
  /**
   * Retrieves the value for the lexeme OP.
   * @return The value for the lexeme OP.
   * @apilevel high-level
   */
  @ASTNodeAnnotation.Token(name="OP")
  public String getOP() {
    return tokenString_OP != null ? tokenString_OP : "";
  }

}
