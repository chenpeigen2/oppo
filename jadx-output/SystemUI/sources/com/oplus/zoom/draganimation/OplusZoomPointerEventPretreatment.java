package com.oplus.zoom.draganimation;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.Slog;
import android.view.MotionEvent;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.observer.DisplayFoldObserver;
import com.oplus.zoom.zoomstate.ZoomStateManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusZoomPointerEventPretreatment {
    private static final String DOCK_HOME_ACTIVITY = "com.heytap.quicksearchbox/com.heytap.docksearch.home.DockHomeActivity";
    private static final String SEACH_HOME_ACTIVITY = "com.heytap.quicksearchbox/.ui.activity.SearchHomeActivity";
    private static final String SPLIT_SCREEN_SETTINGS = "allow_resizeable_screen";
    private static final String TAG = "OplusZoomPointerEventPretreatment";
    private OplusDragZoomBaseAnimationManager mAnimationManager;
    private Context mContext;
    private boolean mEnable;
    private boolean mImeVisible;
    private boolean mIsDragonflyDevice;
    private boolean mIsSupportPocketStudio;
    private boolean mIsTabletDevice;
    private SplitScreenController mSplitScreenController;
    private ZoomStateManager mStateManager;
    private boolean mAllowChangeToSplit = false;
    private boolean mIsFoldDevice = SplitToggleHelper.getInstance().mIsFoldDevice;

    public OplusZoomPointerEventPretreatment(ZoomStateManager zoomStateManager, Context context) {
        SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
        splitToggleHelper.getClass();
        String str = SystemProperties.get("ro.product.model");
        this.mIsDragonflyDevice = "PGT110".equals(str) || "CPH2437".equals(str) || splitToggleHelper.mIsFlipDevice;
        this.mIsTabletDevice = SplitToggleHelper.getInstance().mIsTabletDevice;
        this.mEnable = SplitToggleHelper.getInstance().mHasColorSplitFeature;
        this.mIsSupportPocketStudio = false;
        this.mImeVisible = false;
        this.mStateManager = zoomStateManager;
        this.mContext = context;
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        this.mSplitScreenController = splitScreenController;
        if (this.mIsFoldDevice && !this.mIsDragonflyDevice) {
            this.mAnimationManager = new OplusDragZoomFoldAnimationManager(this.mContext, this.mStateManager, splitScreenController);
            return;
        }
        boolean z = this.mIsTabletDevice;
        Context context2 = this.mContext;
        if (z) {
            this.mAnimationManager = new OplusDragZoomTabletAnimationManager(context2, this.mStateManager, splitScreenController);
        } else {
            this.mAnimationManager = new OplusDragZoomPhoneAnimationManager(context2, this.mStateManager, splitScreenController);
        }
    }

    private boolean isSearchOrDockHome(String str) {
        return SEACH_HOME_ACTIVITY.equals(str) || DOCK_HOME_ACTIVITY.equals(str);
    }

    public boolean getLastDragToSplit() {
        if (this.mAllowChangeToSplit) {
            return this.mAnimationManager.getLastDragToSplit();
        }
        return false;
    }

    public void handleEvent(MotionEvent motionEvent) {
        if (this.mAllowChangeToSplit) {
            this.mAnimationManager.handleEvent(motionEvent);
        }
    }

    public void initDragInfo(int i, int i2) {
        ActivityInfo activityInfo;
        this.mAllowChangeToSplit = true;
        this.mAnimationManager.mRecorder.mLastMoveToSplit = false;
        if (!this.mEnable || (this.mIsFoldDevice && DisplayFoldObserver.getInstance().mDisplayFolded)) {
            Slog.d(TAG, "no color feature or not innerScreen, not allow drag animation");
            this.mAllowChangeToSplit = false;
            return;
        }
        ActivityManager.RunningTaskInfo bracketModeTaskInfo = this.mSplitScreenController.getBracketModeTaskInfo();
        if (bracketModeTaskInfo != null && bracketModeTaskInfo.isVisible) {
            Slog.w(TAG, "BracketMode is visible, not allow drag animation");
            this.mAllowChangeToSplit = false;
            return;
        }
        ActivityManager.RunningTaskInfo homeOrRecentsTaskInfo = this.mSplitScreenController.getHomeOrRecentsTaskInfo();
        if (homeOrRecentsTaskInfo != null && homeOrRecentsTaskInfo.isVisible) {
            ActivityManager.RunningTaskInfo visibleStandardFullscreenTaskInfo = this.mSplitScreenController.getVisibleStandardFullscreenTaskInfo();
            if (visibleStandardFullscreenTaskInfo == null || (activityInfo = visibleStandardFullscreenTaskInfo.topActivityInfo) == null || !isSearchOrDockHome(activityInfo.getComponentName().flattenToShortString())) {
                this.mAllowChangeToSplit = false;
                Slog.d(TAG, "home or recents visible, not allow drag animation");
                return;
            } else {
                Slog.w(TAG, "home or recents is visible, but quicksearchbox is visible, allow drag animation");
                this.mAllowChangeToSplit = true;
            }
        }
        if (Settings.Secure.getInt(this.mContext.getContentResolver(), SPLIT_SCREEN_SETTINGS, -1) != 0) {
            this.mAnimationManager.initDisplayInfo(i, i2);
        } else {
            Slog.w(TAG, "toggleSplitScreen switch is off, not allow drag animation");
            this.mAllowChangeToSplit = false;
        }
    }

    public boolean needStopPhysicsAnimation() {
        if (this.mAllowChangeToSplit) {
            return this.mAnimationManager.getLastDragToSplit();
        }
        return false;
    }

    public void saveImeStatus(boolean z) {
        Slog.d(TAG, "save imeStatus:" + z);
        this.mImeVisible = z;
    }
}
