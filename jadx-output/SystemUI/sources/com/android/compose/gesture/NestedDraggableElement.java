package com.android.compose.gesture;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class NestedDraggableElement extends ModifierNodeElement {
    private final NestedDraggable draggable;
    public final boolean enabled;
    public final boolean nestedDragsEnabled;
    private final Orientation orientation;
    private final OverscrollEffect overscrollEffect;

    public NestedDraggableElement(NestedDraggable nestedDraggable, Orientation orientation, OverscrollEffect overscrollEffect, boolean z, boolean z2) {
        this.draggable = nestedDraggable;
        this.orientation = orientation;
        this.overscrollEffect = overscrollEffect;
        this.enabled = z;
        this.nestedDragsEnabled = z2;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final NestedDraggableElement copy(NestedDraggable nestedDraggable, Orientation orientation, OverscrollEffect overscrollEffect, boolean z, boolean z2) {
        return new NestedDraggableElement(nestedDraggable, orientation, overscrollEffect, z, z2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public NestedDraggableRootNode create() {
        return new NestedDraggableRootNode(this.draggable, this.orientation, this.overscrollEffect, this.enabled, this.nestedDragsEnabled);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NestedDraggableElement)) {
            return false;
        }
        NestedDraggableElement nestedDraggableElement = (NestedDraggableElement) obj;
        return Intrinsics.areEqual(this.draggable, nestedDraggableElement.draggable) && this.orientation == nestedDraggableElement.orientation && Intrinsics.areEqual(this.overscrollEffect, nestedDraggableElement.overscrollEffect) && this.enabled == nestedDraggableElement.enabled && this.nestedDragsEnabled == nestedDraggableElement.nestedDragsEnabled;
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
        int iHashCode = (this.orientation.hashCode() + (this.draggable.hashCode() * 31)) * 31;
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        return Boolean.hashCode(this.nestedDragsEnabled) + ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (overscrollEffect == null ? 0 : overscrollEffect.hashCode())) * 31, 31, this.enabled);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        NestedDraggable nestedDraggable = this.draggable;
        Orientation orientation = this.orientation;
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        StringBuilder sb = new StringBuilder("NestedDraggableElement(draggable=");
        sb.append(nestedDraggable);
        sb.append(", orientation=");
        sb.append(orientation);
        sb.append(", overscrollEffect=");
        sb.append(overscrollEffect);
        sb.append(", enabled=");
        sb.append(this.enabled);
        sb.append(", nestedDragsEnabled=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.nestedDragsEnabled);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(NestedDraggableRootNode nestedDraggableRootNode) {
        nestedDraggableRootNode.update(this.draggable, this.orientation, this.overscrollEffect, this.enabled, this.nestedDragsEnabled);
    }
}
