package com.android.compose.modifiers;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class SliderPercentageElement extends ModifierNodeElement {
    private final Function0 percentage;

    public SliderPercentageElement(Function0 function0) {
        this.percentage = function0;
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
        return this.percentage;
    }

    public final SliderPercentageElement copy(Function0 function0) {
        return new SliderPercentageElement(function0);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public SliderPercentageNode create() {
        return new SliderPercentageNode(this.percentage);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SliderPercentageElement) && Intrinsics.areEqual(this.percentage, ((SliderPercentageElement) obj).percentage);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final Function0 getPercentage() {
        return this.percentage;
    }

    public final int hashCode() {
        return this.percentage.hashCode();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName("sliderPercentage");
        inspectorInfo.getProperties().set("percentage", this.percentage.invoke());
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "SliderPercentageElement(percentage=" + this.percentage + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(SliderPercentageNode sliderPercentageNode) {
        sliderPercentageNode.setPercentage(this.percentage);
    }
}
