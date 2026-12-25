package com.android.systemui.accessibility;

import android.annotation.NonNull;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MagnificationGestureDetector {
    public final MotionAccumulator mAccumulator;
    public final MagnificationGestureDetector$$ExternalSyntheticLambda0 mCancelTapGestureRunnable;
    public boolean mDetectSingleTap = true;
    public boolean mDraggingDetected = false;
    public final Handler mHandler;
    public final OnGestureListener mOnGestureListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MotionAccumulator {
        public PointF mAccumulatedDelta;
        public PointF mLastLocation;
        public int mTouchSlopSquare;

        @NonNull
        public Point getAndConsumeDelta() {
            Point point = new Point(getDeltaX(), getDeltaY());
            this.mAccumulatedDelta.offset(-point.x, -point.y);
            return point;
        }

        public int getDeltaX() {
            return (int) this.mAccumulatedDelta.x;
        }

        public int getDeltaY() {
            return (int) this.mAccumulatedDelta.y;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface OnGestureListener {
        boolean onDrag(View view, int i, int i2);

        boolean onFinish();

        void onSingleTap(View view);

        void onStart();
    }

    public MagnificationGestureDetector(Context context, Handler handler, OnGestureListener onGestureListener) {
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        MotionAccumulator motionAccumulator = new MotionAccumulator();
        motionAccumulator.mAccumulatedDelta = new PointF(Float.NaN, Float.NaN);
        motionAccumulator.mLastLocation = new PointF(Float.NaN, Float.NaN);
        motionAccumulator.mTouchSlopSquare = scaledTouchSlop * scaledTouchSlop;
        VarHandle.storeStoreFence();
        this.mAccumulator = motionAccumulator;
        this.mHandler = handler;
        this.mOnGestureListener = onGestureListener;
        MagnificationGestureDetector$$ExternalSyntheticLambda0 magnificationGestureDetector$$ExternalSyntheticLambda0 = new MagnificationGestureDetector$$ExternalSyntheticLambda0();
        magnificationGestureDetector$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCancelTapGestureRunnable = magnificationGestureDetector$$ExternalSyntheticLambda0;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        float rawX;
        float rawY;
        MotionAccumulator motionAccumulator = this.mAccumulator;
        motionAccumulator.getClass();
        int actionMasked = motionEvent.getActionMasked();
        float historicalAxisValue = 0.0f;
        if (actionMasked == 0) {
            motionAccumulator.mAccumulatedDelta.set(0.0f, 0.0f);
            motionAccumulator.mLastLocation.set(motionEvent.getRawX(), motionEvent.getRawY());
        } else if (actionMasked == 1 || actionMasked == 2) {
            if ((motionEvent.getSource() & 8194) == 8194) {
                float historicalAxisValue2 = 0.0f;
                for (int i = 0; i < motionEvent.getHistorySize(); i++) {
                    historicalAxisValue += motionEvent.getHistoricalAxisValue(27, i);
                    historicalAxisValue2 += motionEvent.getHistoricalAxisValue(28, i);
                }
                rawX = motionEvent.getAxisValue(27) + historicalAxisValue;
                rawY = motionEvent.getAxisValue(28) + historicalAxisValue2;
            } else {
                rawX = motionEvent.getRawX() - motionAccumulator.mLastLocation.x;
                rawY = motionEvent.getRawY() - motionAccumulator.mLastLocation.y;
            }
            motionAccumulator.mAccumulatedDelta.offset(rawX, rawY);
            motionAccumulator.mLastLocation.set(motionEvent.getRawX(), motionEvent.getRawY());
        }
        int actionMasked2 = motionEvent.getActionMasked();
        MagnificationGestureDetector$$ExternalSyntheticLambda0 magnificationGestureDetector$$ExternalSyntheticLambda0 = this.mCancelTapGestureRunnable;
        Handler handler = this.mHandler;
        OnGestureListener onGestureListener = this.mOnGestureListener;
        if (actionMasked2 == 0) {
            handler.postAtTime(magnificationGestureDetector$$ExternalSyntheticLambda0, motionEvent.getDownTime() + ViewConfiguration.getLongPressTimeout());
            onGestureListener.onStart();
            return true;
        }
        if (actionMasked2 != 1) {
            if (actionMasked2 == 2) {
                stopSingleTapDetectionIfNeeded();
                if (this.mDraggingDetected) {
                    Point andConsumeDelta = motionAccumulator.getAndConsumeDelta();
                    return onGestureListener.onDrag(view, andConsumeDelta.x, andConsumeDelta.y);
                }
            } else if (actionMasked2 != 3) {
                if (actionMasked2 == 5) {
                    handler.removeCallbacks(magnificationGestureDetector$$ExternalSyntheticLambda0);
                    this.mDetectSingleTap = false;
                    return false;
                }
            }
            return false;
        }
        stopSingleTapDetectionIfNeeded();
        if (this.mDetectSingleTap) {
            onGestureListener.onSingleTap(view);
            z = true;
        }
        boolean zOnFinish = z | onGestureListener.onFinish();
        PointF pointF = motionAccumulator.mAccumulatedDelta;
        pointF.x = Float.NaN;
        pointF.y = Float.NaN;
        PointF pointF2 = motionAccumulator.mLastLocation;
        pointF2.x = Float.NaN;
        pointF2.y = Float.NaN;
        handler.removeCallbacks(magnificationGestureDetector$$ExternalSyntheticLambda0);
        this.mDetectSingleTap = true;
        this.mDraggingDetected = false;
        return zOnFinish;
        z = false;
        boolean zOnFinish2 = z | onGestureListener.onFinish();
        PointF pointF3 = motionAccumulator.mAccumulatedDelta;
        pointF3.x = Float.NaN;
        pointF3.y = Float.NaN;
        PointF pointF22 = motionAccumulator.mLastLocation;
        pointF22.x = Float.NaN;
        pointF22.y = Float.NaN;
        handler.removeCallbacks(magnificationGestureDetector$$ExternalSyntheticLambda0);
        this.mDetectSingleTap = true;
        this.mDraggingDetected = false;
        return zOnFinish2;
    }

    public final void stopSingleTapDetectionIfNeeded() {
        if (this.mDraggingDetected) {
            return;
        }
        MotionAccumulator motionAccumulator = this.mAccumulator;
        if (Float.isNaN(motionAccumulator.mAccumulatedDelta.x) || Float.isNaN(motionAccumulator.mAccumulatedDelta.y)) {
            return;
        }
        PointF pointF = motionAccumulator.mAccumulatedDelta;
        float f = pointF.x;
        float f2 = pointF.y;
        if ((f2 * f2) + (f * f) > motionAccumulator.mTouchSlopSquare) {
            this.mDraggingDetected = true;
            this.mHandler.removeCallbacks(this.mCancelTapGestureRunnable);
            this.mDetectSingleTap = false;
        }
    }
}
