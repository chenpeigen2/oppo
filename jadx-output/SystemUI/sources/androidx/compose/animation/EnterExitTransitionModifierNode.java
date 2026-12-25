package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EnterExitTransitionModifierNode extends LayoutModifierNodeWithPassThroughIntrinsics {
    private Alignment currentAlignment;
    private EnterTransition enter;
    private ExitTransition exit;
    private GraphicsLayerBlockForEnterExit graphicsLayerBlock;
    private Function0 isEnabled;
    public long lookaheadSize = AnimationModifierKt.getInvalidSize();
    private Transition.DeferredAnimation offsetAnimation;
    private Transition.DeferredAnimation sizeAnimation;
    private final Function1 sizeTransitionSpec;
    private Transition.DeferredAnimation slideAnimation;
    private final Function1 slideSpec;
    private Transition transition;

    public EnterExitTransitionModifierNode(Transition transition, Transition.DeferredAnimation deferredAnimation, Transition.DeferredAnimation deferredAnimation2, Transition.DeferredAnimation deferredAnimation3, EnterTransition enterTransition, ExitTransition exitTransition, Function0 function0, GraphicsLayerBlockForEnterExit graphicsLayerBlockForEnterExit) {
        this.transition = transition;
        this.sizeAnimation = deferredAnimation;
        this.offsetAnimation = deferredAnimation2;
        this.slideAnimation = deferredAnimation3;
        this.enter = enterTransition;
        this.exit = exitTransition;
        this.isEnabled = function0;
        this.graphicsLayerBlock = graphicsLayerBlockForEnterExit;
        ConstraintsKt.Constraints$default(0, 0, 0, 0, 15);
        this.sizeTransitionSpec = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$sizeTransitionSpec$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Transition.Segment segment = (Transition.Segment) obj;
                EnterExitState enterExitState = EnterExitState.PreEnter;
                EnterExitState enterExitState2 = EnterExitState.Visible;
                FiniteAnimationSpec animationSpec = null;
                if (segment.isTransitioningTo(enterExitState, enterExitState2)) {
                    ChangeSize changeSize = this.this$0.getEnter().getData$animation().getChangeSize();
                    if (changeSize != null) {
                        animationSpec = changeSize.getAnimationSpec();
                    }
                } else if (segment.isTransitioningTo(enterExitState2, EnterExitState.PostExit)) {
                    ChangeSize changeSize2 = this.this$0.getExit().getData$animation().getChangeSize();
                    if (changeSize2 != null) {
                        animationSpec = changeSize2.getAnimationSpec();
                    }
                } else {
                    animationSpec = EnterExitTransitionKt.DefaultSizeAnimationSpec;
                }
                return animationSpec == null ? EnterExitTransitionKt.DefaultSizeAnimationSpec : animationSpec;
            }
        };
        this.slideSpec = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$slideSpec$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                FiniteAnimationSpec animationSpec;
                FiniteAnimationSpec animationSpec2;
                Transition.Segment segment = (Transition.Segment) obj;
                EnterExitState enterExitState = EnterExitState.PreEnter;
                EnterExitState enterExitState2 = EnterExitState.Visible;
                if (segment.isTransitioningTo(enterExitState, enterExitState2)) {
                    Slide slide = this.this$0.getEnter().getData$animation().getSlide();
                    return (slide == null || (animationSpec2 = slide.getAnimationSpec()) == null) ? EnterExitTransitionKt.DefaultOffsetAnimationSpec : animationSpec2;
                }
                if (!segment.isTransitioningTo(enterExitState2, EnterExitState.PostExit)) {
                    return EnterExitTransitionKt.DefaultOffsetAnimationSpec;
                }
                Slide slide2 = this.this$0.getExit().getData$animation().getSlide();
                return (slide2 == null || (animationSpec = slide2.getAnimationSpec()) == null) ? EnterExitTransitionKt.DefaultOffsetAnimationSpec : animationSpec;
            }
        };
    }

    /* renamed from: setLookaheadConstraints-BRTryo0, reason: not valid java name */
    private final void m59setLookaheadConstraintsBRTryo0(long j) {
    }

    public final Alignment getAlignment() {
        Alignment alignment;
        Alignment alignment2;
        if (this.transition.getSegment().isTransitioningTo(EnterExitState.PreEnter, EnterExitState.Visible)) {
            ChangeSize changeSize = this.enter.getData$animation().getChangeSize();
            if (changeSize != null && (alignment2 = changeSize.getAlignment()) != null) {
                return alignment2;
            }
            ChangeSize changeSize2 = this.exit.getData$animation().getChangeSize();
            if (changeSize2 != null) {
                return changeSize2.getAlignment();
            }
            return null;
        }
        ChangeSize changeSize3 = this.exit.getData$animation().getChangeSize();
        if (changeSize3 != null && (alignment = changeSize3.getAlignment()) != null) {
            return alignment;
        }
        ChangeSize changeSize4 = this.enter.getData$animation().getChangeSize();
        if (changeSize4 != null) {
            return changeSize4.getAlignment();
        }
        return null;
    }

    public final Alignment getCurrentAlignment() {
        return this.currentAlignment;
    }

    public final EnterTransition getEnter() {
        return this.enter;
    }

    public final ExitTransition getExit() {
        return this.exit;
    }

    public final GraphicsLayerBlockForEnterExit getGraphicsLayerBlock() {
        return this.graphicsLayerBlock;
    }

    public final Transition.DeferredAnimation getOffsetAnimation() {
        return this.offsetAnimation;
    }

    public final Transition.DeferredAnimation getSizeAnimation() {
        return this.sizeAnimation;
    }

    public final Function1 getSizeTransitionSpec() {
        return this.sizeTransitionSpec;
    }

    public final Transition.DeferredAnimation getSlideAnimation() {
        return this.slideAnimation;
    }

    public final Function1 getSlideSpec() {
        return this.slideSpec;
    }

    public final Transition getTransition() {
        return this.transition;
    }

    public final Function0 isEnabled() {
        return this.isEnabled;
    }

    @Override // androidx.compose.animation.LayoutModifierNodeWithPassThroughIntrinsics, androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        State stateAnimate;
        State stateAnimate2;
        if (this.transition.getCurrentState() == this.transition.getTargetState()) {
            this.currentAlignment = null;
        } else if (this.currentAlignment == null) {
            Alignment alignment = getAlignment();
            if (alignment == null) {
                alignment = Alignment.Companion.getTopStart();
            }
            this.currentAlignment = alignment;
        }
        if (measureScope.isLookingAhead()) {
            final Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
            long width = (placeableMo3825measureBRTryo0.getWidth() << 32) | (placeableMo3825measureBRTryo0.getHeight() & 4294967295L);
            this.lookaheadSize = width;
            m59setLookaheadConstraintsBRTryo0(j);
            return MeasureScope.layout$default(measureScope, (int) (width >> 32), (int) (width & 4294967295L), null, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ((Placeable.PlacementScope) obj).place(placeableMo3825measureBRTryo0, 0, 0, 0.0f);
                    return Unit.INSTANCE;
                }
            }, 4, null);
        }
        if (!((Boolean) this.isEnabled.invoke()).booleanValue()) {
            final Placeable placeableMo3825measureBRTryo02 = measurable.mo3825measureBRTryo0(j);
            return MeasureScope.layout$default(measureScope, placeableMo3825measureBRTryo02.getWidth(), placeableMo3825measureBRTryo02.getHeight(), null, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$3$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ((Placeable.PlacementScope) obj).place(placeableMo3825measureBRTryo02, 0, 0, 0.0f);
                    return Unit.INSTANCE;
                }
            }, 4, null);
        }
        final Function1 function1Init = ((EnterExitTransitionKt$$ExternalSyntheticLambda0) this.graphicsLayerBlock).init();
        final Placeable placeableMo3825measureBRTryo03 = measurable.mo3825measureBRTryo0(j);
        long width2 = (placeableMo3825measureBRTryo03.getWidth() << 32) | (placeableMo3825measureBRTryo03.getHeight() & 4294967295L);
        final long j2 = AnimationModifierKt.m51isValidozmzZPI(this.lookaheadSize) ? this.lookaheadSize : width2;
        Transition.DeferredAnimation deferredAnimation = this.sizeAnimation;
        State stateAnimate3 = deferredAnimation != null ? deferredAnimation.animate(this.sizeTransitionSpec, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$animSize$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IntSize.m4573boximpl(this.this$0.m60sizeByStateUzc_VyU((EnterExitState) obj, j2));
            }
        }) : null;
        if (stateAnimate3 != null) {
            width2 = ((IntSize) stateAnimate3.getValue()).packedValue;
        }
        long jM4506constrain4WqzIAM = ConstraintsKt.m4506constrain4WqzIAM(j, width2);
        Transition.DeferredAnimation deferredAnimation2 = this.offsetAnimation;
        long jM4554getZeronOccac = (deferredAnimation2 == null || (stateAnimate2 = deferredAnimation2.animate(new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$offsetDelta$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterExitTransitionKt.DefaultOffsetAnimationSpec;
            }
        }, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$offsetDelta$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IntOffset.m4547boximpl(this.this$0.m62targetOffsetByStateoFUgxo0((EnterExitState) obj, j2));
            }
        })) == null) ? IntOffset.Companion.m4554getZeronOccac() : ((IntOffset) stateAnimate2.getValue()).packedValue;
        Transition.DeferredAnimation deferredAnimation3 = this.slideAnimation;
        long jM4554getZeronOccac2 = (deferredAnimation3 == null || (stateAnimate = deferredAnimation3.animate(this.slideSpec, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$slideOffset$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IntOffset.m4547boximpl(this.this$0.m61slideTargetValueByStateoFUgxo0((EnterExitState) obj, j2));
            }
        })) == null) ? IntOffset.Companion.m4554getZeronOccac() : ((IntOffset) stateAnimate.getValue()).packedValue;
        Alignment alignment2 = this.currentAlignment;
        final long jM4551plusqkQi6aY = IntOffset.m4551plusqkQi6aY(alignment2 != null ? alignment2.mo2714alignKFBX0sM(j2, jM4506constrain4WqzIAM, LayoutDirection.Ltr) : IntOffset.Companion.m4554getZeronOccac(), jM4554getZeronOccac2);
        final long j3 = jM4554getZeronOccac;
        return MeasureScope.layout$default(measureScope, (int) (jM4506constrain4WqzIAM >> 32), (int) (jM4506constrain4WqzIAM & 4294967295L), null, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Placeable placeable = placeableMo3825measureBRTryo03;
                long j4 = jM4551plusqkQi6aY;
                long j5 = j3;
                ((Placeable.PlacementScope) obj).placeWithLayer(placeable, ((int) (j4 >> 32)) + ((int) (j5 >> 32)), ((int) (j4 & 4294967295L)) + ((int) (j5 & 4294967295L)), 0.0f, function1Init);
                return Unit.INSTANCE;
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.lookaheadSize = AnimationModifierKt.getInvalidSize();
    }

    public final void setCurrentAlignment(Alignment alignment) {
        this.currentAlignment = alignment;
    }

    public final void setEnabled(Function0 function0) {
        this.isEnabled = function0;
    }

    public final void setEnter(EnterTransition enterTransition) {
        this.enter = enterTransition;
    }

    public final void setExit(ExitTransition exitTransition) {
        this.exit = exitTransition;
    }

    public final void setGraphicsLayerBlock(GraphicsLayerBlockForEnterExit graphicsLayerBlockForEnterExit) {
        this.graphicsLayerBlock = graphicsLayerBlockForEnterExit;
    }

    public final void setOffsetAnimation(Transition.DeferredAnimation deferredAnimation) {
        this.offsetAnimation = deferredAnimation;
    }

    public final void setSizeAnimation(Transition.DeferredAnimation deferredAnimation) {
        this.sizeAnimation = deferredAnimation;
    }

    public final void setSlideAnimation(Transition.DeferredAnimation deferredAnimation) {
        this.slideAnimation = deferredAnimation;
    }

    public final void setTransition(Transition transition) {
        this.transition = transition;
    }

    /* renamed from: sizeByState-Uzc_VyU, reason: not valid java name */
    public final long m60sizeByStateUzc_VyU(EnterExitState enterExitState, long j) {
        Function1 size;
        Function1 size2;
        int iOrdinal = enterExitState.ordinal();
        if (iOrdinal == 0) {
            ChangeSize changeSize = this.enter.getData$animation().getChangeSize();
            if (changeSize != null && (size = changeSize.getSize()) != null) {
                return ((IntSize) size.invoke(IntSize.m4573boximpl(j))).packedValue;
            }
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return 0L;
            }
            ChangeSize changeSize2 = this.exit.getData$animation().getChangeSize();
            if (changeSize2 != null && (size2 = changeSize2.getSize()) != null) {
                return ((IntSize) size2.invoke(IntSize.m4573boximpl(j))).packedValue;
            }
        }
        return j;
    }

    /* renamed from: slideTargetValueByState-oFUgxo0, reason: not valid java name */
    public final long m61slideTargetValueByStateoFUgxo0(EnterExitState enterExitState, long j) {
        Function1 slideOffset;
        Function1 slideOffset2;
        Slide slide = this.enter.getData$animation().getSlide();
        long jM4554getZeronOccac = (slide == null || (slideOffset2 = slide.getSlideOffset()) == null) ? IntOffset.Companion.m4554getZeronOccac() : ((IntOffset) slideOffset2.invoke(IntSize.m4573boximpl(j))).packedValue;
        Slide slide2 = this.exit.getData$animation().getSlide();
        long jM4554getZeronOccac2 = (slide2 == null || (slideOffset = slide2.getSlideOffset()) == null) ? IntOffset.Companion.m4554getZeronOccac() : ((IntOffset) slideOffset.invoke(IntSize.m4573boximpl(j))).packedValue;
        int iOrdinal = enterExitState.ordinal();
        if (iOrdinal == 0) {
            return jM4554getZeronOccac;
        }
        if (iOrdinal == 1) {
            return IntOffset.Companion.m4554getZeronOccac();
        }
        if (iOrdinal == 2) {
            return jM4554getZeronOccac2;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0L;
    }

    /* renamed from: targetOffsetByState-oFUgxo0, reason: not valid java name */
    public final long m62targetOffsetByStateoFUgxo0(EnterExitState enterExitState, long j) {
        int iOrdinal;
        if (this.currentAlignment != null && getAlignment() != null && !Intrinsics.areEqual(this.currentAlignment, getAlignment()) && (iOrdinal = enterExitState.ordinal()) != 0 && iOrdinal != 1) {
            if (iOrdinal != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return 0L;
            }
            ChangeSize changeSize = this.exit.getData$animation().getChangeSize();
            if (changeSize == null) {
                return IntOffset.Companion.m4554getZeronOccac();
            }
            long j2 = ((IntSize) changeSize.getSize().invoke(IntSize.m4573boximpl(j))).packedValue;
            Alignment alignment = getAlignment();
            alignment.getClass();
            LayoutDirection layoutDirection = LayoutDirection.Ltr;
            long jMo2714alignKFBX0sM = alignment.mo2714alignKFBX0sM(j, j2, layoutDirection);
            Alignment alignment2 = this.currentAlignment;
            alignment2.getClass();
            return IntOffset.m4550minusqkQi6aY(jMo2714alignKFBX0sM, alignment2.mo2714alignKFBX0sM(j, j2, layoutDirection));
        }
        return IntOffset.Companion.m4554getZeronOccac();
    }
}
