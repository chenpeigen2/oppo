package androidx.compose.animation;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import com.heytap.accessory.constant.AFConstants;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class EnterExitTransitionKt {
    private static final TwoWayConverter TransformOriginVectorConverter = VectorConvertersKt.TwoWayConverter(new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$TransformOriginVectorConverter$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            long j = ((TransformOrigin) obj).packedValue;
            return new AnimationVector2D(TransformOrigin.m3181getPivotFractionXimpl(j), TransformOrigin.m3182getPivotFractionYimpl(j));
        }
    }, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$TransformOriginVectorConverter$2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AnimationVector2D animationVector2D = (AnimationVector2D) obj;
            return TransformOrigin.m3179boximpl(TransformOriginKt.TransformOrigin(animationVector2D.getV1(), animationVector2D.getV2()));
        }
    });
    private static final SpringSpec DefaultAlphaAndScaleSpring = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5);
    private static final SpringSpec DefaultColorAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5);
    private static final SpringSpec DefaultOffsetAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.m4547boximpl(VisibilityThresholdsKt.getVisibilityThreshold(IntOffset.Companion)), 1);
    private static final SpringSpec DefaultSizeAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.m4573boximpl(VisibilityThresholdsKt.getVisibilityThreshold(IntSize.Companion)), 1);

    /* JADX WARN: Removed duplicated region for block: B:152:0x03f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.Modifier createModifier(androidx.compose.animation.core.Transition r22, androidx.compose.animation.EnterTransition r23, androidx.compose.animation.ExitTransition r24, boolean r25, kotlin.jvm.functions.Function0 r26, java.lang.String r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 1154
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.EnterExitTransitionKt.createModifier(androidx.compose.animation.core.Transition, androidx.compose.animation.EnterTransition, androidx.compose.animation.ExitTransition, boolean, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.Composer, int, int):androidx.compose.ui.Modifier");
    }

    public static final EnterTransition expandHorizontally(FiniteAnimationSpec finiteAnimationSpec, Alignment.Horizontal horizontal, boolean z, final Function1 function1) {
        return expandIn(finiteAnimationSpec, toAlignment(horizontal), z, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.expandHorizontally.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j = ((IntSize) obj).packedValue;
                return IntSize.m4573boximpl((((Number) function1.invoke(Integer.valueOf((int) (j >> 32)))).intValue() << 32) | (((int) (j & 4294967295L)) & 4294967295L));
            }
        });
    }

    public static /* synthetic */ EnterTransition expandHorizontally$default(FiniteAnimationSpec finiteAnimationSpec, Alignment.Horizontal horizontal, int i) {
        if ((i & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.m4573boximpl(VisibilityThresholdsKt.getVisibilityThreshold(IntSize.Companion)), 1);
        }
        if ((i & 2) != 0) {
            horizontal = Alignment.Companion.getEnd();
        }
        return expandHorizontally(finiteAnimationSpec, horizontal, true, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.expandHorizontally.1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                ((Number) obj).intValue();
                return 0;
            }
        });
    }

    public static final EnterTransition expandIn(FiniteAnimationSpec finiteAnimationSpec, Alignment alignment, boolean z, Function1 function1) {
        return new EnterTransitionImpl(new TransitionData((Fade) null, (Slide) null, new ChangeSize(alignment, function1, finiteAnimationSpec, z), (Scale) null, (Veil) null, (Map) null, AFConstants.ACTION_DEVICE_HANDLE_RECONNECT_INTENT));
    }

    public static final EnterTransition expandVertically(FiniteAnimationSpec finiteAnimationSpec, Alignment.Vertical vertical, boolean z, final Function1 function1) {
        return expandIn(finiteAnimationSpec, toAlignment(vertical), z, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.expandVertically.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IntSize.m4573boximpl((((Number) function1.invoke(Integer.valueOf((int) (r0 & 4294967295L)))).intValue() & 4294967295L) | (((int) (((IntSize) obj).packedValue >> 32)) << 32));
            }
        });
    }

    public static /* synthetic */ EnterTransition expandVertically$default(FiniteAnimationSpec finiteAnimationSpec, Alignment.Vertical vertical, Function1 function1, int i) {
        if ((i & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.m4573boximpl(VisibilityThresholdsKt.getVisibilityThreshold(IntSize.Companion)), 1);
        }
        if ((i & 2) != 0) {
            vertical = Alignment.Companion.getBottom();
        }
        boolean z = (i & 4) != 0;
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.expandVertically.1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    ((Number) obj).intValue();
                    return 0;
                }
            };
        }
        return expandVertically(finiteAnimationSpec, vertical, z, function1);
    }

    public static final EnterTransition fadeIn(FiniteAnimationSpec finiteAnimationSpec, float f) {
        return new EnterTransitionImpl(new TransitionData(new Fade(f, finiteAnimationSpec), (Slide) null, (ChangeSize) null, (Scale) null, (Veil) null, (Map) null, 126));
    }

    public static /* synthetic */ EnterTransition fadeIn$default(FiniteAnimationSpec finiteAnimationSpec, int i) {
        if ((i & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5);
        }
        return fadeIn(finiteAnimationSpec, 0.0f);
    }

    public static final ExitTransition fadeOut(FiniteAnimationSpec finiteAnimationSpec, float f) {
        return new ExitTransitionImpl(new TransitionData(new Fade(f, finiteAnimationSpec), (Slide) null, (ChangeSize) null, (Scale) null, (Veil) null, (Map) null, 126));
    }

    public static /* synthetic */ ExitTransition fadeOut$default(FiniteAnimationSpec finiteAnimationSpec, int i) {
        if ((i & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5);
        }
        return fadeOut(finiteAnimationSpec, 0.0f);
    }

    public static final <T extends TransitionEffect> T get(EnterTransition enterTransition, TransitionEffectKey transitionEffectKey) {
        enterTransition.getData$animation().getEffectsMap().get(transitionEffectKey);
        return null;
    }

    /* renamed from: scaleIn-L8ZKh-E, reason: not valid java name */
    public static final EnterTransition m53scaleInL8ZKhE(FiniteAnimationSpec finiteAnimationSpec, float f, long j) {
        return new EnterTransitionImpl(new TransitionData((Fade) null, (Slide) null, (ChangeSize) null, new Scale(f, j, finiteAnimationSpec), (Veil) null, (Map) null, AFConstants.ACTION_DEVICE_ACCEPTED));
    }

    /* renamed from: scaleIn-L8ZKh-E$default, reason: not valid java name */
    public static /* synthetic */ EnterTransition m54scaleInL8ZKhE$default(FiniteAnimationSpec finiteAnimationSpec, float f, long j, int i) {
        if ((i & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5);
        }
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            j = TransformOrigin.Companion.m3184getCenterSzJe1aQ();
        }
        return m53scaleInL8ZKhE(finiteAnimationSpec, f, j);
    }

    /* renamed from: scaleOut-L8ZKh-E, reason: not valid java name */
    public static final ExitTransition m55scaleOutL8ZKhE(FiniteAnimationSpec finiteAnimationSpec, float f, long j) {
        return new ExitTransitionImpl(new TransitionData((Fade) null, (Slide) null, (ChangeSize) null, new Scale(f, j, finiteAnimationSpec), (Veil) null, (Map) null, AFConstants.ACTION_DEVICE_ACCEPTED));
    }

    /* renamed from: scaleOut-L8ZKh-E$default, reason: not valid java name */
    public static /* synthetic */ ExitTransition m56scaleOutL8ZKhE$default(FiniteAnimationSpec finiteAnimationSpec, float f, long j, int i) {
        if ((i & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5);
        }
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            j = TransformOrigin.Companion.m3184getCenterSzJe1aQ();
        }
        return m55scaleOutL8ZKhE(finiteAnimationSpec, f, j);
    }

    public static final ExitTransition shrinkHorizontally(FiniteAnimationSpec finiteAnimationSpec, Alignment.Horizontal horizontal, boolean z, final Function1 function1) {
        return shrinkOut(finiteAnimationSpec, toAlignment(horizontal), z, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.shrinkHorizontally.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j = ((IntSize) obj).packedValue;
                return IntSize.m4573boximpl((((Number) function1.invoke(Integer.valueOf((int) (j >> 32)))).intValue() << 32) | (((int) (j & 4294967295L)) & 4294967295L));
            }
        });
    }

    public static /* synthetic */ ExitTransition shrinkHorizontally$default(FiniteAnimationSpec finiteAnimationSpec, Alignment.Horizontal horizontal, int i) {
        if ((i & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.m4573boximpl(VisibilityThresholdsKt.getVisibilityThreshold(IntSize.Companion)), 1);
        }
        if ((i & 2) != 0) {
            horizontal = Alignment.Companion.getEnd();
        }
        return shrinkHorizontally(finiteAnimationSpec, horizontal, true, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.shrinkHorizontally.1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                ((Number) obj).intValue();
                return 0;
            }
        });
    }

    public static final ExitTransition shrinkOut(FiniteAnimationSpec finiteAnimationSpec, Alignment alignment, boolean z, Function1 function1) {
        return new ExitTransitionImpl(new TransitionData((Fade) null, (Slide) null, new ChangeSize(alignment, function1, finiteAnimationSpec, z), (Scale) null, (Veil) null, (Map) null, AFConstants.ACTION_DEVICE_HANDLE_RECONNECT_INTENT));
    }

    public static final ExitTransition shrinkVertically(FiniteAnimationSpec finiteAnimationSpec, Alignment.Vertical vertical, boolean z, final Function1 function1) {
        return shrinkOut(finiteAnimationSpec, toAlignment(vertical), z, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.shrinkVertically.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IntSize.m4573boximpl((((Number) function1.invoke(Integer.valueOf((int) (r0 & 4294967295L)))).intValue() & 4294967295L) | (((int) (((IntSize) obj).packedValue >> 32)) << 32));
            }
        });
    }

    public static /* synthetic */ ExitTransition shrinkVertically$default(FiniteAnimationSpec finiteAnimationSpec, Alignment.Vertical vertical, Function1 function1, int i) {
        if ((i & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.m4573boximpl(VisibilityThresholdsKt.getVisibilityThreshold(IntSize.Companion)), 1);
        }
        if ((i & 2) != 0) {
            vertical = Alignment.Companion.getBottom();
        }
        boolean z = (i & 4) != 0;
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.shrinkVertically.1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    ((Number) obj).intValue();
                    return 0;
                }
            };
        }
        return shrinkVertically(finiteAnimationSpec, vertical, z, function1);
    }

    public static final EnterTransition slideIn(FiniteAnimationSpec finiteAnimationSpec, Function1 function1) {
        return new EnterTransitionImpl(new TransitionData((Fade) null, new Slide(function1, finiteAnimationSpec), (ChangeSize) null, (Scale) null, (Veil) null, (Map) null, 125));
    }

    public static final EnterTransition slideInHorizontally(FiniteAnimationSpec finiteAnimationSpec, final Function1 function1) {
        return slideIn(finiteAnimationSpec, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.slideInHorizontally.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IntOffset.m4547boximpl(((Number) function1.invoke(Integer.valueOf((int) (((IntSize) obj).packedValue >> 32)))).intValue() << 32);
            }
        });
    }

    public static final EnterTransition slideInVertically(FiniteAnimationSpec finiteAnimationSpec, final Function1 function1) {
        return slideIn(finiteAnimationSpec, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.slideInVertically.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IntOffset.m4547boximpl(((Number) function1.invoke(Integer.valueOf((int) (((IntSize) obj).packedValue & 4294967295L)))).intValue() & 4294967295L);
            }
        });
    }

    public static /* synthetic */ EnterTransition slideInVertically$default(TweenSpec tweenSpec, int i) {
        FiniteAnimationSpec finiteAnimationSpecSpring$default = tweenSpec;
        if ((i & 1) != 0) {
            finiteAnimationSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.m4547boximpl(VisibilityThresholdsKt.getVisibilityThreshold(IntOffset.Companion)), 1);
        }
        return slideInVertically(finiteAnimationSpecSpring$default, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.slideInVertically.1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf((-((Number) obj).intValue()) / 2);
            }
        });
    }

    public static final ExitTransition slideOut(FiniteAnimationSpec finiteAnimationSpec, Function1 function1) {
        return new ExitTransitionImpl(new TransitionData((Fade) null, new Slide(function1, finiteAnimationSpec), (ChangeSize) null, (Scale) null, (Veil) null, (Map) null, 125));
    }

    public static final ExitTransition slideOutHorizontally(FiniteAnimationSpec finiteAnimationSpec, final Function1 function1) {
        return slideOut(finiteAnimationSpec, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.slideOutHorizontally.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IntOffset.m4547boximpl(((Number) function1.invoke(Integer.valueOf((int) (((IntSize) obj).packedValue >> 32)))).intValue() << 32);
            }
        });
    }

    public static final ExitTransition slideOutVertically(FiniteAnimationSpec finiteAnimationSpec, final Function1 function1) {
        return slideOut(finiteAnimationSpec, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.slideOutVertically.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IntOffset.m4547boximpl(((Number) function1.invoke(Integer.valueOf((int) (((IntSize) obj).packedValue & 4294967295L)))).intValue() & 4294967295L);
            }
        });
    }

    public static /* synthetic */ ExitTransition slideOutVertically$default(TweenSpec tweenSpec, int i) {
        FiniteAnimationSpec finiteAnimationSpecSpring$default = tweenSpec;
        if ((i & 1) != 0) {
            finiteAnimationSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.m4547boximpl(VisibilityThresholdsKt.getVisibilityThreshold(IntOffset.Companion)), 1);
        }
        return slideOutVertically(finiteAnimationSpecSpring$default, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.slideOutVertically.1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf((-((Number) obj).intValue()) / 2);
            }
        });
    }

    public static final Alignment toAlignment(Alignment.Horizontal horizontal) {
        Alignment.Companion companion = Alignment.Companion;
        return Intrinsics.areEqual(horizontal, companion.getStart()) ? companion.getCenterStart() : Intrinsics.areEqual(horizontal, companion.getEnd()) ? companion.getCenterEnd() : companion.getCenter();
    }

    public static final EnterTransition trackActiveEnter(Transition transition, EnterTransition enterTransition, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(21614502, i, -1, "androidx.compose.animation.trackActiveEnter (EnterExitTransition.kt:1004)");
        }
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(transition)) || (i & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.mutableStateOf(enterTransition, SnapshotStateKt.structuralEqualityPolicy());
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState = (MutableState) objRememberedValue;
        if (transition.getCurrentState() == transition.getTargetState() && transition.getCurrentState() == EnterExitState.Visible) {
            if (transition.isSeeking()) {
                mutableState.setValue(enterTransition);
            } else {
                mutableState.setValue(EnterTransition.Companion.getNone());
            }
        } else if (transition.getTargetState() == EnterExitState.Visible) {
            mutableState.setValue(((EnterTransition) mutableState.getValue()).plus(enterTransition));
        }
        EnterTransition enterTransition2 = (EnterTransition) mutableState.getValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return enterTransition2;
    }

    public static final ExitTransition trackActiveExit(Transition transition, ExitTransition exitTransition, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1363864804, i, -1, "androidx.compose.animation.trackActiveExit (EnterExitTransition.kt:1024)");
        }
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(transition)) || (i & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.mutableStateOf(exitTransition, SnapshotStateKt.structuralEqualityPolicy());
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState = (MutableState) objRememberedValue;
        if (transition.getCurrentState() == transition.getTargetState() && transition.getCurrentState() == EnterExitState.Visible) {
            if (transition.isSeeking()) {
                mutableState.setValue(exitTransition);
            } else {
                mutableState.setValue(ExitTransition.Companion.getNone());
            }
        } else if (transition.getTargetState() != EnterExitState.Visible) {
            mutableState.setValue(((ExitTransition) mutableState.getValue()).plus(exitTransition));
        }
        ExitTransition exitTransition2 = (ExitTransition) mutableState.getValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return exitTransition2;
    }

    /* renamed from: unveilIn-bw27NRU, reason: not valid java name */
    public static final EnterTransition m57unveilInbw27NRU(FiniteAnimationSpec finiteAnimationSpec, long j, boolean z) {
        return new EnterTransitionImpl(new TransitionData((Fade) null, (Slide) null, (ChangeSize) null, (Scale) null, new Veil(j, ColorKt.Color(Color.m3002getRedimpl(j), Color.m3001getGreenimpl(j), Color.m2999getBlueimpl(j), 0.0f, Color.m3000getColorSpaceimpl(j)), finiteAnimationSpec, z), (Map) null, AFConstants.ACTION_DEVICE_ERROR));
    }

    /* renamed from: veilOut-bw27NRU, reason: not valid java name */
    public static final ExitTransition m58veilOutbw27NRU(FiniteAnimationSpec finiteAnimationSpec, long j, boolean z) {
        return new ExitTransitionImpl(new TransitionData((Fade) null, (Slide) null, (ChangeSize) null, (Scale) null, new Veil(ColorKt.Color(Color.m3002getRedimpl(j), Color.m3001getGreenimpl(j), Color.m2999getBlueimpl(j), 0.0f, Color.m3000getColorSpaceimpl(j)), j, finiteAnimationSpec, z), (Map) null, AFConstants.ACTION_DEVICE_ERROR));
    }

    public static final EnterTransition withEffect(EnterTransition enterTransition, TransitionEffect transitionEffect) {
        throw null;
    }

    public static final ExitTransition withEffect(ExitTransition exitTransition, TransitionEffect transitionEffect) {
        throw null;
    }

    public static final <T extends TransitionEffect> T get(ExitTransition exitTransition, TransitionEffectKey transitionEffectKey) {
        exitTransition.getData$animation().getEffectsMap().get(transitionEffectKey);
        return null;
    }

    public static final Alignment toAlignment(Alignment.Vertical vertical) {
        Alignment.Companion companion = Alignment.Companion;
        return Intrinsics.areEqual(vertical, companion.getTop()) ? companion.getTopCenter() : Intrinsics.areEqual(vertical, companion.getBottom()) ? companion.getBottomCenter() : companion.getCenter();
    }
}
