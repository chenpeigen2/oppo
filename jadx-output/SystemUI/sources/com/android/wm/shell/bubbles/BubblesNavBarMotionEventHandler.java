package com.android.wm.shell.bubbles;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubblesNavBarMotionEventHandler {
    private static final String TAG = "Bubbles";
    private static final int VELOCITY_UNITS = 1000;
    private boolean mInterceptingTouches;
    private final MotionEventListener mMotionEventListener;
    private final Runnable mOnInterceptTouch;
    private final BubblePositioner mPositioner;
    private final PointF mTouchDown = new PointF();
    private final int mTouchSlop;
    private boolean mTrackingTouches;
    private VelocityTracker mVelocityTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MotionEventListener {
        void onCancel();

        void onDown(float f, float f2);

        void onMove(float f, float f2);

        void onUp(float f, float f2);
    }

    public BubblesNavBarMotionEventHandler(Context context, BubblePositioner bubblePositioner, Runnable runnable, MotionEventListener motionEventListener) {
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.mPositioner = bubblePositioner;
        this.mOnInterceptTouch = runnable;
        this.mMotionEventListener = motionEventListener;
    }

    private void finishTracking() {
        this.mTouchDown.set(0.0f, 0.0f);
        this.mTrackingTouches = false;
        this.mInterceptingTouches = false;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private VelocityTracker getVelocityTracker() {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        return this.mVelocityTracker;
    }

    private boolean isInGestureRegion(MotionEvent motionEvent) {
        if (!this.mPositioner.getNavBarGestureZone().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        BubbleLog.d("BubblesNavBarMotionEventHandler.isInGestureRegion() handling touch x=%d y=%d navBarGestureZone=%s", Integer.valueOf((int) motionEvent.getX()), Integer.valueOf((int) motionEvent.getY()), this.mPositioner.getNavBarGestureZone());
        return true;
    }

    public boolean onMotionEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX() - this.mTouchDown.x;
        float y = motionEvent.getY() - this.mTouchDown.y;
        int action = motionEvent.getAction();
        if (action == 0) {
            if (!isInGestureRegion(motionEvent)) {
                return false;
            }
            this.mTouchDown.set(motionEvent.getX(), motionEvent.getY());
            this.mMotionEventListener.onDown(motionEvent.getX(), motionEvent.getY());
            this.mTrackingTouches = true;
            return true;
        }
        if (action == 1) {
            if (!this.mTrackingTouches) {
                return false;
            }
            if (this.mInterceptingTouches) {
                getVelocityTracker().computeCurrentVelocity(1000);
                this.mMotionEventListener.onUp(getVelocityTracker().getXVelocity(), getVelocityTracker().getYVelocity());
            }
            finishTracking();
            return true;
        }
        if (action != 2) {
            if (action != 3 || !this.mTrackingTouches) {
                return false;
            }
            this.mMotionEventListener.onCancel();
            finishTracking();
            return true;
        }
        if (!this.mTrackingTouches) {
            return false;
        }
        if (!this.mInterceptingTouches && Math.hypot(x, y) > this.mTouchSlop) {
            this.mInterceptingTouches = true;
            this.mOnInterceptTouch.run();
        }
        if (this.mInterceptingTouches) {
            getVelocityTracker().addMovement(motionEvent);
            this.mMotionEventListener.onMove(x, y);
        }
        return true;
    }
}
