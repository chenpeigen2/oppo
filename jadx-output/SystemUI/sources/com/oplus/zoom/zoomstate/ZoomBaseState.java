package com.oplus.zoom.zoomstate;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.oplus.zoom.animation.ZoomAnimationInfo;
import com.oplus.zoom.common.ZoomDisplayController;
import com.oplus.zoom.common.ZoomParameterHelper;
import com.oplus.zoom.common.ZoomPositionInfo;
import com.oplus.zoom.pointerhandler.ZoomBasePointerHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ZoomBaseState {
    protected int mCropY;
    protected ZoomBaseState mLastState;
    protected ZoomBasePointerHandler mPointerHandler;
    protected ZoomPositionInfo mPositionInfoRestoreForZoom;
    protected int mStateId;
    protected boolean mStateOn;
    protected SyncTransactionQueue mSyncQueue;
    protected ZoomStateManager mZoomStateManager;
    protected final String TAG = "ZoomStateManager-".concat(getClass().getSimpleName());
    protected ZoomPositionInfo mPositionInfo = new ZoomPositionInfo();
    protected ZoomPositionInfo mPositionInfoBeforeInput = new ZoomPositionInfo();
    protected int mTransit = -1;

    public ZoomBaseState(ZoomStateManager zoomStateManager, SyncTransactionQueue syncTransactionQueue) {
        this.mZoomStateManager = zoomStateManager;
        this.mSyncQueue = syncTransactionQueue;
    }

    private boolean isOutScreen() {
        return this.mZoomStateManager.getCurrentPosition().x >= ZoomDisplayController.getInstance().getScreenWidth();
    }

    public ZoomPositionInfo getAdjustedPosition(ZoomPositionInfo zoomPositionInfo) {
        return zoomPositionInfo;
    }

    public Context getContext() {
        return this.mZoomStateManager.getContext();
    }

    public int getCropY() {
        return this.mCropY;
    }

    public Rect getCurrentBound() {
        return this.mZoomStateManager.getCurrentBound();
    }

    public float getCurrentScale() {
        return this.mPositionInfo.getScale();
    }

    public Rect getCurrentScaleRect() {
        return this.mPositionInfo.getScaleRect();
    }

    public Rect getFrame() {
        Rect currentScaleRect = getCurrentScaleRect();
        return new Rect(currentScaleRect.left, currentScaleRect.top, currentScaleRect.right, currentScaleRect.bottom - this.mCropY);
    }

    public ZoomBaseState getLastState(boolean z) {
        ZoomBaseState zoomBaseState = this.mLastState;
        return (zoomBaseState != null && zoomBaseState.isScaleState() && z) ? this.mLastState.mLastState : this.mLastState;
    }

    public SurfaceControl getLeash() {
        return this.mZoomStateManager.getRootLeash();
    }

    public ZoomPositionInfo getPositionInfoBeforeInput() {
        return this.mPositionInfoBeforeInput;
    }

    public ZoomPositionInfo getPositionInfoRestoreForZoom() {
        return this.mPositionInfoRestoreForZoom;
    }

    public int getStateId() {
        return this.mStateId;
    }

    public ZoomPositionInfo getZoomPositionInfo() {
        return new ZoomPositionInfo(this.mPositionInfo);
    }

    public ZoomStateManager getZoomStateManager() {
        return this.mZoomStateManager;
    }

    public ZoomAnimationInfo getZoomWindowAnimInfo() {
        return null;
    }

    public boolean isFloatState() {
        return false;
    }

    public boolean isIdleState() {
        return false;
    }

    public boolean isLandScape() {
        return this.mZoomStateManager.isLandScape();
    }

    public boolean isMiniState() {
        return false;
    }

    public boolean isScaleState() {
        return false;
    }

    public boolean isStateOn() {
        return this.mStateOn;
    }

    public boolean isZoomState() {
        return false;
    }

    public void onDisplayChanged(int i) {
    }

    public void onEnter(ZoomBaseState zoomBaseState, ZoomPositionInfo zoomPositionInfo, int i, boolean z) {
        this.mStateOn = true;
    }

    public void onExit(ZoomBaseState zoomBaseState) {
        this.mStateOn = false;
    }

    public void onFocusChanged(boolean z) {
    }

    public void onGlobalDragChanged(int i) {
    }

    public void onImePositionChanged(boolean z, int i, boolean z2) {
    }

    public boolean onInputEvent(MotionEvent motionEvent, int i) {
        return true;
    }

    public void onOrientationChanged() {
    }

    public void onRecentHomeClicked() {
    }

    public void onRotateDisplay(boolean z, WindowContainerTransaction windowContainerTransaction) {
        Rect defaultZoomBound = ZoomParameterHelper.getInstance().getDefaultZoomBound(isLandScape(), z);
        this.mZoomStateManager.setCurrentBound(defaultZoomBound);
        windowContainerTransaction.setBounds(this.mZoomStateManager.getRootTaskInfo().token, defaultZoomBound);
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        if (!this.mZoomStateManager.getChildVisible() || isOutScreen()) {
            updateSurfacePosition();
            this.mZoomStateManager.updateSurfaceBounds(defaultZoomBound);
        }
        if (this.mZoomStateManager.isWaitForFixRotationEnd()) {
            transaction.setAlpha(getLeash(), 1.0f);
            windowContainerTransaction.setBoundsChangeTransaction(this.mZoomStateManager.getRootTaskInfo().token, transaction);
        }
    }

    public void setCropY(int i) {
        this.mCropY = i;
    }

    public void setPositionInfoBeforeInput(ZoomPositionInfo zoomPositionInfo) {
        this.mPositionInfoBeforeInput = zoomPositionInfo;
    }

    public void setPositionInfoRestoreForZoom(ZoomPositionInfo zoomPositionInfo) {
        this.mPositionInfoRestoreForZoom = zoomPositionInfo;
    }

    public void setZoomPositionInfo(ZoomPositionInfo zoomPositionInfo) {
        this.mPositionInfo.setZoomPositionInfo(zoomPositionInfo);
    }

    public void updateSurfacePosition() {
        this.mZoomStateManager.updateSurfacePosition();
    }

    public void updateSurfacePosition(SurfaceControl.Transaction transaction) {
        this.mZoomStateManager.updateSurfacePosition(transaction);
    }
}
