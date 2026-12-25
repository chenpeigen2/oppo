package com.oplus.zoom.zoomstate;

import android.graphics.Rect;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.oplus.zoom.animation.ZoomAnimationInfo;
import com.oplus.zoom.animation.ZoomAnimationUtils;
import com.oplus.zoom.common.LogD;
import com.oplus.zoom.common.ZoomDCSManager;
import com.oplus.zoom.common.ZoomDisplayController;
import com.oplus.zoom.common.ZoomParameterHelper;
import com.oplus.zoom.common.ZoomPositionInfo;
import com.oplus.zoom.feature.ZoomGlobalDragAnimController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomSuperMiniState extends ZoomBaseState {
    private final ZoomGlobalDragAnimController mGlobalDragAnimController;

    public ZoomSuperMiniState(ZoomStateManager zoomStateManager, SyncTransactionQueue syncTransactionQueue) {
        super(zoomStateManager, syncTransactionQueue);
        this.mGlobalDragAnimController = new ZoomGlobalDragAnimController(zoomStateManager.getContext(), this);
        this.mStateId = 5;
    }

    private void initPositionInfo(ZoomPositionInfo zoomPositionInfo) {
        if (zoomPositionInfo != null) {
            setZoomPositionInfo(getAdjustedPosition(zoomPositionInfo));
        } else {
            setZoomPositionInfo(ZoomParameterHelper.getInstance().getDefaultSuperMiniPositionInfo(this.mZoomStateManager.isLandScape()));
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
        if (zoomPositionInfo.getScale() == 0.0f || zoomPositionInfo.getScaleRect().isEmpty()) {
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
        int leftRightLimitInSuperMini = ZoomParameterHelper.getInstance().getLeftRightLimitInSuperMini();
        int topBottomLimitInSuperMini = ZoomParameterHelper.getInstance().getTopBottomLimitInSuperMini();
        LogD.d(this.TAG, "getAdjustedPosition position oriPos = " + scaleRect);
        int i = scaleRect.left;
        if (i >= leftRightLimitInSuperMini) {
            int i2 = scaleRect.right;
            int i3 = screenWidth - leftRightLimitInSuperMini;
            int i4 = scaleRect.top;
            if (i2 <= i3) {
                int i5 = i - leftRightLimitInSuperMini;
                int i6 = i3 - i2;
                int i7 = i4 - topBottomLimitInSuperMini;
                int i8 = screenHeight - topBottomLimitInSuperMini;
                int iMin = Math.min(Math.min(i5, i6), Math.min(i7, i8 - scaleRect.bottom));
                if (iMin == i5) {
                    rect.left = leftRightLimitInSuperMini;
                    rect.right = leftRightLimitInSuperMini + iWidth;
                } else if (iMin == i7) {
                    rect.top = topBottomLimitInSuperMini;
                    rect.bottom = topBottomLimitInSuperMini + iHeight;
                } else if (iMin == i6) {
                    rect.right = i3;
                    rect.left = i3 - iWidth;
                } else {
                    rect.bottom = i8;
                    rect.top = i8 - iHeight;
                }
            } else if (i4 < topBottomLimitInSuperMini) {
                rect.right = i3;
                rect.top = topBottomLimitInSuperMini;
                rect.left = i3 - iWidth;
                rect.bottom = topBottomLimitInSuperMini + iHeight;
            } else {
                int i9 = screenHeight - topBottomLimitInSuperMini;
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
        } else if (scaleRect.top < topBottomLimitInSuperMini) {
            rect.left = leftRightLimitInSuperMini;
            rect.top = topBottomLimitInSuperMini;
            rect.right = leftRightLimitInSuperMini + iWidth;
            rect.bottom = topBottomLimitInSuperMini + iHeight;
        } else {
            int i10 = screenHeight - topBottomLimitInSuperMini;
            if (scaleRect.bottom > i10) {
                rect.left = leftRightLimitInSuperMini;
                rect.bottom = i10;
                rect.right = leftRightLimitInSuperMini + iWidth;
                rect.top = i10 - iHeight;
            } else {
                rect.left = leftRightLimitInSuperMini;
                rect.right = leftRightLimitInSuperMini + iWidth;
            }
        }
        return new ZoomPositionInfo(rect, scale);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public ZoomAnimationInfo getZoomWindowAnimInfo() {
        if (this.mTransit != 201) {
            return null;
        }
        Rect currentScaleRect = getLastState(false).getCurrentScaleRect();
        Rect currentScaleRect2 = getCurrentScaleRect();
        float currentScale = getLastState(false).getCurrentScale();
        float currentScale2 = getCurrentScale();
        LogD.d(this.TAG, "ZoomSuperMiniState getZoomWindowAnimInfo endRect = " + currentScaleRect2 + ", endScale = " + currentScale2);
        return new ZoomAnimationInfo.Builder().setType(this.mTransit).setStartScale(currentScale).setFinishScale(currentScale2).setStartRect(currentScaleRect).setFinishRect(currentScaleRect2).setStartAlpha(1.0f).setFinishAlpha(1.0f).setDuration(300L).setInterpolator(new ZoomAnimationUtils.CubicEaseOutInterpolator()).build();
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public boolean isMiniState() {
        return false;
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
        initPositionInfo(zoomPositionInfo);
        storePositionInfoForZoomIfNeed(zoomBaseState);
        this.mZoomStateManager.notifyZoomDecorChange(11);
        super.onEnter(zoomBaseState, zoomPositionInfo, i, z);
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
        super.onExit(zoomBaseState);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onGlobalDragChanged(int i) {
        this.mGlobalDragAnimController.startZoomAnimWhenGlobalDrag(i);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onOrientationChanged() {
        ZoomPositionInfo defaultSuperMiniPositionInfo = ZoomParameterHelper.getInstance().getDefaultSuperMiniPositionInfo(this.mZoomStateManager.isLandScape());
        ZoomPositionInfo zoomPositionInfo = getZoomPositionInfo();
        Rect scaleRect = defaultSuperMiniPositionInfo.getScaleRect();
        Rect scaleRect2 = zoomPositionInfo.getScaleRect();
        scaleRect.offsetTo(scaleRect2.left, scaleRect2.top);
        defaultSuperMiniPositionInfo.setScaleRect(scaleRect);
        setZoomPositionInfo(getAdjustedPosition(defaultSuperMiniPositionInfo));
        setPositionInfoRestoreForZoom(null);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onRotateDisplay(boolean z, WindowContainerTransaction windowContainerTransaction) {
        setZoomPositionInfo(ZoomParameterHelper.getInstance().getDefaultSuperMiniPositionInfo(this.mZoomStateManager.isLandScape(), z));
        setPositionInfoRestoreForZoom(null);
        super.onRotateDisplay(z, windowContainerTransaction);
    }
}
