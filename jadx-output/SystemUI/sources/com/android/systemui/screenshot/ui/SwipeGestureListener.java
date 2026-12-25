package com.android.systemui.screenshot.ui;

import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import com.android.systemui.screenshot.FloatingWindowUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SwipeGestureListener {
    public static final Companion Companion = new Companion();
    public final DisplayMetrics displayMetrics;
    private final Function0 onCancel;
    private final Function1 onDismiss;
    public long previousTime;
    public float previousX;
    public float startX;
    public final VelocityTracker velocityTracker = VelocityTracker.obtain();
    private final View view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SwipeGestureListener(View view, Function1 function1, Function0 function0) {
        this.view = view;
        this.onDismiss = function1;
        this.onCancel = function0;
        this.displayMetrics = view.getResources().getDisplayMetrics();
    }

    public final boolean onMotionEvent(MotionEvent motionEvent) {
        motionEvent.offsetLocation(this.view.getTranslationX(), 0.0f);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.velocityTracker.addMovement(motionEvent);
            this.startX = motionEvent.getRawX();
            this.previousX = motionEvent.getRawX();
            this.previousTime = motionEvent.getEventTime();
            return false;
        }
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                return false;
            }
            this.velocityTracker.addMovement(motionEvent);
            this.view.setTranslationX(motionEvent.getRawX() - this.startX);
            this.previousX = motionEvent.getRawX();
            this.previousTime = motionEvent.getEventTime();
            return false;
        }
        this.velocityTracker.computeCurrentVelocity(1);
        float xVelocity = this.velocityTracker.getXVelocity();
        this.view.setTranslationX((((motionEvent.getEventTime() - this.previousTime) * xVelocity) + this.previousX) - this.startX);
        if (Math.abs(xVelocity) > FloatingWindowUtil.dpToPx(this.displayMetrics, 0.8f)) {
            this.onDismiss.invoke(Float.valueOf(xVelocity));
            return true;
        }
        if (Math.abs(this.view.getTranslationX()) > FloatingWindowUtil.dpToPx(this.displayMetrics, 80.0f)) {
            this.onDismiss.invoke(Float.valueOf(xVelocity));
            return true;
        }
        this.onCancel.invoke();
        this.velocityTracker.clear();
        return false;
    }
}
