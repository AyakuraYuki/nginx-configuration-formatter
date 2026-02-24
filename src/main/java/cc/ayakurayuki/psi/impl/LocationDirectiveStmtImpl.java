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

public class LocationDirectiveStmtImpl extends NginxCompositeElementBase implements LocationDirectiveStmt {

  public LocationDirectiveStmtImpl(@NotNull ASTNode node) {
    super(node);
  }

  @Override
  public void accept(@NotNull Visitor visitor) {
    visitor.visitLocationDirectiveStmt(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public BlockStmt getBlockStmt() {
    return findChildByClass(BlockStmt.class);
  }

  @Override
  @Nullable
  public LocationModifierStmt getLocationModifierStmt() {
    return findChildByClass(LocationModifierStmt.class);
  }

  @Override
  @Nullable
  public LocationPathStmt getLocationPathStmt() {
    return findChildByClass(LocationPathStmt.class);
  }

  @Override
  @NotNull
  public LocationStmt getLocationStmt() {
    return findNotNullChildByClass(LocationStmt.class);
  }

}
