package com.oplus.systemui.subdisplay.biometrics.ui.binder;

import com.airbnb.lottie.LottieAnimationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusSubCredentialContinueViewBinder$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Runnable f$0;
    public /* synthetic */ LottieAnimationView f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Runnable runnable = this.f$0;
        LottieAnimationView lottieAnimationView = this.f$1;
        if (runnable != null) {
            runnable.run();
        }
        OplusSubCredentialContinueViewBinder.INSTANCE.getClass();
        if (lottieAnimationView != null && !lottieAnimationView.isAnimating()) {
            lottieAnimationView.playAnimation();
        }
        return Unit.INSTANCE;
    }
}
