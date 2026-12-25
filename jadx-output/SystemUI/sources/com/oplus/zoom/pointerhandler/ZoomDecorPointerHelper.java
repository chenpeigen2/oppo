package com.oplus.zoom.pointerhandler;

import android.view.MotionEvent;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.oplus.zoom.common.LogD;
import com.oplus.zoom.common.ZoomDCSManager;
import com.oplus.zoom.common.ZoomInsetsController;
import com.oplus.zoom.common.ZoomUtil;
import com.oplus.zoom.zoommenu.ZoomDecorManager;
import com.oplus.zoom.zoomstate.ZoomStateManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomDecorPointerHelper {
    protected static final String TAG = "ZoomDecor";
    private int mCurrentMode = 0;
    private int mCurrentState = 0;
    private InputHandler mInputHandler;
    private boolean mIsFlipDevice;
    private boolean mIsFoldDevice;
    private SyncTransactionQueue mSyncQueue;
    private boolean mTouching;
    private ZoomDecorManager mZoomDecorManager;
    private ZoomStateManager mZoomStateManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface InputHandler {
        default void onDoubleTap(MotionEvent motionEvent, int i) {
        }

        boolean onInputEvent(MotionEvent motionEvent, int i);

        default void onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, int i) {
        }

        default void onSingleTap(MotionEvent motionEvent, int i) {
        }
    }

    public ZoomDecorPointerHelper(SyncTransactionQueue syncTransactionQueue, ZoomStateManager zoomStateManager) {
        this.mSyncQueue = syncTransactionQueue;
        this.mZoomStateManager = zoomStateManager;
    }

    private boolean canDragZoom() {
        if (!this.mZoomStateManager.isExiting() && !this.mZoomStateManager.isAnimating()) {
            return true;
        }
        LogD.d("ZoomDecor", "onScaleEvent can not drag when zoom is animating or exiting");
        return false;
    }

    private boolean canScaleZoom() {
        if (ZoomInsetsController.getInstance().isImeVisible()) {
            LogD.d("ZoomDecor", "onScaleEvent can not scale when ime show");
            return false;
        }
        if (!this.mZoomStateManager.isExiting() && !this.mZoomStateManager.isAnimating()) {
            return true;
        }
        LogD.d("ZoomDecor", "onScaleEvent can not scale when zoom is animating or exiting");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDoubleTap$2() {
        this.mZoomStateManager.exitZoom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSingleTapUp$0() {
        this.mZoomStateManager.fullZoom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSingleTapUp$1() {
        this.mZoomStateManager.exitZoom();
    }

    public void init(ZoomDecorManager zoomDecorManager) {
        this.mZoomDecorManager = zoomDecorManager;
        this.mIsFoldDevice = ZoomUtil.isFoldDevice();
        this.mIsFlipDevice = ZoomUtil.isFlipDevice();
    }

    public boolean onDoubleTap(MotionEvent motionEvent, int i) {
        InputHandler inputHandler = this.mInputHandler;
        int i2 = 0;
        if (inputHandler == null) {
            return false;
        }
        LogD.d("ZoomDecor", "onDoubleTap actionFlag = " + i);
        if (i == 1) {
            if (this.mCurrentState == 2 && this.mCurrentMode == 2) {
                ShellExecutor mainExecutor = this.mZoomStateManager.getMainExecutor();
                ZoomDecorPointerHelper$$ExternalSyntheticLambda0 zoomDecorPointerHelper$$ExternalSyntheticLambda0 = new ZoomDecorPointerHelper$$ExternalSyntheticLambda0(i2);
                zoomDecorPointerHelper$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                mainExecutor.execute(zoomDecorPointerHelper$$ExternalSyntheticLambda0);
                ZoomDCSManager.getInstance().onZoomCloseWithType(this.mZoomStateManager.getZoomTaskInfo().taskId, ZoomDCSManager.CLOSE_DOUBLE_TAP_IN_SIMPLE_MODE);
            }
            inputHandler.onDoubleTap(motionEvent, i);
        }
        return true;
    }

    public void onDragEvent(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (canDragZoom()) {
                this.mTouching = true;
                this.mZoomStateManager.requestGainFocus();
                this.mZoomStateManager.onInputEvent(motionEvent, i);
                this.mZoomDecorManager.notifyDecorationChange(9);
                return;
            }
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.mTouching) {
                    this.mZoomStateManager.onInputEvent(motionEvent, i);
                    return;
                }
                return;
            } else if (actionMasked != 3) {
                return;
            }
        }
        if (this.mTouching) {
            this.mZoomStateManager.onInputEvent(motionEvent, i);
            this.mTouching = false;
        }
    }

    public void onScaleEvent(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (canScaleZoom()) {
                this.mTouching = true;
                this.mZoomStateManager.requestGainFocus();
                ZoomStateManager zoomStateManager = this.mZoomStateManager;
                zoomStateManager.switchState(4, zoomStateManager.getZoomPositionInfo(), -1, false);
                this.mZoomStateManager.onInputEvent(motionEvent, i);
                return;
            }
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    if (actionMasked != 5 && actionMasked != 6) {
                        return;
                    }
                }
            }
            if (this.mTouching) {
                this.mZoomStateManager.onInputEvent(motionEvent, i);
                return;
            }
            return;
        }
        if (this.mTouching) {
            this.mZoomStateManager.onInputEvent(motionEvent, i);
            this.mTouching = false;
        }
    }

    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, int i) {
        InputHandler inputHandler = this.mInputHandler;
        if (inputHandler == null) {
            return false;
        }
        if (i == 1) {
            inputHandler.onScroll(motionEvent, motionEvent2, i);
        }
        return true;
    }

    public boolean onSingleTapConfirmed(MotionEvent motionEvent, int i) {
        InputHandler inputHandler = this.mInputHandler;
        if (inputHandler == null) {
            return false;
        }
        LogD.d("ZoomDecor", "onSingleTapConfirmed actionFlag = " + i);
        if (i == 1) {
            if (this.mCurrentState == 2 && this.mCurrentMode == 2) {
                this.mZoomDecorManager.getSimpleModeManager().showSimpleModeControlView(this.mZoomStateManager.getZoomPositionInfo(), this.mZoomStateManager.getContext());
            }
            inputHandler.onSingleTap(motionEvent, i);
        }
        return true;
    }

    public boolean onSingleTapUp(MotionEvent motionEvent, int i) {
        LogD.d("ZoomDecor", "onSingleTapUp actionFlag = " + i);
        int i2 = 1;
        int i3 = 2;
        if (i == 2) {
            ShellExecutor mainExecutor = this.mZoomStateManager.getMainExecutor();
            ZoomDecorPointerHelper$$ExternalSyntheticLambda0 zoomDecorPointerHelper$$ExternalSyntheticLambda0 = new ZoomDecorPointerHelper$$ExternalSyntheticLambda0(i3);
            zoomDecorPointerHelper$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            mainExecutor.execute(zoomDecorPointerHelper$$ExternalSyntheticLambda0);
            ZoomDCSManager.getInstance().onZoomCloseWithType(this.mZoomStateManager.getZoomTaskInfo().taskId, ZoomDCSManager.CLOSE_BUTTON);
        } else if (i == 3) {
            ShellExecutor mainExecutor2 = this.mZoomStateManager.getMainExecutor();
            ZoomDecorPointerHelper$$ExternalSyntheticLambda0 zoomDecorPointerHelper$$ExternalSyntheticLambda02 = new ZoomDecorPointerHelper$$ExternalSyntheticLambda0(i2);
            zoomDecorPointerHelper$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            mainExecutor2.execute(zoomDecorPointerHelper$$ExternalSyntheticLambda02);
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean onTouchEvent(MotionEvent motionEvent, int i) {
        if (i != 1) {
            switch (i) {
                case 4:
                case 6:
                case 8:
                    onScaleEvent(motionEvent, i);
                    break;
                case 5:
                case 7:
                    if (this.mIsFoldDevice && !this.mIsFlipDevice) {
                        onScaleEvent(motionEvent, i);
                        break;
                    }
                    break;
            }
        } else {
            onDragEvent(motionEvent, i);
        }
        return true;
    }

    public boolean registerInputListener(InputHandler inputHandler) {
        this.mInputHandler = inputHandler;
        return true;
    }

    public void switchMode(int i) {
        this.mCurrentMode = i;
    }

    public void switchState(int i) {
        this.mCurrentState = i;
    }

    public boolean unRegisterInputListener(InputHandler inputHandler) {
        this.mInputHandler = null;
        return true;
    }
}
