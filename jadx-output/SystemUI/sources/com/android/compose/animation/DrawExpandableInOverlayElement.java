package com.android.compose.animation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.ComposeView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class DrawExpandableInOverlayElement extends ModifierNodeElement {
    private final GraphicsLayer contentGraphicsLayer;
    private final ExpandableController controller;
    private final ComposeView overlayComposeView;

    public DrawExpandableInOverlayElement(ComposeView composeView, ExpandableController expandableController, GraphicsLayer graphicsLayer) {
        this.overlayComposeView = composeView;
        this.controller = expandableController;
        this.contentGraphicsLayer = graphicsLayer;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public final DrawExpandableInOverlayElement copy(ComposeView composeView, ExpandableController expandableController, GraphicsLayer graphicsLayer) {
        return new DrawExpandableInOverlayElement(composeView, expandableController, graphicsLayer);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public DrawExpandableInOverlayNode create() {
        return new DrawExpandableInOverlayNode(this.overlayComposeView, this.controller, this.contentGraphicsLayer);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawExpandableInOverlayElement)) {
            return false;
        }
        DrawExpandableInOverlayElement drawExpandableInOverlayElement = (DrawExpandableInOverlayElement) obj;
        return Intrinsics.areEqual(this.overlayComposeView, drawExpandableInOverlayElement.overlayComposeView) && Intrinsics.areEqual(this.controller, drawExpandableInOverlayElement.controller) && Intrinsics.areEqual(this.contentGraphicsLayer, drawExpandableInOverlayElement.contentGraphicsLayer);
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
        return this.contentGraphicsLayer.hashCode() + ((this.controller.hashCode() + (this.overlayComposeView.hashCode() * 31)) * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public String toString() {
        return "DrawExpandableInOverlayElement(overlayComposeView=" + this.overlayComposeView + ", controller=" + this.controller + ", contentGraphicsLayer=" + this.contentGraphicsLayer + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(DrawExpandableInOverlayNode drawExpandableInOverlayNode) {
        drawExpandableInOverlayNode.update(this.overlayComposeView, this.controller, this.contentGraphicsLayer);
    }
}
