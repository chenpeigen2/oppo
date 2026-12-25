package com.android.systemui.util;

import android.animation.ValueAnimator;
import android.view.Choreographer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AsyncAnimJankTracker$Companion$bindAsyncAnimJankTracker$3 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ AsyncAnimJankTracker $tracker;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        AsyncAnimJankTracker asyncAnimJankTracker = this.$tracker;
        if (asyncAnimJankTracker.isAnimRunning) {
            if (!asyncAnimJankTracker.isFirstUpdateFrame) {
                long jNanoTime = System.nanoTime();
                if (jNanoTime >= asyncAnimJankTracker.animStartTime && jNanoTime < asyncAnimJankTracker.animEndTime && jNanoTime - asyncAnimJankTracker.lastAnimUpdateTime >= asyncAnimJankTracker.animJankInterval) {
                    asyncAnimJankTracker.dropFrameCount++;
                }
                asyncAnimJankTracker.lastAnimUpdateTime = System.nanoTime();
                return;
            }
            asyncAnimJankTracker.isFirstUpdateFrame = false;
            asyncAnimJankTracker.lastAnimUpdateTime = System.nanoTime();
            long frameIntervalNanos = Choreographer.getInstance().getFrameIntervalNanos();
            asyncAnimJankTracker.animJankInterval = frameIntervalNanos > 0 ? 4 * frameIntervalNanos : 65000000L;
            long jNanoTime2 = System.nanoTime();
            asyncAnimJankTracker.animStartTime = 40000000 + jNanoTime2;
            long j = asyncAnimJankTracker.animationDuration;
            asyncAnimJankTracker.animEndTime = (jNanoTime2 + (j > 0 ? j * 1000000 : 800L)) - asyncAnimJankTracker.animJankInterval;
        }
    }
}
