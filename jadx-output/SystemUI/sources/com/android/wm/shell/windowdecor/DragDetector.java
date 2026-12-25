package com.android.wm.shell.windowdecor;

import android.annotation.NonNull;
import android.graphics.PointF;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class DragDetector {
    private static final String TAG = "DragDetector";
    private boolean mDidHoldForMinDuration;
    private boolean mDidStrayBeforeFullHold;
    private final MotionEventHandler mEventHandler;
    private final long mHoldToDragMinDurationMs;
    private MotionEvent mInterceptedDown;
    private boolean mIsDragEvent;
    private boolean mResultOfDownAction;
    private int mTouchSlop;
    private final SparseBooleanArray mDeviceIdsWithOngoingGestures = new SparseBooleanArray(2);
    private final PointF mInputDownPoint = new PointF();
    private int mDragPointerId = -1;
    private int mInterceptingViewId = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MotionEventHandler {
        boolean handleMotionEvent(View view, MotionEvent motionEvent);
    }

    public DragDetector(@NonNull MotionEventHandler motionEventHandler, long j, int i) {
        resetState();
        this.mEventHandler = motionEventHandler;
        this.mHoldToDragMinDurationMs = j;
        this.mTouchSlop = i;
    }

    private static MotionEvent getSinglePointerEvent(MotionEvent motionEvent, int i) {
        return motionEvent.getPointerCount() > 1 ? motionEvent.split(1 << i) : motionEvent;
    }

    private void resetState() {
        this.mIsDragEvent = false;
        this.mInputDownPoint.set(0.0f, 0.0f);
        this.mDragPointerId = -1;
        this.mResultOfDownAction = false;
        this.mDidStrayBeforeFullHold = false;
        this.mDidHoldForMinDuration = false;
        this.mInterceptedDown = null;
        this.mInterceptingViewId = -1;
    }

    private void updateDragState(MotionEvent motionEvent, int i) {
        boolean z = false;
        boolean z2 = (motionEvent.getSource() & 4098) == 4098;
        boolean z3 = Math.hypot((double) (motionEvent.getRawX(i) - this.mInputDownPoint.x), (double) (motionEvent.getRawY(i) - this.mInputDownPoint.y)) > ((double) this.mTouchSlop);
        if (!z2 || this.mHoldToDragMinDurationMs <= 0) {
            this.mDidHoldForMinDuration = true;
        } else {
            float eventTime = motionEvent.getEventTime() - motionEvent.getDownTime();
            if (z3 && eventTime < this.mHoldToDragMinDurationMs) {
                this.mDidStrayBeforeFullHold = true;
            }
            if (!this.mDidStrayBeforeFullHold && eventTime >= this.mHoldToDragMinDurationMs) {
                this.mDidHoldForMinDuration = true;
            }
        }
        if (this.mDidHoldForMinDuration && z3) {
            z = true;
        }
        this.mIsDragEvent = z;
    }

    private void updateStateForDown(MotionEvent motionEvent) {
        this.mDragPointerId = motionEvent.getPointerId(0);
        this.mInputDownPoint.set(motionEvent.getRawX(0), motionEvent.getRawY(0));
    }

    public boolean onInterceptTouchEvent(ViewGroup viewGroup, MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        if (motionEvent.isSynthesizedTouchpadGesture()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            updateStateForDown(motionEvent);
            this.mInterceptedDown = motionEvent.copy();
            return false;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int i = this.mDragPointerId;
                if (i == -1) {
                    return false;
                }
                int iFindPointerIndex = motionEvent.findPointerIndex(i);
                if (iFindPointerIndex == -1) {
                    Log.w(TAG, "Invalid pointer index on intercepting ACTION_MOVE. Drag pointer id: " + this.mDragPointerId);
                    return false;
                }
                if (!this.mIsDragEvent) {
                    updateDragState(motionEvent, iFindPointerIndex);
                }
                if (this.mIsDragEvent && (motionEvent2 = this.mInterceptedDown) != null) {
                    this.mResultOfDownAction = this.mEventHandler.handleMotionEvent(viewGroup, motionEvent2);
                    this.mInterceptedDown = null;
                    this.mInterceptingViewId = viewGroup.getId();
                }
                return this.mIsDragEvent;
            }
            if (actionMasked != 3) {
                if (actionMasked != 6) {
                    return this.mIsDragEvent;
                }
                int i2 = this.mDragPointerId;
                if (i2 == -1 || i2 != motionEvent.getPointerId(motionEvent.getActionIndex())) {
                    return false;
                }
                this.mDragPointerId = -1;
                return false;
            }
        }
        boolean z = this.mIsDragEvent;
        resetState();
        return z;
    }

    public boolean onMotionEvent(View view, MotionEvent motionEvent) {
        if (motionEvent.isSynthesizedTouchpadGesture()) {
            return false;
        }
        int i = this.mInterceptingViewId;
        if (i != -1 && (view == null || i != view.getId())) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            updateStateForDown(motionEvent);
            boolean zHandleMotionEvent = this.mEventHandler.handleMotionEvent(view, motionEvent);
            this.mResultOfDownAction = zHandleMotionEvent;
            return zHandleMotionEvent;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int i2 = this.mDragPointerId;
                if (i2 == -1) {
                    return this.mResultOfDownAction;
                }
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                if (iFindPointerIndex != -1) {
                    if (!this.mIsDragEvent) {
                        updateDragState(motionEvent, iFindPointerIndex);
                    }
                    return !this.mIsDragEvent ? this.mResultOfDownAction : this.mEventHandler.handleMotionEvent(view, getSinglePointerEvent(motionEvent, this.mDragPointerId));
                }
                Log.w(TAG, "Invalid pointer index on ACTION_MOVE. Drag pointer id: " + this.mDragPointerId);
                return this.mResultOfDownAction;
            }
            if (actionMasked != 3) {
                if (actionMasked != 6) {
                    return (actionMasked == 7 || actionMasked == 9 || actionMasked == 10) ? this.mEventHandler.handleMotionEvent(view, getSinglePointerEvent(motionEvent, this.mDragPointerId)) : this.mResultOfDownAction;
                }
                int i3 = this.mDragPointerId;
                if (i3 != -1 && i3 == motionEvent.getPointerId(motionEvent.getActionIndex())) {
                    int i4 = this.mDragPointerId;
                    this.mDragPointerId = -1;
                    return this.mEventHandler.handleMotionEvent(view, getSinglePointerEvent(motionEvent, i4));
                }
                return this.mResultOfDownAction;
            }
        }
        int i5 = this.mDragPointerId;
        resetState();
        return i5 == -1 ? this.mResultOfDownAction : this.mEventHandler.handleMotionEvent(view, getSinglePointerEvent(motionEvent, i5));
    }

    public void setTouchSlop(int i) {
        this.mTouchSlop = i;
    }

    public boolean onMotionEvent(MotionEvent motionEvent) {
        return onMotionEvent(null, motionEvent);
    }
}
