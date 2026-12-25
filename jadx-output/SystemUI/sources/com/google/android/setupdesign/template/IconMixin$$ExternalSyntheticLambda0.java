package com.google.android.setupdesign.template;

import android.os.Trace;
import com.airbnb.lottie.LottieAnimationView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class IconMixin$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ IconMixin f$0;

    @Override // java.lang.Runnable
    public final void run() {
        LottieAnimationView lottieAnimationView = this.f$0.lottieView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setProgress(0.0f);
            Trace.beginSection("IconMixin#playAnimation");
            try {
                lottieAnimationView.playAnimation();
            } finally {
                Trace.endSection();
            }
        }
    }
}
