package com.airbnb.lottie;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LottieAnimationView$$ExternalSyntheticLambda0 implements Callable {
    public /* synthetic */ LottieAnimationView f$0;
    public /* synthetic */ String f$1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        LottieAnimationView lottieAnimationView = this.f$0;
        String str = this.f$1;
        if (!lottieAnimationView.cacheComposition) {
            return LottieCompositionFactory.fromAssetSync(lottieAnimationView.getContext(), str, null);
        }
        Context context = lottieAnimationView.getContext();
        Map map = LottieCompositionFactory.taskCache;
        return LottieCompositionFactory.fromAssetSync(context, str, "asset_" + str);
    }
}
