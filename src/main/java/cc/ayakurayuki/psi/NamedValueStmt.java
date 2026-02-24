// This is a generated file. Not intended for manual editing.
package cc.ayakurayuki.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface NamedValueStmt extends PsiElement {

  @NotNull
  List<ConcatenatedExpr> getConcatenatedExprList();

  @Nullable
  StringStmt getStringStmt();

  @NotNull
  List<VariableStmt> getVariableStmtList();

}
