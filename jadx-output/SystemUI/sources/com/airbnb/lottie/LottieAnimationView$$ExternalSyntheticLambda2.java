package com.airbnb.lottie;

import android.content.Context;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LottieAnimationView$$ExternalSyntheticLambda2 implements Callable {
    public /* synthetic */ LottieAnimationView f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        LottieAnimationView lottieAnimationView = this.f$0;
        int i = this.f$1;
        if (!lottieAnimationView.cacheComposition) {
            return LottieCompositionFactory.fromRawResSync(lottieAnimationView.getContext(), i, null);
        }
        Context context = lottieAnimationView.getContext();
        return LottieCompositionFactory.fromRawResSync(context, i, LottieCompositionFactory.rawResCacheKey(i, context));
    }
}
