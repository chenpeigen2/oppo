package com.oplus.zoom.zoomstate;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.WindowContainerTransaction;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.transition.Transitions;
import com.oplus.view.OplusWindowManager;
import com.oplus.zoom.ZoomRootTaskManager;
import com.oplus.zoom.animation.ZoomAnimationInfo;
import com.oplus.zoom.animation.ZoomAnimationUtils;
import com.oplus.zoom.common.LogD;
import com.oplus.zoom.common.ZoomDCSManager;
import com.oplus.zoom.common.ZoomDisplayController;
import com.oplus.zoom.common.ZoomPackageListManager;
import com.oplus.zoom.common.ZoomParameterHelper;
import com.oplus.zoom.common.ZoomPositionInfo;
import com.oplus.zoom.common.ZoomUtil;
import com.oplus.zoom.draganimation.OplusZoomPointerEventPretreatment;
import com.oplus.zoom.feature.ZoomDisplaySwitchHelper;
import com.oplus.zoom.pointerhandler.ZoomDecorPointerHelper;
import com.oplus.zoom.pointerhandler.ZoomPhysicalDragManager;
import com.oplus.zoom.transition.ZoomTransitionController;
import com.oplus.zoom.transition.ZoomTransitionManager;
import com.oplus.zoom.ui.IZoomUiManager;
import com.oplus.zoom.ui.floathandle.FloatHandleInfo;
import com.oplus.zoom.zoommenu.ZoomDecorManager;
import com.oplus.zoomwindow.OplusZoomTaskInfo;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomStateManager implements IZoomStateManager {
    private static final String GAME_CENTER_PKG = "com.oplus.games";
    private static final float HALF = 2.0f;
    private static final int HALF_INT = 2;
    private static final String KEY_REASON = "reason";
    private static final int MAX_TASK_NUM = 6;
    private static final String NOTE_PKG = "com.coloros.note";
    private static final String POCKET_STUDIO_ANIMATION_REASON = "drag embedded split task to zoom task";
    private static final int POCKET_STUDIO_ZOOM_DELAY_TIME = 100;
    private static final String SMART_SIDE_BAR_PKG = "com.coloros.smartsidebar";
    protected static final String TAG = "ZoomStateManager";
    private static final int TIME_DELAY_FOR_SHOWIME_FORM_MINI_TO_ZOOM = 500;
    private static final int TIME_DELAY_FOR_SHOW_ZOOM_WINDOW = 2000;
    private static final int ZOOM_BAR_HEIGHT_DP = 30;
    private boolean isDragStopRight;
    private String mCallPkg;
    private boolean mChildVisible;
    private final Context mContext;
    private ZoomBaseState mCurrentState;
    private OplusZoomTaskInfo mDragBeforeZoomInfo;
    private boolean mHasFocus;
    private boolean mInSplitDragToZoom;
    private boolean mIsExiting;
    private boolean mIsNeedIgnoreShadowRadius;
    private boolean mLandScape;
    private SurfaceControl mLeash;
    private final ShellExecutor mMainExecutor;
    private final ZoomRootTaskManager mMainZoom;
    private String mPkgName;
    private Point mPosition;
    protected OplusZoomPointerEventPretreatment mPretreatment;
    private boolean mReadyShowShadows;
    private BroadcastReceiver mReceiver;
    private boolean mRootVisible;
    private int mRotation;
    private int mShadowRadius;
    private final SyncTransactionQueue mSyncQueue;
    private ActivityManager.RunningTaskInfo mTaskInfo;
    private Runnable mTimeDelayShowImeFormMiniToZoomRunnable;
    private Runnable mTimeoutShowZoomSurfaceRunnable;
    private ComponentName mTopActivity;
    private final ZoomTransitionManager mTransitionManager;
    private IZoomUiManager mUiManager;
    private ZoomDecorManager mZoomDecorManager;
    private final ZoomDecorPointerHelper mZoomDecorPointerHelper;
    private final ZoomDisplaySwitchHelper mZoomDisplaySwitchHelper;
    private ZoomFloatState mZoomFloatState;
    private ZoomIdleState mZoomIdleState;
    private ZoomMiniState mZoomMiniState;
    private final ZoomPhysicalDragManager mZoomPhysicalDragManager;
    private ZoomScaleState mZoomScaleState;
    private ZoomState mZoomState;
    private ZoomSuperMiniState mZoomSuperMiniState;
    private final Map<Integer, ZoomBaseState> mZoomStateList = new HashMap();
    private final SurfaceControl.Transaction mSurfaceTransaction = new SurfaceControl.Transaction();
    private Rect mCurrentBound = new Rect();

    public ZoomStateManager(Context context, SyncTransactionQueue syncTransactionQueue, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, IZoomUiManager iZoomUiManager, ZoomRootTaskManager zoomRootTaskManager) {
        ZoomStateManager$$ExternalSyntheticLambda1 zoomStateManager$$ExternalSyntheticLambda1 = new ZoomStateManager$$ExternalSyntheticLambda1(0);
        zoomStateManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mTimeoutShowZoomSurfaceRunnable = zoomStateManager$$ExternalSyntheticLambda1;
        this.mDragBeforeZoomInfo = new OplusZoomTaskInfo();
        this.isDragStopRight = false;
        this.mPosition = new Point();
        this.mMainZoom = zoomRootTaskManager;
        this.mContext = context;
        this.mSyncQueue = syncTransactionQueue;
        this.mMainExecutor = shellExecutor;
        this.mUiManager = iZoomUiManager;
        this.mTransitionManager = new ZoomTransitionManager(context, this, shellExecutor, shellExecutor2);
        this.mZoomDecorPointerHelper = new ZoomDecorPointerHelper(syncTransactionQueue, this);
        this.mZoomPhysicalDragManager = new ZoomPhysicalDragManager(context);
        this.mZoomDisplaySwitchHelper = new ZoomDisplaySwitchHelper(this, context);
        init();
    }

    private FloatHandleInfo createFloatHandleInfo(ZoomPositionInfo zoomPositionInfo, boolean z, int i, int i2) {
        FloatHandleInfo floatHandleInfo = new FloatHandleInfo();
        int screenWidth = ZoomDisplayController.getInstance().getScreenWidth();
        int screenHeight = ZoomDisplayController.getInstance().getScreenHeight();
        ActivityManager.RunningTaskInfo childTaskInfo = getChildTaskInfo(getTopVisibleTaskId());
        if (childTaskInfo != null) {
            floatHandleInfo.taskId = childTaskInfo.taskId;
            ComponentName componentName = childTaskInfo.realActivity;
            floatHandleInfo.componentName = componentName;
            floatHandleInfo.packageName = componentName != null ? componentName.getPackageName() : null;
            floatHandleInfo.userId = childTaskInfo.userId;
            floatHandleInfo.currentUser = ActivityManager.getCurrentUser();
            floatHandleInfo.zoomPositionInfo = new ZoomPositionInfo(zoomPositionInfo);
            floatHandleInfo.zoomState = this.mCurrentState.getStateId();
            floatHandleInfo.side = getCurrentScaleRect().centerX() < screenWidth / 2 ? 0 : 1;
            if (screenHeight != 0) {
                floatHandleInfo.scaleY = z ? i2 / screenHeight : -1.0f;
            }
            if (ZoomUtil.TEST) {
                LogD.d("ZoomStateManager", "createFloatHandleInfo zoominfo = " + floatHandleInfo.toString());
            }
        }
        return floatHandleInfo;
    }

    private Rect getBoundToFullZoom() {
        return new Rect(0, 0, ZoomDisplayController.getInstance().getScreenWidth(), ZoomDisplayController.getInstance().getScreenHeight());
    }

    private int getHalfBarHeight() {
        int iDip2px = ZoomUtil.dip2px(ZoomDisplayController.getInstance().getDensity(), 30.0f) / 2;
        LogD.i("ZoomStateManager", "getHalfBarHeight halfBarHeight = " + iDip2px);
        return iDip2px;
    }

    private ZoomPositionInfo getZoomPosInfoByDragState(int i) {
        int iDip2px;
        int iDip2px2;
        int screenWidth = ZoomDisplayController.getInstance().getScreenWidth();
        ZoomDisplayController.getInstance().getScreenHeight();
        Rect rect = this.mDragBeforeZoomInfo.scaleRect;
        int i2 = rect.bottom - rect.top;
        int i3 = rect.right - rect.left;
        ZoomPositionInfo zoomPositionInfo = new ZoomPositionInfo();
        if (i == 3) {
            zoomPositionInfo.setScaleRect(this.mDragBeforeZoomInfo.scaleRect);
            zoomPositionInfo.setScale(this.mDragBeforeZoomInfo.scale);
        } else if (i == 5) {
            float minMiniZoomScale = ZoomParameterHelper.getInstance().getMinMiniZoomScale(isLandScape());
            float f = this.mDragBeforeZoomInfo.scale;
            int i4 = (int) ((i3 / f) * minMiniZoomScale);
            int i5 = (int) ((i2 / f) * minMiniZoomScale);
            int iM = ListPopupWindow$$ExternalSyntheticOutline0.m(i2, i5, 2, rect.top);
            int i6 = i5 + iM;
            boolean z = this.isDragStopRight;
            Context context = this.mContext;
            if (z) {
                int iDip2px3 = screenWidth - ZoomUtil.dip2px(context, 18.0f);
                iDip2px = iDip2px3 - i4;
                i4 = iDip2px3;
            } else {
                iDip2px = ZoomUtil.dip2px(context, 18.0f);
            }
            zoomPositionInfo.setScaleRect(new Rect(iDip2px, iM, i4, i6));
            zoomPositionInfo.setScale(minMiniZoomScale);
        } else if (i == 6 || i == 7 || i == 8) {
            float superMiniZoomScale = ZoomParameterHelper.getInstance().getSuperMiniZoomScale(isLandScape());
            float f2 = this.mDragBeforeZoomInfo.scale;
            int i7 = (int) ((i3 / f2) * superMiniZoomScale);
            int i8 = (int) ((i2 / f2) * superMiniZoomScale);
            int iM2 = ListPopupWindow$$ExternalSyntheticOutline0.m(i2, i8, 2, rect.top);
            int i9 = i8 + iM2;
            boolean z2 = this.isDragStopRight;
            Context context2 = this.mContext;
            if (z2) {
                int iDip2px4 = screenWidth - ZoomUtil.dip2px(context2, 20.0f);
                iDip2px2 = iDip2px4 - i7;
                i7 = iDip2px4;
            } else {
                iDip2px2 = ZoomUtil.dip2px(context2, 20.0f);
            }
            zoomPositionInfo.setScaleRect(new Rect(iDip2px2, iM2, i7, i9));
            zoomPositionInfo.setScale(superMiniZoomScale);
        }
        LogD.d("ZoomStateManager", "getZoomPosInfoByDragState zoomPositionInfo =" + zoomPositionInfo);
        return zoomPositionInfo;
    }

    private ZoomPositionInfo getZoomPositionInfoWhenNeedShowWithPositionFlag(OplusZoomTaskInfo oplusZoomTaskInfo, boolean z) {
        ZoomPositionInfo defaultZoomPositionInfo = ZoomParameterHelper.getInstance().getDefaultZoomPositionInfo(isLandScape());
        Rect scaleRect = defaultZoomPositionInfo.getScaleRect();
        int screenWidth = ZoomDisplayController.getInstance().getScreenWidth();
        if ((!z || scaleRect.left <= screenWidth / 2) && (z || scaleRect.left >= screenWidth / 2)) {
            Rect rect = oplusZoomTaskInfo.scaleRect;
            rect.left = scaleRect.left;
            rect.right = scaleRect.right;
        } else {
            Rect rect2 = oplusZoomTaskInfo.scaleRect;
            rect2.left = screenWidth - scaleRect.right;
            rect2.right = screenWidth - scaleRect.left;
        }
        Rect rect3 = oplusZoomTaskInfo.scaleRect;
        rect3.top = scaleRect.top;
        rect3.bottom = scaleRect.bottom;
        float scale = defaultZoomPositionInfo.getScale();
        oplusZoomTaskInfo.scale = scale;
        return new ZoomPositionInfo(oplusZoomTaskInfo.scaleRect, scale);
    }

    private void init() {
        this.mZoomIdleState = new ZoomIdleState(this, this.mSyncQueue);
        this.mZoomState = new ZoomState(this, this.mSyncQueue, this.mMainExecutor);
        this.mZoomMiniState = new ZoomMiniState(this, this.mSyncQueue, this.mMainExecutor);
        this.mZoomScaleState = new ZoomScaleState(this, this.mSyncQueue);
        this.mZoomFloatState = new ZoomFloatState(this, this.mSyncQueue);
        this.mZoomSuperMiniState = new ZoomSuperMiniState(this, this.mSyncQueue);
        this.mZoomStateList.put(0, this.mZoomIdleState);
        this.mZoomStateList.put(1, this.mZoomState);
        this.mZoomStateList.put(2, this.mZoomMiniState);
        this.mZoomStateList.put(4, this.mZoomScaleState);
        this.mZoomStateList.put(3, this.mZoomFloatState);
        this.mZoomStateList.put(5, this.mZoomSuperMiniState);
        this.mCurrentState = this.mZoomIdleState;
        this.mPretreatment = new OplusZoomPointerEventPretreatment(this, this.mContext);
        registerUserChangeBroadcast();
    }

    private void initSurfaceState(OplusZoomTaskInfo oplusZoomTaskInfo) {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        ZoomStateManager$$ExternalSyntheticLambda7 zoomStateManager$$ExternalSyntheticLambda7 = new ZoomStateManager$$ExternalSyntheticLambda7();
        zoomStateManager$$ExternalSyntheticLambda7.f$0 = this;
        zoomStateManager$$ExternalSyntheticLambda7.f$1 = oplusZoomTaskInfo;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(zoomStateManager$$ExternalSyntheticLambda7);
        setReadyForShadowsRadius(true);
    }

    private void initZoomDecorView() {
        LogD.d("ZoomStateManager", "initZoomDecorView");
        ZoomDecorManager zoomDecorManager = new ZoomDecorManager(this, this.mSyncQueue, this.mZoomDecorPointerHelper, this.mContext);
        this.mZoomDecorManager = zoomDecorManager;
        this.mZoomDecorPointerHelper.init(zoomDecorManager);
        this.mZoomDecorManager.createZoomDecorView(this.mContext, this.mLeash, this.mCurrentBound, this.mTopActivity, this.mSurfaceTransaction);
    }

    private void initZoomInfo(OplusZoomTaskInfo oplusZoomTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        this.mTaskInfo = runningTaskInfo;
        this.mLeash = surfaceControl;
        this.mTopActivity = runningTaskInfo.topActivity;
        this.mPkgName = oplusZoomTaskInfo.pkgName;
        this.mLandScape = oplusZoomTaskInfo.landScape;
        this.mCallPkg = oplusZoomTaskInfo.callPkg;
        Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
        Rect defaultZoomBound = ZoomParameterHelper.getInstance().getDefaultZoomBound(this.mLandScape);
        boolean z = this.mLandScape;
        Rect rect = this.mCurrentBound;
        if (z) {
            rect.set(new Rect(defaultZoomBound.left, defaultZoomBound.top, defaultZoomBound.right, defaultZoomBound.bottom + getHalfBarHeight()));
        } else {
            rect.set(defaultZoomBound);
        }
        if (Math.abs(bounds.height() - defaultZoomBound.height()) > 1) {
            resizeTaskBound();
        }
        this.mIsExiting = false;
        this.mReadyShowShadows = false;
        this.mRotation = ZoomDisplayController.getInstance().getRotation();
        this.mIsNeedIgnoreShadowRadius = false;
        ZoomUtil.sIsZoomLandApp = this.mLandScape;
    }

    private boolean isZoomTaskPkgInFullVisible(ComponentName componentName) {
        ComponentName componentName2;
        if (componentName != null && componentName.getPackageName() != null && componentName.getPackageName().equals(NOTE_PKG)) {
            List tasks = ActivityTaskManager.getInstance().getTasks(6);
            String packageName = componentName.getPackageName();
            for (int i = 0; i < tasks.size(); i++) {
                ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) tasks.get(i);
                if (this.mTaskInfo.taskId != runningTaskInfo.getParentTaskId() && runningTaskInfo.isVisible && (componentName2 = runningTaskInfo.topActivity) != null && packageName.equals(componentName2.getPackageName())) {
                    StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("isZoomTaskPkgInFullVisible  pkgName", packageName, " ; taskInfo = ");
                    sbM.append(runningTaskInfo.topActivity.getPackageName());
                    LogD.d("ZoomStateManager", sbM.toString());
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fullZoom$8(SurfaceControl.Transaction transaction) {
        switchState(0, null, 202, false);
        requestChangeZoomTask(4, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initSurfaceState$1(OplusZoomTaskInfo oplusZoomTaskInfo, SurfaceControl.Transaction transaction) {
        int currentScale;
        int currentScale2;
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            LogD.e("ZoomStateManager", "initSurfaceState mLeash is null or not valid");
            return;
        }
        int screenWidth = ZoomDisplayController.getInstance().getScreenWidth();
        int screenHeight = ZoomDisplayController.getInstance().getScreenHeight();
        int currentScale3 = (int) (getCurrentScale() * this.mCurrentBound.width());
        int currentScale4 = (int) (getCurrentScale() * this.mCurrentBound.height());
        int i = oplusZoomTaskInfo.launchFrom;
        if (i == 12) {
            int iCenterX = getCurrentScaleRect().centerX();
            int iCenterY = getCurrentScaleRect().centerY();
            currentScale = iCenterX - ((int) ((getCurrentScale() * this.mCurrentBound.width()) / 2.0f));
            currentScale2 = iCenterY - ((int) ((getCurrentScale() * this.mCurrentBound.height()) / 2.0f));
        } else if (i == 10) {
            currentScale = (screenWidth - currentScale3) / 2;
            currentScale2 = (screenHeight - currentScale4) / 2;
        } else {
            currentScale = getCurrentScaleRect().left;
            currentScale2 = getCurrentScaleRect().top;
        }
        if (oplusZoomTaskInfo.rotation != ZoomParameterHelper.getInstance().getRotation()) {
            this.mCurrentBound.set(ZoomParameterHelper.getInstance().getDefaultZoomBound(this.mLandScape));
        }
        if (this.mLandScape) {
            resizeTaskBound();
        }
        transaction.setWindowCrop(this.mLeash, this.mCurrentBound.width(), this.mCurrentBound.height() - this.mCurrentState.getCropY()).setCornerRadius(this.mLeash, ZoomParameterHelper.getInstance().getZoomCornerRadius()).setScale(this.mLeash, getCurrentScale(), getCurrentScale()).setPosition(this.mLeash, currentScale, currentScale2).setAlpha(this.mLeash, shouldHideZoomWindow(oplusZoomTaskInfo) ? 0.0f : 1.0f);
        setCurrentPosition(new Point(getCurrentScaleRect().left, getCurrentScaleRect().top));
        LogD.d("ZoomStateManager", "initSurfaceState positionInfo = " + getZoomPositionInfo() + " ; height = " + this.mCurrentBound.height() + " ; width = " + this.mCurrentBound.width() + " ; getCurrentScale = " + getCurrentScale());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onChildTaskVisibilityChanged$5(SurfaceControl.Transaction transaction) {
        this.mZoomDecorManager.attachToNewParent(this.mMainZoom.getChildTaskLeash(getTopVisibleTaskId()), transaction);
        showZoomDecorView(transaction);
        lambda$setReadyForShadowsRadius$12(transaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onChildTaskVisibilityChanged$6(SurfaceControl.Transaction transaction) {
        this.mZoomDecorManager.attachToNewParent(this.mMainZoom.getChildTaskLeash(getTopVisibleTaskId()), transaction);
        hideZoomDecorView(transaction);
        lambda$setReadyForShadowsRadius$12(transaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onZoomEnter$2() {
        LogD.d("ZoomStateManager", "onPocketStudioSplitDragAnimationEnd");
        onPocketStudioSplitDragAnimationEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestFullZoomFromOutside$9(SurfaceControl.Transaction transaction) {
        switchState(0, null, 202, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resizeZoomBound$11(SurfaceControl.Transaction transaction) {
        updateSurface(transaction);
        resizeZoomDecorView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setZoomLeashShowInEnd$3(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        LogD.d("ZoomStateManager", "set rootLeash alpha to 1f in the end");
        transaction.setAlpha(this.mLeash, 1.0f);
        transaction.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setZoomLeashShowInEnd$4() {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        ZoomStateManager$$ExternalSyntheticLambda0 zoomStateManager$$ExternalSyntheticLambda0 = new ZoomStateManager$$ExternalSyntheticLambda0(0);
        zoomStateManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(zoomStateManager$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: notifyImePositionChanged, reason: merged with bridge method [inline-methods] */
    public void lambda$onImePositionChanged$10(boolean z, int i, boolean z2) {
        this.mCurrentState.onImePositionChanged(z, i, z2);
    }

    private void onOrientationChanged(boolean z) {
        LogD.d("ZoomStateManager", "onOrientationChanged landScape = " + z);
        this.mZoomPhysicalDragManager.stopPhysicsAnimation();
        cancelTransition();
        this.mLandScape = z;
        ZoomUtil.sIsZoomLandApp = z;
        this.mCurrentState.onOrientationChanged();
        resizeZoomBound(false);
        notifyZoomStateChanged();
    }

    private void registerUserChangeBroadcast() {
        this.mReceiver = new BroadcastReceiver() { // from class: com.oplus.zoom.zoomstate.ZoomStateManager.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent == null || !"android.intent.action.USER_SWITCHED".equals(intent.getAction())) {
                    return;
                }
                LogD.d("ZoomStateManager", "onReceive, intent = " + intent.getAction());
                ZoomStateManager.this.requestExitZoomFromOutside(true, false);
            }
        };
        this.mContext.registerReceiver(this.mReceiver, new IntentFilter("android.intent.action.USER_SWITCHED"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestExitZoomFromOutside(boolean z, boolean z2) {
        if (z) {
            switchState(0, getZoomPositionInfo(), 102, false);
        } else {
            switchState(0, getZoomPositionInfo(), -1, false);
        }
        if (z2) {
            return;
        }
        requestChangeZoomTask(6, z);
    }

    private void requestFloatZoomFromOutside(boolean z, boolean z2) {
        if (isUnSupportSwitchToFloat()) {
            LogD.w("ZoomStateManager", "requestFloatZoomFromOutside current zoom can not switch to float");
            return;
        }
        this.mUiManager.addFloatHandle(createFloatHandleInfo(getZoomPositionInfo(), false, 0, 0));
        if (z) {
            switchState(3, getZoomPositionInfo(), 104, false);
        } else {
            switchState(3, getZoomPositionInfo(), -1, false);
        }
        if (z2) {
            return;
        }
        requestChangeZoomTask(5, z);
    }

    private void requestFullZoomFromOutside(boolean z, boolean z2) {
        if (z) {
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            windowContainerTransaction.setBounds(this.mTaskInfo.token, getBoundToFullZoom());
            this.mSyncQueue.queue(windowContainerTransaction);
            SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
            ZoomStateManager$$ExternalSyntheticLambda0 zoomStateManager$$ExternalSyntheticLambda0 = new ZoomStateManager$$ExternalSyntheticLambda0(5);
            zoomStateManager$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            syncTransactionQueue.runInSync(zoomStateManager$$ExternalSyntheticLambda0);
        } else {
            switchState(0, null, -1, false);
        }
        if (z2) {
            return;
        }
        requestChangeZoomTask(4, z);
    }

    private void resetZoomDecorView(SurfaceControl.Transaction transaction) {
        LogD.d("ZoomStateManager", "resetZoomDecorView");
        this.mZoomDecorManager.removeZoomDecorView(transaction);
    }

    private void resizeTaskBound() {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(this.mTaskInfo.token, this.mCurrentBound);
        this.mSyncQueue.queue(windowContainerTransaction);
    }

    private void setCurrentPosition(Point point) {
        this.mPosition = point;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setInitialState(com.oplus.zoomwindow.OplusZoomTaskInfo r10) {
        /*
            r9 = this;
            int r0 = r10.launchFrom
            r1 = 101(0x65, float:1.42E-43)
            r2 = 0
            r3 = 1
            r4 = 2
            if (r0 == r4) goto L8e
            r5 = 4
            r6 = 0
            if (r0 == r5) goto L7a
            r5 = 17
            r7 = -1
            if (r0 == r5) goto L70
            r5 = 26
            if (r0 == r5) goto L70
            switch(r0) {
                case 9: goto L6c;
                case 10: goto L70;
                case 11: goto L60;
                case 12: goto L26;
                case 13: goto L21;
                case 14: goto L1c;
                default: goto L19;
            }
        L19:
            r6 = r3
            goto L90
        L1c:
            com.oplus.zoom.common.ZoomPositionInfo r2 = r9.getZoomPositionInfoWhenNeedShowWithPositionFlag(r10, r6)
            goto L19
        L21:
            com.oplus.zoom.common.ZoomPositionInfo r2 = r9.getZoomPositionInfoWhenNeedShowWithPositionFlag(r10, r3)
            goto L19
        L26:
            boolean r0 = r9.mLandScape
            if (r0 == 0) goto L54
            android.graphics.Rect r0 = r10.scaleRect
            int r0 = r0.centerX()
            android.graphics.Rect r1 = r10.scaleRect
            int r1 = r1.centerY()
            android.graphics.Rect r2 = r10.scaleRect
            int r2 = r2.width()
            android.graphics.Rect r5 = r10.scaleRect
            int r5 = r5.height()
            android.graphics.Rect r7 = r10.scaleRect
            int r5 = r5 / r4
            int r8 = r0 - r5
            r7.left = r8
            int r2 = r2 / r4
            int r4 = r1 - r2
            r7.top = r4
            int r0 = r0 + r5
            r7.right = r0
            int r1 = r1 + r2
            r7.bottom = r1
        L54:
            com.oplus.zoom.common.ZoomPositionInfo r2 = new com.oplus.zoom.common.ZoomPositionInfo
            android.graphics.Rect r0 = r10.scaleRect
            float r10 = r10.scale
            r2.<init>(r0, r10)
            r1 = 106(0x6a, float:1.49E-43)
            goto L90
        L60:
            com.oplus.zoom.common.ZoomPositionInfo r2 = new com.oplus.zoom.common.ZoomPositionInfo
            android.graphics.Rect r0 = r10.scaleRect
            float r10 = r10.scale
            r2.<init>(r0, r10)
            r1 = 105(0x69, float:1.47E-43)
            goto L19
        L6c:
            r6 = r3
            r3 = r4
        L6e:
            r1 = r7
            goto L90
        L70:
            com.oplus.zoom.common.ZoomPositionInfo r2 = new com.oplus.zoom.common.ZoomPositionInfo
            android.graphics.Rect r0 = r10.scaleRect
            float r10 = r10.scale
            r2.<init>(r0, r10)
            goto L6e
        L7a:
            com.oplus.zoom.ui.IZoomUiManager r0 = r9.mUiManager
            int r10 = r10.topChildTaskId
            com.oplus.zoom.ui.floathandle.FloatHandleInfo r10 = r0.getFloatHandleInfo(r10)
            if (r10 == 0) goto L8b
            com.oplus.zoom.common.ZoomPositionInfo r0 = r10.zoomPositionInfo
            if (r0 == 0) goto L8b
            int r3 = r10.zoomState
            r2 = r0
        L8b:
            r1 = 103(0x67, float:1.44E-43)
            goto L90
        L8e:
            r6 = r3
            r3 = r4
        L90:
            r9.switchState(r3, r2, r1, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.zoom.zoomstate.ZoomStateManager.setInitialState(com.oplus.zoomwindow.OplusZoomTaskInfo):void");
    }

    private void setZoomLeashShowInEnd() {
        ShellExecutor shellExecutor = this.mMainExecutor;
        ZoomStateManager$$ExternalSyntheticLambda1 zoomStateManager$$ExternalSyntheticLambda1 = new ZoomStateManager$$ExternalSyntheticLambda1(1);
        zoomStateManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.executeDelayed(zoomStateManager$$ExternalSyntheticLambda1, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: updateShadowsRadius, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$setReadyForShadowsRadius$12(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl;
        int i = (this.mReadyShowShadows && this.mChildVisible && !this.mIsNeedIgnoreShadowRadius) ? this.mHasFocus ? 10 : 6 : 0;
        if (this.mShadowRadius == i || (surfaceControl = this.mLeash) == null || !surfaceControl.isValid()) {
            return;
        }
        transaction.setShadowRadius(this.mLeash, ZoomUtil.dip2px(ZoomDisplayController.getInstance().getDensity(), i));
        this.mShadowRadius = i;
        LogD.d("ZoomStateManager", "updateShadowsRadius shadowRadius = " + i);
    }

    private void updateSurface(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        updateSurfacePosition(transaction);
        transaction.setWindowCrop(this.mLeash, this.mCurrentBound.width(), this.mCurrentBound.height() - this.mCurrentState.getCropY()).setCornerRadius(this.mLeash, ZoomParameterHelper.getInstance().getZoomCornerRadius());
    }

    private void updateTopActivityIfNeed(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ComponentName componentName = runningTaskInfo.topActivity;
        if (componentName == null || componentName == this.mTopActivity) {
            return;
        }
        this.mTopActivity = componentName;
        this.mZoomDecorManager.onTopActivityChanged(componentName);
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void cancelRemoteTransition(int i) {
        this.mTransitionManager.cancelTransition();
    }

    public void cancelTransition() {
        this.mTransitionManager.cancelTransition();
    }

    public void exitZoom() {
        if (isExiting()) {
            LogD.w("ZoomStateManager", "exitZoom current zoom is exiting");
            return;
        }
        LogD.d("ZoomStateManager", "exitZoom");
        this.mUiManager.hideAllTipsView();
        switchState(0, getZoomPositionInfo(), 102, false);
        requestChangeZoomTask(6, true);
    }

    public void floatZoom(int i, int i2) {
        if (isExiting()) {
            LogD.w("ZoomStateManager", "floatZoom current zoom is exiting");
            return;
        }
        if (isUnSupportSwitchToFloat() || isZoomTaskPkgInFullVisible(this.mTopActivity)) {
            LogD.w("ZoomStateManager", "floatZoom current zoom can not switch to float");
            return;
        }
        LogD.d("ZoomStateManager", "floatZoom");
        this.mUiManager.addFloatHandle(createFloatHandleInfo(this.mCurrentState.getPositionInfoBeforeInput(), true, i, i2));
        switchState(3, this.mCurrentState.getPositionInfoBeforeInput(), 104, false);
        requestChangeZoomTask(5, true);
    }

    public void fullZoom() {
        if (isExiting()) {
            LogD.w("ZoomStateManager", "fullZoom current zoom is exiting");
            return;
        }
        LogD.d("ZoomStateManager", "fullZoom");
        OplusZoomTaskInfo zoomTaskInfo = getZoomTaskInfo();
        zoomTaskInfo.state = 0;
        this.mMainZoom.notifyZoomStateChange(zoomTaskInfo);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(this.mTaskInfo.token, getBoundToFullZoom());
        this.mSyncQueue.queue(windowContainerTransaction);
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        ZoomStateManager$$ExternalSyntheticLambda0 zoomStateManager$$ExternalSyntheticLambda0 = new ZoomStateManager$$ExternalSyntheticLambda0(2);
        zoomStateManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(zoomStateManager$$ExternalSyntheticLambda0);
    }

    public ZoomPositionInfo getAdjustedPosition(int i, ZoomPositionInfo zoomPositionInfo) {
        ZoomBaseState zoomBaseState = this.mZoomStateList.get(Integer.valueOf(i));
        return zoomBaseState != null ? zoomBaseState.getAdjustedPosition(zoomPositionInfo) : zoomPositionInfo;
    }

    public ActivityManager.RunningTaskInfo getChildTaskInfo(int i) {
        return this.mMainZoom.getChildTaskInfo(i);
    }

    public SurfaceControl getChildTaskLeash(int i) {
        return this.mMainZoom.getChildTaskLeash(i);
    }

    public boolean getChildVisible() {
        return this.mChildVisible;
    }

    public Context getContext() {
        return this.mContext;
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public Rect getCurrentBound() {
        return this.mCurrentBound;
    }

    public Point getCurrentPosition() {
        return this.mPosition;
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public float getCurrentScale() {
        return this.mCurrentState.getCurrentScale();
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public Rect getCurrentScaleRect() {
        return this.mCurrentState.getCurrentScaleRect();
    }

    public ZoomBaseState getCurrentState() {
        return this.mCurrentState;
    }

    public boolean getLastDragToSplit() {
        return this.mPretreatment.getLastDragToSplit();
    }

    public ShellExecutor getMainExecutor() {
        return this.mMainExecutor;
    }

    public ZoomPhysicalDragManager getPhysicalDragManager() {
        return this.mZoomPhysicalDragManager;
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public SurfaceControl getRootLeash() {
        return this.mLeash;
    }

    public ActivityManager.RunningTaskInfo getRootTaskInfo() {
        return this.mTaskInfo;
    }

    public int getTopVisibleTaskId() {
        return this.mMainZoom.getTopVisibleZoomTask();
    }

    public IZoomUiManager getUiManager() {
        return this.mUiManager;
    }

    public ZoomDecorManager getZoomDecorManager() {
        return this.mZoomDecorManager;
    }

    public ZoomDecorPointerHelper getZoomDecorPointerHelper() {
        return this.mZoomDecorPointerHelper;
    }

    public ZoomDisplaySwitchHelper getZoomDisplaySwitchHelper() {
        return this.mZoomDisplaySwitchHelper;
    }

    public ZoomPositionInfo getZoomPositionInfo() {
        return this.mCurrentState.getZoomPositionInfo();
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public OplusZoomTaskInfo getZoomTaskInfo() {
        OplusZoomTaskInfo oplusZoomTaskInfo = new OplusZoomTaskInfo();
        oplusZoomTaskInfo.scaleRect = getCurrentScaleRect();
        oplusZoomTaskInfo.scale = getCurrentScale();
        oplusZoomTaskInfo.state = getCurrentState().getStateId();
        oplusZoomTaskInfo.pkgName = this.mPkgName;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        oplusZoomTaskInfo.token = runningTaskInfo.token;
        oplusZoomTaskInfo.taskId = runningTaskInfo.taskId;
        return oplusZoomTaskInfo;
    }

    public ZoomAnimationInfo getZoomWindowAnimInfo() {
        ZoomAnimationInfo zoomWindowAnimInfo = this.mCurrentState.getZoomWindowAnimInfo();
        if (zoomWindowAnimInfo != null) {
            zoomWindowAnimInfo.setIsLandScape(this.mLandScape);
            zoomWindowAnimInfo.setCallPkg(this.mCallPkg);
        }
        return zoomWindowAnimInfo;
    }

    public boolean hasFocus() {
        return this.mHasFocus;
    }

    public void hideZoomDecorView(SurfaceControl.Transaction transaction) {
        this.mZoomDecorManager.hideZoomDecorView(transaction);
    }

    public void initDragInfo(int i, int i2) {
        this.mPretreatment.initDragInfo(i, i2);
    }

    public boolean isAnimating() {
        return this.mTransitionManager.isTransitionRunning();
    }

    public boolean isExiting() {
        return this.mIsExiting;
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public boolean isFloatState() {
        return this.mCurrentState.isFloatState();
    }

    public boolean isLandScape() {
        return this.mLandScape;
    }

    public boolean isUnSupportSwitchToFloat() {
        return ZoomPackageListManager.isUnSupportFloatZoom(this.mTopActivity);
    }

    public boolean isWaitForFixRotationEnd() {
        return this.mMainZoom.isWaitForFixRotationEnd();
    }

    public boolean needStopPhysicsAnimation() {
        return this.mPretreatment.needStopPhysicsAnimation();
    }

    public void notifyZoomDecorChange(int i) {
        this.mZoomDecorManager.notifyDecorationChange(i);
    }

    public void notifyZoomRotateChanged(int i, int i2) {
        this.mMainZoom.notifyZoomRotateChanged(i, i2, getZoomTaskInfo());
    }

    public void notifyZoomStateChanged(int i) {
        OplusZoomTaskInfo zoomTaskInfo = getZoomTaskInfo();
        zoomTaskInfo.extension.putInt("reason", i);
        this.mMainZoom.notifyZoomStateChange(zoomTaskInfo);
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onChildTaskFocusChanged(boolean z) {
        if (this.mHasFocus == z) {
            return;
        }
        this.mHasFocus = z;
        this.mCurrentState.onFocusChanged(z);
        this.mZoomDecorManager.onFocusChanged(z);
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        ZoomStateManager$$ExternalSyntheticLambda0 zoomStateManager$$ExternalSyntheticLambda0 = new ZoomStateManager$$ExternalSyntheticLambda0(7);
        zoomStateManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(zoomStateManager$$ExternalSyntheticLambda0);
        LogD.d("ZoomStateManager", "onChildTaskFocusChanged focus =" + z);
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onChildTaskVisibilityChanged(boolean z) {
        this.mChildVisible = z;
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        if (z) {
            ZoomStateManager$$ExternalSyntheticLambda0 zoomStateManager$$ExternalSyntheticLambda0 = new ZoomStateManager$$ExternalSyntheticLambda0(3);
            zoomStateManager$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            syncTransactionQueue.runInSync(zoomStateManager$$ExternalSyntheticLambda0);
        } else {
            ZoomStateManager$$ExternalSyntheticLambda0 zoomStateManager$$ExternalSyntheticLambda02 = new ZoomStateManager$$ExternalSyntheticLambda0(4);
            zoomStateManager$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            syncTransactionQueue.runInSync(zoomStateManager$$ExternalSyntheticLambda02);
        }
        LogD.d("ZoomStateManager", "onChildTaskVisibilityChanged visible =" + z);
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onConfigChanged(Configuration configuration) {
        this.mZoomDecorManager.onConfigChanged(configuration);
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onDisplayChanged(int i, Configuration configuration) {
        if (isExiting()) {
            LogD.d("ZoomStateManager", "onDisplayChanged zoom window is exiting");
            return;
        }
        if ((i & 3) == 0) {
            LogD.d("ZoomStateManager", "onDisplayChanged not size change for current display");
            return;
        }
        this.mZoomDisplaySwitchHelper.onDisplayChanged(i, configuration);
        this.mZoomDecorManager.onDisplayConfigChanged(configuration);
        int rotation = ZoomDisplayController.getInstance().getRotation();
        int i2 = i & 2;
        if (i2 == 0 && this.mRotation == rotation) {
            LogD.d("ZoomStateManager", "onDisplayChanged rotation has been changed");
            return;
        }
        LogD.d("ZoomStateManager", "onDisplayChanged chang = " + i);
        this.mRotation = rotation;
        this.mZoomPhysicalDragManager.stopPhysicsAnimation();
        cancelTransition();
        this.mCurrentState.onDisplayChanged(i);
        resizeZoomBound(i2 != 0);
        notifyZoomStateChanged();
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onFixedRotationFinished() {
        LogD.d("ZoomStateManager", "onFixedRotationFinished");
        this.mMainExecutor.removeCallbacks(this.mTimeoutShowZoomSurfaceRunnable);
        this.mMainExecutor.executeDelayed(this.mTimeoutShowZoomSurfaceRunnable, 2000L);
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onFixedRotationStarted(int i) {
        if (isExiting()) {
            LogD.d("ZoomStateManager", "onFixedRotationStarted zoom window is exiting");
            return;
        }
        LogD.d("ZoomStateManager", "onFixedRotationStarted newRotation = " + i);
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onImePositionChanged(boolean z, int i, boolean z2) {
        this.mPretreatment.saveImeStatus(z);
        this.mMainExecutor.removeCallbacks(this.mTimeDelayShowImeFormMiniToZoomRunnable);
        ZoomStateManager$$ExternalSyntheticLambda11 zoomStateManager$$ExternalSyntheticLambda11 = new ZoomStateManager$$ExternalSyntheticLambda11();
        zoomStateManager$$ExternalSyntheticLambda11.f$0 = this;
        zoomStateManager$$ExternalSyntheticLambda11.f$1 = z;
        zoomStateManager$$ExternalSyntheticLambda11.f$2 = i;
        zoomStateManager$$ExternalSyntheticLambda11.f$3 = z2;
        VarHandle.storeStoreFence();
        this.mTimeDelayShowImeFormMiniToZoomRunnable = zoomStateManager$$ExternalSyntheticLambda11;
        this.mMainExecutor.executeDelayed(zoomStateManager$$ExternalSyntheticLambda11, this.mCurrentState.isMiniState() ? 500L : 0L);
    }

    public boolean onInputEvent(MotionEvent motionEvent, int i) {
        return this.mCurrentState.onInputEvent(motionEvent, i);
    }

    public void onPocketStudioSplitDragAnimationEnd() {
        this.mIsNeedIgnoreShadowRadius = false;
        setReadyForShadowsRadius(true);
    }

    public void onPocketStudioSplitDragAnimationStart() {
        this.mIsNeedIgnoreShadowRadius = true;
        setReadyForShadowsRadius(false);
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onRecentHomeClicked() {
        this.mCurrentState.onRecentHomeClicked();
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onRotateDisplay(int i, int i2, WindowContainerTransaction windowContainerTransaction) {
        if (isExiting()) {
            LogD.d("ZoomStateManager", "onRotateDisplay zoom window is exiting");
            return;
        }
        if (i == i2) {
            return;
        }
        if (isWaitForFixRotationEnd()) {
            lambda$new$0();
        }
        LogD.d("ZoomStateManager", "onRotateDisplay fromRotation = " + i + ", toRotation = " + i2);
        boolean z = i2 == 0 || i2 == 2;
        this.mRotation = i2;
        this.mZoomPhysicalDragManager.stopPhysicsAnimation();
        cancelTransition();
        if (ZoomUtil.isTabletDevice()) {
            notifyZoomRotateChanged(i, i2);
        }
        getUiManager().hideAllTipsView();
        this.mCurrentState.onRotateDisplay(z, windowContainerTransaction);
        if (this.mLandScape) {
            resizeZoomBound(windowContainerTransaction);
        }
        resizeZoomDecorView();
        notifyZoomStateChanged();
        getUiManager().dismissSnackBar();
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onSplitDragAnimationEnd(boolean z) {
        if (isExiting()) {
            LogD.d("ZoomStateManager", "onSplitDragAnimationEnd zoom window is exiting");
            return;
        }
        LogD.d("ZoomStateManager", "onSplitDragAnimationEnd");
        this.mInSplitDragToZoom = false;
        lambda$new$0();
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onSplitDragAnimationStart(boolean z) {
        if (isExiting()) {
            LogD.d("ZoomStateManager", "onSplitDragAnimationStart zoom window is exiting");
            return;
        }
        LogD.d("ZoomStateManager", "onSplitDragAnimationStart");
        this.mInSplitDragToZoom = z;
        lambda$new$0();
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onSwitchToMini() {
        switchState(2, ZoomParameterHelper.getInstance().getDefaultMiniPositionInfo(isLandScape()), 201, false);
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mTaskInfo = runningTaskInfo;
        this.mRootVisible = runningTaskInfo.isVisible;
        updateTopActivityIfNeed(runningTaskInfo);
        LogD.d("ZoomStateManager", "onTaskInfoChanged taskInfo =" + runningTaskInfo);
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mUiManager.onTaskMovedToFront(runningTaskInfo);
    }

    public void onTransitionFinish(ZoomAnimationInfo zoomAnimationInfo) {
        int type = zoomAnimationInfo.getType();
        if (type == 200) {
            notifyZoomStateChanged();
        } else {
            if (type != 202) {
                return;
            }
            requestChangeZoomTask(4, false);
        }
    }

    public void onTransitionStart() {
        this.mMainZoom.requestAnimationStart();
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onZoomEnter(OplusZoomTaskInfo oplusZoomTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        LogD.d("ZoomStateManager", "onZoomEnter zoomTaskInfo = " + oplusZoomTaskInfo);
        ZoomDCSManager.getInstance().onZoomEnter(oplusZoomTaskInfo.taskId, oplusZoomTaskInfo.pkgName, oplusZoomTaskInfo.callPkg);
        initZoomInfo(oplusZoomTaskInfo, runningTaskInfo, surfaceControl);
        initZoomDecorView();
        setInitialState(oplusZoomTaskInfo);
        if (oplusZoomTaskInfo.rotation != this.mRotation) {
            onDisplayChanged(1, this.mContext.getResources().getConfiguration());
        }
        if (POCKET_STUDIO_ANIMATION_REASON.equals(oplusZoomTaskInfo.callPkg)) {
            onPocketStudioSplitDragAnimationStart();
            ShellExecutor shellExecutor = this.mMainExecutor;
            ZoomStateManager$$ExternalSyntheticLambda1 zoomStateManager$$ExternalSyntheticLambda1 = new ZoomStateManager$$ExternalSyntheticLambda1(2);
            zoomStateManager$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.executeDelayed(zoomStateManager$$ExternalSyntheticLambda1, 100L);
        }
        initSurfaceState(oplusZoomTaskInfo);
        onTaskMovedToFront(runningTaskInfo);
        setZoomLeashShowInEnd();
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onZoomExit(ActivityManager.RunningTaskInfo runningTaskInfo) {
        BroadcastReceiver broadcastReceiver = this.mReceiver;
        if (broadcastReceiver != null) {
            this.mContext.unregisterReceiver(broadcastReceiver);
        }
        getUiManager().hideAllTipsView();
        ZoomDCSManager.getInstance().onZoomExit(runningTaskInfo.taskId);
        resetZoomDecorView(this.mSurfaceTransaction);
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onZoomInfoChanged(OplusZoomTaskInfo oplusZoomTaskInfo) {
        boolean z = this.mLandScape;
        boolean z2 = oplusZoomTaskInfo.landScape;
        if (z != z2) {
            onOrientationChanged(z2);
        }
        LogD.d("ZoomStateManager", "onZoomInfoChanged zoomTaskInfo =" + oplusZoomTaskInfo);
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void onZoomTaskEvent(int i) {
        switch (i) {
            case 2:
                this.mCurrentState.onGlobalDragChanged(i);
                break;
            case 3:
                switchState(1, getZoomPosInfoByDragState(3), 201, false);
                break;
            case 4:
                this.mCurrentState.onGlobalDragChanged(i);
                break;
            case 5:
                switchState(2, getZoomPosInfoByDragState(5), 201, false);
                break;
            case 6:
                switchState(5, getZoomPosInfoByDragState(6), 201, false);
                break;
            case 7:
                this.isDragStopRight = true;
                this.mDragBeforeZoomInfo.copy(getZoomTaskInfo());
                switchState(5, getZoomPosInfoByDragState(7), 201, false);
                break;
            case 8:
                this.isDragStopRight = false;
                this.mDragBeforeZoomInfo.copy(getZoomTaskInfo());
                switchState(5, getZoomPosInfoByDragState(8), 201, false);
                break;
        }
    }

    public void prepareForZoomExit() {
        this.mIsExiting = true;
        this.mInSplitDragToZoom = false;
        setReadyForShadowsRadius(false);
        this.mMainExecutor.removeCallbacks(this.mTimeoutShowZoomSurfaceRunnable);
    }

    public void pretreatMentEvent(MotionEvent motionEvent) {
        this.mPretreatment.handleEvent(motionEvent);
    }

    public void removeControlButtonIfInSimpleModeIfNeed() {
        this.mZoomDecorManager.removeControlButtonIfNeed();
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public void requestChangeZoomStateFromOutside(int i, boolean z, boolean z2) {
        if (isExiting()) {
            LogD.w("ZoomStateManager", "requestChangeZoomStateFromOutside current zoom is exiting");
        }
        switch (i) {
            case 1:
                switchState(2, null, 201, false);
                break;
            case 2:
                switchState(1, null, 201, false);
                break;
            case 3:
            case 4:
                requestFullZoomFromOutside(z, z2);
                break;
            case 5:
                requestFloatZoomFromOutside(z, z2);
                break;
            case 6:
                requestExitZoomFromOutside(z, z2);
                break;
        }
    }

    public void requestChangeZoomTask(int i, boolean z) {
        this.mMainZoom.requestChangeZoomTask(this.mTaskInfo.token, i, z);
    }

    public void requestGainFocus() {
        if (this.mHasFocus) {
            return;
        }
        ZoomUtil.requestGainFocus(this.mTaskInfo.taskId);
        LogD.d("ZoomStateManager", "requestGainFocus taskId = " + this.mTaskInfo.taskId);
    }

    public void resizeZoomBound(boolean z) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        Rect defaultZoomBound = ZoomParameterHelper.getInstance().getDefaultZoomBound(this.mLandScape, ZoomParameterHelper.getInstance().isPortScreen(this.mRotation));
        boolean z2 = this.mLandScape;
        Rect rect = this.mCurrentBound;
        if (z2) {
            rect.set(new Rect(defaultZoomBound.left, defaultZoomBound.top, defaultZoomBound.right, defaultZoomBound.bottom + getHalfBarHeight()));
        } else {
            rect.set(defaultZoomBound);
        }
        windowContainerTransaction.setBounds(this.mTaskInfo.token, this.mCurrentBound);
        if (!z) {
            this.mSyncQueue.queue(windowContainerTransaction);
            SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
            ZoomStateManager$$ExternalSyntheticLambda0 zoomStateManager$$ExternalSyntheticLambda0 = new ZoomStateManager$$ExternalSyntheticLambda0(1);
            zoomStateManager$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            syncTransactionQueue.runInSync(zoomStateManager$$ExternalSyntheticLambda0);
            return;
        }
        try {
            ActivityTaskManager.getService().getWindowOrganizerController().applyTransaction(windowContainerTransaction);
        } catch (RemoteException e) {
            LogD.e("ZoomStateManager", "resizeZoomBound error  " + e.getMessage());
        }
        this.mCurrentState.mTransit = -1;
        updateSurface(this.mSurfaceTransaction);
        this.mSurfaceTransaction.apply();
        resizeZoomDecorView();
    }

    public void resizeZoomDecorView() {
        this.mZoomDecorManager.resizeZoomDecorView(this.mCurrentBound);
    }

    public void resizeZoomDecorViewHeight(int i) {
        this.mZoomDecorManager.resizeZoomDecorViewHeight(i);
    }

    public void setCurrentBound(Rect rect) {
        this.mCurrentBound.set(rect);
    }

    public void setInputToken(IBinder iBinder) {
        this.mMainZoom.setInputToken(this.mTaskInfo.token, iBinder);
    }

    public void setReadyForShadowsRadius(boolean z) {
        this.mReadyShowShadows = z;
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        ZoomStateManager$$ExternalSyntheticLambda0 zoomStateManager$$ExternalSyntheticLambda0 = new ZoomStateManager$$ExternalSyntheticLambda0(6);
        zoomStateManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        syncTransactionQueue.runInSync(zoomStateManager$$ExternalSyntheticLambda0);
        LogD.d("ZoomStateManager", "setReadyForShadowsRadius ready = " + z);
    }

    public boolean shouldHideZoomWindow(OplusZoomTaskInfo oplusZoomTaskInfo) {
        if (isWaitForFixRotationEnd() || this.mInSplitDragToZoom) {
            return true;
        }
        return oplusZoomTaskInfo != null && (GAME_CENTER_PKG.equals(oplusZoomTaskInfo.callPkg) || SMART_SIDE_BAR_PKG.equals(oplusZoomTaskInfo.callPkg)) && oplusZoomTaskInfo.launchFrom != 16;
    }

    public void showZoomDecorView(SurfaceControl.Transaction transaction) {
        this.mZoomDecorManager.showZoomDecorView(transaction);
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public boolean startRemoteTransition(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, ZoomTransitionController.FinishCallback finishCallback) {
        return this.mTransitionManager.startRemoteTransition(i, remoteAnimationTargetArr, this.mLeash, getCurrentBound(), finishCallback);
    }

    @Override // com.oplus.zoom.zoomstate.IZoomStateManager
    public boolean startTransition(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Transitions.TransitionFinishCallback transitionFinishCallback) {
        LogD.d("ZoomStateManager", "startTransition taskLeash = " + surfaceControl);
        return this.mTransitionManager.startTransition(transaction, surfaceControl, this.mLeash, transitionFinishCallback);
    }

    public String stateToString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "ERROR" : "SUPER_MINI" : "SCALE" : "FLOAT" : "MINI" : "ZOOM" : "IDLE";
    }

    public void switchState(int i, ZoomPositionInfo zoomPositionInfo, int i2, boolean z) {
        LogD.d("ZoomStateManager", "switchState next state = " + stateToString(i) + ", transit = " + ZoomAnimationUtils.transitToString(i2) + ", position = " + zoomPositionInfo);
        if (this.mCurrentState.getStateId() == i) {
            return;
        }
        ZoomBaseState zoomBaseState = this.mZoomStateList.get(Integer.valueOf(i));
        this.mCurrentState.onExit(zoomBaseState);
        if (zoomBaseState.isMiniState()) {
            z = this.mCurrentState.isZoomState();
        }
        zoomBaseState.onEnter(this.mCurrentState, zoomPositionInfo, i2, z);
        this.mCurrentState = zoomBaseState;
        startTransition(getZoomWindowAnimInfo());
        OplusZoomTaskInfo zoomTaskInfo = getZoomTaskInfo();
        if (i2 == 202) {
            zoomTaskInfo.launchFrom = 8;
        }
        this.mMainZoom.notifyZoomStateChange(zoomTaskInfo);
        this.mZoomDecorManager.onZoomStateChanged();
        ZoomUtil.sZoomTaskState = i;
    }

    public void updateSurfaceBounds(Rect rect) {
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid() || this.mZoomDecorManager.getDecorView() == null) {
            LogD.e("ZoomStateManager", "mLeash is null or invalid or mDecorView donot initialize.");
        } else {
            this.mSurfaceTransaction.setWindowCrop(this.mLeash, rect.width(), rect.height() - this.mCurrentState.getCropY()).setCornerRadius(this.mLeash, ZoomParameterHelper.getInstance().getZoomCornerRadius()).apply();
            OplusWindowManager.syncSurfaceTransaction(this.mSurfaceTransaction, this.mLeash, this.mZoomDecorManager.getDecorView());
        }
    }

    public void updateSurfacePosition(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        transaction.setScale(this.mLeash, getCurrentScale(), getCurrentScale()).setPosition(this.mLeash, getCurrentScaleRect().left, getCurrentScaleRect().top);
        setCurrentPosition(new Point(getCurrentScaleRect().left, getCurrentScaleRect().top));
    }

    /* renamed from: updateZoomSurfaceVisibility, reason: merged with bridge method [inline-methods] */
    public void lambda$new$0() {
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            LogD.d("ZoomStateManager", "updateZoomSurfaceVisibility surface is invalid");
            return;
        }
        LogD.d("ZoomStateManager", "updateZoomSurfaceVisibility forceHide = " + shouldHideZoomWindow());
        boolean zShouldHideZoomWindow = shouldHideZoomWindow();
        SurfaceControl.Transaction transaction = this.mSurfaceTransaction;
        if (zShouldHideZoomWindow) {
            transaction.setAlpha(this.mLeash, 0.0f);
            this.mSurfaceTransaction.apply();
            this.mTransitionManager.setForceHideZoomWindow(true);
        } else {
            transaction.setAlpha(this.mLeash, 1.0f);
            this.mSurfaceTransaction.apply();
            this.mTransitionManager.setForceHideZoomWindow(false);
        }
    }

    public void notifyZoomStateChanged() {
        this.mMainZoom.notifyZoomStateChange(getZoomTaskInfo());
    }

    public void startTransition(ZoomAnimationInfo zoomAnimationInfo) {
        this.mTransitionManager.startTransition(zoomAnimationInfo, this.mLeash, getCurrentBound());
    }

    public boolean shouldHideZoomWindow() {
        return isWaitForFixRotationEnd() || this.mInSplitDragToZoom;
    }

    public void updateSurfacePosition() {
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl != null && surfaceControl.isValid() && this.mZoomDecorManager.getDecorView() != null) {
            updateSurfacePosition(this.mSurfaceTransaction);
            OplusWindowManager.syncSurfaceTransaction(this.mSurfaceTransaction, this.mLeash, this.mZoomDecorManager.getDecorView());
        } else {
            LogD.e("ZoomStateManager", "mLeash is null or invalid or mDecorView donot initialize.");
        }
    }

    public void resizeZoomBound(WindowContainerTransaction windowContainerTransaction) {
        Rect defaultZoomBound = ZoomParameterHelper.getInstance().getDefaultZoomBound(this.mLandScape, ZoomParameterHelper.getInstance().isPortScreen(this.mRotation));
        boolean z = this.mLandScape;
        Rect rect = this.mCurrentBound;
        if (z) {
            rect.set(new Rect(defaultZoomBound.left, defaultZoomBound.top, defaultZoomBound.right, defaultZoomBound.bottom + getHalfBarHeight()));
        } else {
            rect.set(defaultZoomBound);
        }
        windowContainerTransaction.setBounds(this.mTaskInfo.token, this.mCurrentBound);
    }
}
