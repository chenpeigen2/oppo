package com.android.systemui.animation;

import android.util.Log;
import com.android.systemui.animation.TransitionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusActivityTransitionAnimatorExImpl$checkIfNeedPauseAnimator$timeoutRunnable$1 implements Runnable {
    public /* synthetic */ TransitionAnimator.Animation $animation;
    public /* synthetic */ OplusActivityTransitionAnimatorExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.zoomAnimationTimeout = true;
        TransitionAnimator.Animation animation = this.$animation;
        if (animation != null && animation.isRunning() && this.$animation.isPause()) {
            Log.w("OplusActivityTransitionAnimatorEx", "Wait window ready timeout, resume zoom animation");
            this.$animation.resume();
        }
    }
}
