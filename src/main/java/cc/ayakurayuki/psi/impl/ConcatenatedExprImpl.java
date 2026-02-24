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

public class ConcatenatedExprImpl extends NginxCompositeElementBase implements ConcatenatedExpr {

  public ConcatenatedExprImpl(@NotNull ASTNode node) {
    super(node);
  }

  @Override
  public void accept(@NotNull Visitor visitor) {
    visitor.visitConcatenatedExpr(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<StringStmt> getStringStmtList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, StringStmt.class);
  }

  @Override
  @NotNull
  public List<VariableStmt> getVariableStmtList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, VariableStmt.class);
  }

}
