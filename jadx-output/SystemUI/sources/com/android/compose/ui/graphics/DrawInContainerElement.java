package com.android.compose.ui.graphics;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class DrawInContainerElement extends ModifierNodeElement {
    private final Function2 clipPath;
    private Function0 enabled;
    private ContainerState state;
    public final float zIndex;

    public DrawInContainerElement(ContainerState containerState, Function0 function0, float f, Function2 function2) {
        this.state = containerState;
        this.enabled = function0;
        this.zIndex = f;
        this.clipPath = function2;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final ContainerState component1() {
        return this.state;
    }

    public final Function0 component2() {
        return this.enabled;
    }

    public final Function2 component4() {
        return this.clipPath;
    }

    public final DrawInContainerElement copy(ContainerState containerState, Function0 function0, float f, Function2 function2) {
        return new DrawInContainerElement(containerState, function0, f, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public DrawInContainerNode create() {
        return new DrawInContainerNode(this.state, this.enabled, this.zIndex, this.clipPath);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawInContainerElement)) {
            return false;
        }
        DrawInContainerElement drawInContainerElement = (DrawInContainerElement) obj;
        return Intrinsics.areEqual(this.state, drawInContainerElement.state) && Intrinsics.areEqual(this.enabled, drawInContainerElement.enabled) && Float.compare(this.zIndex, drawInContainerElement.zIndex) == 0 && Intrinsics.areEqual(this.clipPath, drawInContainerElement.clipPath);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final Function2 getClipPath() {
        return this.clipPath;
    }

    public final Function0 getEnabled() {
        return this.enabled;
    }

    public final ContainerState getState() {
        return this.state;
    }

    public final float getZIndex() {
        return this.zIndex;
    }

    public final int hashCode() {
        return this.clipPath.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.zIndex, ChangeSize$$ExternalSyntheticOutline0.m(this.state.hashCode() * 31, 31, this.enabled), 31);
    }

    public final void setEnabled(Function0 function0) {
        this.enabled = function0;
    }

    public final void setState(ContainerState containerState) {
        this.state = containerState;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "DrawInContainerElement(state=" + this.state + ", enabled=" + this.enabled + ", zIndex=" + this.zIndex + ", clipPath=" + this.clipPath + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(DrawInContainerNode drawInContainerNode) {
        drawInContainerNode.setState(this.state);
        drawInContainerNode.setEnabled(this.enabled);
        drawInContainerNode.setZIndex(this.zIndex);
        drawInContainerNode.setClipPath(this.clipPath);
    }
}
