package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FabVisibleNode extends DelegatingNode implements LayoutModifierNode, CompositionLocalConsumerModifierNode {
    private Alignment alignment;
    private final Animatable alphaAnimatable;
    private AnimationSpec alphaAnimationSpec;
    private final Animatable scaleAnimatable;
    private AnimationSpec scaleAnimationSpec;
    public float targetScale;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.FabVisibleNode$updateNode$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ AnimationSpec $scaleAnimationSpec;
        final /* synthetic */ boolean $visible;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, AnimationSpec animationSpec, Continuation continuation) {
            super(2, continuation);
            this.$visible = z;
            this.$scaleAnimationSpec = animationSpec;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FabVisibleNode.this.new AnonymousClass1(this.$visible, this.$scaleAnimationSpec, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Animatable animatable = FabVisibleNode.this.scaleAnimatable;
                Float fBoxFloat = Boxing.boxFloat(this.$visible ? 1.0f : 0.0f);
                AnimationSpec animationSpecFastSpatialSpec = this.$scaleAnimationSpec;
                if (animationSpecFastSpatialSpec == null) {
                    animationSpecFastSpatialSpec = ((MaterialTheme.Values) CompositionLocalConsumerModifierNodeKt.currentValueOf(FabVisibleNode.this, MaterialTheme.INSTANCE.getLocalMaterialTheme())).getMotionScheme().fastSpatialSpec();
                }
                this.label = 1;
                if (Animatable.animateTo$default(animatable, fBoxFloat, animationSpecFastSpatialSpec, null, null, this, 12) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.FabVisibleNode$updateNode$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ AnimationSpec $alphaAnimationSpec;
        final /* synthetic */ boolean $visible;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, AnimationSpec animationSpec, Continuation continuation) {
            super(2, continuation);
            this.$visible = z;
            this.$alphaAnimationSpec = animationSpec;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FabVisibleNode.this.new AnonymousClass2(this.$visible, this.$alphaAnimationSpec, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Animatable animatable = FabVisibleNode.this.alphaAnimatable;
                Float fBoxFloat = Boxing.boxFloat(this.$visible ? 1.0f : 0.0f);
                AnimationSpec animationSpecFastEffectsSpec = this.$alphaAnimationSpec;
                if (animationSpecFastEffectsSpec == null) {
                    animationSpecFastEffectsSpec = ((MaterialTheme.Values) CompositionLocalConsumerModifierNodeKt.currentValueOf(FabVisibleNode.this, MaterialTheme.INSTANCE.getLocalMaterialTheme())).getMotionScheme().fastEffectsSpec();
                }
                this.label = 1;
                if (Animatable.animateTo$default(animatable, fBoxFloat, animationSpecFastEffectsSpec, null, null, this, 12) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static DrawResult $r8$lambda$6eVI43bzcwtirD8ZbC4Ib2Uptx8(FabVisibleNode fabVisibleNode, CacheDrawScope cacheDrawScope) {
        GraphicsLayer graphicsLayerObtainGraphicsLayer = cacheDrawScope.obtainGraphicsLayer();
        float density = cacheDrawScope.getDensity() * Dp.m4514constructorimpl(16.0f);
        float f = 2.0f * density;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (cacheDrawScope.m2744getSizeNHjbRc() >> 32)) + f;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cacheDrawScope.m2744getSizeNHjbRc() & 4294967295L)) + f;
        long jM4580toIntSizeuvyYCjk = IntSizeKt.m4580toIntSizeuvyYCjk((Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L));
        long jM4580toIntSizeuvyYCjk2 = IntSizeKt.m4580toIntSizeuvyYCjk(cacheDrawScope.m2744getSizeNHjbRc());
        graphicsLayerObtainGraphicsLayer.m3282setTopLeftgyyYBs(((-MathKt.roundToInt(density)) & 4294967295L) | ((-MathKt.roundToInt(density)) << 32));
        graphicsLayerObtainGraphicsLayer.setAlpha(((Number) fabVisibleNode.alphaAnimatable.getValue()).floatValue());
        long jMo2714alignKFBX0sM = fabVisibleNode.alignment.mo2714alignKFBX0sM(4294967297L, jM4580toIntSizeuvyYCjk2, cacheDrawScope.getLayoutDirection());
        graphicsLayerObtainGraphicsLayer.m3279setPivotOffsetk4lQ0M(Offset.m2835plusMKHz9U((Float.floatToRawIntBits((int) (jMo2714alignKFBX0sM & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (jMo2714alignKFBX0sM >> 32)) << 32), (4294967295L & Float.floatToRawIntBits(density)) | (Float.floatToRawIntBits(density) << 32)));
        graphicsLayerObtainGraphicsLayer.setScaleX(MathHelpersKt.lerp(fabVisibleNode.targetScale, 1.0f, ((Number) fabVisibleNode.scaleAnimatable.getValue()).floatValue()));
        graphicsLayerObtainGraphicsLayer.setScaleY(MathHelpersKt.lerp(fabVisibleNode.targetScale, 1.0f, ((Number) fabVisibleNode.scaleAnimatable.getValue()).floatValue()));
        FabVisibleNode$$ExternalSyntheticLambda3 fabVisibleNode$$ExternalSyntheticLambda3 = new FabVisibleNode$$ExternalSyntheticLambda3();
        fabVisibleNode$$ExternalSyntheticLambda3.f$0 = density;
        VarHandle.storeStoreFence();
        CacheDrawScope.m2743recordTdoYBX4$default(cacheDrawScope, graphicsLayerObtainGraphicsLayer, jM4580toIntSizeuvyYCjk, fabVisibleNode$$ExternalSyntheticLambda3, 3);
        FabVisibleNode$$ExternalSyntheticLambda0 fabVisibleNode$$ExternalSyntheticLambda0 = new FabVisibleNode$$ExternalSyntheticLambda0(2);
        fabVisibleNode$$ExternalSyntheticLambda0.f$0 = graphicsLayerObtainGraphicsLayer;
        VarHandle.storeStoreFence();
        return cacheDrawScope.onDrawWithContent(fabVisibleNode$$ExternalSyntheticLambda0);
    }

    public FabVisibleNode(boolean z, Alignment alignment, float f, AnimationSpec animationSpec, AnimationSpec animationSpec2) {
        this.alignment = alignment;
        this.targetScale = f;
        this.scaleAnimationSpec = animationSpec;
        this.alphaAnimationSpec = animationSpec2;
        this.scaleAnimatable = AnimatableKt.Animatable(z ? 1.0f : 0.0f, 0.01f);
        this.alphaAnimatable = AnimatableKt.Animatable(z ? 1.0f : 0.0f, 0.01f);
        FabVisibleNode$$ExternalSyntheticLambda0 fabVisibleNode$$ExternalSyntheticLambda0 = new FabVisibleNode$$ExternalSyntheticLambda0(0);
        fabVisibleNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        delegate(DrawModifierKt.CacheDrawModifierNode(fabVisibleNode$$ExternalSyntheticLambda0));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        if (((Number) this.alphaAnimatable.getValue()).floatValue() == 0.0f) {
            return MeasureScope.layout$default(measureScope, 0, 0, null, new FabVisibleNode$$ExternalSyntheticLambda1(), 4, null);
        }
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        FabVisibleNode$$ExternalSyntheticLambda0 fabVisibleNode$$ExternalSyntheticLambda0 = new FabVisibleNode$$ExternalSyntheticLambda0(1);
        fabVisibleNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, fabVisibleNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    public final void updateNode(boolean z, Alignment alignment, float f, AnimationSpec animationSpec, AnimationSpec animationSpec2) {
        this.alignment = alignment;
        this.targetScale = f;
        this.scaleAnimationSpec = animationSpec;
        this.alphaAnimationSpec = animationSpec2;
        BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(z, animationSpec, null), 3);
        BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass2(z, animationSpec2, null), 3);
    }
}
