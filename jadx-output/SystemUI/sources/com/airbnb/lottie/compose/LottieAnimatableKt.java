package com.airbnb.lottie.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.airbnb.lottie.LottieComposition;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LottieAnimatableKt {
    public static final LottieAnimatable LottieAnimatable() {
        return new LottieAnimatableImpl();
    }

    public static final LottieAnimatable rememberLottieAnimatable(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2024497114, i, -1, "com.airbnb.lottie.compose.rememberLottieAnimatable (LottieAnimatable.kt:28)");
        }
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = LottieAnimatable();
            composer.updateRememberedValue(objRememberedValue);
        }
        LottieAnimatable lottieAnimatable = (LottieAnimatable) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return lottieAnimatable;
    }

    public static final Object resetToBeginning(LottieAnimatable lottieAnimatable, Continuation continuation) {
        float f;
        LottieAnimatableImpl lottieAnimatableImpl = (LottieAnimatableImpl) lottieAnimatable;
        LottieComposition composition = lottieAnimatableImpl.getComposition();
        LottieClipSpec clipSpec = lottieAnimatableImpl.getClipSpec();
        float speed = lottieAnimatableImpl.getSpeed();
        float minProgress$external__lottie__android_common__lottie_compose = 0.0f;
        if (speed >= 0.0f || composition != null) {
            if (composition != null) {
                if (speed < 0.0f) {
                    if (clipSpec != null) {
                        minProgress$external__lottie__android_common__lottie_compose = clipSpec.getMaxProgress$external__lottie__android_common__lottie_compose(composition);
                    }
                    f = 1.0f;
                } else if (clipSpec != null) {
                    minProgress$external__lottie__android_common__lottie_compose = clipSpec.getMinProgress$external__lottie__android_common__lottie_compose(composition);
                }
            }
            f = minProgress$external__lottie__android_common__lottie_compose;
        } else {
            f = 1.0f;
        }
        Object objSnapTo = lottieAnimatableImpl.snapTo(lottieAnimatableImpl.getComposition(), f, 1, !(f == lottieAnimatableImpl.getProgress()), continuation);
        return objSnapTo == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSnapTo : Unit.INSTANCE;
    }
}
