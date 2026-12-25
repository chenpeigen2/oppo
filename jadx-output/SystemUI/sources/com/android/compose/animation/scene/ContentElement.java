package com.android.compose.animation.scene;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class ContentElement extends ModifierNodeElement {
    public final boolean isInvisible;
    public final float zIndex;

    public ContentElement(float f, boolean z) {
        this.zIndex = f;
        this.isInvisible = z;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final ContentElement copy(float f, boolean z) {
        return new ContentElement(f, z);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public ContentNode create() {
        ContentNode contentNode = new ContentNode();
        contentNode.zIndex = this.zIndex;
        contentNode.isInvisible = this.isInvisible;
        return contentNode;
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
        return Float.compare(this.zIndex, contentElement.zIndex) == 0 && this.isInvisible == contentElement.isInvisible;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final float getZIndex() {
        return this.zIndex;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isInvisible) + (Float.hashCode(this.zIndex) * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "ContentElement(zIndex=" + this.zIndex + ", isInvisible=" + this.isInvisible + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(ContentNode contentNode) {
        contentNode.setZIndex(this.zIndex);
        contentNode.setInvisible(this.isInvisible);
    }
}
