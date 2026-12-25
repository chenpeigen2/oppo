package com.oplus.keyguard.security;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SecurityButtonTouchListener implements View.OnTouchListener {
    public static final Companion Companion = new Companion();
    private Handler mHandler;
    public boolean mIsTouchDown;
    private final OnRepeatListener mRepeatListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface OnRepeatListener {
    }

    public SecurityButtonTouchListener(OnRepeatListener onRepeatListener) {
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Handler handler;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mIsTouchDown = true;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            viewPropertyAnimatorAnimate.cancel();
            viewPropertyAnimatorAnimate.alpha(0.3f);
            viewPropertyAnimatorAnimate.setInterpolator(new LinearInterpolator());
            viewPropertyAnimatorAnimate.setDuration(66L);
            if (this.mIsTouchDown && (handler = this.mHandler) != null) {
                handler.sendEmptyMessageDelayed(1, 400L);
            }
        } else if (action == 1 || action == 3) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view.animate();
            viewPropertyAnimatorAnimate2.cancel();
            viewPropertyAnimatorAnimate2.alpha(1.0f);
            viewPropertyAnimatorAnimate2.setInterpolator(new LinearInterpolator());
            viewPropertyAnimatorAnimate2.setDuration(150L);
            this.mIsTouchDown = false;
            return false;
        }
        return false;
    }
}
