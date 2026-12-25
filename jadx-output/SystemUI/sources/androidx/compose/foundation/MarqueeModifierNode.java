package androidx.compose.foundation;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MarqueeModifierNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode, FocusEventModifierNode {
    private Job animationJob;
    private final MutableState animationMode$delegate;
    public int delayMillis;
    public int initialDelayMillis;
    public int iterations;
    private GraphicsLayer marqueeLayer;
    private final Animatable offset;
    private final MutableState spacing$delegate;
    private final State spacingPx$delegate;
    public float velocity;
    private final MutableIntState contentWidth$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
    private final MutableIntState containerWidth$delegate = SnapshotIntStateKt.mutableIntStateOf(0);
    private final MutableState hasFocus$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.MarqueeModifierNode$restartAnimation$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Job $oldJob;
        int label;
        final /* synthetic */ MarqueeModifierNode this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Job job, MarqueeModifierNode marqueeModifierNode, Continuation continuation) {
            super(2, continuation);
            this.$oldJob = job;
            this.this$0 = marqueeModifierNode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$oldJob, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
        
            if (r5 == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1d
                if (r1 == r4) goto L19
                if (r1 != r3) goto L13
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4f
            L13:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                return r2
            L19:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L2d
            L1d:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.Job r6 = r5.$oldJob
                if (r6 == 0) goto L2d
                r5.label = r4
                java.lang.Object r6 = r6.join(r5)
                if (r6 != r0) goto L2d
                goto L4e
            L2d:
                androidx.compose.foundation.MarqueeModifierNode r6 = r5.this$0
                r5.label = r3
                int r1 = r6.iterations
                if (r1 > 0) goto L38
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                goto L4c
            L38:
                androidx.compose.foundation.FixedMotionDurationScale r1 = androidx.compose.foundation.FixedMotionDurationScale.INSTANCE
                androidx.compose.foundation.MarqueeModifierNode$runAnimation$2 r3 = new androidx.compose.foundation.MarqueeModifierNode$runAnimation$2
                r3.<init>(r6, r2)
                java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r5)
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r5 != r6) goto L4a
                goto L4c
            L4a:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
            L4c:
                if (r5 != r0) goto L4f
            L4e:
                return r0
            L4f:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.MarqueeModifierNode.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public MarqueeModifierNode(int i, int i2, int i3, int i4, MarqueeSpacing marqueeSpacing, float f) {
        this.iterations = i;
        this.delayMillis = i3;
        this.initialDelayMillis = i4;
        this.velocity = f;
        this.spacing$delegate = SnapshotStateKt.mutableStateOf(marqueeSpacing, SnapshotStateKt.structuralEqualityPolicy());
        MarqueeAnimationMode marqueeAnimationMode = new MarqueeAnimationMode();
        marqueeAnimationMode.value = i2;
        VarHandle.storeStoreFence();
        this.animationMode$delegate = SnapshotStateKt.mutableStateOf(marqueeAnimationMode, SnapshotStateKt.structuralEqualityPolicy());
        this.offset = AnimatableKt.Animatable(0.0f, 0.01f);
        MarqueeModifierNode$$ExternalSyntheticLambda2 marqueeModifierNode$$ExternalSyntheticLambda2 = new MarqueeModifierNode$$ExternalSyntheticLambda2();
        marqueeModifierNode$$ExternalSyntheticLambda2.f$0 = marqueeSpacing;
        marqueeModifierNode$$ExternalSyntheticLambda2.f$1 = this;
        VarHandle.storeStoreFence();
        this.spacingPx$delegate = SnapshotStateKt.derivedStateOf(marqueeModifierNode$$ExternalSyntheticLambda2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getContainerWidth() {
        return ((SnapshotMutableIntStateImpl) this.containerWidth$delegate).getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getContentWidth() {
        return ((SnapshotMutableIntStateImpl) this.contentWidth$delegate).getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getHasFocus() {
        return ((Boolean) this.hasFocus$delegate.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSpacingPx() {
        return ((Number) this.spacingPx$delegate.getValue()).intValue();
    }

    private final void setContainerWidth(int i) {
        ((SnapshotMutableIntStateImpl) this.containerWidth$delegate).setIntValue(i);
    }

    private final void setContentWidth(int i) {
        ((SnapshotMutableIntStateImpl) this.contentWidth$delegate).setIntValue(i);
    }

    private final void setHasFocus(boolean z) {
        this.hasFocus$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        float contentWidth;
        float fFloatValue;
        int containerWidth;
        if (Dp.m4513compareTo0680j_4(this.velocity, Dp.m4514constructorimpl(0.0f)) > 0) {
            int iOrdinal = contentDrawScope.getLayoutDirection().ordinal();
            if (iOrdinal == 0) {
                contentWidth = ((Number) this.offset.getValue()).floatValue();
            } else if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            } else {
                fFloatValue = (-((Number) this.offset.getValue()).floatValue()) + (getContentWidth() * 2) + getSpacingPx();
                containerWidth = getContainerWidth();
                contentWidth = fFloatValue - containerWidth;
            }
        } else {
            int iOrdinal2 = contentDrawScope.getLayoutDirection().ordinal();
            if (iOrdinal2 == 0) {
                contentWidth = (-((Number) this.offset.getValue()).floatValue()) + getContentWidth() + getSpacingPx();
            } else if (iOrdinal2 != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            } else {
                fFloatValue = ((Number) this.offset.getValue()).floatValue() + getContentWidth();
                containerWidth = getContainerWidth();
                contentWidth = fFloatValue - containerWidth;
            }
        }
        int i = 0;
        boolean z = contentWidth < ((float) getContentWidth());
        boolean z2 = ((float) getContainerWidth()) + contentWidth > ((float) (getContentWidth() + getSpacingPx()));
        float contentWidth2 = getContentWidth() + getSpacingPx();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() & 4294967295L));
        GraphicsLayer graphicsLayer = this.marqueeLayer;
        if (graphicsLayer != null) {
            long contentWidth3 = (getContentWidth() << 32) | (MathKt.roundToInt(fIntBitsToFloat) & 4294967295L);
            MarqueeModifierNode$$ExternalSyntheticLambda0 marqueeModifierNode$$ExternalSyntheticLambda0 = new MarqueeModifierNode$$ExternalSyntheticLambda0(i);
            marqueeModifierNode$$ExternalSyntheticLambda0.f$0 = contentDrawScope;
            VarHandle.storeStoreFence();
            contentDrawScope.mo3231recordJVtK1S4(graphicsLayer, contentWidth3, marqueeModifierNode$$ExternalSyntheticLambda0);
        }
        float containerWidth2 = getContainerWidth();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() & 4294967295L));
        int iM2993getIntersectrtfAjoo = ClipOp.Companion.m2993getIntersectrtfAjoo();
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext();
        long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
        canvasDrawScope$drawContext$1.getCanvas().save();
        try {
            ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3238clipRectN_I0leg(0.0f, 0.0f, containerWidth2, fIntBitsToFloat2, iM2993getIntersectrtfAjoo);
            float f = -contentWidth;
            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).translate(f, 0.0f);
            try {
                GraphicsLayer graphicsLayer2 = this.marqueeLayer;
                if (graphicsLayer2 != null) {
                    if (z) {
                        GraphicsLayerKt.drawLayer(contentDrawScope, graphicsLayer2);
                    }
                    if (z2) {
                        ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).translate(contentWidth2, 0.0f);
                        try {
                            GraphicsLayerKt.drawLayer(contentDrawScope, graphicsLayer2);
                            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).translate(-contentWidth2, -0.0f);
                        } finally {
                        }
                    }
                } else {
                    if (z) {
                        ((LayoutNodeDrawScope) contentDrawScope).drawContent();
                    }
                    if (z2) {
                        ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).translate(contentWidth2, 0.0f);
                        try {
                            ((LayoutNodeDrawScope) contentDrawScope).drawContent();
                            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).translate(-contentWidth2, -0.0f);
                        } finally {
                        }
                    }
                }
                ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).translate(-f, -0.0f);
            } catch (Throwable th) {
                ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).translate(-f, -0.0f);
                throw th;
            }
        } finally {
            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
        }
    }

    /* renamed from: getAnimationMode-ZbEOnfQ, reason: not valid java name */
    public final int m190getAnimationModeZbEOnfQ() {
        return ((MarqueeAnimationMode) this.animationMode$delegate.getValue()).value;
    }

    public final MarqueeSpacing getSpacing() {
        return (MarqueeSpacing) this.spacing$delegate.getValue();
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return intrinsicMeasurable.maxIntrinsicHeight(Integer.MAX_VALUE);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return intrinsicMeasurable.maxIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, Integer.MAX_VALUE, 0, 0, 13, null));
        setContainerWidth(ConstraintsKt.m4509constrainWidthK40F9xA(placeableMo3825measureBRTryo0.getWidth(), j));
        setContentWidth(placeableMo3825measureBRTryo0.getWidth());
        int containerWidth = getContainerWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        MarqueeModifierNode$$ExternalSyntheticLambda0 marqueeModifierNode$$ExternalSyntheticLambda0 = new MarqueeModifierNode$$ExternalSyntheticLambda0(1);
        marqueeModifierNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, containerWidth, height, null, marqueeModifierNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return intrinsicMeasurable.minIntrinsicHeight(Integer.MAX_VALUE);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return 0;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        GraphicsLayer graphicsLayer = this.marqueeLayer;
        GraphicsContext graphicsContextRequireGraphicsContext = DelegatableNodeKt.requireGraphicsContext(this);
        if (graphicsLayer != null) {
            graphicsContextRequireGraphicsContext.releaseGraphicsLayer(graphicsLayer);
        }
        this.marqueeLayer = graphicsContextRequireGraphicsContext.createGraphicsLayer();
        restartAnimation();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        Job job = this.animationJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.animationJob = null;
        GraphicsLayer graphicsLayer = this.marqueeLayer;
        if (graphicsLayer != null) {
            DelegatableNodeKt.requireGraphicsContext(this).releaseGraphicsLayer(graphicsLayer);
            this.marqueeLayer = null;
        }
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public void onFocusEvent(FocusState focusState) {
        setHasFocus(focusState.getHasFocus());
    }

    public final void restartAnimation() {
        Job job = this.animationJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        if (this.isAttached) {
            this.animationJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(job, this, null), 3);
        }
    }

    /* renamed from: setAnimationMode-97h66l8, reason: not valid java name */
    public final void m191setAnimationMode97h66l8(int i) {
        MutableState mutableState = this.animationMode$delegate;
        MarqueeAnimationMode marqueeAnimationMode = new MarqueeAnimationMode();
        marqueeAnimationMode.value = i;
        VarHandle.storeStoreFence();
        mutableState.setValue(marqueeAnimationMode);
    }

    public final void setSpacing(MarqueeSpacing marqueeSpacing) {
        this.spacing$delegate.setValue(marqueeSpacing);
    }

    /* renamed from: update-lWfNwf4, reason: not valid java name */
    public final void m192updatelWfNwf4(int i, int i2, int i3, int i4, MarqueeSpacing marqueeSpacing, float f) {
        setSpacing(marqueeSpacing);
        m191setAnimationMode97h66l8(i2);
        if (this.iterations == i && this.delayMillis == i3 && this.initialDelayMillis == i4 && Dp.m4515equalsimpl0(this.velocity, f)) {
            return;
        }
        this.iterations = i;
        this.delayMillis = i3;
        this.initialDelayMillis = i4;
        this.velocity = f;
        restartAnimation();
    }
}
