package com.oplus.zoom.zoomstate;

import android.view.MotionEvent;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.oplus.zoom.common.ZoomDCSManager;
import com.oplus.zoom.common.ZoomPositionInfo;
import com.oplus.zoom.pointerhandler.ZoomBasePointerHandler;
import com.oplus.zoom.pointerhandler.ZoomScalePointerHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomScaleState extends ZoomBaseState {
    private ZoomBasePointerHandler mPointerHandler;

    public ZoomScaleState(ZoomStateManager zoomStateManager, SyncTransactionQueue syncTransactionQueue) {
        super(zoomStateManager, syncTransactionQueue);
        this.mPointerHandler = new ZoomScalePointerHandler(this);
        this.mStateId = 4;
    }

    private void initPositionInfo(ZoomPositionInfo zoomPositionInfo) {
        if (zoomPositionInfo != null) {
            setZoomPositionInfo(zoomPositionInfo);
        }
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public boolean isScaleState() {
        return true;
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onEnter(ZoomBaseState zoomBaseState, ZoomPositionInfo zoomPositionInfo, int i, boolean z) {
        this.mLastState = zoomBaseState;
        this.mTransit = i;
        initPositionInfo(zoomPositionInfo);
        this.mZoomStateManager.notifyZoomDecorChange(5);
        super.onEnter(zoomBaseState, zoomPositionInfo, i, z);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onExit(ZoomBaseState zoomBaseState) {
        this.mPositionInfoBeforeInput = null;
        this.mPointerHandler.clearState();
        this.mZoomStateManager.notifyZoomDecorChange(6);
        this.mZoomStateManager.notifyZoomDecorChange(8);
        super.onExit(zoomBaseState);
        ZoomDCSManager.getInstance().onZoomScaleChange(this.mZoomStateManager.getZoomTaskInfo().taskId, getLastState(true).getCurrentScale(), getCurrentScale());
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public boolean onInputEvent(MotionEvent motionEvent, int i) {
        return this.mPointerHandler.onInputEvent(motionEvent, i);
    }
}
