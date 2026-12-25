package com.android.systemui.util;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.os.Looper;
import android.os.Process;
import android.os.Trace;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AsyncAnimJankTracker$Companion$bindAsyncAnimJankTracker$$inlined$addListener$default$1 implements Animator.AnimatorListener {
    public /* synthetic */ ValueAnimator $this_bindAsyncAnimJankTracker$inlined;
    public /* synthetic */ AsyncAnimJankTracker $tracker$inlined;
    public /* synthetic */ AsyncAnimJankTracker $tracker$inlined$1;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.$tracker$inlined.onAnimationEnd();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        AsyncAnimJankTracker asyncAnimJankTracker = this.$tracker$inlined$1;
        long duration = this.$this_bindAsyncAnimJankTracker$inlined.getDuration();
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            Path$$ExternalSyntheticBUOutline0.m$1("Animator should be not started on the main thread");
            return;
        }
        if (asyncAnimJankTracker.isAnimRunning) {
            return;
        }
        asyncAnimJankTracker.isFirstUpdateFrame = true;
        asyncAnimJankTracker.dropFrameCount = 0;
        asyncAnimJankTracker.animProcessPid = 0;
        asyncAnimJankTracker.animThreadTid = 0;
        asyncAnimJankTracker.animationDuration = 0L;
        asyncAnimJankTracker.lastAnimStartTime = 0L;
        asyncAnimJankTracker.lastAnimUpdateTime = 0L;
        asyncAnimJankTracker.animStartTime = 0L;
        asyncAnimJankTracker.animEndTime = 0L;
        asyncAnimJankTracker.animJankInterval = 0L;
        asyncAnimJankTracker.isAnimRunning = true;
        asyncAnimJankTracker.animProcessPid = Process.myPid();
        asyncAnimJankTracker.animThreadTid = Process.myTid();
        asyncAnimJankTracker.animationDuration = duration;
        asyncAnimJankTracker.lastAnimStartTime = System.currentTimeMillis();
        if (Trace.isTagEnabled(8L)) {
            Trace.asyncTraceBegin(8L, asyncAnimJankTracker.trackName(), 1);
        }
    }
}
