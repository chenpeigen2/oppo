package com.android.compose.animation;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class BounceOnPressElement extends ModifierNodeElement {
    private final Bounceable bounceable;
    private final InteractionSource interactionSource;

    public BounceOnPressElement(Bounceable bounceable, InteractionSource interactionSource) {
        this.bounceable = bounceable;
        this.interactionSource = interactionSource;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final Bounceable component1() {
        return this.bounceable;
    }

    public final InteractionSource component2() {
        return this.interactionSource;
    }

    public final BounceOnPressElement copy(Bounceable bounceable, InteractionSource interactionSource) {
        return new BounceOnPressElement(bounceable, interactionSource);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public BounceOnPressNode create() {
        return new BounceOnPressNode(this.bounceable, this.interactionSource);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BounceOnPressElement)) {
            return false;
        }
        BounceOnPressElement bounceOnPressElement = (BounceOnPressElement) obj;
        return Intrinsics.areEqual(this.bounceable, bounceOnPressElement.bounceable) && Intrinsics.areEqual(this.interactionSource, bounceOnPressElement.interactionSource);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final Bounceable getBounceable() {
        return this.bounceable;
    }

    public final InteractionSource getInteractionSource() {
        return this.interactionSource;
    }

    public final int hashCode() {
        return this.interactionSource.hashCode() + (this.bounceable.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "BounceOnPressElement(bounceable=" + this.bounceable + ", interactionSource=" + this.interactionSource + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(BounceOnPressNode bounceOnPressNode) {
        bounceOnPressNode.setBounceable(this.bounceable);
        if (Intrinsics.areEqual(bounceOnPressNode.getInteractionSource(), this.interactionSource)) {
            return;
        }
        bounceOnPressNode.setInteractionSource(this.interactionSource);
        bounceOnPressNode.launchCollectionJob();
    }
}
