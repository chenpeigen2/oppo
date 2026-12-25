package com.android.systemui.animation;

import android.util.Log;
import com.android.systemui.animation.ActivityTransitionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusActivityTransitionAnimatorExImpl$onAnimationStartForZoomWithOutWindowReadyRunner$runnable$1 implements Runnable {
    public /* synthetic */ ActivityTransitionAnimator.LegacyAnimationDelegate $delegate;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$delegate == null) {
            Log.i("OplusActivityTransitionAnimatorEx", "onAnimationStartForZoomWidthOutWindow called after completion");
        } else {
            Log.i("OplusActivityTransitionAnimatorEx", "onAnimationStartForZoomWidthOutWindow begin");
            this.$delegate.onAnimationStartForZoomWithOutWindowReadyDelegate$vendor__oplus__packages__apps__systemui__animation__android_common__PlatformAnimationLib();
        }
    }
}
