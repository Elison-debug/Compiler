/* This file was generated with JastAdd2 (http://jastadd.org) version 2.3.6 */
package lang.ast;
import java.io.PrintStream;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.InvocationTargetException;
/**
 * @ast node
 * @declaredat E:\\course\\master\\compiler\\A2-MinimalAST\\src\\jastadd\\SimpliC.ast:26
 * @astdecl Intexp : Expr ::= <VALUE:int>;
 * @production Intexp : {@link Expr} ::= <span class="component">&lt;VALUE:{@link int}&gt;</span>;

 */
public class Intexp extends Expr implements Cloneable {
  /**
   * @declaredat ASTNode:1
   */
  public Intexp() {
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
  }
  /**
   * @declaredat ASTNode:12
   */
  @ASTNodeAnnotation.Constructor(
    name = {"VALUE"},
    type = {"int"},
    kind = {"Token"}
  )
  public Intexp(int p0) {
    setVALUE(p0);
  }
  /** @apilevel low-level 
   * @declaredat ASTNode:21
   */
  protected int numChildren() {
    return 0;
  }
  /** @apilevel internal 
   * @declaredat ASTNode:25
   */
  public void flushAttrCache() {
    super.flushAttrCache();

  }
  /** @apilevel internal 
   * @declaredat ASTNode:30
   */
  public void flushCollectionCache() {
    super.flushCollectionCache();

  }
  /** @apilevel internal 
   * @declaredat ASTNode:35
   */
  public Intexp clone() throws CloneNotSupportedException {
    Intexp node = (Intexp) super.clone();
    return node;
  }
  /** @apilevel internal 
   * @declaredat ASTNode:40
   */
  public Intexp copy() {
    try {
      Intexp node = (Intexp) clone();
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
   * @declaredat ASTNode:59
   */
  @Deprecated
  public Intexp fullCopy() {
    return treeCopyNoTransform();
  }
  /**
   * Create a deep copy of the AST subtree at this node.
   * The copy is dangling, i.e. has no parent.
   * @return dangling copy of the subtree at this node
   * @apilevel low-level
   * @declaredat ASTNode:69
   */
  public Intexp treeCopyNoTransform() {
    Intexp tree = (Intexp) copy();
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
   * @declaredat ASTNode:89
   */
  public Intexp treeCopy() {
    Intexp tree = (Intexp) copy();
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
   * Replaces the lexeme VALUE.
   * @param value The new value for the lexeme VALUE.
   * @apilevel high-level
   */
  public Intexp setVALUE(int value) {
    tokenint_VALUE = value;
    return this;
  }
  /** @apilevel internal 
   */
  protected int tokenint_VALUE;
  /**
   * Retrieves the value for the lexeme VALUE.
   * @return The value for the lexeme VALUE.
   * @apilevel high-level
   */
  @ASTNodeAnnotation.Token(name="VALUE")
  public int getVALUE() {
    return tokenint_VALUE;
  }

}
