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

public class GeoBlockContentImpl extends NginxCompositeElementBase implements GeoBlockContent {

  public GeoBlockContentImpl(@NotNull ASTNode node) {
    super(node);
  }

  @Override
  public void accept(@NotNull Visitor visitor) {
    visitor.visitGeoBlockContent(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public GeoDefaultStmt getGeoDefaultStmt() {
    return findChildByClass(GeoDefaultStmt.class);
  }

  @Override
  @Nullable
  public GeoDeleteStmt getGeoDeleteStmt() {
    return findChildByClass(GeoDeleteStmt.class);
  }

  @Override
  @Nullable
  public GeoIncludeStmt getGeoIncludeStmt() {
    return findChildByClass(GeoIncludeStmt.class);
  }

  @Override
  @Nullable
  public GeoProxyStmt getGeoProxyStmt() {
    return findChildByClass(GeoProxyStmt.class);
  }

  @Override
  @Nullable
  public GeoRangesStmt getGeoRangesStmt() {
    return findChildByClass(GeoRangesStmt.class);
  }

  @Override
  @Nullable
  public GeoValueStmt getGeoValueStmt() {
    return findChildByClass(GeoValueStmt.class);
  }

}
