package com.android.compose.gesture;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class NestedScrollControllerElement extends ModifierNodeElement {
    private final NestedScrollableBound bounds;
    private final List<NestedScrollControlState> states;

    public NestedScrollControllerElement(List<NestedScrollControlState> list, NestedScrollableBound nestedScrollableBound) {
        this.states = list;
        this.bounds = nestedScrollableBound;
        if (list.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(list.size(), "Require at least 1 NestedScrollControlState, has: "));
            throw null;
        }
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final NestedScrollControllerElement copy(List<NestedScrollControlState> list, NestedScrollableBound nestedScrollableBound) {
        return new NestedScrollControllerElement(list, nestedScrollableBound);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public NestedScrollControllerNode create() {
        return new NestedScrollControllerNode(this.states, this.bounds);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NestedScrollControllerElement)) {
            return false;
        }
        NestedScrollControllerElement nestedScrollControllerElement = (NestedScrollControllerElement) obj;
        return Intrinsics.areEqual(this.states, nestedScrollControllerElement.states) && this.bounds == nestedScrollControllerElement.bounds;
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
        return this.bounds.hashCode() + (this.states.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "NestedScrollControllerElement(states=" + this.states + ", bounds=" + this.bounds + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(NestedScrollControllerNode nestedScrollControllerNode) {
        nestedScrollControllerNode.update(this.states, this.bounds);
    }
}
