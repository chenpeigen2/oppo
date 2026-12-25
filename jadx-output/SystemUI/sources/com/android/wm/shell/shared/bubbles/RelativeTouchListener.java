package com.android.wm.shell.shared.bubbles;

import android.graphics.PointF;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class RelativeTouchListener implements View.OnTouchListener {
    private boolean movedEnough;
    private boolean performedLongClick;
    private PointF touchDown;
    private final PointF viewPositionOnTouchDown = new PointF();
    private final VelocityTracker velocityTracker = VelocityTracker.obtain();
    private int touchSlop = -1;

    private final void addMovement(MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        this.velocityTracker.addMovement(motionEvent);
        motionEvent.offsetLocation(-rawX, -rawY);
    }

    public void onCancel(View view, MotionEvent motionEvent, float f, float f2) {
    }

    public abstract boolean onDown(View view, MotionEvent motionEvent);

    public abstract void onMove(View view, MotionEvent motionEvent, float f, float f2, float f3, float f4);

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(final View view, MotionEvent motionEvent) {
        addMovement(motionEvent);
        PointF pointF = this.touchDown;
        float rawX = pointF != null ? motionEvent.getRawX() - pointF.x : 0.0f;
        PointF pointF2 = this.touchDown;
        float rawY = pointF2 != null ? motionEvent.getRawY() - pointF2.y : 0.0f;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        if (this.touchDown == null) {
                            return false;
                        }
                        Handler handler = view.getHandler();
                        if (handler != null) {
                            handler.removeCallbacksAndMessages(null);
                        }
                        this.velocityTracker.clear();
                        this.movedEnough = false;
                        this.touchDown = null;
                        PointF pointF3 = this.viewPositionOnTouchDown;
                        onCancel(view, motionEvent, pointF3.x, pointF3.y);
                    }
                } else {
                    if (this.touchDown == null) {
                        return false;
                    }
                    if (!this.movedEnough && ((float) Math.hypot(rawX, rawY)) > this.touchSlop && !this.performedLongClick) {
                        this.movedEnough = true;
                        Handler handler2 = view.getHandler();
                        if (handler2 != null) {
                            handler2.removeCallbacksAndMessages(null);
                        }
                    }
                    if (this.movedEnough) {
                        PointF pointF4 = this.viewPositionOnTouchDown;
                        onMove(view, motionEvent, pointF4.x, pointF4.y, rawX, rawY);
                    }
                }
            } else {
                if (this.touchDown == null) {
                    return false;
                }
                if (this.movedEnough) {
                    this.velocityTracker.computeCurrentVelocity(1000);
                    PointF pointF5 = this.viewPositionOnTouchDown;
                    onUp(view, motionEvent, pointF5.x, pointF5.y, rawX, rawY, this.velocityTracker.getXVelocity(), this.velocityTracker.getYVelocity());
                } else if (this.performedLongClick) {
                    Handler handler3 = view.getHandler();
                    if (handler3 != null) {
                        handler3.removeCallbacksAndMessages(null);
                    }
                } else {
                    view.performClick();
                }
                this.velocityTracker.clear();
                this.movedEnough = false;
                this.touchDown = null;
            }
        } else {
            if (!onDown(view, motionEvent)) {
                return false;
            }
            this.touchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.touchDown = new PointF(motionEvent.getRawX(), motionEvent.getRawY());
            this.viewPositionOnTouchDown.set(view.getTranslationX(), view.getTranslationY());
            this.performedLongClick = false;
            Handler handler4 = view.getHandler();
            if (handler4 != null) {
                handler4.postDelayed(new Runnable() { // from class: com.android.wm.shell.shared.bubbles.RelativeTouchListener.onTouch.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (view.isLongClickable()) {
                            this.performedLongClick = view.performLongClick();
                        }
                    }
                }, ViewConfiguration.getLongPressTimeout());
            }
        }
        return true;
    }

    public abstract void onUp(View view, MotionEvent motionEvent, float f, float f2, float f3, float f4, float f5, float f6);
}
