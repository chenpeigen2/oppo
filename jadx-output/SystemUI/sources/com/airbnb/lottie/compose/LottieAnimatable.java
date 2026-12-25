package com.airbnb.lottie.compose;

import com.airbnb.lottie.LottieComposition;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface LottieAnimatable extends LottieAnimationState {
    Object animate(LottieComposition lottieComposition, int i, int i2, boolean z, float f, LottieClipSpec lottieClipSpec, float f2, boolean z2, LottieCancellationBehavior lottieCancellationBehavior, boolean z3, boolean z4, Continuation continuation);

    @Override // com.airbnb.lottie.compose.LottieAnimationState
    /* synthetic */ LottieClipSpec getClipSpec();

    @Override // com.airbnb.lottie.compose.LottieAnimationState
    /* synthetic */ LottieComposition getComposition();

    @Override // com.airbnb.lottie.compose.LottieAnimationState
    /* synthetic */ int getIteration();

    @Override // com.airbnb.lottie.compose.LottieAnimationState
    /* synthetic */ int getIterations();

    @Override // com.airbnb.lottie.compose.LottieAnimationState
    /* bridge */ /* synthetic */ default long getLastFrameNanos() {
        return super.getLastFrameNanos();
    }

    @Override // com.airbnb.lottie.compose.LottieAnimationState
    /* synthetic */ float getProgress();

    @Override // com.airbnb.lottie.compose.LottieAnimationState
    /* synthetic */ boolean getReverseOnRepeat();

    @Override // com.airbnb.lottie.compose.LottieAnimationState
    /* synthetic */ float getSpeed();

    @Override // com.airbnb.lottie.compose.LottieAnimationState
    /* synthetic */ boolean getUseCompositionFrameRate();

    @Override // com.airbnb.lottie.compose.LottieAnimationState, androidx.compose.runtime.State
    /* synthetic */ Object getValue();

    Object snapTo(LottieComposition lottieComposition, float f, int i, boolean z, Continuation continuation);
}
