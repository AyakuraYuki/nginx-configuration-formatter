/**
 * Original work:
 *   https://github.com/meanmail-dev/nginx-intellij-plugin
 *   Copyright (c) 2020 meanmail.dev
 *   Licensed under the MIT License
 */

package cc.ayakurayuki.psi

import com.intellij.psi.PsiElement
import org.jetbrains.annotations.NotNull

interface NginxCompositeElement : PsiElement {
    fun accept(@NotNull visitor: Visitor)
}
