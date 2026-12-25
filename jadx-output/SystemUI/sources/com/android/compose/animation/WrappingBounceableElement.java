package com.android.compose.animation;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class WrappingBounceableElement extends ModifierNodeElement {
    public final boolean bounceEnd;
    private final Bounceable bounceable;
    private final Bounceable nextBounceable;
    private final Orientation orientation;
    private final Bounceable previousBounceable;

    public WrappingBounceableElement(Bounceable bounceable, Bounceable bounceable2, Bounceable bounceable3, Orientation orientation, boolean z) {
        this.bounceable = bounceable;
        this.previousBounceable = bounceable2;
        this.nextBounceable = bounceable3;
        this.orientation = orientation;
        this.bounceEnd = z;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final WrappingBounceableElement copy(Bounceable bounceable, Bounceable bounceable2, Bounceable bounceable3, Orientation orientation, boolean z) {
        return new WrappingBounceableElement(bounceable, bounceable2, bounceable3, orientation, z);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public WrappingBounceableNode create() {
        return new WrappingBounceableNode(this.bounceable, this.previousBounceable, this.nextBounceable, this.orientation, this.bounceEnd);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WrappingBounceableElement)) {
            return false;
        }
        WrappingBounceableElement wrappingBounceableElement = (WrappingBounceableElement) obj;
        return Intrinsics.areEqual(this.bounceable, wrappingBounceableElement.bounceable) && Intrinsics.areEqual(this.previousBounceable, wrappingBounceableElement.previousBounceable) && Intrinsics.areEqual(this.nextBounceable, wrappingBounceableElement.nextBounceable) && this.orientation == wrappingBounceableElement.orientation && this.bounceEnd == wrappingBounceableElement.bounceEnd;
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
        int iHashCode = this.bounceable.hashCode() * 31;
        Bounceable bounceable = this.previousBounceable;
        int iHashCode2 = (iHashCode + (bounceable == null ? 0 : bounceable.hashCode())) * 31;
        Bounceable bounceable2 = this.nextBounceable;
        int iHashCode3 = bounceable2 != null ? bounceable2.hashCode() : 0;
        return Boolean.hashCode(this.bounceEnd) + ((this.orientation.hashCode() + ((iHashCode2 + iHashCode3) * 31)) * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        Bounceable bounceable = this.bounceable;
        Bounceable bounceable2 = this.previousBounceable;
        Bounceable bounceable3 = this.nextBounceable;
        Orientation orientation = this.orientation;
        StringBuilder sb = new StringBuilder("WrappingBounceableElement(bounceable=");
        sb.append(bounceable);
        sb.append(", previousBounceable=");
        sb.append(bounceable2);
        sb.append(", nextBounceable=");
        sb.append(bounceable3);
        sb.append(", orientation=");
        sb.append(orientation);
        sb.append(", bounceEnd=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.bounceEnd);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(WrappingBounceableNode wrappingBounceableNode) {
        wrappingBounceableNode.setBounceable(this.bounceable);
        wrappingBounceableNode.setPreviousBounceable(this.previousBounceable);
        wrappingBounceableNode.setNextBounceable(this.nextBounceable);
        wrappingBounceableNode.setOrientation(this.orientation);
        wrappingBounceableNode.setBounceEnd(this.bounceEnd);
    }
}
