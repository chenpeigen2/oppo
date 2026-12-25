package com.oplus.zoom.pointerhandler;

import android.view.MotionEvent;
import com.android.wm.shell.common.ShellExecutor;
import com.oplus.zoom.common.LogD;
import com.oplus.zoom.zoomstate.ZoomBaseState;
import com.oplus.zoom.zoomstate.ZoomMiniState;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomMiniPointerHandler extends ZoomBasePointerHandler {
    private static final int BASIC_UNIT = 1000;
    private static final float GESTURE_CLOSE_COEFFICIENT = 1.732f;
    private static final float VELOCITY_MIN_CLOSE = 8000.0f;
    private boolean mFlingMini;
    private long mLastMotionTime;
    private int mLastMotionX;
    private int mLastMotionY;

    public ZoomMiniPointerHandler(ZoomBaseState zoomBaseState) {
        super(zoomBaseState);
        this.mZoomPhysicalDragManager = this.mState.getZoomStateManager().getPhysicalDragManager();
    }

    private void captureMotion(MotionEvent motionEvent) {
        this.mLastMotionX = (int) motionEvent.getRawX();
        this.mLastMotionY = (int) motionEvent.getRawY();
        this.mLastMotionTime = motionEvent.getEventTime();
    }

    private void initStateIfNeed() {
        this.mFlingMini = false;
        this.mMoveToEdge = false;
        this.mMoveEnd = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDoubleTap$1() {
        this.mState.getZoomStateManager().fullZoom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSingleTap$0() {
        if (this.mState.isMiniState()) {
            ((ZoomMiniState) this.mState).removeTipsRunnable();
        }
        this.mState.getZoomStateManager().getUiManager().hideAllTipsView();
        this.mState.getZoomStateManager().switchState(1, this.mState.getPositionInfoRestoreForZoom(), 201, false);
    }

    @Override // com.oplus.zoom.pointerhandler.ZoomBasePointerHandler
    public void clearState() {
        this.mZoomDecorPointerHelper.unRegisterInputListener(this);
    }

    @Override // com.oplus.zoom.pointerhandler.ZoomDecorPointerHelper.InputHandler
    public void onDoubleTap(MotionEvent motionEvent, int i) {
        LogD.d(LogD.TAG_POINT_HANDLER, "double tap mini");
        ShellExecutor mainExecutor = this.mState.getZoomStateManager().getMainExecutor();
        ZoomMiniPointerHandler$$ExternalSyntheticLambda0 zoomMiniPointerHandler$$ExternalSyntheticLambda0 = new ZoomMiniPointerHandler$$ExternalSyntheticLambda0(1);
        zoomMiniPointerHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        mainExecutor.execute(zoomMiniPointerHandler$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    @Override // com.oplus.zoom.pointerhandler.ZoomBasePointerHandler, com.oplus.zoom.pointerhandler.ZoomDecorPointerHelper.InputHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInputEvent(android.view.MotionEvent r5, int r6) {
        /*
            r4 = this;
            int r6 = r5.getActionMasked()
            float r0 = r5.getRawX()
            int r0 = (int) r0
            float r1 = r5.getRawY()
            int r1 = (int) r1
            r2 = 1
            if (r6 == 0) goto L44
            if (r6 == r2) goto L2a
            r3 = 2
            if (r6 == r3) goto L1a
            r3 = 3
            if (r6 == r3) goto L2a
            goto L6e
        L1a:
            r5.getEventTime()
            r4.captureMotion(r5)
            com.oplus.zoom.pointerhandler.ZoomPhysicalDragManager r6 = r4.mZoomPhysicalDragManager
            r6.onDrag(r5)
            r5 = 0
            r4.performHapticFeedbackIfNeed(r0, r1, r5, r2)
            goto L6e
        L2a:
            r4.mMoveEnd = r2
            r4.floatOrExitZoomIfNeed(r0, r1)
            com.oplus.zoom.pointerhandler.ZoomPhysicalDragManager r6 = r4.mZoomPhysicalDragManager
            com.oplus.zoom.zoomstate.ZoomBaseState r0 = r4.mState
            android.graphics.Rect r0 = r0.getFrame()
            r6.endDrag(r5, r0, r2)
            com.oplus.zoom.zoomstate.ZoomBaseState r4 = r4.mState
            com.oplus.zoom.zoomstate.ZoomStateManager r4 = r4.getZoomStateManager()
            r4.notifyZoomStateChanged()
            goto L6e
        L44:
            r4.captureMotion(r5)
            com.oplus.zoom.pointerhandler.ZoomDecorPointerHelper r6 = r4.mZoomDecorPointerHelper
            r6.registerInputListener(r4)
            r4.initStateIfNeed()
            com.oplus.zoom.pointerhandler.ZoomPhysicalDragManager r6 = r4.mZoomPhysicalDragManager
            com.oplus.zoom.zoomstate.ZoomBaseState r0 = r4.mState
            android.graphics.Rect r0 = r0.getFrame()
            r6.initPhysicsWorld(r4, r0, r2)
            com.oplus.zoom.pointerhandler.ZoomPhysicalDragManager r6 = r4.mZoomPhysicalDragManager
            com.oplus.zoom.zoomstate.ZoomBaseState r0 = r4.mState
            android.graphics.Rect r0 = r0.getFrame()
            r6.beginDrag(r5, r0)
            com.oplus.zoom.zoomstate.ZoomBaseState r4 = r4.mState
            com.oplus.zoom.common.ZoomPositionInfo r5 = r4.getZoomPositionInfo()
            r4.setPositionInfoBeforeInput(r5)
        L6e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.zoom.pointerhandler.ZoomMiniPointerHandler.onInputEvent(android.view.MotionEvent, int):boolean");
    }

    @Override // com.oplus.zoom.pointerhandler.ZoomBasePointerHandler, com.oplus.zoom.pointerhandler.ZoomPhysicalDragManager.PhysicalAnimatorObserver
    public void onMoving(float f, float f2) {
        if (this.mState.getZoomStateManager().isAnimating() || !this.mState.isStateOn()) {
            LogD.w(LogD.TAG_POINT_HANDLER, "zoom is animating, stopPhysicsAnimation");
            this.mZoomPhysicalDragManager.stopPhysicsAnimation();
            this.mState.getZoomStateManager().notifyZoomDecorChange(10);
            return;
        }
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = (int) (i + this.mZoomPhysicalDragManager.getHookPosition().mX);
        int i4 = (int) (i2 + this.mZoomPhysicalDragManager.getHookPosition().mY);
        calculateAndUpdateSurface(i, i2);
        if (this.mMoveEnd) {
            performHapticFeedbackIfNeed(i3, i4, true, true);
            floatOrExitZoomIfNeed(i3, i4);
        }
        this.mState.getZoomStateManager().getUiManager().hideAllTipsView();
    }

    @Override // com.oplus.zoom.pointerhandler.ZoomDecorPointerHelper.InputHandler
    public void onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, int i) {
        this.mFlingMini = true;
    }

    @Override // com.oplus.zoom.pointerhandler.ZoomDecorPointerHelper.InputHandler
    public void onSingleTap(MotionEvent motionEvent, int i) {
        if (this.mFlingMini) {
            LogD.d(LogD.TAG_POINT_HANDLER, "single tap mini mFlingMini = true");
            return;
        }
        LogD.d(LogD.TAG_POINT_HANDLER, "single tap mini");
        ShellExecutor mainExecutor = this.mState.getZoomStateManager().getMainExecutor();
        ZoomMiniPointerHandler$$ExternalSyntheticLambda0 zoomMiniPointerHandler$$ExternalSyntheticLambda0 = new ZoomMiniPointerHandler$$ExternalSyntheticLambda0(0);
        zoomMiniPointerHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        mainExecutor.execute(zoomMiniPointerHandler$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.zoom.pointerhandler.ZoomBasePointerHandler, com.oplus.zoom.pointerhandler.ZoomPhysicalDragManager.PhysicalAnimatorObserver
    public void onSteady(float f, float f2) {
        calibrationPosition((int) f, (int) f2, true);
        this.mState.getZoomStateManager().notifyZoomStateChanged();
    }
}
