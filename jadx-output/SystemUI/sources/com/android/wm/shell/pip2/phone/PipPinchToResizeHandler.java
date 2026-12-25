package com.android.wm.shell.pip2.phone;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.MotionEvent;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipPinchResizingAlgorithm;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PipPinchToResizeHandler {
    private final PhonePipMenuController mPhonePipMenuController;
    private final PipBoundsState mPipBoundsState;
    private final PipInteractionHandler mPipInteractionHandler;
    private final PipResizeGestureHandler mPipResizeGestureHandler;
    private final PipScheduler mPipScheduler;
    private int mFirstIndex = -1;
    private int mSecondIndex = -1;
    private final PipPinchResizingAlgorithm mPinchResizingAlgorithm = new PipPinchResizingAlgorithm();

    public PipPinchToResizeHandler(PipResizeGestureHandler pipResizeGestureHandler, PipBoundsState pipBoundsState, PhonePipMenuController phonePipMenuController, PipScheduler pipScheduler, PipInteractionHandler pipInteractionHandler) {
        this.mPipResizeGestureHandler = pipResizeGestureHandler;
        this.mPipBoundsState = pipBoundsState;
        this.mPhonePipMenuController = phonePipMenuController;
        this.mPipScheduler = pipScheduler;
        this.mPipInteractionHandler = pipInteractionHandler;
    }

    private float distanceBetween(PointF pointF, PointF pointF2) {
        return (float) Math.hypot(pointF2.x - pointF.x, pointF2.y - pointF.y);
    }

    @VisibleForTesting
    public void onPinchResize(MotionEvent motionEvent, PointF pointF, PointF pointF2, Rect rect, PointF pointF3, PointF pointF4, Rect rect2, float f, Point point, Point point2) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            this.mFirstIndex = -1;
            this.mSecondIndex = -1;
            this.mPipResizeGestureHandler.setAllowGesture(false);
            this.mPipResizeGestureHandler.finishResize();
            this.mPipInteractionHandler.end();
        }
        if (motionEvent.getPointerCount() != 2) {
            return;
        }
        Rect bounds = this.mPipBoundsState.getBounds();
        if (actionMasked == 5 && this.mFirstIndex == -1 && this.mSecondIndex == -1 && bounds.contains((int) motionEvent.getRawX(0), (int) motionEvent.getRawY(0)) && bounds.contains((int) motionEvent.getRawX(1), (int) motionEvent.getRawY(1))) {
            this.mPipResizeGestureHandler.setAllowGesture(true);
            this.mFirstIndex = 0;
            this.mSecondIndex = 1;
            pointF.set(motionEvent.getRawX(0), motionEvent.getRawY(this.mFirstIndex));
            pointF2.set(motionEvent.getRawX(this.mSecondIndex), motionEvent.getRawY(this.mSecondIndex));
            rect.set(bounds);
            pointF3.set(pointF);
            pointF4.set(pointF4);
            rect2.set(rect);
            this.mPipResizeGestureHandler.startHighPerfSession();
            this.mPipInteractionHandler.begin(this.mPipScheduler.getPipLeash(), 5);
        }
        if (actionMasked != 2 || (i = this.mFirstIndex) == -1 || this.mSecondIndex == -1) {
            return;
        }
        float rawX = motionEvent.getRawX(i);
        float rawY = motionEvent.getRawY(this.mFirstIndex);
        float rawX2 = motionEvent.getRawX(this.mSecondIndex);
        float rawY2 = motionEvent.getRawY(this.mSecondIndex);
        pointF3.set(rawX, rawY);
        pointF4.set(rawX2, rawY2);
        if (!this.mPipResizeGestureHandler.getThresholdCrossed() && (distanceBetween(pointF2, pointF4) > f || distanceBetween(pointF, pointF3) > f)) {
            this.mPipResizeGestureHandler.pilferPointers();
            this.mPipResizeGestureHandler.setThresholdCrossed(true);
            pointF.set(pointF3);
            pointF2.set(pointF4);
            if (this.mPhonePipMenuController.isMenuVisible()) {
                this.mPhonePipMenuController.hideMenu();
            }
        }
        if (this.mPipResizeGestureHandler.getThresholdCrossed()) {
            float fCalculateBoundsAndAngle = this.mPinchResizingAlgorithm.calculateBoundsAndAngle(pointF, pointF2, pointF3, pointF4, point, point2, rect, rect2);
            this.mPipResizeGestureHandler.setAngle(fCalculateBoundsAndAngle);
            this.mPipScheduler.scheduleUserResizePip(rect2, fCalculateBoundsAndAngle);
            this.mPipBoundsState.setHasUserResizedPip(true);
        }
    }
}
