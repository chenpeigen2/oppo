package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VeilModifierNode extends Modifier.Node implements DrawModifierNode {
    private EnterTransition enter;
    private ExitTransition exit;
    private Transition transition;
    private Transition.DeferredAnimation veilAnimation;

    public VeilModifierNode(Transition transition, Transition.DeferredAnimation deferredAnimation, EnterTransition enterTransition, ExitTransition exitTransition) {
        this.transition = transition;
        this.veilAnimation = deferredAnimation;
        this.enter = enterTransition;
        this.exit = exitTransition;
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        long jM2879getZeroNHjbRc;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
        layoutNodeDrawScope.drawContent();
        State stateAnimate = this.veilAnimation.animate(new Function1() { // from class: androidx.compose.animation.VeilModifierNode$draw$veilColor$1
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
                    Veil veil = this.this$0.getEnter().getData$animation().getVeil();
                    return (veil == null || (animationSpec2 = veil.getAnimationSpec()) == null) ? EnterExitTransitionKt.DefaultColorAnimationSpec : animationSpec2;
                }
                if (!segment.isTransitioningTo(enterExitState2, EnterExitState.PostExit)) {
                    return EnterExitTransitionKt.DefaultColorAnimationSpec;
                }
                Veil veil2 = this.this$0.getExit().getData$animation().getVeil();
                return (veil2 == null || (animationSpec = veil2.getAnimationSpec()) == null) ? EnterExitTransitionKt.DefaultColorAnimationSpec : animationSpec;
            }
        }, new Function1() { // from class: androidx.compose.animation.VeilModifierNode$draw$veilColor$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long jM89getInitialColor0d7_KjU;
                int iOrdinal = ((EnterExitState) obj).ordinal();
                if (iOrdinal == 0) {
                    Veil veil = this.this$0.getEnter().getData$animation().getVeil();
                    jM89getInitialColor0d7_KjU = veil != null ? veil.m89getInitialColor0d7_KjU() : Color.Companion.m3027getTransparent0d7_KjU();
                } else if (iOrdinal == 1) {
                    Veil veil2 = this.this$0.getEnter().getData$animation().getVeil();
                    if (veil2 != null) {
                        jM89getInitialColor0d7_KjU = veil2.m90getTargetColor0d7_KjU();
                    } else {
                        Veil veil3 = this.this$0.getExit().getData$animation().getVeil();
                        jM89getInitialColor0d7_KjU = veil3 != null ? veil3.m89getInitialColor0d7_KjU() : Color.Companion.m3027getTransparent0d7_KjU();
                    }
                } else {
                    if (iOrdinal != 2) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    Veil veil4 = this.this$0.getExit().getData$animation().getVeil();
                    jM89getInitialColor0d7_KjU = veil4 != null ? veil4.m90getTargetColor0d7_KjU() : Color.Companion.m3027getTransparent0d7_KjU();
                }
                return Color.m2994boximpl(jM89getInitialColor0d7_KjU);
            }
        });
        if (Color.m2998getAlphaimpl(((Color) stateAnimate.getValue()).value) == 0.0f) {
            return;
        }
        Veil veil = this.enter.getData$animation().getVeil();
        if (veil == null) {
            veil = this.exit.getData$animation().getVeil();
        }
        if (veil == null || !veil.getMatchParentSize()) {
            DrawScope.m3253drawRectnJ9OG0$default(layoutNodeDrawScope, ((Color) stateAnimate.getValue()).value, 0L, 0L, 0.0f, null, null, 0, 126);
            return;
        }
        LayoutCoordinates layoutCoordinatesRequireLayoutCoordinates = DelegatableNodeKt.requireLayoutCoordinates(this);
        LayoutCoordinates parentLayoutCoordinates = layoutCoordinatesRequireLayoutCoordinates.getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            long jMo3828getSizeYbymL2g = parentLayoutCoordinates.mo3828getSizeYbymL2g();
            jM2879getZeroNHjbRc = (Float.floatToRawIntBits((int) (jMo3828getSizeYbymL2g & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (jMo3828getSizeYbymL2g >> 32)) << 32);
        } else {
            jM2879getZeroNHjbRc = Size.Companion.m2879getZeroNHjbRc();
        }
        DrawScope.m3253drawRectnJ9OG0$default(layoutNodeDrawScope, ((Color) stateAnimate.getValue()).value, (-9223372034707292160L) ^ LayoutCoordinatesKt.positionInParent(layoutCoordinatesRequireLayoutCoordinates), jM2879getZeroNHjbRc, 0.0f, null, null, 0, 120);
    }

    public final EnterTransition getEnter() {
        return this.enter;
    }

    public final ExitTransition getExit() {
        return this.exit;
    }

    public final Transition getTransition() {
        return this.transition;
    }

    public final Transition.DeferredAnimation getVeilAnimation() {
        return this.veilAnimation;
    }

    public final void setEnter(EnterTransition enterTransition) {
        this.enter = enterTransition;
    }

    public final void setExit(ExitTransition exitTransition) {
        this.exit = exitTransition;
    }

    public final void setTransition(Transition transition) {
        this.transition = transition;
    }

    public final void setVeilAnimation(Transition.DeferredAnimation deferredAnimation) {
        this.veilAnimation = deferredAnimation;
    }
}
