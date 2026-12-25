package com.android.systemui.common.ui.compose.gestures;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DragSpyElement extends ModifierNodeElement {
    private final Function0 onDragEnd;
    private final Function0 onDragStart;

    public DragSpyElement(Function0 function0, Function0 function02) {
        this.onDragStart = function0;
        this.onDragEnd = function02;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final Function0 component1() {
        return this.onDragStart;
    }

    public final Function0 component2() {
        return this.onDragEnd;
    }

    public final DragSpyElement copy(Function0 function0, Function0 function02) {
        return new DragSpyElement(function0, function02);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public DragSpyNode create() {
        return new DragSpyNode(this.onDragStart, this.onDragEnd);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DragSpyElement)) {
            return false;
        }
        DragSpyElement dragSpyElement = (DragSpyElement) obj;
        return Intrinsics.areEqual(this.onDragStart, dragSpyElement.onDragStart) && Intrinsics.areEqual(this.onDragEnd, dragSpyElement.onDragEnd);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final Function0 getOnDragEnd() {
        return this.onDragEnd;
    }

    public final Function0 getOnDragStart() {
        return this.onDragStart;
    }

    public final int hashCode() {
        return this.onDragEnd.hashCode() + (this.onDragStart.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "DragSpyElement(onDragStart=" + this.onDragStart + ", onDragEnd=" + this.onDragEnd + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(DragSpyNode dragSpyNode) {
        dragSpyNode.setOnDragStart(this.onDragStart);
        dragSpyNode.setOnDragEnd(this.onDragEnd);
    }
}
