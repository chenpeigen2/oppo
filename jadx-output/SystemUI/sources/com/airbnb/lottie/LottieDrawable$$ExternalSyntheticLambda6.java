package com.airbnb.lottie;

import com.airbnb.lottie.model.layer.CompositionLayer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LottieDrawable$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ LottieDrawable f$0;

    @Override // java.lang.Runnable
    public final void run() {
        LottieDrawable lottieDrawable = this.f$0;
        CompositionLayer compositionLayer = lottieDrawable.compositionLayer;
        if (compositionLayer == null) {
            return;
        }
        try {
            lottieDrawable.setProgressDrawLock.acquire();
            compositionLayer.setProgress(lottieDrawable.animator.getAnimatedValueAbsolute());
        } catch (InterruptedException unused) {
        } catch (Throwable th) {
            lottieDrawable.setProgressDrawLock.release();
            throw th;
        }
        lottieDrawable.setProgressDrawLock.release();
    }
}
