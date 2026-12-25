package com.android.systemui.util.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.os.Trace;
import android.util.Log;
import androidx.core.animation.Animator;
import com.android.app.tracing.TraceUtilsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ScreenOffAnimationGuardListener implements Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener, Animator.AnimatorUpdateListener {
    public boolean animationDuringScreenOffReported;
    private Exception animationStartedStackTrace;
    public int framesRenderedWhileScreenIsOff;
    private final Function0 isDisplayOffPredicate;

    public ScreenOffAnimationGuardListener(Function0 function0) {
        this.isDisplayOffPredicate = function0;
    }

    public final void captureAnimationStackTrace() {
        String str = Trace.isTagEnabled(4096L) ? "captureAnimationStackTrace" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            this.animationStartedStackTrace = new AnimationDuringScreenOffException("Animation running during screen off.");
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final void checkAndReportAnimationDuringScreenOff() {
        if (this.animationDuringScreenOffReported || !((Boolean) this.isDisplayOffPredicate.invoke()).booleanValue()) {
            return;
        }
        int i = this.framesRenderedWhileScreenIsOff + 1;
        this.framesRenderedWhileScreenIsOff = i;
        if (i < 2) {
            return;
        }
        String str = Trace.isTagEnabled(4096L) ? "reportAnimationDuringScreenOff" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            Log.wtf("AnimationGuard", "View animator running during screen off.", this.animationStartedStackTrace);
            this.animationDuringScreenOffReported = true;
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final boolean getAnimationDuringScreenOffReported() {
        return this.animationDuringScreenOffReported;
    }

    public final Exception getAnimationStartedStackTrace() {
        return this.animationStartedStackTrace;
    }

    public final int getFRAMES_WHEN_SCREEN_OFF_LIMIT() {
        return 2;
    }

    public final int getFramesRenderedWhileScreenIsOff() {
        return this.framesRenderedWhileScreenIsOff;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(android.animation.Animator animator) {
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public void onAnimationCancel(androidx.core.animation.Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(android.animation.Animator animator) {
        this.animationStartedStackTrace = null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(android.animation.Animator animator) {
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public void onAnimationRepeat(androidx.core.animation.Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(android.animation.Animator animator) {
        captureAnimationStackTrace();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        checkAndReportAnimationDuringScreenOff();
    }

    public final void setAnimationDuringScreenOffReported(boolean z) {
        this.animationDuringScreenOffReported = z;
    }

    public final void setAnimationStartedStackTrace(Exception exc) {
        this.animationStartedStackTrace = exc;
    }

    public final void setFramesRenderedWhileScreenIsOff(int i) {
        this.framesRenderedWhileScreenIsOff = i;
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public void onAnimationEnd(androidx.core.animation.Animator animator) {
        this.animationStartedStackTrace = null;
    }

    @Override // androidx.core.animation.Animator.AnimatorListener
    public void onAnimationStart(androidx.core.animation.Animator animator) {
        captureAnimationStackTrace();
    }

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public void onAnimationUpdate(androidx.core.animation.Animator animator) {
        checkAndReportAnimationDuringScreenOff();
    }
}
