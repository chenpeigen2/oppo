package com.android.compose.animation.scene.content;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class ContentElement extends ModifierNodeElement {
    private final Content content;
    public final boolean isElevationPossible;

    public ContentElement(Content content, boolean z) {
        this.content = content;
        this.isElevationPossible = z;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final ContentElement copy(Content content, boolean z) {
        return new ContentElement(content, z);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public ContentNode create() {
        return new ContentNode(this.content, this.isElevationPossible);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentElement)) {
            return false;
        }
        ContentElement contentElement = (ContentElement) obj;
        return Intrinsics.areEqual(this.content, contentElement.content) && this.isElevationPossible == contentElement.isElevationPossible;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isElevationPossible) + (this.content.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "ContentElement(content=" + this.content + ", isElevationPossible=" + this.isElevationPossible + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(ContentNode contentNode) {
        contentNode.update(this.content, this.isElevationPossible);
    }
}
