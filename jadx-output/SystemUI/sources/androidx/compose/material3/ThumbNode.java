package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.material3.tokens.SwitchTokens;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ThumbNode extends Modifier.Node implements LayoutModifierNode {
    private FiniteAnimationSpec animationSpec;
    public boolean checked;
    public float initialOffset = Float.NaN;
    public float initialSize = Float.NaN;
    private InteractionSource interactionSource;
    public boolean isPressed;
    private Animatable offsetAnim;
    private Animatable sizeAnim;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.ThumbNode$onAttach$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.material3.ThumbNode$onAttach$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00321 implements FlowCollector {
            public /* synthetic */ Ref$IntRef $pressCount;
            public /* synthetic */ ThumbNode this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Interaction interaction = (Interaction) obj;
                Ref$IntRef ref$IntRef = this.$pressCount;
                if (interaction instanceof PressInteraction.Press) {
                    ref$IntRef.element++;
                } else if ((interaction instanceof PressInteraction.Release) || (interaction instanceof PressInteraction.Cancel)) {
                    ref$IntRef.element--;
                }
                boolean z = ref$IntRef.element > 0;
                ThumbNode thumbNode = this.this$0;
                if (thumbNode.isPressed != z) {
                    thumbNode.isPressed = z;
                    LayoutModifierNodeKt.invalidateMeasurement(thumbNode);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ThumbNode.this.new AnonymousClass1(continuation);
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
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                Flow interactions = ((MutableInteractionSourceImpl) ThumbNode.this.getInteractionSource()).getInteractions();
                ThumbNode thumbNode = ThumbNode.this;
                C00321 c00321 = new C00321();
                c00321.$pressCount = ref$IntRef;
                c00321.this$0 = thumbNode;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (interactions.collect(c00321, this) == coroutine_suspended) {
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

    public static Unit $r8$lambda$T4HnvpIlEcnKKVe8JHsCVdXxTbk(Placeable placeable, ThumbNode thumbNode, float f, Placeable.PlacementScope placementScope) {
        Animatable animatable = thumbNode.offsetAnim;
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, animatable != null ? (int) ((Number) animatable.getValue()).floatValue() : (int) f, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public ThumbNode(InteractionSource interactionSource, boolean z, FiniteAnimationSpec finiteAnimationSpec) {
        this.interactionSource = interactionSource;
        this.checked = z;
        this.animationSpec = finiteAnimationSpec;
    }

    public final FiniteAnimationSpec getAnimationSpec() {
        return this.animationSpec;
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final InteractionSource getInteractionSource() {
        return this.interactionSource;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return false;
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
        float fMo239toPx0680j_4 = measureScope.mo239toPx0680j_4(this.isPressed ? SwitchTokens.INSTANCE.m2458getPressedHandleWidthD9Ej5fM() : ((measurable.maxIntrinsicHeight(Constraints.m4498getMaxWidthimpl(j)) != 0 && measurable.maxIntrinsicWidth(Constraints.m4497getMaxHeightimpl(j)) != 0) || this.checked) ? SwitchKt.getThumbDiameter() : SwitchKt.getUncheckedThumbDiameter());
        Animatable animatable = this.sizeAnim;
        int iFloatValue = (int) (animatable != null ? ((Number) animatable.getValue()).floatValue() : fMo239toPx0680j_4);
        Constraints.Companion.getClass();
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.Companion.m4504fixedJhjzzOo(iFloatValue, iFloatValue));
        float fMo239toPx0680j_42 = measureScope.mo239toPx0680j_4(Dp.m4514constructorimpl(Dp.m4514constructorimpl(SwitchKt.SwitchHeight - measureScope.mo235toDpu2uoSUM(fMo239toPx0680j_4)) / 2.0f));
        float fMo239toPx0680j_43 = measureScope.mo239toPx0680j_4(Dp.m4514constructorimpl(Dp.m4514constructorimpl(SwitchKt.SwitchWidth - SwitchKt.getThumbDiameter()) - SwitchKt.ThumbPadding));
        boolean z = this.isPressed;
        if (z && this.checked) {
            fMo239toPx0680j_42 = fMo239toPx0680j_43 - measureScope.mo239toPx0680j_4(SwitchTokens.INSTANCE.m2464getTrackOutlineWidthD9Ej5fM());
        } else if (z && !this.checked) {
            fMo239toPx0680j_42 = measureScope.mo239toPx0680j_4(SwitchTokens.INSTANCE.m2464getTrackOutlineWidthD9Ej5fM());
        } else if (this.checked) {
            fMo239toPx0680j_42 = fMo239toPx0680j_43;
        }
        Animatable animatable2 = this.sizeAnim;
        if (!Intrinsics.areEqual(animatable2 != null ? (Float) animatable2.getTargetValue() : null, fMo239toPx0680j_4)) {
            BuildersKt.launch$default(getCoroutineScope(), null, null, new ThumbNode$measure$1(this, fMo239toPx0680j_4, null), 3);
        }
        Animatable animatable3 = this.offsetAnim;
        if (!Intrinsics.areEqual(animatable3 != null ? (Float) animatable3.getTargetValue() : null, fMo239toPx0680j_42)) {
            BuildersKt.launch$default(getCoroutineScope(), null, null, new ThumbNode$measure$2(this, fMo239toPx0680j_42, null), 3);
        }
        if (Float.isNaN(this.initialSize) && Float.isNaN(this.initialOffset)) {
            this.initialSize = fMo239toPx0680j_4;
            this.initialOffset = fMo239toPx0680j_42;
        }
        ThumbNode$$ExternalSyntheticLambda0 thumbNode$$ExternalSyntheticLambda0 = new ThumbNode$$ExternalSyntheticLambda0();
        thumbNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        thumbNode$$ExternalSyntheticLambda0.f$1 = this;
        thumbNode$$ExternalSyntheticLambda0.f$2 = fMo239toPx0680j_42;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iFloatValue, iFloatValue, null, thumbNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(null), 3);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onReset() {
        this.offsetAnim = null;
        this.sizeAnim = null;
        this.initialSize = Float.NaN;
        this.initialOffset = Float.NaN;
    }

    public final void setAnimationSpec(FiniteAnimationSpec finiteAnimationSpec) {
        this.animationSpec = finiteAnimationSpec;
    }

    public final void setChecked(boolean z) {
        this.checked = z;
    }

    public final void setInteractionSource(InteractionSource interactionSource) {
        this.interactionSource = interactionSource;
    }

    public final void update() {
        if (this.sizeAnim == null && !Float.isNaN(this.initialSize)) {
            this.sizeAnim = AnimatableKt.Animatable(this.initialSize, 0.01f);
        }
        if (this.offsetAnim != null || Float.isNaN(this.initialOffset)) {
            return;
        }
        this.offsetAnim = AnimatableKt.Animatable(this.initialOffset, 0.01f);
    }
}
