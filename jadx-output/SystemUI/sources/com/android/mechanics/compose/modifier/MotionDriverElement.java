package com.android.mechanics.compose.modifier;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class MotionDriverElement extends ModifierNodeElement {
    private final Function0 gestureContext;
    private final String label;

    public MotionDriverElement(Function0 function0, String str) {
        this.gestureContext = function0;
        this.label = str;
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
        return this.gestureContext;
    }

    public final String component2() {
        return this.label;
    }

    public final MotionDriverElement copy(Function0 function0, String str) {
        return new MotionDriverElement(function0, str);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public MotionDriverNode create() {
        return new MotionDriverNode(this.gestureContext, this.label);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MotionDriverElement)) {
            return false;
        }
        MotionDriverElement motionDriverElement = (MotionDriverElement) obj;
        return Intrinsics.areEqual(this.gestureContext, motionDriverElement.gestureContext) && Intrinsics.areEqual(this.label, motionDriverElement.label);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final Function0 getGestureContext() {
        return this.gestureContext;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int hashCode() {
        int iHashCode = this.gestureContext.hashCode() * 31;
        String str = this.label;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName("motionDriver");
        inspectorInfo.getProperties().set("label", this.label);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "MotionDriverElement(gestureContext=" + this.gestureContext + ", label=" + this.label + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(MotionDriverNode motionDriverNode) {
    }
}
