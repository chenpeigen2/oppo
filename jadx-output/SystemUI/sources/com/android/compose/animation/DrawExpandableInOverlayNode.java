package com.android.compose.animation;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.animation.TransitionAnimator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DrawExpandableInOverlayNode extends Modifier.Node implements DrawModifierNode {
    public int[] composeViewLocationOnScreen;
    private GraphicsLayer contentGraphicsLayer;
    private ExpandableController controller;

    public DrawExpandableInOverlayNode(ComposeView composeView, ExpandableController expandableController, GraphicsLayer graphicsLayer) {
        this.contentGraphicsLayer = graphicsLayer;
        this.controller = expandableController;
        this.composeViewLocationOnScreen = composeView.getLocationOnScreen();
    }

    private final void setController(ExpandableController expandableController) {
        if (Intrinsics.areEqual(((ExpandableControllerImpl) this.controller).getCurrentNodeInOverlay(), this)) {
            ((ExpandableControllerImpl) this.controller).setCurrentNodeInOverlay(null);
        }
        this.controller = expandableController;
        ((ExpandableControllerImpl) expandableController).setCurrentNodeInOverlay(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.android.systemui.animation.TransitionAnimator$State] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.compose.ui.graphics.drawscope.DrawScope] */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) throws Throwable {
        ContentDrawScope contentDrawScope2;
        TransitionAnimator.State animatorState = ((ExpandableControllerImpl) this.controller).getAnimatorState();
        if (animatorState == null) {
            return;
        }
        if (!animatorState.getVisible()) {
            animatorState = null;
        }
        ?? r3 = animatorState;
        if (r3 == 0) {
            return;
        }
        float top = r3.getTop() - this.composeViewLocationOnScreen[1];
        float left = r3.getLeft() - this.composeViewLocationOnScreen[0];
        ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).translate(left, top);
        try {
            long j = ((Color) ((ExpandableControllerImpl) this.controller).getColor().invoke()).value;
            BorderStroke borderStroke = ((ExpandableControllerImpl) this.controller).getBorderStroke();
            float width = r3.getWidth();
            float height = r3.getHeight();
            try {
                ExpandableKt.m4853drawBackgroundHilfTbk(contentDrawScope, r3, j, borderStroke, (Float.floatToRawIntBits(height) & 4294967295L) | (Float.floatToRawIntBits(width) << 32));
            } catch (Throwable th) {
                th = th;
                r3 = contentDrawScope;
            }
        } catch (Throwable th2) {
            th = th2;
            r3 = contentDrawScope;
        }
        try {
            long jM2854getSizeNHjbRc = ((ExpandableControllerImpl) this.controller).getBoundsInComposeViewRoot().m2854getSizeNHjbRc();
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jM2854getSizeNHjbRc >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM2854getSizeNHjbRc & 4294967295L));
            float fMin = Math.min(r3.getWidth() / fIntBitsToFloat, r3.getHeight() / fIntBitsToFloat2);
            float height2 = r3.getHeight() / 2.0f;
            long jFloatToRawIntBits = (Float.floatToRawIntBits(height2) & 4294967295L) | (Float.floatToRawIntBits(r3.getWidth() / 2.0f) << 32);
            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext();
            long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
            canvasDrawScope$drawContext$1.getCanvas().save();
            try {
                try {
                    ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3242scale0AR0LA0(fMin, fMin, jFloatToRawIntBits);
                    float width2 = (r3.getWidth() - fIntBitsToFloat) / 2.0f;
                    float height3 = (r3.getHeight() - fIntBitsToFloat2) / 2.0f;
                    ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).translate(width2, height3);
                    try {
                        contentDrawScope2 = contentDrawScope;
                        try {
                            GraphicsLayerKt.drawLayer(contentDrawScope2, this.contentGraphicsLayer);
                            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope2.getDrawContext()).getTransform()).translate(-width2, -height3);
                            canvasDrawScope$drawContext$1.getCanvas().restore();
                            canvasDrawScope$drawContext$1.mo3236setSizeuvyYCjk(jMo3235getSizeNHjbRc);
                            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope2.getDrawContext()).getTransform()).translate(-left, -top);
                        } catch (Throwable th3) {
                            th = th3;
                            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope2.getDrawContext()).getTransform()).translate(-width2, -height3);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        contentDrawScope2 = contentDrawScope;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    canvasDrawScope$drawContext$1.getCanvas().restore();
                    canvasDrawScope$drawContext$1.mo3236setSizeuvyYCjk(jMo3235getSizeNHjbRc);
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                canvasDrawScope$drawContext$1.getCanvas().restore();
                canvasDrawScope$drawContext$1.mo3236setSizeuvyYCjk(jMo3235getSizeNHjbRc);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) r3.getDrawContext()).getTransform()).translate(-left, -top);
            throw th;
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        ((ExpandableControllerImpl) this.controller).setCurrentNodeInOverlay(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        if (Intrinsics.areEqual(((ExpandableControllerImpl) this.controller).getCurrentNodeInOverlay(), this)) {
            ((ExpandableControllerImpl) this.controller).setCurrentNodeInOverlay(null);
        }
    }

    public final void update(ComposeView composeView, ExpandableController expandableController, GraphicsLayer graphicsLayer) {
        setController(expandableController);
        this.composeViewLocationOnScreen = composeView.getLocationOnScreen();
        this.contentGraphicsLayer = graphicsLayer;
    }
}
