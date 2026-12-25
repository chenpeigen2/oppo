package com.android.systemui.animation.back;

import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.animation.Interpolator;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.dynamicanimation.animation.FlingAnimation;
import com.android.internal.dynamicanimation.animation.FloatValueHolder;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class FlingOnBackAnimationCallback implements OnBackAnimationCallback {
    private FlingAnimation backInvokedFlingAnim;
    private final DynamicAnimation.OnAnimationEndListener backInvokedFlingEndListener;
    private final DynamicAnimation.OnAnimationUpdateListener backInvokedFlingUpdateListener;
    private Long downTime;
    private BackEvent lastBackEvent;
    private final Interpolator progressInterpolator;
    public final VelocityTracker velocityTracker = VelocityTracker.obtain();

    public FlingOnBackAnimationCallback(Interpolator interpolator) {
        this.progressInterpolator = interpolator;
        FlingOnBackAnimationCallback$backInvokedFlingUpdateListener$1 flingOnBackAnimationCallback$backInvokedFlingUpdateListener$1 = new FlingOnBackAnimationCallback$backInvokedFlingUpdateListener$1();
        flingOnBackAnimationCallback$backInvokedFlingUpdateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.backInvokedFlingUpdateListener = flingOnBackAnimationCallback$backInvokedFlingUpdateListener$1;
        FlingOnBackAnimationCallback$backInvokedFlingEndListener$1 flingOnBackAnimationCallback$backInvokedFlingEndListener$1 = new FlingOnBackAnimationCallback$backInvokedFlingEndListener$1();
        flingOnBackAnimationCallback$backInvokedFlingEndListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.backInvokedFlingEndListener = flingOnBackAnimationCallback$backInvokedFlingEndListener$1;
    }

    public final Interpolator getProgressInterpolator() {
        return this.progressInterpolator;
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackCancelled() {
        onBackCancelledCompat();
        reset();
    }

    public abstract void onBackCancelledCompat();

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        if (this.lastBackEvent == null) {
            onBackInvokedCompat();
            reset();
            return;
        }
        this.velocityTracker.computeCurrentVelocity(1000);
        FlingAnimation flingAnimation = new FlingAnimation(new FloatValueHolder());
        BackEvent backEvent = this.lastBackEvent;
        FlingAnimation maxValue = flingAnimation.setStartValue((backEvent != null ? backEvent.getProgress() : 0.0f) * 100.0f).setFriction(6.0f).setStartVelocity(this.velocityTracker.getXVelocity()).setMinValue(0.0f).setMaxValue(100.0f);
        maxValue.addUpdateListener(this.backInvokedFlingUpdateListener);
        maxValue.addEndListener(this.backInvokedFlingEndListener);
        maxValue.start();
        maxValue.doAnimationFrame(Choreographer.getInstance().getLastFrameTimeNanos() / 1000000);
        this.backInvokedFlingAnim = maxValue;
    }

    public abstract void onBackInvokedCompat();

    @Override // android.window.OnBackAnimationCallback
    public final void onBackProgressed(BackEvent backEvent) {
        float interpolation = this.progressInterpolator.getInterpolation(backEvent.getProgress());
        Long l = this.downTime;
        if (l != null) {
            this.velocityTracker.addMovement(MotionEvent.obtain(l.longValue(), backEvent.getFrameTimeMillis(), 2, interpolation * 100.0f, 0.0f, 0));
        }
        BackEvent backEvent2 = new BackEvent(backEvent.getTouchX(), backEvent.getTouchY(), interpolation, backEvent.getSwipeEdge(), backEvent.getFrameTimeMillis());
        onBackProgressedCompat(backEvent2);
        this.lastBackEvent = backEvent2;
    }

    public abstract void onBackProgressedCompat(BackEvent backEvent);

    @Override // android.window.OnBackAnimationCallback
    public final void onBackStarted(BackEvent backEvent) {
        if (this.backInvokedFlingAnim != null) {
            onBackInvokedCompat();
        }
        reset();
        this.downTime = Long.valueOf(backEvent.getFrameTimeMillis());
        onBackStartedCompat(backEvent);
    }

    public abstract void onBackStartedCompat(BackEvent backEvent);

    public final void reset() {
        this.velocityTracker.clear();
        FlingAnimation flingAnimation = this.backInvokedFlingAnim;
        if (flingAnimation != null) {
            flingAnimation.removeEndListener(this.backInvokedFlingEndListener);
        }
        FlingAnimation flingAnimation2 = this.backInvokedFlingAnim;
        if (flingAnimation2 != null) {
            flingAnimation2.removeUpdateListener(this.backInvokedFlingUpdateListener);
        }
        this.lastBackEvent = null;
        this.backInvokedFlingAnim = null;
        this.downTime = null;
    }
}
