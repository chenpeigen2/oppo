package com.oplus.zoom.zoomstate;

import android.graphics.Rect;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.oplus.zoom.animation.ZoomAnimationInfo;
import com.oplus.zoom.animation.ZoomAnimationUtils;
import com.oplus.zoom.common.ZoomDCSManager;
import com.oplus.zoom.common.ZoomDisplayController;
import com.oplus.zoom.common.ZoomPositionInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomIdleState extends ZoomBaseState {
    public ZoomIdleState(ZoomStateManager zoomStateManager, SyncTransactionQueue syncTransactionQueue) {
        super(zoomStateManager, syncTransactionQueue);
        this.mStateId = 0;
    }

    private void initPositionInfo(ZoomPositionInfo zoomPositionInfo) {
        if (zoomPositionInfo != null) {
            setZoomPositionInfo(zoomPositionInfo);
        } else {
            setZoomPositionInfo(new ZoomPositionInfo(new Rect(0, 0, ZoomDisplayController.getInstance().getScreenWidth(), ZoomDisplayController.getInstance().getScreenHeight()), 1.0f));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.animation.Interpolator] */
    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public ZoomAnimationInfo getZoomWindowAnimInfo() {
        Rect currentScaleRect;
        Rect currentScaleRect2;
        float currentScale;
        float currentScale2;
        long j;
        ZoomAnimationUtils.CubicEaseOutInterpolator cubicEaseOutInterpolator;
        float f;
        new Rect();
        new Rect();
        int i = ZoomAnimationUtils.TRANSIT_ZOOM_UNSET;
        int i2 = this.mTransit;
        if (i2 == 102) {
            currentScaleRect = getCurrentScaleRect();
            currentScaleRect2 = getCurrentScaleRect();
            currentScale = getCurrentScale() * 1.0f;
            currentScale2 = 0.0f;
            j = 300;
            cubicEaseOutInterpolator = new ZoomAnimationUtils.CubicEaseOutInterpolator();
            f = 0.0f;
        } else {
            if (i2 != 202) {
                return null;
            }
            currentScaleRect = getLastState(false).getCurrentScaleRect();
            currentScaleRect2 = getCurrentScaleRect();
            currentScale = getLastState(false).getCurrentScale();
            currentScale2 = getCurrentScale();
            j = 400;
            cubicEaseOutInterpolator = ZoomAnimationUtils.FAST_OUT_SLOW_IN;
            f = 1.0f;
        }
        return new ZoomAnimationInfo.Builder().setType(this.mTransit).setStartScale(currentScale).setFinishScale(currentScale2).setStartRect(currentScaleRect).setFinishRect(currentScaleRect2).setStartAlpha(1.0f).setFinishAlpha(f).setDuration(j).setInterpolator(cubicEaseOutInterpolator).build();
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public boolean isIdleState() {
        return true;
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onDisplayChanged(int i) {
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onEnter(ZoomBaseState zoomBaseState, ZoomPositionInfo zoomPositionInfo, int i, boolean z) {
        this.mLastState = zoomBaseState;
        this.mTransit = i;
        initPositionInfo(zoomPositionInfo);
        this.mZoomStateManager.prepareForZoomExit();
        this.mZoomStateManager.getUiManager().hideAllTipsView();
        super.onEnter(zoomBaseState, zoomPositionInfo, i, z);
        if (getLastState(true).isMiniState()) {
            ZoomDCSManager.getInstance().onExitMiniZoomWindow(this.mZoomStateManager.getZoomTaskInfo().taskId);
        } else if (getLastState(true).isZoomState()) {
            ZoomDCSManager.getInstance().onExitZoomWindow(this.mZoomStateManager.getZoomTaskInfo().taskId);
        }
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onRotateDisplay(boolean z, WindowContainerTransaction windowContainerTransaction) {
    }
}
