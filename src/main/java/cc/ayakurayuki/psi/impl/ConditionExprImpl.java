// This is a generated file. Not intended for manual editing.
package cc.ayakurayuki.psi.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static cc.ayakurayuki.psi.Types.*;
import cc.ayakurayuki.psi.NginxCompositeElementBase;
import cc.ayakurayuki.psi.*;

public class ConditionExprImpl extends NginxCompositeElementBase implements ConditionExpr {

  public ConditionExprImpl(@NotNull ASTNode node) {
    super(node);
  }

  @Override
  public void accept(@NotNull Visitor visitor) {
    visitor.visitConditionExpr(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public ConcatenatedExpr getConcatenatedExpr() {
    return findChildByClass(ConcatenatedExpr.class);
  }

  @Override
  @Nullable
  public StringStmt getStringStmt() {
    return findChildByClass(StringStmt.class);
  }

  @Override
  @Nullable
  public VariableStmt getVariableStmt() {
    return findChildByClass(VariableStmt.class);
  }

}
