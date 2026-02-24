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

public class MapDirectiveStmtImpl extends NginxCompositeElementBase implements MapDirectiveStmt {

  public MapDirectiveStmtImpl(@NotNull ASTNode node) {
    super(node);
  }

  @Override
  public void accept(@NotNull Visitor visitor) {
    visitor.visitMapDirectiveStmt(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public MapBlockStmt getMapBlockStmt() {
    return findChildByClass(MapBlockStmt.class);
  }

  @Override
  @NotNull
  public MapStmt getMapStmt() {
    return findNotNullChildByClass(MapStmt.class);
  }

  @Override
  @NotNull
  public List<ValueStmt> getValueStmtList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, ValueStmt.class);
  }

}
