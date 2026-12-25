package com.android.mechanics.compose.modifier;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class VerticalTactileSurfaceRevealElement extends ModifierNodeElement {
    private final AnimatedValuesForTests animatedValuesForTests;
    public final float deltaY;
    private final VerticalTactileSurfaceRevealEffect effectSpec;
    private final String label;

    public VerticalTactileSurfaceRevealElement(float f, VerticalTactileSurfaceRevealEffect verticalTactileSurfaceRevealEffect, String str, AnimatedValuesForTests animatedValuesForTests) {
        this.deltaY = f;
        this.effectSpec = verticalTactileSurfaceRevealEffect;
        this.label = str;
        this.animatedValuesForTests = animatedValuesForTests;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final VerticalTactileSurfaceRevealEffect component2() {
        return this.effectSpec;
    }

    public final String component3() {
        return this.label;
    }

    public final AnimatedValuesForTests component4() {
        return this.animatedValuesForTests;
    }

    public final VerticalTactileSurfaceRevealElement copy(float f, VerticalTactileSurfaceRevealEffect verticalTactileSurfaceRevealEffect, String str, AnimatedValuesForTests animatedValuesForTests) {
        return new VerticalTactileSurfaceRevealElement(f, verticalTactileSurfaceRevealEffect, str, animatedValuesForTests);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public VerticalTactileSurfaceRevealNode create() {
        return new VerticalTactileSurfaceRevealNode(this.deltaY, this.effectSpec, this.label, this.animatedValuesForTests);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VerticalTactileSurfaceRevealElement)) {
            return false;
        }
        VerticalTactileSurfaceRevealElement verticalTactileSurfaceRevealElement = (VerticalTactileSurfaceRevealElement) obj;
        return Float.compare(this.deltaY, verticalTactileSurfaceRevealElement.deltaY) == 0 && Intrinsics.areEqual(this.effectSpec, verticalTactileSurfaceRevealElement.effectSpec) && Intrinsics.areEqual(this.label, verticalTactileSurfaceRevealElement.label) && Intrinsics.areEqual(this.animatedValuesForTests, verticalTactileSurfaceRevealElement.animatedValuesForTests);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final AnimatedValuesForTests getAnimatedValuesForTests() {
        return this.animatedValuesForTests;
    }

    public final float getDeltaY() {
        return this.deltaY;
    }

    public final VerticalTactileSurfaceRevealEffect getEffectSpec() {
        return this.effectSpec;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int hashCode() {
        int iHashCode = (this.effectSpec.hashCode() + (Float.hashCode(this.deltaY) * 31)) * 31;
        String str = this.label;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AnimatedValuesForTests animatedValuesForTests = this.animatedValuesForTests;
        return iHashCode2 + (animatedValuesForTests != null ? animatedValuesForTests.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName("tactileSurfaceReveal");
        inspectorInfo.getProperties().set("deltaY", Float.valueOf(this.deltaY));
        inspectorInfo.getProperties().set("effectSpec", this.effectSpec);
        inspectorInfo.getProperties().set("label", this.label);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "VerticalTactileSurfaceRevealElement(deltaY=" + this.deltaY + ", effectSpec=" + this.effectSpec + ", label=" + this.label + ", animatedValuesForTests=" + this.animatedValuesForTests + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(VerticalTactileSurfaceRevealNode verticalTactileSurfaceRevealNode) {
        float deltaY = verticalTactileSurfaceRevealNode.getDeltaY();
        float f = this.deltaY;
        if (deltaY == f) {
            verticalTactileSurfaceRevealNode.update(this.effectSpec);
            return;
        }
        throw new IllegalStateException(("Cannot update deltaY from " + verticalTactileSurfaceRevealNode.getDeltaY() + " to " + f).toString());
    }
}
