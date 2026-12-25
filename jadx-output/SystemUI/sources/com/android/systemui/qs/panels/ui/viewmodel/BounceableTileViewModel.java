package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.Bounceable;
import com.android.compose.animation.BounceableImpl;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BounceableTileViewModel implements Bounceable {
    private final Animatable animatableIconBounceScale;
    private final Animatable animatableTextBounceScale;
    private final BounceableImpl containerBounceable;
    private static final Companion Companion = new Companion();
    public static final float BounceSize = Dp.m4514constructorimpl(8.0f);
    private static final CubicBezierEasing BounceStartEasing = new CubicBezierEasing(0.05f, 0.0f, 0.0f, 1.0f);
    private static final CubicBezierEasing BounceEndEasing = new CubicBezierEasing(1.0f, 0.0f, 0.95f, 1.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final CubicBezierEasing getBounceEndEasing() {
            return BounceableTileViewModel.BounceEndEasing;
        }

        /* renamed from: getBounceSize-D9Ej5fM, reason: not valid java name */
        public final float m6510getBounceSizeD9Ej5fM() {
            return BounceableTileViewModel.BounceSize;
        }

        public final CubicBezierEasing getBounceStartEasing() {
            return BounceableTileViewModel.BounceStartEasing;
        }
    }

    public static Unit $r8$lambda$Xg6Zxy4NUiRCp_S1L1FDtOT2RG8(Object obj, Object obj2, KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig) {
        keyframesSpecConfig.setDurationMillis(334);
        keyframesSpecConfig.using(keyframesSpecConfig.at(obj, 167), BounceStartEasing);
        keyframesSpecConfig.using(keyframesSpecConfig.at(obj2, 334), BounceEndEasing);
        return Unit.INSTANCE;
    }

    public BounceableTileViewModel(BounceableImpl bounceableImpl) {
        this.containerBounceable = bounceableImpl;
        this.animatableIconBounceScale = AnimatableKt.Animatable(1.0f, 0.01f);
        this.animatableTextBounceScale = AnimatableKt.Animatable(1.0f, 0.01f);
    }

    public static Object animateBounce(Animatable animatable, Object obj, Object obj2, Continuation continuation) {
        BounceableTileViewModel$$ExternalSyntheticLambda0 bounceableTileViewModel$$ExternalSyntheticLambda0 = new BounceableTileViewModel$$ExternalSyntheticLambda0();
        bounceableTileViewModel$$ExternalSyntheticLambda0.f$0 = obj2;
        bounceableTileViewModel$$ExternalSyntheticLambda0.f$1 = obj;
        VarHandle.storeStoreFence();
        Object objAnimateTo$default = Animatable.animateTo$default(animatable, obj, AnimationSpecKt.keyframes(bounceableTileViewModel$$ExternalSyntheticLambda0), null, null, continuation, 12);
        return objAnimateTo$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo$default : Unit.INSTANCE;
    }

    public final Object animateContentBounce(boolean z, Continuation continuation) {
        if (z) {
            Object objAnimateBounce = animateBounce(this.animatableIconBounceScale, Boxing.boxFloat(1.0f), Boxing.boxFloat(1.1f), continuation);
            if (objAnimateBounce != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objAnimateBounce = Unit.INSTANCE;
            }
            return objAnimateBounce == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateBounce : Unit.INSTANCE;
        }
        Object objAnimateBounce2 = animateBounce(this.animatableTextBounceScale, Boxing.boxFloat(1.0f), Boxing.boxFloat(1.06f), continuation);
        if (objAnimateBounce2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objAnimateBounce2 = Unit.INSTANCE;
        }
        return objAnimateBounce2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateBounce2 : Unit.INSTANCE;
    }

    @Override // com.android.compose.animation.Bounceable
    public Object animateExpansion(Continuation continuation) {
        return this.containerBounceable.animateExpansion(continuation);
    }

    @Override // com.android.compose.animation.Bounceable
    public Object animateToRest(Continuation continuation) {
        return this.containerBounceable.animateToRest(continuation);
    }

    @Override // com.android.compose.animation.Bounceable
    /* renamed from: getBounce-D9Ej5fM */
    public float mo4845getBounceD9Ej5fM() {
        return this.containerBounceable.mo4845getBounceD9Ej5fM();
    }

    public final float getIconBounceScale() {
        return ((Number) this.animatableIconBounceScale.getValue()).floatValue();
    }

    public final float getTextBounceScale() {
        return ((Number) this.animatableTextBounceScale.getValue()).floatValue();
    }

    public /* synthetic */ BounceableTileViewModel() {
        this(new BounceableImpl(BounceSize));
    }
}
