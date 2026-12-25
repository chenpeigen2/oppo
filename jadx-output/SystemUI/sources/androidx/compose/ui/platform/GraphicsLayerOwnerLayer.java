package androidx.compose.ui.platform;

import androidx.compose.ui.FrameRateCategory;
import androidx.compose.ui.autofill.AndroidAutofill$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.MatrixKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.GraphicLayerInfo;
import androidx.compose.ui.node.OwnedLayer;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.heytap.accessory.constant.FastPairConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GraphicsLayerOwnerLayer implements OwnedLayer, GraphicLayerInfo {
    private final GraphicsContext context;
    private Function2 drawBlock;
    public boolean drawnWithEnabledZ;
    public float frameRate;
    private GraphicsLayer graphicsLayer;
    private Function0 invalidateParentLayer;
    private float[] inverseMatrixCache;
    public boolean isDestroyed;
    public boolean isDirty;
    public boolean isInverseMatrixDirty;
    public boolean isMatrixDirty;
    public int mutatedFields;
    private Outline outline;
    private final AndroidComposeView ownerView;
    public long size = 9223372034707292159L;
    private final float[] matrixCache = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
    private Density density = DensityKt.Density(1.0f, 1.0f);
    private LayoutDirection layoutDirection = LayoutDirection.Ltr;
    private final CanvasDrawScope scope = new CanvasDrawScope();
    public long transformOrigin = TransformOrigin.Companion.m3184getCenterSzJe1aQ();
    public boolean isIdentity = true;
    private final Function1 recordLambda = new Function1() { // from class: androidx.compose.ui.platform.GraphicsLayerOwnerLayer$recordLambda$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            DrawScope drawScope = (DrawScope) obj;
            GraphicsLayerOwnerLayer graphicsLayerOwnerLayer = this.this$0;
            Canvas canvas = ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getCanvas();
            Function2 function2 = graphicsLayerOwnerLayer.drawBlock;
            if (function2 != null) {
                function2.invoke(canvas, ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getGraphicsLayer());
            }
            return Unit.INSTANCE;
        }
    };

    public GraphicsLayerOwnerLayer(GraphicsLayer graphicsLayer, GraphicsContext graphicsContext, AndroidComposeView androidComposeView, Function2 function2, Function0 function0) {
        this.graphicsLayer = graphicsLayer;
        this.context = graphicsContext;
        this.ownerView = androidComposeView;
        this.drawBlock = function2;
        this.invalidateParentLayer = function0;
    }

    /* renamed from: getInverseMatrix-3i98HWw, reason: not valid java name */
    private final float[] m4037getInverseMatrix3i98HWw() {
        float[] fArrM3091constructorimpl = this.inverseMatrixCache;
        if (fArrM3091constructorimpl == null) {
            fArrM3091constructorimpl = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
            this.inverseMatrixCache = fArrM3091constructorimpl;
        }
        if (!this.isInverseMatrixDirty) {
            if (Float.isNaN(fArrM3091constructorimpl[0])) {
                return null;
            }
            return fArrM3091constructorimpl;
        }
        this.isInverseMatrixDirty = false;
        float[] fArrM4038getMatrixsQKQjiQ = m4038getMatrixsQKQjiQ();
        if (this.isIdentity) {
            return fArrM4038getMatrixsQKQjiQ;
        }
        if (InvertMatrixKt.m4041invertToJiSxe2E(fArrM4038getMatrixsQKQjiQ, fArrM3091constructorimpl)) {
            return fArrM3091constructorimpl;
        }
        fArrM3091constructorimpl[0] = Float.NaN;
        return null;
    }

    /* renamed from: getMatrix-sQKQjiQ, reason: not valid java name */
    private final float[] m4038getMatrixsQKQjiQ() {
        if (this.isMatrixDirty) {
            GraphicsLayer graphicsLayer = this.graphicsLayer;
            long jM2880getCenteruvyYCjk = (graphicsLayer.m3271getPivotOffsetF1C5BW0() & 9223372034707292159L) == 9205357640488583168L ? SizeKt.m2880getCenteruvyYCjk(IntSizeKt.m4581toSizeozmzZPI(this.size)) : graphicsLayer.m3271getPivotOffsetF1C5BW0();
            Matrix.m3097resetToPivotedTransformimpl$default(this.matrixCache, Float.intBitsToFloat((int) (jM2880getCenteruvyYCjk >> 32)), Float.intBitsToFloat((int) (jM2880getCenteruvyYCjk & 4294967295L)), graphicsLayer.getTranslationX(), graphicsLayer.getTranslationY(), graphicsLayer.getRotationX(), graphicsLayer.getRotationY(), graphicsLayer.getRotationZ(), graphicsLayer.getScaleX(), graphicsLayer.getScaleY(), 1040);
            this.isMatrixDirty = false;
            this.isIdentity = MatrixKt.m3106isIdentity58bKbWc(this.matrixCache);
        }
        return this.matrixCache;
    }

    private final void setDirty(boolean z) {
        if (z != this.isDirty) {
            this.isDirty = z;
            this.ownerView.notifyLayerIsDirty$ui(this, z);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void destroy() {
        setFrameRate(0.0f);
        setFrameRateFromParent(false);
        this.drawBlock = null;
        this.invalidateParentLayer = null;
        this.isDestroyed = true;
        setDirty(false);
        GraphicsContext graphicsContext = this.context;
        if (graphicsContext != null) {
            graphicsContext.releaseGraphicsLayer(this.graphicsLayer);
            this.ownerView.recycle$ui(this);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void drawLayer(Canvas canvas, GraphicsLayer graphicsLayer) {
        updateDisplayList();
        this.drawnWithEnabledZ = this.graphicsLayer.getShadowElevation() > 0.0f;
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) this.scope.getDrawContext();
        canvasDrawScope$drawContext$1.setCanvas(canvas);
        canvasDrawScope$drawContext$1.setGraphicsLayer(graphicsLayer);
        GraphicsLayerKt.drawLayer(this.scope, this.graphicsLayer);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public float getFrameRate() {
        return this.frameRate;
    }

    @Override // androidx.compose.ui.layout.GraphicLayerInfo
    public long getLayerId() {
        return this.graphicsLayer.getLayerId();
    }

    @Override // androidx.compose.ui.layout.GraphicLayerInfo
    public long getOwnerViewId() {
        return this.graphicsLayer.getOwnerViewId();
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: getUnderlyingMatrix-sQKQjiQ */
    public float[] mo3990getUnderlyingMatrixsQKQjiQ() {
        return m4038getMatrixsQKQjiQ();
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void invalidate() {
        if (this.isDirty || this.isDestroyed) {
            return;
        }
        this.ownerView.invalidate();
        setDirty(true);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: inverseTransform-58bKbWc */
    public void mo3991inverseTransform58bKbWc(float[] fArr) {
        float[] fArrM4037getInverseMatrix3i98HWw = m4037getInverseMatrix3i98HWw();
        if (fArrM4037getInverseMatrix3i98HWw != null) {
            Matrix.m3102timesAssign58bKbWc(fArr, fArrM4037getInverseMatrix3i98HWw);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: isInLayer-k-4lQ0M */
    public final boolean mo3992isInLayerk4lQ0M(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (this.graphicsLayer.getClip()) {
            return ShapeContainingUtilKt.isInOutline(this.graphicsLayer.getOutline(), fIntBitsToFloat, fIntBitsToFloat2, null, null);
        }
        return true;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void mapBounds(MutableRect mutableRect, boolean z) {
        float[] fArrM4037getInverseMatrix3i98HWw = z ? m4037getInverseMatrix3i98HWw() : m4038getMatrixsQKQjiQ();
        if (this.isIdentity) {
            return;
        }
        if (fArrM4037getInverseMatrix3i98HWw != null) {
            Matrix.m3095mapimpl(fArrM4037getInverseMatrix3i98HWw, mutableRect);
            return;
        }
        mutableRect.left = 0.0f;
        mutableRect.top = 0.0f;
        mutableRect.right = 0.0f;
        mutableRect.bottom = 0.0f;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: mapOffset-8S9VItk */
    public final long mo3993mapOffset8S9VItk(long j, boolean z) {
        float[] fArrM4038getMatrixsQKQjiQ;
        if (z) {
            fArrM4038getMatrixsQKQjiQ = m4037getInverseMatrix3i98HWw();
            if (fArrM4038getMatrixsQKQjiQ == null) {
                return Offset.Companion.m2841getInfiniteF1C5BW0();
            }
        } else {
            fArrM4038getMatrixsQKQjiQ = m4038getMatrixsQKQjiQ();
        }
        return this.isIdentity ? j : Matrix.m3093mapMKHz9U(fArrM4038getMatrixsQKQjiQ, j);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: move--gyyYBs */
    public final void mo3994movegyyYBs(long j) {
        this.ownerView.getClass();
        this.ownerView.voteFrameRate(FrameRateCategory.Companion.m2717getHighNSsRyOo());
        this.graphicsLayer.m3282setTopLeftgyyYBs(j);
        WrapperRenderNodeLayerHelperMethods.INSTANCE.onDescendantInvalidated(this.ownerView);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: resize-ozmzZPI */
    public final void mo3995resizeozmzZPI(long j) {
        if (IntSize.m4575equalsimpl0(j, this.size)) {
            return;
        }
        this.ownerView.getClass();
        this.ownerView.voteFrameRate(FrameRateCategory.Companion.m2717getHighNSsRyOo());
        this.size = j;
        if (this.isDirty || this.isDestroyed) {
            return;
        }
        this.ownerView.invalidate();
        setDirty(true);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void reuseLayer(Function2 function2, Function0 function0) {
        GraphicsContext graphicsContext = this.context;
        if (graphicsContext == null) {
            throw AndroidAutofill$$ExternalSyntheticOutline0.m("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!this.graphicsLayer.isReleased) {
            InlineClassHelperKt.throwIllegalArgumentException("layer should have been released before reuse");
        }
        this.graphicsLayer = graphicsContext.createGraphicsLayer();
        this.isDestroyed = false;
        this.drawBlock = function2;
        this.invalidateParentLayer = function0;
        this.isMatrixDirty = false;
        this.isInverseMatrixDirty = false;
        this.isIdentity = true;
        Matrix.m3096resetimpl(this.matrixCache);
        float[] fArr = this.inverseMatrixCache;
        if (fArr != null) {
            Matrix.m3096resetimpl(fArr);
        }
        this.transformOrigin = TransformOrigin.Companion.m3184getCenterSzJe1aQ();
        this.drawnWithEnabledZ = false;
        this.size = 9223372034707292159L;
        this.outline = null;
        this.mutatedFields = 0;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void setFrameRate(float f) {
        this.frameRate = f;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void setFrameRateFromParent(boolean z) {
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    /* renamed from: transform-58bKbWc */
    public void mo3996transform58bKbWc(float[] fArr) {
        Matrix.m3102timesAssign58bKbWc(fArr, m4038getMatrixsQKQjiQ());
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void updateDisplayList() {
        this.ownerView.getClass();
        if (getFrameRate() != 0.0f) {
            this.ownerView.voteFrameRate(getFrameRate());
        }
        if (this.isDirty) {
            if (!TransformOrigin.m3180equalsimpl0(this.transformOrigin, TransformOrigin.Companion.m3184getCenterSzJe1aQ()) && !IntSize.m4575equalsimpl0(this.graphicsLayer.m3272getSizeYbymL2g(), this.size)) {
                GraphicsLayer graphicsLayer = this.graphicsLayer;
                float fM3181getPivotFractionXimpl = TransformOrigin.m3181getPivotFractionXimpl(this.transformOrigin) * ((int) (this.size >> 32));
                float fM3182getPivotFractionYimpl = TransformOrigin.m3182getPivotFractionYimpl(this.transformOrigin) * ((int) (this.size & 4294967295L));
                graphicsLayer.m3279setPivotOffsetk4lQ0M((Float.floatToRawIntBits(fM3182getPivotFractionYimpl) & 4294967295L) | (Float.floatToRawIntBits(fM3181getPivotFractionXimpl) << 32));
            }
            this.graphicsLayer.m3275recordmLhObY(this.density, this.layoutDirection, this.size, this.recordLambda);
            setDirty(false);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public void updateLayerProperties(ReusableGraphicsLayerScope reusableGraphicsLayerScope) {
        int iM3265getModulateAlphake2Ky5w;
        Function0 function0;
        int mutatedFields$ui = reusableGraphicsLayerScope.getMutatedFields$ui() | this.mutatedFields;
        this.layoutDirection = reusableGraphicsLayerScope.getLayoutDirection$ui();
        this.density = reusableGraphicsLayerScope.getGraphicsDensity$ui();
        int i = mutatedFields$ui & 4096;
        if (i != 0) {
            this.transformOrigin = reusableGraphicsLayerScope.mo3072getTransformOriginSzJe1aQ();
        }
        if ((mutatedFields$ui & 1) != 0) {
            this.graphicsLayer.setScaleX(reusableGraphicsLayerScope.getScaleX());
        }
        if ((mutatedFields$ui & 2) != 0) {
            this.graphicsLayer.setScaleY(reusableGraphicsLayerScope.getScaleY());
        }
        if ((mutatedFields$ui & 4) != 0) {
            this.graphicsLayer.setAlpha(reusableGraphicsLayerScope.getAlpha());
        }
        if ((mutatedFields$ui & 8) != 0) {
            this.graphicsLayer.setTranslationX(reusableGraphicsLayerScope.getTranslationX());
        }
        if ((mutatedFields$ui & 16) != 0) {
            this.graphicsLayer.setTranslationY(reusableGraphicsLayerScope.getTranslationY());
        }
        if ((mutatedFields$ui & 32) != 0) {
            this.graphicsLayer.setShadowElevation(reusableGraphicsLayerScope.getShadowElevation());
            if (reusableGraphicsLayerScope.getShadowElevation() > 0.0f && !this.drawnWithEnabledZ && (function0 = this.invalidateParentLayer) != null) {
                function0.invoke();
            }
        }
        if ((mutatedFields$ui & 64) != 0) {
            this.graphicsLayer.m3276setAmbientShadowColor8_81llA(reusableGraphicsLayerScope.mo3067getAmbientShadowColor0d7_KjU());
        }
        if ((mutatedFields$ui & 128) != 0) {
            this.graphicsLayer.m3281setSpotShadowColor8_81llA(reusableGraphicsLayerScope.mo3071getSpotShadowColor0d7_KjU());
        }
        if ((mutatedFields$ui & 1024) != 0) {
            this.graphicsLayer.setRotationZ(reusableGraphicsLayerScope.getRotationZ());
        }
        if ((mutatedFields$ui & 256) != 0) {
            this.graphicsLayer.setRotationX(reusableGraphicsLayerScope.getRotationX());
        }
        if ((mutatedFields$ui & 512) != 0) {
            this.graphicsLayer.setRotationY(reusableGraphicsLayerScope.getRotationY());
        }
        if ((mutatedFields$ui & 2048) != 0) {
            this.graphicsLayer.setCameraDistance(reusableGraphicsLayerScope.getCameraDistance());
        }
        if (i != 0) {
            boolean zM3180equalsimpl0 = TransformOrigin.m3180equalsimpl0(this.transformOrigin, TransformOrigin.Companion.m3184getCenterSzJe1aQ());
            GraphicsLayer graphicsLayer = this.graphicsLayer;
            if (zM3180equalsimpl0) {
                graphicsLayer.m3279setPivotOffsetk4lQ0M(Offset.Companion.m2842getUnspecifiedF1C5BW0());
            } else {
                float fM3181getPivotFractionXimpl = TransformOrigin.m3181getPivotFractionXimpl(this.transformOrigin) * ((int) (this.size >> 32));
                graphicsLayer.m3279setPivotOffsetk4lQ0M((Float.floatToRawIntBits(TransformOrigin.m3182getPivotFractionYimpl(this.transformOrigin) * ((int) (this.size & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(fM3181getPivotFractionXimpl) << 32));
            }
        }
        if ((mutatedFields$ui & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0) {
            this.graphicsLayer.setClip(reusableGraphicsLayerScope.getClip());
        }
        if ((131072 & mutatedFields$ui) != 0) {
            this.graphicsLayer.setRenderEffect(reusableGraphicsLayerScope.getRenderEffect());
        }
        if ((262144 & mutatedFields$ui) != 0) {
            this.graphicsLayer.setColorFilter(reusableGraphicsLayerScope.getColorFilter());
        }
        if ((524288 & mutatedFields$ui) != 0) {
            this.graphicsLayer.m3277setBlendModes9anfk8(reusableGraphicsLayerScope.mo3068getBlendMode0nO6VwU());
        }
        if ((32768 & mutatedFields$ui) != 0) {
            GraphicsLayer graphicsLayer2 = this.graphicsLayer;
            int iMo3069getCompositingStrategyNrFUSI = reusableGraphicsLayerScope.mo3069getCompositingStrategyNrFUSI();
            CompositingStrategy.Companion companion = CompositingStrategy.Companion;
            if (iMo3069getCompositingStrategyNrFUSI == companion.m3051getAutoNrFUSI()) {
                iM3265getModulateAlphake2Ky5w = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion.m3264getAutoke2Ky5w();
            } else if (iMo3069getCompositingStrategyNrFUSI == companion.m3053getOffscreenNrFUSI()) {
                iM3265getModulateAlphake2Ky5w = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion.m3266getOffscreenke2Ky5w();
            } else {
                if (iMo3069getCompositingStrategyNrFUSI != companion.m3052getModulateAlphaNrFUSI()) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Not supported composition strategy");
                    return;
                }
                iM3265getModulateAlphake2Ky5w = androidx.compose.ui.graphics.layer.CompositingStrategy.Companion.m3265getModulateAlphake2Ky5w();
            }
            graphicsLayer2.m3278setCompositingStrategyWpw9cng(iM3265getModulateAlphake2Ky5w);
        }
        boolean z = true;
        if ((mutatedFields$ui & 7963) != 0) {
            this.isMatrixDirty = true;
            this.isInverseMatrixDirty = true;
        }
        if (Intrinsics.areEqual(this.outline, reusableGraphicsLayerScope.getOutline$ui())) {
            z = false;
        } else {
            Outline outline$ui = reusableGraphicsLayerScope.getOutline$ui();
            this.outline = outline$ui;
            if (outline$ui != null) {
                GraphicsLayerKt.setOutline(this.graphicsLayer, outline$ui);
            }
        }
        this.mutatedFields = reusableGraphicsLayerScope.getMutatedFields$ui();
        if (mutatedFields$ui != 0 || z) {
            WrapperRenderNodeLayerHelperMethods.INSTANCE.onDescendantInvalidated(this.ownerView);
            this.ownerView.getClass();
            this.ownerView.voteFrameRate(getFrameRate());
        }
    }
}
