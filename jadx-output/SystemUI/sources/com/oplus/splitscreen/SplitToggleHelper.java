package com.oplus.splitscreen;

import android.app.ActivityManager;
import android.app.AppGlobals;
import android.app.OplusActivityManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Debug;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.OplusScreenDragUtil;
import android.view.SurfaceControl;
import android.widget.Toast;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellBackgroundThread;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.splitscreen.SplitScreenTransitionExt;
import com.android.wm.shell.splitscreen.SplitScreenTransitions;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.miragewindow.OplusMirageWindowManager;
import com.oplus.screenshot.OplusScreenshotManager;
import com.oplus.splitscreen.SplitScreenAppConfig;
import com.oplus.splitscreen.applock.AppLockManager;
import com.oplus.splitscreen.observer.SplitScreenFingersObserver;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.splitscreen.util.SplitScreenUtils;
import com.oplus.splitscreen.util.StackDividerStatisticUtils;
import com.oplus.zoom.OplusZoomFeature;
import com.oplus.zoomwindow.OplusZoomWindowInfo;
import com.oplus.zoomwindow.OplusZoomWindowManager;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SplitToggleHelper {
    public static final boolean ENABLE_COLOR_SPLIT_FEATURE = SystemProperties.getBoolean("persist.sys.color_split_feature_enable", true);
    public static final boolean ENABLE_LARGE_SCREEN_FEATURE = SystemProperties.getBoolean("persist.sys.large_screen_split_feature_enable", true);
    public static final boolean ENABLE_PAIR_SPLIT_FEATURE = SystemProperties.getBoolean("persist.sys.pair_split_feature_enable", true);
    public static final Color POCKET_STUDIO_ROTATION_BG_COLOR = Color.valueOf(Color.parseColor("#1A1A1A"));
    public static volatile SplitToggleHelper sInstance;
    public final Context mContext;
    public SplitScreenController mDivider;
    public final boolean mHasColorSplitFeature;
    public final boolean mHasLargeScreenFeature;
    public final boolean mHasPocketStudioFeature;
    public final boolean mHasSplitPairFeature;
    public final boolean mIsFlipDevice;
    public final boolean mIsFoldDevice;
    public boolean mIsOpeningFullApp;
    public final boolean mIsTabletDevice;
    public ShellExecutor mMainExecutor;
    public ActivityManager.RunningTaskInfo mPendingEnterSplitTaskInfo;
    public float[] mPocketStudioRationBgColorFloat;
    public final SplitToggleHelper$$ExternalSyntheticLambda1 mResetIsSnappingToDismiss;
    public int mShellMainTid;
    public int mStartType;
    public int mSystemUiPid;
    public int mExitType = 0;
    public boolean mInit = false;
    public int mPendingEnterSplitTaskId = 0;
    public int mStashPositionInMinimized = -1;
    public int mEnterMinimizedType = -1;
    public int mEnterNormalType = -1;
    public int mExitSplitType = -1;
    public int mNeedNotGoLegacyReason = 0;
    public int mOpeningTaskId = -1;
    public boolean mIsSnappingToDismiss = false;

    public SplitToggleHelper() {
        boolean z = false;
        this.mHasLargeScreenFeature = false;
        this.mIsTabletDevice = false;
        this.mIsFoldDevice = false;
        this.mIsFlipDevice = false;
        this.mHasColorSplitFeature = false;
        this.mHasSplitPairFeature = false;
        this.mHasPocketStudioFeature = false;
        SplitToggleHelper$$ExternalSyntheticLambda1 splitToggleHelper$$ExternalSyntheticLambda1 = new SplitToggleHelper$$ExternalSyntheticLambda1(12);
        splitToggleHelper$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mResetIsSnappingToDismiss = splitToggleHelper$$ExternalSyntheticLambda1;
        this.mContext = AppGlobals.getInitialApplication();
        boolean zHasFeature = OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.fold");
        this.mIsFoldDevice = zHasFeature;
        boolean zHasFeature2 = OplusFeatureConfigManager.getInstance().hasFeature(FantasyWindowDBConstants.FEATURE_TABLET);
        this.mIsTabletDevice = zHasFeature2;
        boolean zHasFeature3 = OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.fold_remap_display_disabled");
        this.mIsFlipDevice = zHasFeature3;
        boolean z2 = ENABLE_LARGE_SCREEN_FEATURE && (zHasFeature || zHasFeature2) && !zHasFeature3;
        this.mHasLargeScreenFeature = z2;
        this.mHasSplitPairFeature = ENABLE_PAIR_SPLIT_FEATURE && z2;
        if (ENABLE_COLOR_SPLIT_FEATURE && OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.color_split_feature")) {
            z = true;
        }
        this.mHasColorSplitFeature = z;
        this.mHasPocketStudioFeature = OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.pocketstudio.support");
    }

    public static SplitToggleHelper getInstance() {
        if (sInstance == null) {
            synchronized (SplitToggleHelper.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new SplitToggleHelper();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public static boolean isWhiteSwanDevice() {
        String str = SystemProperties.get("ro.product.model");
        return "PGU110".equals(str) || "CPH2439".equals(str);
    }

    public static void showToastInBackgroundExecutor(Toast toast) {
        ShellExecutor executor;
        if (toast == null || (executor = ShellBackgroundThread.getExecutor()) == null) {
            return;
        }
        SplitToggleHelper$$ExternalSyntheticLambda10 splitToggleHelper$$ExternalSyntheticLambda10 = new SplitToggleHelper$$ExternalSyntheticLambda10(0);
        splitToggleHelper$$ExternalSyntheticLambda10.f$0 = toast;
        VarHandle.storeStoreFence();
        executor.executeDelayed(splitToggleHelper$$ExternalSyntheticLambda10, 1900L);
        SplitToggleHelper$$ExternalSyntheticLambda10 splitToggleHelper$$ExternalSyntheticLambda102 = new SplitToggleHelper$$ExternalSyntheticLambda10(1);
        splitToggleHelper$$ExternalSyntheticLambda102.f$0 = toast;
        VarHandle.storeStoreFence();
        executor.execute(splitToggleHelper$$ExternalSyntheticLambda102);
    }

    public final void exitSplitScreenMode$1(int i) {
        if (this.mDivider == null) {
            LogUtil.debugD("SplitToggleHelper", "exitSplitScreenMode error, SplitToggleHelper is not ready");
            return;
        }
        ShellExecutor shellExecutor = this.mMainExecutor;
        SplitToggleHelper$$ExternalSyntheticLambda0 splitToggleHelper$$ExternalSyntheticLambda0 = new SplitToggleHelper$$ExternalSyntheticLambda0(2);
        splitToggleHelper$$ExternalSyntheticLambda0.f$0 = this;
        splitToggleHelper$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        shellExecutor.execute(splitToggleHelper$$ExternalSyntheticLambda0);
    }

    public int getEnterMinimizedType() {
        return this.mEnterMinimizedType;
    }

    public int getEnterNormalType() {
        return this.mEnterNormalType;
    }

    public int getExitSplitType() {
        return this.mExitSplitType;
    }

    public int getExitType() {
        return this.mExitType;
    }

    public int getNotGoLegacyReason() {
        return this.mNeedNotGoLegacyReason;
    }

    public int getPendingEnterSplitTaskId() {
        return this.mPendingEnterSplitTaskId;
    }

    public ActivityManager.RunningTaskInfo getPendingEnterSplitTaskInfo() {
        return this.mPendingEnterSplitTaskInfo;
    }

    public void getProcessInfo() {
        ShellExecutor shellExecutor = this.mMainExecutor;
        SplitToggleHelper$$ExternalSyntheticLambda1 splitToggleHelper$$ExternalSyntheticLambda1 = new SplitToggleHelper$$ExternalSyntheticLambda1(5);
        splitToggleHelper$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.execute(splitToggleHelper$$ExternalSyntheticLambda1);
    }

    public int getShellMainTid() {
        return this.mShellMainTid;
    }

    public HashMap getSplitAppName() {
        SplitScreenController splitScreenController = this.mDivider;
        if (splitScreenController != null) {
            return splitScreenController.getExtImpl().getSplitAppName();
        }
        LogUtil.debugD("SplitToggleHelper", "getSplitAppName error, SplitToggleHelper is not ready");
        return null;
    }

    public int getStartType() {
        return this.mStartType;
    }

    public int getStashPositionInMinimized() {
        return this.mStashPositionInMinimized;
    }

    public int getSystemUiPid() {
        return this.mSystemUiPid;
    }

    public final boolean hookPocketStudioRotateBgColor(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        if (!FlexibleWindowManager.getInstance().isInPocketStudio(0)) {
            return false;
        }
        LogUtil.debugD("SplitToggleHelper", "rotation in PocketStudio");
        if (this.mPocketStudioRationBgColorFloat == null) {
            this.mPocketStudioRationBgColorFloat = new float[]{color.red(), 0.0f, 0.0f};
            Color color = POCKET_STUDIO_ROTATION_BG_COLOR;
            this.mPocketStudioRationBgColorFloat[1] = color.green();
            this.mPocketStudioRationBgColorFloat[2] = color.blue();
        }
        transaction.setColor(surfaceControl, this.mPocketStudioRationBgColorFloat);
        return true;
    }

    public final boolean isSplitScreenAvailable(int i, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        boolean zHasSystemFeature;
        boolean zContainsKey;
        boolean zIsScreenshotEdit;
        SplitScreenTransitionExt splitTransitionExt;
        SplitScreenTransitions.DismissSession pendingDismiss;
        OplusZoomWindowInfo currentZoomWindowState;
        int i2 = 0;
        if (runningTaskInfo == null) {
            Log.d("SplitToggleHelper", "runningTaskInfo is null, cannot enter split screen");
            return false;
        }
        try {
            zHasSystemFeature = AppGlobals.getPackageManager().hasSystemFeature("oplus.customize.splitscreen.disable", 0);
        } catch (Exception unused) {
            Log.e("SplitToggleHelper", "hasForbidScreenScreenFeature RemoteException");
            zHasSystemFeature = false;
        }
        if (zHasSystemFeature) {
            Log.d("SplitToggleHelper", "split screen is disabled for enterprise order");
            return false;
        }
        try {
            if (Settings.Secure.getInt(AppGlobals.getInitialApplication().getContentResolver(), "forbid_splitscreen_by_ep", 0) == 1) {
                Log.d("SplitToggleHelper", "split screen is disabled by enterprise development platform");
                return false;
            }
        } catch (Exception unused2) {
            Log.e("SplitToggleHelper", "isEnterpriseDisableSplitScreen error");
        }
        try {
            if (Settings.System.getInt(AppGlobals.getInitialApplication().getContentResolver(), "super_powersave_launcher_enter", 0) == 1) {
                Log.d("SplitToggleHelper", "split screen is disabled by super power save");
                return false;
            }
        } catch (Exception unused3) {
            Log.e("SplitToggleHelper", "isSuperPowerSaveDisableSplitScreen error");
        }
        Context context = this.mContext;
        Method method = SplitScreenUtils.sSetDarkFilterMethod;
        ContentResolver contentResolver = context.getContentResolver();
        if (Settings.Global.getInt(contentResolver, "device_provisioned", 0) == 0 || Settings.Secure.getInt(contentResolver, "user_setup_complete", 0) == 0) {
            return false;
        }
        int i3 = this.mStartType;
        if ((i3 == 1 || i3 == 6) ? !SplitScreenFingersObserver.getInstance().mIsSplitScreenFingersEnabled : false) {
            Log.d("SplitToggleHelper", "isToggleFromServiceWhenSwitchOff Return");
            return false;
        }
        int i4 = this.mStartType;
        if (i4 == 6 || i4 == 1) {
            boolean z2 = this.mContext.getResources().getConfiguration().orientation == 2;
            if (this.mIsTabletDevice && !z2) {
                ShellExecutor shellExecutor = this.mMainExecutor;
                SplitToggleHelper$$ExternalSyntheticLambda0 splitToggleHelper$$ExternalSyntheticLambda0 = new SplitToggleHelper$$ExternalSyntheticLambda0(i2);
                splitToggleHelper$$ExternalSyntheticLambda0.f$0 = this;
                splitToggleHelper$$ExternalSyntheticLambda0.f$1 = i;
                VarHandle.storeStoreFence();
                shellExecutor.execute(splitToggleHelper$$ExternalSyntheticLambda0);
                return false;
            }
        }
        if (!OplusZoomFeature.getInstance().hasShellZoomFeature() && !this.mHasLargeScreenFeature && (currentZoomWindowState = OplusZoomWindowManager.getInstance().getCurrentZoomWindowState()) != null && currentZoomWindowState.windowShown) {
            showToast(R.string.oplus_split_screen_freeform_failed_to_dock_text, 0, i);
            Log.d("SplitToggleHelper", "Freeform mode Return");
            return false;
        }
        ComponentName componentName = runningTaskInfo.topActivity;
        if (componentName != null && "com.oplus.safecenter/.privacy.view.password.AppUnlockPasswordActivity".equals(componentName.flattenToShortString())) {
            if (z) {
                showToast(R.string.recents_incompatible_app_message, 0, i);
            }
            Log.d("SplitToggleHelper", "Privacy Password Activity Return");
            return false;
        }
        ComponentName componentName2 = runningTaskInfo.topActivity;
        if (componentName2 != null && "com.market.heydemo".equals(componentName2.getPackageName()) && i == 1) {
            getInstance().getClass();
            if (isWhiteSwanDevice()) {
                Log.d("SplitToggleHelper", "com.market.heydemo Return");
                return false;
            }
        }
        if (runningTaskInfo.getWindowingMode() == 115) {
            Log.d("SplitToggleHelper", "bracket mode return");
            return false;
        }
        ComponentName topActivityComponentName = null;
        if (!new OplusRunningTaskInfo().getIsSupportSplitScreenMultiWindow()) {
            int activityType = runningTaskInfo.configuration.windowConfiguration.getActivityType();
            if (z) {
                if (activityType == 2) {
                    int i5 = this.mStartType;
                    if (i5 == 1) {
                        if (this.mHasLargeScreenFeature) {
                            showToast(R.string.oplus_open_splitscreen_launcher_message_largescreen, 0, i);
                        } else {
                            showToast(R.string.oplus_open_splitscreen_launcher_message, 0, i);
                        }
                    } else if (i5 == 2) {
                        showToast(R.string.oplus_open_splitscreen_menu_message, 0, i);
                    }
                } else if (activityType != 3) {
                    showDismissingDockedStackToast(runningTaskInfo, i);
                }
                Context context2 = this.mContext;
                try {
                    topActivityComponentName = new OplusActivityManager().getTopActivityComponentName();
                } catch (RemoteException e) {
                    LogUtil.debugD("SplitScreenUtils", "getCurrentTopPackageName: " + e.getMessage());
                }
                StackDividerStatisticUtils.onSplitScreenUndockInfo(context2, 0, topActivityComponentName != null ? topActivityComponentName.getPackageName() : "");
            }
            Log.d("SplitToggleHelper", "runningtask is unDockable Return");
            return false;
        }
        SplitScreenAppConfig splitScreenAppConfig = SplitScreenAppConfig.getInstance();
        try {
            topActivityComponentName = new OplusActivityManager().getTopActivityComponentName();
        } catch (RemoteException e2) {
            LogUtil.debugD("SplitScreenUtils", "getCurrentTopActivityNameInActivityStack: " + e2.getMessage());
        }
        String className = topActivityComponentName != null ? topActivityComponentName.getClassName() : "";
        splitScreenAppConfig.getClass();
        if (TextUtils.isEmpty(className)) {
            zContainsKey = false;
        } else {
            synchronized (splitScreenAppConfig.mLock) {
                zContainsKey = splitScreenAppConfig.mMap.containsKey(SplitScreenAppConfig.Item.getTag("full", className));
            }
        }
        if (zContainsKey) {
            if (z) {
                showToast(R.string.oplus_split_incompatible_activity_message, 1, i);
            }
            Log.d("SplitToggleHelper", "isForceFullScreenActivity Return");
            return false;
        }
        if (Settings.Global.getInt(this.mContext.getContentResolver(), "children_mode_on", 0) == 1 || Settings.Global.getInt(this.mContext.getContentResolver(), CommonSettingsValueProxy.KEY_STUDY_CENTER_MODE, 0) == 1) {
            Log.d("SplitToggleHelper", "Child/Study mode Return");
            return false;
        }
        try {
            zIsScreenshotEdit = ((OplusScreenshotManager) this.mContext.getSystemService("color_screenshot")).isScreenshotEdit();
        } catch (Error | Exception e3) {
            LogUtil.debugD("SplitToggleHelper", "isSnapshotEditing error, " + e3);
            zIsScreenshotEdit = false;
        }
        if (zIsScreenshotEdit) {
            Log.d("SplitToggleHelper", "isSnapshotEditing Return");
            return false;
        }
        if (OplusScreenDragUtil.isDragState()) {
            this.mContext.setTheme(com.android.systemui.R.style.Theme_COUI_Green);
            if (z) {
                showToast(R.string.oplus_dock_from_smallscreenmode_message, 0, i);
            }
            Log.d("SplitToggleHelper", "isDragState Return");
            return false;
        }
        if (OplusMirageWindowManager.getInstance().isMirageWindowShow()) {
            Log.d("SplitToggleHelper", "isMirageWindowShow Return");
            return false;
        }
        if (this.mOpeningTaskId == runningTaskInfo.taskId && this.mIsOpeningFullApp) {
            Log.d("SplitToggleHelper", "it's opening full app, toggle later.");
            return false;
        }
        SplitScreenController splitScreenController = this.mDivider;
        if (splitScreenController != null && splitScreenController.getTransitionHandler().getExtImpl().isTargetStartingWindowOnTop() && this.mDivider.getTransitionHandler().getExtImpl().getTargetStartingWindowTaskId() == runningTaskInfo.taskId) {
            Log.d("SplitToggleHelper", "it's showing target startingWindow, toggle later.");
            return false;
        }
        SplitScreenController splitScreenController2 = this.mDivider;
        if (splitScreenController2 == null || splitScreenController2.getTransitionHandler() == null || this.mDivider.getTransitionHandler().getExtImpl() == null || (splitTransitionExt = this.mDivider.getTransitionHandler().getExtImpl().getSplitTransitionExt()) == null || (pendingDismiss = splitTransitionExt.getPendingDismiss()) == null) {
            return true;
        }
        SplitScreenTransitionExt.DismissSessionWrapper dismissTransitionWrapper = splitTransitionExt.getDismissTransitionWrapper(pendingDismiss);
        if (dismissTransitionWrapper == null || !dismissTransitionWrapper.isDirtySession()) {
            Log.d("SplitToggleHelper", "it's doing dismissTransition, toggle later.");
            return false;
        }
        Log.d("SplitToggleHelper", "it's dirty dismissTransition, toggle split screen.");
        return true;
    }

    public void setAppReLaunchRequest(boolean z) {
    }

    public int setEnterMinimizedType(int i) {
        LogUtil.debugD("SplitToggleHelper", "setEnterMinimizedType " + i, true);
        if (i == -1) {
            AppLockManager.getInstance().setStartFromSafeControl(false);
        }
        this.mEnterMinimizedType = i;
        return i;
    }

    public int setEnterNormalType(int i) {
        LogUtil.debugD("SplitToggleHelper", "setEnterNormalType " + i, true);
        if (i == -1) {
            AppLockManager.getInstance().setStartFromSafeControl(false);
        }
        this.mEnterNormalType = i;
        return i;
    }

    public void setExitFromSafeCenter(boolean z) {
    }

    public int setExitSplitType(int i) {
        LogUtil.debugD("SplitToggleHelper", "setExitSplitType " + i, true);
        this.mExitSplitType = i;
        return i;
    }

    public void setExitType(int i) {
        this.mExitType = i;
    }

    public void setIsOpeningFullApp(int i) {
        this.mIsOpeningFullApp = true;
        this.mOpeningTaskId = i;
    }

    public void setNeedGoLegacy(int i) {
        LogUtil.debugD("SplitToggleHelper", "setNeedGoLegacy false, for reason ".concat(i != 1 ? i != 2 ? i != 3 ? ListPopupWindow$$ExternalSyntheticOutline0.m(i, "unknown reason, type int = ") : "LEGACY_SWITCH_FOR_ENTER_FROM_PAIR_INTENT" : "LEGACY_SWITCH_FOR_EXIT_BY_APP_FINISH" : "LEGACY_SWITCH_FOR_ENTER_FROM_RECENT"), true);
        this.mNeedNotGoLegacyReason = i;
    }

    public void setPendingEnterSplitTaskId(int i) {
        this.mPendingEnterSplitTaskId = i;
    }

    public void setPendingEnterSplitTaskInfo(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mPendingEnterSplitTaskInfo = runningTaskInfo;
    }

    public void setStartType(int i) {
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setStartType type:", " (");
        sbM.append(Debug.getCallers(6));
        sbM.append(")");
        Log.d("SplitToggleHelper", sbM.toString());
        this.mStartType = i;
    }

    public void setStashPositionInMinimized(int i) {
        this.mStashPositionInMinimized = i;
    }

    public final void showAppNotSupportWarn(int i, String str) {
        PackageManager packageManager = this.mContext.getPackageManager();
        CharSequence charSequenceLoadLabel = null;
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                charSequenceLoadLabel = applicationInfo.loadLabel(packageManager);
            }
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("getApplicationInfo error:", "SplitToggleHelper", e);
        }
        Log.d("SplitToggleHelper", "showNotSupportWarn for:" + ((Object) charSequenceLoadLabel));
        ShellExecutor shellExecutor = this.mMainExecutor;
        SplitToggleHelper$$ExternalSyntheticLambda3 splitToggleHelper$$ExternalSyntheticLambda3 = new SplitToggleHelper$$ExternalSyntheticLambda3();
        splitToggleHelper$$ExternalSyntheticLambda3.f$0 = this;
        splitToggleHelper$$ExternalSyntheticLambda3.f$1 = false;
        splitToggleHelper$$ExternalSyntheticLambda3.f$2 = charSequenceLoadLabel;
        splitToggleHelper$$ExternalSyntheticLambda3.f$3 = i;
        VarHandle.storeStoreFence();
        shellExecutor.execute(splitToggleHelper$$ExternalSyntheticLambda3);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showDismissingDockedStackToast(android.app.ActivityManager.RunningTaskInfo r7, int r8) {
        /*
            r6 = this;
            java.lang.reflect.Method r0 = com.oplus.splitscreen.util.SplitScreenUtils.sSetDarkFilterMethod
            r0 = 2
            java.lang.String r1 = ""
            if (r7 != 0) goto L8
            goto L13
        L8:
            int r2 = r7.topActivityType
            if (r2 == r0) goto L13
            android.content.pm.ActivityInfo r2 = r7.topActivityInfo
            android.content.pm.ApplicationInfo r2 = r2.applicationInfo
            java.lang.String r2 = r2.packageName
            goto L14
        L13:
            r2 = r1
        L14:
            int r3 = r7.userId
            com.oplus.app.OPlusAccessControlManager r4 = com.oplus.app.OPlusAccessControlManager.getInstance()     // Catch: java.lang.Exception -> L36
            java.lang.String r5 = "type_hide"
            java.util.Map r3 = r4.getAccessControlAppsInfo(r5, r3)     // Catch: java.lang.Exception -> L36
            if (r3 == 0) goto L3f
            java.util.Set r3 = r3.keySet()     // Catch: java.lang.Exception -> L36
            boolean r2 = r3.contains(r2)     // Catch: java.lang.Exception -> L36
            if (r2 == 0) goto L3f
            android.content.Context r7 = r6.mContext
            int r0 = com.android.wm.shell.R.string.oplus_split_screen_for_hide_app_failed_to_dock_text
            java.lang.String r7 = r7.getString(r0)
            goto L8a
        L36:
            r2 = move-exception
            java.lang.String r3 = "com.oplus.splitscreen.SplitScreenDragUtils"
            java.lang.String r4 = "queryPrivacyAppList ex"
            com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m(r4, r3, r2)
        L3f:
            android.content.Context r2 = r6.mContext
            int r3 = r7.topActivityType     // Catch: java.lang.Exception -> L59
            if (r3 == r0) goto L6d
            android.content.pm.PackageManager r0 = r2.getPackageManager()     // Catch: java.lang.Exception -> L59
            android.content.pm.ActivityInfo r7 = r7.topActivityInfo     // Catch: java.lang.Exception -> L59
            android.content.pm.ApplicationInfo r7 = r7.applicationInfo     // Catch: java.lang.Exception -> L59
            java.lang.CharSequence r7 = r0.getApplicationLabel(r7)     // Catch: java.lang.Exception -> L59
            if (r7 != 0) goto L54
            goto L6d
        L54:
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Exception -> L59
            goto L6d
        L59:
            r7 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "getRunningTaskLabel"
            r0.<init>(r2)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r0 = "SplitScreenUtils"
            com.oplus.splitscreen.util.LogUtil.debugD(r0, r7)
        L6d:
            boolean r7 = android.text.TextUtils.isEmpty(r1)
            android.content.Context r0 = r6.mContext
            if (r7 == 0) goto L7c
            int r7 = com.android.wm.shell.R.string.recents_incompatible_app_message
            java.lang.String r7 = r0.getString(r7)
            goto L8a
        L7c:
            int r7 = com.android.wm.shell.R.string.oplus_split_screen_failed_to_dock_text
            java.lang.String r7 = r0.getString(r7)
            java.lang.Object[] r0 = new java.lang.Object[]{r1}
            java.lang.String r7 = java.lang.String.format(r7, r0)
        L8a:
            r6.showToast(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.splitscreen.SplitToggleHelper.showDismissingDockedStackToast(android.app.ActivityManager$RunningTaskInfo, int):void");
    }

    public final void showNotSupportFlexibleTaskToast(String str) {
        ShellExecutor shellExecutor = this.mMainExecutor;
        SplitToggleHelper$$ExternalSyntheticLambda6 splitToggleHelper$$ExternalSyntheticLambda6 = new SplitToggleHelper$$ExternalSyntheticLambda6(0);
        splitToggleHelper$$ExternalSyntheticLambda6.f$0 = this;
        splitToggleHelper$$ExternalSyntheticLambda6.f$1 = str;
        VarHandle.storeStoreFence();
        shellExecutor.execute(splitToggleHelper$$ExternalSyntheticLambda6);
    }

    public final void showToast(CharSequence charSequence, int i) {
        if (i == 2) {
            return;
        }
        showToastInBackgroundExecutor(Toast.makeText(this.mContext, charSequence, 0));
    }

    public final void toggleSplitScreenMode(int i) {
        if (this.mDivider == null) {
            LogUtil.debugD("SplitToggleHelper", "toggleSplitScreenMode error, SplitToggleHelper is not ready");
            return;
        }
        int i2 = 2;
        boolean z = this.mHasLargeScreenFeature;
        if (z) {
            int i3 = (-268435456) & i;
            if (i3 == 268435456) {
                Executor mainExecutor = this.mContext.getMainExecutor();
                SplitToggleHelper$$ExternalSyntheticLambda1 splitToggleHelper$$ExternalSyntheticLambda1 = new SplitToggleHelper$$ExternalSyntheticLambda1(i2);
                splitToggleHelper$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                mainExecutor.execute(splitToggleHelper$$ExternalSyntheticLambda1);
                return;
            }
            if (i3 == 536870912) {
                Executor mainExecutor2 = this.mContext.getMainExecutor();
                SplitToggleHelper$$ExternalSyntheticLambda1 splitToggleHelper$$ExternalSyntheticLambda12 = new SplitToggleHelper$$ExternalSyntheticLambda1(3);
                splitToggleHelper$$ExternalSyntheticLambda12.f$0 = this;
                VarHandle.storeStoreFence();
                mainExecutor2.execute(splitToggleHelper$$ExternalSyntheticLambda12);
                return;
            }
            if (i3 == 1073741824) {
                Executor mainExecutor3 = this.mContext.getMainExecutor();
                SplitToggleHelper$$ExternalSyntheticLambda1 splitToggleHelper$$ExternalSyntheticLambda13 = new SplitToggleHelper$$ExternalSyntheticLambda1(4);
                splitToggleHelper$$ExternalSyntheticLambda13.f$0 = this;
                VarHandle.storeStoreFence();
                mainExecutor3.execute(splitToggleHelper$$ExternalSyntheticLambda13);
                return;
            }
        }
        if (ReflectionHelper.FlexibleWindowManager_isSupportPocketStudio(this.mContext)) {
            LogUtil.d("SplitToggleHelper", "support PocketStudio mode");
            return;
        }
        if (i == 2 && z) {
            LogUtil.debugD("SplitToggleHelper", "toggleSplitScreenMode from menu, ignore");
            return;
        }
        ShellExecutor shellExecutor = this.mMainExecutor;
        SplitToggleHelper$$ExternalSyntheticLambda0 splitToggleHelper$$ExternalSyntheticLambda0 = new SplitToggleHelper$$ExternalSyntheticLambda0(1);
        splitToggleHelper$$ExternalSyntheticLambda0.f$0 = this;
        splitToggleHelper$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        shellExecutor.execute(splitToggleHelper$$ExternalSyntheticLambda0);
    }

    public final void showToast(int i, int i2, int i3) {
        if (i3 == 2) {
            return;
        }
        showToastInBackgroundExecutor(Toast.makeText(this.mContext, i, i2));
    }
}
