package com.oplus.zoom.zoomstate;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.oplus.zoom.animation.ZoomAnimationInfo;
import com.oplus.zoom.animation.ZoomAnimationUtils;
import com.oplus.zoom.common.LogD;
import com.oplus.zoom.common.ZoomDCSManager;
import com.oplus.zoom.common.ZoomDisplayController;
import com.oplus.zoom.common.ZoomParameterHelper;
import com.oplus.zoom.common.ZoomPositionInfo;
import com.oplus.zoom.pointerhandler.ZoomMiniPointerHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomMiniState extends ZoomBaseState {
    private static final int SHOW_TIPS_DELAY = 600;
    private boolean mIsNeedShowGestureTips;
    private final ShellExecutor mMainExecutor;
    private ZoomPositionInfo mPositionInfoRestoreForScale;
    Runnable tipsRunnable;

    public ZoomMiniState(ZoomStateManager zoomStateManager, SyncTransactionQueue syncTransactionQueue, ShellExecutor shellExecutor) {
        super(zoomStateManager, syncTransactionQueue);
        this.tipsRunnable = new Runnable() { // from class: com.oplus.zoom.zoomstate.ZoomMiniState.1
            @Override // java.lang.Runnable
            public void run() {
                ZoomMiniState.this.mZoomStateManager.getUiManager().showTipsOnZoomWindowShow(ZoomMiniState.this.getZoomPositionInfo(), true, ZoomMiniState.this.mIsNeedShowGestureTips);
            }
        };
        this.mPointerHandler = new ZoomMiniPointerHandler(this);
        this.mStateId = 2;
        this.mMainExecutor = shellExecutor;
    }

    private void initPositionInfo(ZoomPositionInfo zoomPositionInfo) {
        if (zoomPositionInfo != null) {
            setZoomPositionInfo(getAdjustedPosition(zoomPositionInfo));
        } else {
            setZoomPositionInfo(ZoomParameterHelper.getInstance().getDefaultMiniPositionInfo(this.mZoomStateManager.isLandScape()));
        }
    }

    private boolean isOutScreen(Rect rect) {
        return rect.right <= 0 || rect.left >= ZoomDisplayController.getInstance().getScreenWidth() || rect.bottom <= 0 || rect.top >= ZoomDisplayController.getInstance().getScreenHeight();
    }

    private void storePositionInfoForScaleIfNeed(ZoomBaseState zoomBaseState, ZoomPositionInfo zoomPositionInfo, int i) {
        if (zoomBaseState.isScaleState() && zoomBaseState.getLastState(true).isMiniState() && i == 200) {
            this.mPositionInfoRestoreForScale = zoomPositionInfo;
        }
    }

    private void storePositionInfoForZoomIfNeed(ZoomBaseState zoomBaseState) {
        if (zoomBaseState.isZoomState()) {
            setPositionInfoRestoreForZoom(zoomBaseState.getZoomPositionInfo());
        } else if (zoomBaseState.isScaleState()) {
            ZoomBaseState lastState = zoomBaseState.getLastState(true);
            if (lastState.isZoomState()) {
                setPositionInfoRestoreForZoom(lastState.getZoomPositionInfo());
            }
        }
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public ZoomPositionInfo getAdjustedPosition(ZoomPositionInfo zoomPositionInfo) {
        if (zoomPositionInfo.getScale() == 0.0f || zoomPositionInfo.getScaleRect().isEmpty() || isOutScreen(zoomPositionInfo.getScaleRect())) {
            LogD.d(this.TAG, "getAdjustedPosition position is null, use default");
            return ZoomParameterHelper.getInstance().getDefaultZoomPositionInfo(this.mZoomStateManager.isLandScape());
        }
        Rect scaleRect = zoomPositionInfo.getScaleRect();
        float scale = zoomPositionInfo.getScale();
        Rect rect = new Rect(scaleRect);
        int screenWidth = ZoomDisplayController.getInstance().getScreenWidth();
        int screenHeight = ZoomDisplayController.getInstance().getScreenHeight();
        int iWidth = scaleRect.width();
        int iHeight = scaleRect.height();
        int leftRightLimitInMini = ZoomParameterHelper.getInstance().getLeftRightLimitInMini();
        int topBottomLimitInMini = ZoomParameterHelper.getInstance().getTopBottomLimitInMini();
        int i = scaleRect.left;
        if (i >= leftRightLimitInMini) {
            int i2 = scaleRect.right;
            int i3 = screenWidth - leftRightLimitInMini;
            int i4 = scaleRect.top;
            if (i2 <= i3) {
                int i5 = i - leftRightLimitInMini;
                int i6 = i3 - i2;
                int i7 = i4 - topBottomLimitInMini;
                int i8 = screenHeight - topBottomLimitInMini;
                int iMin = Math.min(Math.min(i5, i6), Math.min(i7, i8 - scaleRect.bottom));
                if (iMin == i5) {
                    rect.left = leftRightLimitInMini;
                    rect.right = leftRightLimitInMini + iWidth;
                } else if (iMin == i7) {
                    rect.top = topBottomLimitInMini;
                    rect.bottom = topBottomLimitInMini + iHeight;
                } else if (iMin == i6) {
                    rect.right = i3;
                    rect.left = i3 - iWidth;
                } else {
                    rect.bottom = i8;
                    rect.top = i8 - iHeight;
                }
            } else if (i4 < topBottomLimitInMini) {
                rect.right = i3;
                rect.top = topBottomLimitInMini;
                rect.left = i3 - iWidth;
                rect.bottom = topBottomLimitInMini + iHeight;
            } else {
                int i9 = screenHeight - topBottomLimitInMini;
                if (scaleRect.bottom > i9) {
                    rect.right = i3;
                    rect.bottom = i9;
                    rect.left = i3 - iWidth;
                    rect.top = i9 - iHeight;
                } else {
                    rect.right = i3;
                    rect.left = i3 - iWidth;
                }
            }
        } else if (scaleRect.top < topBottomLimitInMini) {
            rect.left = leftRightLimitInMini;
            rect.top = topBottomLimitInMini;
            rect.right = leftRightLimitInMini + iWidth;
            rect.bottom = topBottomLimitInMini + iHeight;
        } else {
            int i10 = screenHeight - topBottomLimitInMini;
            if (scaleRect.bottom > i10) {
                rect.left = leftRightLimitInMini;
                rect.bottom = i10;
                rect.right = leftRightLimitInMini + iWidth;
                rect.top = i10 - iHeight;
            } else {
                rect.left = leftRightLimitInMini;
                rect.right = leftRightLimitInMini + iWidth;
            }
        }
        LogD.d(this.TAG, "getAdjustedPosition newPos = " + rect + ", newScale = " + scale);
        return new ZoomPositionInfo(rect, scale);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public ZoomAnimationInfo getZoomWindowAnimInfo() {
        float currentScale;
        float currentScale2;
        Rect rect;
        Rect rect2;
        float f;
        Rect scaleRect;
        int i = this.mTransit;
        if (i != 101) {
            if (i != 103) {
                if (i == 200) {
                    Rect currentScaleRect = getCurrentScaleRect();
                    scaleRect = this.mPositionInfoRestoreForScale.getScaleRect();
                    if (scaleRect.equals(currentScaleRect)) {
                        return null;
                    }
                    currentScale2 = getCurrentScale();
                    rect = currentScaleRect;
                    currentScale = this.mPositionInfoRestoreForScale.getScale();
                } else {
                    if (i != 201) {
                        return null;
                    }
                    scaleRect = getLastState(false).getCurrentScaleRect();
                    Rect currentScaleRect2 = getCurrentScaleRect();
                    currentScale = getLastState(false).getCurrentScale();
                    currentScale2 = getCurrentScale();
                    rect = currentScaleRect2;
                }
                rect2 = scaleRect;
            } else {
                Rect currentScaleRect3 = getCurrentScaleRect();
                Rect floatHandleRegion = this.mZoomStateManager.getUiManager().getFloatHandleRegion(currentScaleRect3, 0.5f);
                currentScale2 = getCurrentScale();
                rect = currentScaleRect3;
                rect2 = floatHandleRegion;
                currentScale = 0.5f * getCurrentScale();
            }
            f = 1.0f;
        } else {
            Rect currentScaleRect4 = getCurrentScaleRect();
            Rect currentScaleRect5 = getCurrentScaleRect();
            currentScale = 0.0f;
            currentScale2 = getCurrentScale();
            rect = currentScaleRect5;
            rect2 = currentScaleRect4;
            f = 0.0f;
        }
        return new ZoomAnimationInfo.Builder().setType(this.mTransit).setStartScale(currentScale).setFinishScale(currentScale2).setStartRect(rect2).setFinishRect(rect).setStartAlpha(f).setFinishAlpha(1.0f).setDuration(300L).setInterpolator(new ZoomAnimationUtils.CubicEaseOutInterpolator()).build();
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public boolean isMiniState() {
        return true;
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onDisplayChanged(int i) {
        setZoomPositionInfo(getAdjustedPosition(((i & 1) != 0 || this.mZoomStateManager.isLandScape()) ? ZoomParameterHelper.getInstance().getDefaultMiniPositionInfo(this.mZoomStateManager.isLandScape()) : this.mZoomStateManager.getZoomDisplaySwitchHelper().getZoomPositionWhenDisplayChanged(getZoomPositionInfo(), this.mZoomStateManager.getCurrentBound())));
        setPositionInfoRestoreForZoom(null);
        super.onDisplayChanged(i);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onEnter(ZoomBaseState zoomBaseState, ZoomPositionInfo zoomPositionInfo, int i, boolean z) {
        this.mLastState = zoomBaseState;
        this.mTransit = i;
        storePositionInfoForScaleIfNeed(zoomBaseState, zoomPositionInfo, i);
        initPositionInfo(zoomPositionInfo);
        storePositionInfoForZoomIfNeed(zoomBaseState);
        this.mZoomStateManager.notifyZoomDecorChange(1);
        this.mIsNeedShowGestureTips = z;
        this.mMainExecutor.executeDelayed(this.tipsRunnable, 600L);
        super.onEnter(zoomBaseState, zoomPositionInfo, i, z);
        LogD.d("ZoomDCSManager", "last state : " + this.mZoomStateManager.stateToString(getLastState(true).getStateId()));
        if (getLastState(true).isZoomState() && getLastState(false).isScaleState()) {
            ZoomDCSManager.getInstance().onExitZoomWindow(this.mZoomStateManager.getZoomTaskInfo().taskId);
        }
        if (getLastState(true).isMiniState()) {
            return;
        }
        ZoomDCSManager.getInstance().onStartMiniZoomWindow(this.mZoomStateManager.getZoomTaskInfo().taskId);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onExit(ZoomBaseState zoomBaseState) {
        setPositionInfoRestoreForZoom(null);
        this.mPointerHandler.clearState();
        super.onExit(zoomBaseState);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public boolean onInputEvent(MotionEvent motionEvent, int i) {
        return this.mPointerHandler.onInputEvent(motionEvent, i);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onOrientationChanged() {
        ZoomPositionInfo defaultMiniPositionInfo = ZoomParameterHelper.getInstance().getDefaultMiniPositionInfo(this.mZoomStateManager.isLandScape());
        ZoomPositionInfo zoomPositionInfo = getZoomPositionInfo();
        Rect scaleRect = defaultMiniPositionInfo.getScaleRect();
        Rect scaleRect2 = zoomPositionInfo.getScaleRect();
        scaleRect.offsetTo(scaleRect2.left, scaleRect2.top);
        defaultMiniPositionInfo.setScaleRect(scaleRect);
        setZoomPositionInfo(getAdjustedPosition(defaultMiniPositionInfo));
        setPositionInfoRestoreForZoom(null);
        getZoomStateManager().getUiManager().hideAllTipsView();
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onRotateDisplay(boolean z, WindowContainerTransaction windowContainerTransaction) {
        setZoomPositionInfo(ZoomParameterHelper.getInstance().getDefaultMiniPositionInfo(this.mZoomStateManager.isLandScape(), z));
        setPositionInfoRestoreForZoom(null);
        getZoomStateManager().getUiManager().hideAllTipsView();
        if (this.mMainExecutor.hasCallback(this.tipsRunnable)) {
            this.mMainExecutor.removeCallbacks(this.tipsRunnable);
        }
        super.onRotateDisplay(z, windowContainerTransaction);
    }

    public void removeTipsRunnable() {
        Runnable runnable;
        ShellExecutor shellExecutor = this.mMainExecutor;
        if (shellExecutor == null || (runnable = this.tipsRunnable) == null || !shellExecutor.hasCallback(runnable)) {
            return;
        }
        this.mMainExecutor.removeCallbacks(this.tipsRunnable);
    }
}
