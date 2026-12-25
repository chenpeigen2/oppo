package com.android.mechanics.behavior;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.ULong;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class EdgeContainerExpansionBackgroundElement extends ModifierNodeElement {
    public final long backgroundColor;
    private final VerticalExpandContainerSpec spec;

    public EdgeContainerExpansionBackgroundElement(long j, VerticalExpandContainerSpec verticalExpandContainerSpec) {
        this.backgroundColor = j;
        this.spec = verticalExpandContainerSpec;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final VerticalExpandContainerSpec component2() {
        return this.spec;
    }

    /* renamed from: copy-DxMtmZc, reason: not valid java name */
    public final EdgeContainerExpansionBackgroundElement m5150copyDxMtmZc(long j, VerticalExpandContainerSpec verticalExpandContainerSpec) {
        return new EdgeContainerExpansionBackgroundElement(j, verticalExpandContainerSpec);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public EdgeContainerExpansionBackgroundNode create() {
        return new EdgeContainerExpansionBackgroundNode(this.backgroundColor, this.spec);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EdgeContainerExpansionBackgroundElement)) {
            return false;
        }
        EdgeContainerExpansionBackgroundElement edgeContainerExpansionBackgroundElement = (EdgeContainerExpansionBackgroundElement) obj;
        long j = edgeContainerExpansionBackgroundElement.backgroundColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.backgroundColor, j) && Intrinsics.areEqual(this.spec, edgeContainerExpansionBackgroundElement.spec);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    /* renamed from: getBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m5151getBackgroundColor0d7_KjU() {
        return this.backgroundColor;
    }

    public final VerticalExpandContainerSpec getSpec() {
        return this.spec;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return this.spec.hashCode() + (Long.hashCode(this.backgroundColor) * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "EdgeContainerExpansionBackgroundElement(backgroundColor=" + Color.m3003toStringimpl(this.backgroundColor) + ", spec=" + this.spec + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(EdgeContainerExpansionBackgroundNode edgeContainerExpansionBackgroundNode) {
        edgeContainerExpansionBackgroundNode.m5153setBackgroundColor8_81llA(this.backgroundColor);
        if (Intrinsics.areEqual(edgeContainerExpansionBackgroundNode.getSpec(), this.spec)) {
            return;
        }
        edgeContainerExpansionBackgroundNode.setSpec(this.spec);
        edgeContainerExpansionBackgroundNode.lastOutlineSize = Size.Companion.m2879getZeroNHjbRc();
    }
}
