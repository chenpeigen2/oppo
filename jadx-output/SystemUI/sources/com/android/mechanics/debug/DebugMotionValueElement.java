package com.android.mechanics.debug;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import com.android.mechanics.MotionValueState;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class DebugMotionValueElement extends ModifierNodeElement {
    private final MotionValueState motionValue;

    public DebugMotionValueElement(MotionValueState motionValueState) {
        this.motionValue = motionValueState;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final MotionValueState component1() {
        return this.motionValue;
    }

    public final DebugMotionValueElement copy(MotionValueState motionValueState) {
        return new DebugMotionValueElement(motionValueState);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public DebugMotionValueNode create() {
        return new DebugMotionValueNode(this.motionValue);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DebugMotionValueElement) && Intrinsics.areEqual(this.motionValue, ((DebugMotionValueElement) obj).motionValue);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final MotionValueState getMotionValue() {
        return this.motionValue;
    }

    public final int hashCode() {
        return this.motionValue.hashCode();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "DebugMotionValueElement(motionValue=" + this.motionValue + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(DebugMotionValueNode debugMotionValueNode) {
        debugMotionValueNode.setMotionValue(this.motionValue);
    }
}
