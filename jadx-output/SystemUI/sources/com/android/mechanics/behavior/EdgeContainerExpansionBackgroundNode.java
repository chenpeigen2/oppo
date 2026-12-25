package com.android.mechanics.behavior;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EdgeContainerExpansionBackgroundNode extends Modifier.Node implements DrawModifierNode {
    public long backgroundColor;
    private GraphicsLayer graphicsLayer;
    public long lastOutlineSize = Size.Companion.m2879getZeroNHjbRc();
    private VerticalExpandContainerSpec spec;

    public EdgeContainerExpansionBackgroundNode(long j, VerticalExpandContainerSpec verticalExpandContainerSpec) {
        this.backgroundColor = j;
        this.spec = verticalExpandContainerSpec;
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) throws Throwable {
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1;
        long j;
        ContentDrawScope contentDrawScope2;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() & 4294967295L));
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
        float fMo239toPx0680j_4 = layoutNodeDrawScope.mo239toPx0680j_4(this.spec.m5164getVisibleHeightD9Ej5fM());
        float fMo239toPx0680j_42 = (fIntBitsToFloat - fMo239toPx0680j_4) / (layoutNodeDrawScope.mo239toPx0680j_4(this.spec.m5159getDetachHeightD9Ej5fM()) - fMo239toPx0680j_4);
        if (fMo239toPx0680j_42 < 0.0f) {
            fMo239toPx0680j_42 = 0.0f;
        }
        if (fMo239toPx0680j_42 > 1.0f) {
            fMo239toPx0680j_42 = 1.0f;
        }
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() >> 32)) - MathHelpersKt.lerp(layoutNodeDrawScope.mo239toPx0680j_4(this.spec.m5165getWidthOffsetD9Ej5fM()), 0.0f, fMo239toPx0680j_42);
        float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() >> 32)) - fIntBitsToFloat2) / 2.0f;
        float fMo239toPx0680j_43 = layoutNodeDrawScope.mo239toPx0680j_4(this.spec.m5161getMinRadiusD9Ej5fM());
        float fMo239toPx0680j_44 = layoutNodeDrawScope.mo239toPx0680j_4(this.spec.m5163getRadiusD9Ej5fM());
        if (fIntBitsToFloat >= fMo239toPx0680j_43) {
            fMo239toPx0680j_43 = fIntBitsToFloat;
        }
        float f = fMo239toPx0680j_43 > fMo239toPx0680j_44 ? fMo239toPx0680j_44 : fMo239toPx0680j_43;
        float fRint = (float) Math.rint(fIntBitsToFloat - f);
        float f2 = fRint < 0.0f ? 0.0f : fRint;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() >> 32));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() & 4294967295L));
        int iM2993getIntersectrtfAjoo = ClipOp.Companion.m2993getIntersectrtfAjoo();
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$12 = (CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext();
        long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$12.mo3235getSizeNHjbRc();
        canvasDrawScope$drawContext$12.getCanvas().save();
        try {
            try {
                try {
                    ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$12.getTransform()).m3238clipRectN_I0leg(0.0f, f2, fIntBitsToFloat4, fIntBitsToFloat5, iM2993getIntersectrtfAjoo);
                    float f3 = f2;
                    try {
                        float f4 = f * 2.0f;
                        float f5 = f;
                        canvasDrawScope$drawContext$1 = canvasDrawScope$drawContext$12;
                        try {
                            DrawScope.m3255drawRoundRectuAw5IA$default(contentDrawScope, this.backgroundColor, (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() & 4294967295L)) - f4) & 4294967295L), (Float.floatToRawIntBits(f4) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), null, 0.0f, 0, 240);
                            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
                            if (f3 > 0.0f) {
                                contentDrawScope2 = contentDrawScope;
                                DrawScope.m3253drawRectnJ9OG0$default(contentDrawScope2, this.backgroundColor, (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat2) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L), 0.0f, null, null, 0, 120);
                            } else {
                                contentDrawScope2 = contentDrawScope;
                            }
                            GraphicsLayer graphicsLayer = this.graphicsLayer;
                            if (graphicsLayer == null) {
                                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                                return;
                            }
                            EdgeContainerExpansionBackgroundNode$$ExternalSyntheticLambda0 edgeContainerExpansionBackgroundNode$$ExternalSyntheticLambda0 = new EdgeContainerExpansionBackgroundNode$$ExternalSyntheticLambda0();
                            edgeContainerExpansionBackgroundNode$$ExternalSyntheticLambda0.f$0 = contentDrawScope2;
                            VarHandle.storeStoreFence();
                            contentDrawScope2.mo3231recordJVtK1S4(graphicsLayer, IntSizeKt.m4580toIntSizeuvyYCjk(contentDrawScope2.mo3230getSizeNHjbRc()), edgeContainerExpansionBackgroundNode$$ExternalSyntheticLambda0);
                            if (!Size.m2872equalsimpl0(contentDrawScope2.mo3230getSizeNHjbRc(), this.lastOutlineSize)) {
                                Rect rect = new Rect(fIntBitsToFloat3, Math.min(-f5, fIntBitsToFloat - f4), fIntBitsToFloat2, fIntBitsToFloat);
                                graphicsLayer.m3280setRoundRectOutlineTNW_H78(rect.m2856getTopLeftF1C5BW0(), rect.m2854getSizeNHjbRc(), f5);
                                this.lastOutlineSize = contentDrawScope2.mo3230getSizeNHjbRc();
                            }
                            GraphicsLayerKt.drawLayer(contentDrawScope2, graphicsLayer);
                        } catch (Throwable th) {
                            th = th;
                            j = jMo3235getSizeNHjbRc;
                            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, j);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = jMo3235getSizeNHjbRc;
                        canvasDrawScope$drawContext$1 = canvasDrawScope$drawContext$12;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    j = jMo3235getSizeNHjbRc;
                    canvasDrawScope$drawContext$1 = canvasDrawScope$drawContext$12;
                    ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, j);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                j = jMo3235getSizeNHjbRc;
            }
        } catch (Throwable th5) {
            th = th5;
            canvasDrawScope$drawContext$1 = canvasDrawScope$drawContext$12;
            j = jMo3235getSizeNHjbRc;
        }
    }

    /* renamed from: getBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m5152getBackgroundColor0d7_KjU() {
        return this.backgroundColor;
    }

    public final VerticalExpandContainerSpec getSpec() {
        return this.spec;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        GraphicsLayer graphicsLayerCreateGraphicsLayer = DelegatableNodeKt.requireGraphicsContext(this).createGraphicsLayer();
        graphicsLayerCreateGraphicsLayer.setClip(true);
        this.graphicsLayer = graphicsLayerCreateGraphicsLayer;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        GraphicsContext graphicsContextRequireGraphicsContext = DelegatableNodeKt.requireGraphicsContext(this);
        GraphicsLayer graphicsLayer = this.graphicsLayer;
        if (graphicsLayer != null) {
            graphicsContextRequireGraphicsContext.releaseGraphicsLayer(graphicsLayer);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
        }
    }

    /* renamed from: setBackgroundColor-8_81llA, reason: not valid java name */
    public final void m5153setBackgroundColor8_81llA(long j) {
        this.backgroundColor = j;
    }

    public final void setSpec(VerticalExpandContainerSpec verticalExpandContainerSpec) {
        this.spec = verticalExpandContainerSpec;
    }
}
