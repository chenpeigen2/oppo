package com.oplus.zoom.zoomstate;

import android.app.ActivityManager;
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
import com.oplus.zoom.common.ZoomInsetsController;
import com.oplus.zoom.common.ZoomParameterHelper;
import com.oplus.zoom.common.ZoomPositionInfo;
import com.oplus.zoom.common.ZoomUtil;
import com.oplus.zoom.feature.ZoomGlobalDragAnimController;
import com.oplus.zoom.feature.ZoomImeAnimController;
import com.oplus.zoom.pointerhandler.ZoomPointerHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomState extends ZoomBaseState {
    private static final float ALPHA_PS_SHOW = 1.0f;
    private static final float BOTTOM_LIMIT_EDGE_OF_MOVE_ZOOM_RATE = 0.3f;
    private static final float LEFT_LIMIT_EDGE_OF_MOVE_ZOOM_RATE = 0.33f;
    private static final long POCKET_STUDIO_DUR = 333;
    private static final float RIGHT_LIMIT_EDGE_OF_MOVE_ZOOM_RATE = 0.33f;
    private static final int SHOW_TIPS_DELAY = 600;
    private final ZoomGlobalDragAnimController mGlobalDragAnimController;
    private final ZoomImeAnimController mImeAnimController;
    private int mImeHeight;
    private boolean mImeVisible;
    private int mLastUserId;
    private final ShellExecutor mMainExecutor;
    private ZoomPositionInfo mPositionInfoRestoreForScale;
    Runnable tipsRunnable;

    public ZoomState(ZoomStateManager zoomStateManager, SyncTransactionQueue syncTransactionQueue, ShellExecutor shellExecutor) {
        super(zoomStateManager, syncTransactionQueue);
        this.tipsRunnable = new Runnable() { // from class: com.oplus.zoom.zoomstate.ZoomState.1
            @Override // java.lang.Runnable
            public void run() {
                ZoomState.this.mZoomStateManager.getUiManager().showTipsOnZoomWindowShow(ZoomState.this.getZoomPositionInfo(), false);
            }
        };
        this.mPointerHandler = new ZoomPointerHandler(this);
        this.mStateId = 1;
        this.mImeAnimController = new ZoomImeAnimController(zoomStateManager.getContext(), this, zoomStateManager);
        this.mGlobalDragAnimController = new ZoomGlobalDragAnimController(zoomStateManager.getContext(), this);
        this.mMainExecutor = shellExecutor;
        this.mLastUserId = ActivityManager.getCurrentUser();
    }

    private Rect getAdjustedRectWhenOrientation(Rect rect, Rect rect2) {
        int iCenterX = rect.centerX() - (rect2.width() / 2);
        int screenWidth = ZoomDisplayController.getInstance().getScreenWidth();
        int screenHeight = ZoomDisplayController.getInstance().getScreenHeight();
        boolean z = ZoomUtil.isFoldDevice() && !ZoomUtil.isFlipDevice() && ZoomUtil.isFoldOpenMode(getContext());
        if (rect2.width() + iCenterX > screenWidth) {
            iCenterX = (z || ZoomUtil.isTabletDevice()) ? rect2.left : (screenWidth - rect2.left) - rect2.width();
        }
        if (iCenterX < 0) {
            iCenterX = (z || ZoomUtil.isTabletDevice()) ? screenWidth - rect2.right : rect2.left;
        }
        rect2.offsetTo(iCenterX, Math.min(Math.max(ZoomParameterHelper.getInstance().getTopLimitInZoom(), rect.centerY() - (rect2.height() / 2)), screenHeight - ((int) (rect.height() * 0.3f))));
        return rect2;
    }

    private void initPositionInfo(ZoomPositionInfo zoomPositionInfo) {
        if (zoomPositionInfo != null) {
            setZoomPositionInfo(getAdjustedPosition(zoomPositionInfo));
        } else {
            setZoomPositionInfo(ZoomParameterHelper.getInstance().getDefaultZoomPositionInfo(this.mZoomStateManager.isLandScape()));
        }
    }

    private void storePositionInfoForScaleIfNeed(ZoomBaseState zoomBaseState, ZoomPositionInfo zoomPositionInfo, int i) {
        if (zoomBaseState.isScaleState()) {
            zoomBaseState.getLastState(true);
            if (i == 200) {
                this.mPositionInfoRestoreForScale = zoomPositionInfo;
            }
        }
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public ZoomPositionInfo getAdjustedPosition(ZoomPositionInfo zoomPositionInfo) {
        if (zoomPositionInfo.getScale() == 0.0f || zoomPositionInfo.getScaleRect().isEmpty()) {
            LogD.d(this.TAG, "getAdjustedPosition position is null, use default");
            return ZoomParameterHelper.getInstance().getDefaultZoomPositionInfo(this.mZoomStateManager.isLandScape());
        }
        int screenHeight = ZoomDisplayController.getInstance().getScreenHeight();
        int screenWidth = ZoomDisplayController.getInstance().getScreenWidth();
        Rect scaleRect = zoomPositionInfo.getScaleRect();
        zoomPositionInfo.getScale();
        Rect rect = new Rect(scaleRect);
        float scale = zoomPositionInfo.getScale();
        if (this.mTransit == 200) {
            if ((scaleRect.width() / 2) + scaleRect.left > screenWidth) {
                rect.offsetTo(screenWidth - ((int) (scaleRect.width() * 0.66999996f)), scaleRect.top);
            } else if (scaleRect.right - (scaleRect.width() / 2) < 0) {
                rect.offsetTo(-((int) (scaleRect.width() * 0.33f)), scaleRect.top);
            }
            return new ZoomPositionInfo(rect, scale);
        }
        int iHeight = screenHeight - ((int) (scaleRect.height() * 0.3f));
        int i = (int) (-(scaleRect.width() * 0.33f));
        rect.offsetTo(Math.min(Math.max(i, rect.left), screenWidth + ((int) (scaleRect.width() * 0.33f))), Math.min(Math.max(ZoomParameterHelper.getInstance().getTopLimitInZoom(), rect.top), iHeight));
        LogD.d(this.TAG, "getAdjustedPosition newPos = " + rect + ", newScale = " + scale);
        return new ZoomPositionInfo(rect, scale);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public ZoomAnimationInfo getZoomWindowAnimInfo() {
        Rect currentScaleRect;
        Rect currentScaleRect2;
        float currentScale;
        long j;
        float f;
        float currentScale2;
        Rect currentScaleRect3;
        float currentScale3;
        int i = this.mTransit;
        float scale = 0.0f;
        long j2 = 300;
        if (i != 101) {
            if (i == 103) {
                Rect currentScaleRect4 = getCurrentScaleRect();
                Rect floatHandleRegion = this.mZoomStateManager.getUiManager().getFloatHandleRegion(currentScaleRect4, 0.5f);
                float currentScale4 = 0.5f * getCurrentScale();
                currentScale2 = getCurrentScale();
                currentScaleRect = floatHandleRegion;
                currentScaleRect2 = currentScaleRect4;
                scale = currentScale4;
            } else if (i != 105) {
                if (i == 106) {
                    currentScaleRect = getCurrentScaleRect();
                    currentScaleRect3 = getCurrentScaleRect();
                    currentScale3 = getCurrentScale();
                    currentScale2 = ZoomParameterHelper.getInstance().getDefaultZoomScale(this.mZoomStateManager.isLandScape());
                    j2 = POCKET_STUDIO_DUR;
                } else if (i == 200) {
                    currentScaleRect2 = getCurrentScaleRect();
                    currentScaleRect = this.mPositionInfoRestoreForScale.getScaleRect();
                    if (currentScaleRect.equals(currentScaleRect2)) {
                        return null;
                    }
                    currentScale2 = getCurrentScale();
                    scale = this.mPositionInfoRestoreForScale.getScale();
                } else {
                    if (i != 201) {
                        return null;
                    }
                    currentScaleRect = getLastState(true).getCurrentScaleRect();
                    currentScaleRect3 = getCurrentScaleRect();
                    currentScale3 = getLastState(true).getCurrentScale();
                    currentScale2 = getCurrentScale();
                }
                Rect rect = currentScaleRect3;
                scale = currentScale3;
                currentScaleRect2 = rect;
            } else {
                currentScaleRect = getCurrentScaleRect();
                currentScaleRect2 = getCurrentScaleRect();
                float currentScale5 = getCurrentScale();
                currentScale = getCurrentScale();
                f = 0.0f;
                scale = currentScale5;
                j = 300;
            }
            currentScale = currentScale2;
            j = j2;
            f = 1.0f;
        } else {
            currentScaleRect = getCurrentScaleRect();
            currentScaleRect2 = getCurrentScaleRect();
            currentScale = getCurrentScale();
            j = 300;
            f = 0.0f;
        }
        return new ZoomAnimationInfo.Builder().setType(this.mTransit).setStartScale(scale).setFinishScale(currentScale).setStartRect(currentScaleRect).setFinishRect(currentScaleRect2).setStartAlpha(f).setFinishAlpha(1.0f).setDuration(j).setInterpolator(new ZoomAnimationUtils.CubicEaseOutInterpolator()).build();
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public boolean isZoomState() {
        return true;
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onDisplayChanged(int i) {
        setZoomPositionInfo(getAdjustedPosition(ZoomParameterHelper.getInstance().getDefaultZoomPositionInfo(this.mZoomStateManager.isLandScape())));
        this.mImeAnimController.clear();
        super.onDisplayChanged(i);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onEnter(ZoomBaseState zoomBaseState, ZoomPositionInfo zoomPositionInfo, int i, boolean z) {
        this.mLastState = zoomBaseState;
        this.mTransit = i;
        storePositionInfoForScaleIfNeed(zoomBaseState, zoomPositionInfo, i);
        initPositionInfo(zoomPositionInfo);
        this.mZoomStateManager.notifyZoomDecorChange(0);
        if (z) {
            this.mMainExecutor.executeDelayed(this.tipsRunnable, 600L);
        }
        super.onEnter(zoomBaseState, zoomPositionInfo, i, z);
        if (getLastState(true).isMiniState()) {
            ZoomDCSManager.getInstance().onExitMiniZoomWindow(this.mZoomStateManager.getZoomTaskInfo().taskId);
        }
        if (getLastState(true).isZoomState()) {
            return;
        }
        ZoomDCSManager.getInstance().onStartZoomWindow(this.mZoomStateManager.getZoomTaskInfo().taskId);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onExit(ZoomBaseState zoomBaseState) {
        this.mImeAnimController.updateCropForZoom(0);
        this.mImeAnimController.clear();
        this.mPointerHandler.clearState();
        super.onExit(zoomBaseState);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onFocusChanged(boolean z) {
        if (z) {
            return;
        }
        this.mImeAnimController.onImeChanged(false, 0, false);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onGlobalDragChanged(int i) {
        this.mGlobalDragAnimController.startZoomAnimWhenGlobalDrag(i);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onImePositionChanged(boolean z, int i, boolean z2) {
        if (this.mZoomStateManager.hasFocus()) {
            this.mImeVisible = z;
            this.mImeHeight = i;
            this.mImeAnimController.onImeChanged(z, i, z2);
            if (this.mMainExecutor.hasCallback(this.tipsRunnable)) {
                this.mMainExecutor.removeCallbacks(this.tipsRunnable);
            }
            getZoomStateManager().getUiManager().hideAllTipsView();
        }
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public boolean onInputEvent(MotionEvent motionEvent, int i) {
        return this.mPointerHandler.onInputEvent(motionEvent, i);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onOrientationChanged() {
        ZoomPositionInfo defaultZoomPositionInfo = ZoomParameterHelper.getInstance().getDefaultZoomPositionInfo(this.mZoomStateManager.isLandScape());
        ZoomPositionInfo zoomPositionInfo = getZoomPositionInfo();
        defaultZoomPositionInfo.setScaleRect(getAdjustedRectWhenOrientation(zoomPositionInfo.getScaleRect(), defaultZoomPositionInfo.getScaleRect()));
        setZoomPositionInfo(defaultZoomPositionInfo);
        this.mImeAnimController.clear();
        getZoomStateManager().getUiManager().hideAllTipsView();
        this.mMainExecutor.removeCallbacks(this.tipsRunnable);
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onRecentHomeClicked() {
        removeTipsRunnable();
        this.mZoomStateManager.getUiManager().hideAllTipsView();
        if (this.mLastUserId == ActivityManager.getCurrentUser()) {
            this.mZoomStateManager.switchState(2, null, 201, false);
        }
    }

    @Override // com.oplus.zoom.zoomstate.ZoomBaseState
    public void onRotateDisplay(boolean z, WindowContainerTransaction windowContainerTransaction) {
        setZoomPositionInfo(ZoomParameterHelper.getInstance().getDefaultZoomPositionInfo(this.mZoomStateManager.isLandScape(), z));
        this.mImeAnimController.clear();
        if (this.mImeAnimController.isDisplayInBracketMode() && ZoomInsetsController.getInstance().isImeVisible()) {
            this.mImeAnimController.onImeChanged(this.mImeVisible, this.mImeHeight, false);
        }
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
