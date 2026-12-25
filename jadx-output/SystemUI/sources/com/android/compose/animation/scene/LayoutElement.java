package com.android.compose.animation.scene;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import com.android.compose.animation.scene.content.state.TransitionState;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class LayoutElement extends ModifierNodeElement {
    private final SceneTransitionLayoutImpl layoutImpl;
    private final TransitionState transitionState;

    public LayoutElement(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, TransitionState transitionState) {
        this.layoutImpl = sceneTransitionLayoutImpl;
        this.transitionState = transitionState;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final LayoutElement copy(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, TransitionState transitionState) {
        return new LayoutElement(sceneTransitionLayoutImpl, transitionState);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public LayoutNode create() {
        return new LayoutNode(this.layoutImpl, this.transitionState);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LayoutElement)) {
            return false;
        }
        LayoutElement layoutElement = (LayoutElement) obj;
        return Intrinsics.areEqual(this.layoutImpl, layoutElement.layoutImpl) && Intrinsics.areEqual(this.transitionState, layoutElement.transitionState);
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
        return this.transitionState.hashCode() + (this.layoutImpl.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "LayoutElement(layoutImpl=" + this.layoutImpl + ", transitionState=" + this.transitionState + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(LayoutNode layoutNode) {
        layoutNode.setLayoutImpl(this.layoutImpl);
        layoutNode.setTransitionState(this.transitionState);
    }
}
