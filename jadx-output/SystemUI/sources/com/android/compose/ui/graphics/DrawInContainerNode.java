package com.android.compose.ui.graphics;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.modifier.ModifierLocal;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.unit.IntSizeKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DrawInContainerNode extends Modifier.Node implements LayoutAwareModifierNode, DrawModifierNode, ModifierLocalModifierNode {
    private Function2 clipPath;
    private Function0 enabled;
    private final MutableState lastOffsetInWindow$delegate = SnapshotStateKt.mutableStateOf(Offset.m2828boximpl(Offset.Companion.m2843getZeroF1C5BW0()), SnapshotStateKt.structuralEqualityPolicy());
    private LayerWithRenderer layerWithRenderer;
    private ContainerState state;
    private final MutableFloatState zIndex$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LayerWithRenderer implements LayerRenderer {
        private final GraphicsLayer layer;

        public LayerWithRenderer(GraphicsLayer graphicsLayer) {
            this.layer = graphicsLayer;
        }

        @Override // com.android.compose.ui.graphics.LayerRenderer
        public void drawInOverlay(DrawScope drawScope) {
            DrawInContainerNode drawInContainerNode = DrawInContainerNode.this;
            if (((Boolean) drawInContainerNode.getEnabled().invoke()).booleanValue()) {
                long jM2834minusMKHz9U = Offset.m2834minusMKHz9U(drawInContainerNode.m5111getLastOffsetInWindowF1C5BW0(), drawInContainerNode.getState().m5108x78f29eb6());
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jM2834minusMKHz9U >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM2834minusMKHz9U & 4294967295L));
                Path path = (Path) drawInContainerNode.getClipPath().invoke(drawScope.getLayoutDirection(), DelegatableNodeKt.requireDensity(drawInContainerNode));
                if (path == null) {
                    ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(fIntBitsToFloat, fIntBitsToFloat2);
                    try {
                        GraphicsLayerKt.drawLayer(drawScope, this.layer);
                        return;
                    } finally {
                    }
                }
                int iM2993getIntersectrtfAjoo = ClipOp.Companion.m2993getIntersectrtfAjoo();
                CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) drawScope.getDrawContext();
                long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
                canvasDrawScope$drawContext$1.getCanvas().save();
                try {
                    ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).mo3237clipPathmtrdDE(path, iM2993getIntersectrtfAjoo);
                    ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(fIntBitsToFloat, fIntBitsToFloat2);
                    try {
                        GraphicsLayerKt.drawLayer(drawScope, this.layer);
                    } finally {
                    }
                } finally {
                    ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
                }
            }
        }

        public final GraphicsLayer getLayer() {
            return this.layer;
        }

        @Override // com.android.compose.ui.graphics.LayerRenderer
        public float getZIndex() {
            return DrawInContainerNode.this.getZIndex();
        }
    }

    public DrawInContainerNode(ContainerState containerState, Function0 function0, float f, Function2 function2) {
        this.state = containerState;
        this.enabled = function0;
        this.clipPath = function2;
        this.zIndex$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getLastOffsetInWindow-F1C5BW0, reason: not valid java name */
    public final long m5111getLastOffsetInWindowF1C5BW0() {
        return ((Offset) this.lastOffsetInWindow$delegate.getValue()).packedValue;
    }

    /* renamed from: setLastOffsetInWindow-k-4lQ0M, reason: not valid java name */
    private final void m5112setLastOffsetInWindowk4lQ0M(long j) {
        this.lastOffsetInWindow$delegate.setValue(Offset.m2828boximpl(j));
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        GraphicsLayer layer = getLayer();
        if (layer == null) {
            Path$$ExternalSyntheticBUOutline0.m("Error: layer never initialized");
            return;
        }
        DrawInContainerNode$$ExternalSyntheticLambda0 drawInContainerNode$$ExternalSyntheticLambda0 = new DrawInContainerNode$$ExternalSyntheticLambda0();
        drawInContainerNode$$ExternalSyntheticLambda0.f$0 = contentDrawScope;
        VarHandle.storeStoreFence();
        contentDrawScope.mo3231recordJVtK1S4(layer, IntSizeKt.m4580toIntSizeuvyYCjk(contentDrawScope.mo3230getSizeNHjbRc()), drawInContainerNode$$ExternalSyntheticLambda0);
        if (((Boolean) this.enabled.invoke()).booleanValue()) {
            return;
        }
        GraphicsLayerKt.drawLayer(contentDrawScope, layer);
    }

    public final Function2 getClipPath() {
        return this.clipPath;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.modifier.ModifierLocalReadScope
    public /* bridge */ /* synthetic */ Object getCurrent(ModifierLocal modifierLocal) {
        return super.getCurrent(modifierLocal);
    }

    public final Function0 getEnabled() {
        return this.enabled;
    }

    public final GraphicsLayer getLayer() {
        LayerWithRenderer layerWithRenderer = this.layerWithRenderer;
        if (layerWithRenderer != null) {
            return layerWithRenderer.getLayer();
        }
        return null;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    public /* bridge */ /* synthetic */ ModifierLocalMap getProvidedValues() {
        return super.getProvidedValues();
    }

    public final ContainerState getState() {
        return this.state;
    }

    public final float getZIndex() {
        return this.zIndex$delegate.getFloatValue();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        LayerWithRenderer layerWithRenderer = new LayerWithRenderer(DelegatableNodeKt.requireGraphicsContext(this).createGraphicsLayer());
        this.state.onLayerRendererAttached$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore(layerWithRenderer);
        this.layerWithRenderer = layerWithRenderer;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        LayerWithRenderer layerWithRenderer = this.layerWithRenderer;
        if (layerWithRenderer != null) {
            this.state.onLayerRendererDetached$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore(layerWithRenderer);
            DelegatableNodeKt.requireGraphicsContext(this).releaseGraphicsLayer(layerWithRenderer.getLayer());
        }
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public void onPlaced(LayoutCoordinates layoutCoordinates) {
        m5112setLastOffsetInWindowk4lQ0M(LayoutCoordinatesKt.positionInWindow(layoutCoordinates));
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    public /* bridge */ /* synthetic */ void provide(ModifierLocal modifierLocal, Object obj) {
        super.provide(modifierLocal, obj);
    }

    public final void setClipPath(Function2 function2) {
        this.clipPath = function2;
    }

    public final void setEnabled(Function0 function0) {
        this.enabled = function0;
    }

    public final void setState(ContainerState containerState) {
        this.state = containerState;
    }

    public final void setZIndex(float f) {
        ((SnapshotMutableFloatStateImpl) this.zIndex$delegate).setFloatValue(f);
    }
}
