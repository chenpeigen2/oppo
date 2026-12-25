package com.oplus.splitscreen;

import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.hardware.HardwareBuffer;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.oplus.splitremind.SplitRemindController;
import com.oplus.splitscreen.IOplusStackDividerConnection;
import com.oplus.splitscreen.applock.AppLockManager;
import com.oplus.splitscreen.applock.PendingStartInfo;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.splitscreen.util.StackDividerStatisticUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class StackDividerService extends IOplusStackDividerConnection.Stub {
    private static final int DISMISS_SPLIT_SCREEN_FROM_MIRGE_MODE = 8;
    private static final int DISMISS_SPLIT_SCREEN_FROM_SUPER_POWER = 6;
    private static final int DISMISS_SPLIT_SCREEN_FROM_ZOOM_MODE = 9;
    private static final String TAG = "StackDividerService";
    private Handler mHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class LazyHolder {
        public static final StackDividerService INSTANCE = new StackDividerService(0);
    }

    public /* synthetic */ StackDividerService(int i) {
        this();
    }

    public static StackDividerService getInstance() {
        return LazyHolder.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$breakPairedTaskInRecent$8(SplitScreenController splitScreenController, int i, int i2) {
        splitScreenController.getExtImpl().breakPairedTaskInRecent(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$dismissSplitScreenMode$0(int i, SplitToggleHelper splitToggleHelper) {
        LogUtil.debugD(TAG, "dismiss split-screen type: " + i);
        if (i == 6) {
            splitToggleHelper.exitSplitScreenMode$1(10);
            return;
        }
        if (i == 5) {
            splitToggleHelper.exitSplitScreenMode$1(11);
            return;
        }
        if (i == 8) {
            splitToggleHelper.exitSplitScreenMode$1(8);
        } else if (i == 9) {
            splitToggleHelper.exitSplitScreenMode$1(8);
        } else {
            splitToggleHelper.exitSplitScreenMode$1(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$exitSplitScreen$7(SplitScreenController splitScreenController, int i, int i2) {
        splitScreenController.getExtImpl().exitSplitScreenByType(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$moveTaskAndIntentActivityToSplitScreen$6(SplitScreenController splitScreenController, ActivityManager.RunningTaskInfo runningTaskInfo, HardwareBuffer hardwareBuffer, int i, boolean z, int i2, PendingIntent pendingIntent, Intent intent, Bundle bundle, int i3) {
        splitScreenController.getExtImpl().moveToSplitScreen(runningTaskInfo, hardwareBuffer, i, z, i2, pendingIntent, intent, bundle, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$moveTasksToSplitStages$4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$moveToSplitScreen$5(SplitScreenController splitScreenController, int i, PendingIntent pendingIntent, Intent intent, Bundle bundle, int i2) {
        splitScreenController.getExtImpl().moveToSplitScreen(i, pendingIntent, intent, bundle, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startIntent$3(SplitScreenController splitScreenController, PendingIntent pendingIntent, Intent intent, int i, Bundle bundle) {
        splitScreenController.startIntent(pendingIntent, ActivityManager.getCurrentUser(), intent, i, bundle, null, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startPairIntent$2(Bundle bundle, SplitScreenController splitScreenController, Intent intent, Intent intent2, int i, int i2) {
        PendingStartInfo currentStartInfo;
        AppLockManager.getInstance().updateStartFromSafeControl(bundle);
        splitScreenController.getExtImpl().startPairIntent(intent, intent2, i, i2, (!AppLockManager.getInstance().getStartFromSafeControl() || (currentStartInfo = AppLockManager.getInstance().getCurrentStartInfo()) == null) ? 0 : currentStartInfo.sidePosition, bundle);
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void breakPairedTaskInRecent(int i, int i2) {
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        if (splitScreenController != null) {
            ShellExecutor remoteCallExecutor = splitScreenController.getRemoteCallExecutor();
            StackDividerService$$ExternalSyntheticLambda0 stackDividerService$$ExternalSyntheticLambda0 = new StackDividerService$$ExternalSyntheticLambda0(1);
            stackDividerService$$ExternalSyntheticLambda0.f$0 = splitScreenController;
            stackDividerService$$ExternalSyntheticLambda0.f$1 = i;
            stackDividerService$$ExternalSyntheticLambda0.f$2 = i2;
            VarHandle.storeStoreFence();
            remoteCallExecutor.execute(stackDividerService$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void dismissSplitScreenMode(int i) {
        SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        if (splitScreenController == null) {
            return;
        }
        ShellExecutor remoteCallExecutor = splitScreenController.getRemoteCallExecutor();
        StackDividerService$$ExternalSyntheticLambda8 stackDividerService$$ExternalSyntheticLambda8 = new StackDividerService$$ExternalSyntheticLambda8();
        stackDividerService$$ExternalSyntheticLambda8.f$0 = i;
        stackDividerService$$ExternalSyntheticLambda8.f$1 = splitToggleHelper;
        VarHandle.storeStoreFence();
        remoteCallExecutor.execute(stackDividerService$$ExternalSyntheticLambda8);
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void enterSplitScreenNormal() {
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        if (splitScreenController != null) {
            Log.d(TAG, "enterSplitScreenNormal");
            splitScreenController.getTransitionHandler().getExtImpl().setNeedEnterSplitScreenNormal(true);
        }
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void exitSplitScreen(int i, int i2) {
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        if (splitScreenController != null) {
            ShellExecutor remoteCallExecutor = splitScreenController.getRemoteCallExecutor();
            StackDividerService$$ExternalSyntheticLambda0 stackDividerService$$ExternalSyntheticLambda0 = new StackDividerService$$ExternalSyntheticLambda0(0);
            stackDividerService$$ExternalSyntheticLambda0.f$0 = splitScreenController;
            stackDividerService$$ExternalSyntheticLambda0.f$1 = i;
            stackDividerService$$ExternalSyntheticLambda0.f$2 = i2;
            VarHandle.storeStoreFence();
            remoteCallExecutor.execute(stackDividerService$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void matainSplitState(boolean z) {
        BluetoothUtils$$ExternalSyntheticOutline0.m("test matainSplitState:", TAG, z);
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void moveTaskAndIntentActivityToSplitScreen(ActivityManager.RunningTaskInfo runningTaskInfo, HardwareBuffer hardwareBuffer, int i, boolean z, int i2, PendingIntent pendingIntent, Intent intent, Bundle bundle, int i3) {
        OplusRunningTaskInfo oplusRunningTaskInfo = new OplusRunningTaskInfo();
        if (runningTaskInfo != null && !oplusRunningTaskInfo.getIsSupportSplitScreenMultiWindow()) {
            SplitToggleHelper.getInstance().showAppNotSupportWarn(-1, runningTaskInfo.topActivity.getPackageName());
            return;
        }
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        if (splitScreenController != null) {
            ShellExecutor remoteCallExecutor = splitScreenController.getRemoteCallExecutor();
            StackDividerService$$ExternalSyntheticLambda2 stackDividerService$$ExternalSyntheticLambda2 = new StackDividerService$$ExternalSyntheticLambda2();
            stackDividerService$$ExternalSyntheticLambda2.f$0 = splitScreenController;
            stackDividerService$$ExternalSyntheticLambda2.f$1 = runningTaskInfo;
            stackDividerService$$ExternalSyntheticLambda2.f$2 = hardwareBuffer;
            stackDividerService$$ExternalSyntheticLambda2.f$3 = i;
            stackDividerService$$ExternalSyntheticLambda2.f$4 = z;
            stackDividerService$$ExternalSyntheticLambda2.f$5 = i2;
            stackDividerService$$ExternalSyntheticLambda2.f$6 = pendingIntent;
            stackDividerService$$ExternalSyntheticLambda2.f$7 = intent;
            stackDividerService$$ExternalSyntheticLambda2.f$8 = bundle;
            stackDividerService$$ExternalSyntheticLambda2.f$9 = i3;
            VarHandle.storeStoreFence();
            remoteCallExecutor.execute(stackDividerService$$ExternalSyntheticLambda2);
        }
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void moveTaskToSplitStage(int i, boolean z) {
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void moveTasksToSplitStages(int i, int i2, int i3, int i4) {
        Log.d(TAG, "test moveTasksToSplitStages");
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        if (splitScreenController != null) {
            splitScreenController.getRemoteCallExecutor().execute(new StackDividerService$$ExternalSyntheticLambda1());
        }
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void moveToSplitScreen(int i, PendingIntent pendingIntent, Intent intent, Bundle bundle, int i2) {
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        if (splitScreenController != null) {
            ShellExecutor remoteCallExecutor = splitScreenController.getRemoteCallExecutor();
            StackDividerService$$ExternalSyntheticLambda4 stackDividerService$$ExternalSyntheticLambda4 = new StackDividerService$$ExternalSyntheticLambda4(0);
            stackDividerService$$ExternalSyntheticLambda4.f$0 = splitScreenController;
            stackDividerService$$ExternalSyntheticLambda4.f$1 = i;
            stackDividerService$$ExternalSyntheticLambda4.f$2 = pendingIntent;
            stackDividerService$$ExternalSyntheticLambda4.f$3 = intent;
            stackDividerService$$ExternalSyntheticLambda4.f$4 = bundle;
            stackDividerService$$ExternalSyntheticLambda4.f$5 = i2;
            VarHandle.storeStoreFence();
            remoteCallExecutor.execute(stackDividerService$$ExternalSyntheticLambda4);
        }
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public boolean needInterceptStartForSplitScreen(String str, String str2, boolean z) {
        Log.d(TAG, "needInterceptStartForSplitScreen  calledPkg:" + str2 + " targetPkg:" + str);
        SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
        SplitScreenController splitScreenController = splitToggleHelper.mDivider;
        if (splitScreenController == null || str == null || !splitScreenController.getTransitionHandler().getExtImpl().getPkgInMinimized().equals(str) || splitToggleHelper.mDivider.getTransitionHandler().getExtImpl().getPkgInMinimized().equals(str2)) {
            return false;
        }
        LogUtil.debugD("SplitToggleHelper", "needInterceptStartForSplitScreen targetPkg = " + str + "calledPkg = " + str2);
        return true;
    }

    public void registerStackDivider(Context context, Handler handler) {
        LogUtil.debugD(TAG, "SystemUi registerStackDivider");
        try {
            this.mHandler = handler;
            ReflectionHelper.OplusSplitScreenManager_registerStackDivider(context, this);
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("registerStackDivider error: ", TAG, e);
        }
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void removeSplitRecommendation(IBinder iBinder) {
        SplitRemindController.getInstance(this.mHandler).removeSplitRecommendation(iBinder, "binder");
        Log.d(TAG, "removeSplitRecommendation");
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void setDividerShow(boolean z) {
        Log.d(TAG, "setDividerWindowShow:" + z);
        SplitToggleHelper.getInstance().getClass();
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void showEnterMinimizedToast() {
        Log.d(TAG, "showEnterMinimizedToast");
        SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
        ShellExecutor shellExecutor = splitToggleHelper.mMainExecutor;
        SplitToggleHelper$$ExternalSyntheticLambda1 splitToggleHelper$$ExternalSyntheticLambda1 = new SplitToggleHelper$$ExternalSyntheticLambda1(0);
        splitToggleHelper$$ExternalSyntheticLambda1.f$0 = splitToggleHelper;
        VarHandle.storeStoreFence();
        shellExecutor.execute(splitToggleHelper$$ExternalSyntheticLambda1);
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void showNotSupportSplitWarn(CharSequence charSequence, boolean z) {
        Log.d(TAG, "showNotSupportSplitWarn:" + ((Object) charSequence) + " isHidenApp:" + z);
        SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
        int i = splitToggleHelper.mStartType;
        ShellExecutor shellExecutor = splitToggleHelper.mMainExecutor;
        SplitToggleHelper$$ExternalSyntheticLambda3 splitToggleHelper$$ExternalSyntheticLambda3 = new SplitToggleHelper$$ExternalSyntheticLambda3();
        splitToggleHelper$$ExternalSyntheticLambda3.f$0 = splitToggleHelper;
        splitToggleHelper$$ExternalSyntheticLambda3.f$1 = z;
        splitToggleHelper$$ExternalSyntheticLambda3.f$2 = charSequence;
        splitToggleHelper$$ExternalSyntheticLambda3.f$3 = i;
        VarHandle.storeStoreFence();
        shellExecutor.execute(splitToggleHelper$$ExternalSyntheticLambda3);
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void showSplitRecommendationIfNeed(String str, String str2, ISplitRecommendationCallback iSplitRecommendationCallback, Bundle bundle) {
        SplitRemindController.getInstance(this.mHandler).showSplitRecommendationIfNeed(str, str2, iSplitRecommendationCallback, bundle);
        Log.d(TAG, "showSplitRecommendationIfNeed");
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void showSplitToast(int i, Bundle bundle) {
        SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
        splitToggleHelper.getClass();
        switch (i) {
            case 1:
                ShellExecutor shellExecutor = splitToggleHelper.mMainExecutor;
                SplitToggleHelper$$ExternalSyntheticLambda1 splitToggleHelper$$ExternalSyntheticLambda1 = new SplitToggleHelper$$ExternalSyntheticLambda1(8);
                splitToggleHelper$$ExternalSyntheticLambda1.f$0 = splitToggleHelper;
                VarHandle.storeStoreFence();
                shellExecutor.execute(splitToggleHelper$$ExternalSyntheticLambda1);
                break;
            case 2:
                if (bundle != null) {
                    CharSequence charSequence = bundle.getCharSequence("lable_name");
                    ShellExecutor shellExecutor2 = splitToggleHelper.mMainExecutor;
                    SplitToggleHelper$$ExternalSyntheticLambda6 splitToggleHelper$$ExternalSyntheticLambda6 = new SplitToggleHelper$$ExternalSyntheticLambda6(1);
                    splitToggleHelper$$ExternalSyntheticLambda6.f$0 = splitToggleHelper;
                    splitToggleHelper$$ExternalSyntheticLambda6.f$1 = charSequence;
                    VarHandle.storeStoreFence();
                    shellExecutor2.execute(splitToggleHelper$$ExternalSyntheticLambda6);
                    break;
                }
                break;
            case 3:
                ShellExecutor shellExecutor3 = splitToggleHelper.mMainExecutor;
                SplitToggleHelper$$ExternalSyntheticLambda1 splitToggleHelper$$ExternalSyntheticLambda12 = new SplitToggleHelper$$ExternalSyntheticLambda1(9);
                splitToggleHelper$$ExternalSyntheticLambda12.f$0 = splitToggleHelper;
                VarHandle.storeStoreFence();
                shellExecutor3.execute(splitToggleHelper$$ExternalSyntheticLambda12);
                break;
            case 4:
                ShellExecutor shellExecutor4 = splitToggleHelper.mMainExecutor;
                SplitToggleHelper$$ExternalSyntheticLambda1 splitToggleHelper$$ExternalSyntheticLambda13 = new SplitToggleHelper$$ExternalSyntheticLambda1(13);
                splitToggleHelper$$ExternalSyntheticLambda13.f$0 = splitToggleHelper;
                VarHandle.storeStoreFence();
                shellExecutor4.execute(splitToggleHelper$$ExternalSyntheticLambda13);
                break;
            case 5:
                ShellExecutor shellExecutor5 = splitToggleHelper.mMainExecutor;
                SplitToggleHelper$$ExternalSyntheticLambda1 splitToggleHelper$$ExternalSyntheticLambda14 = new SplitToggleHelper$$ExternalSyntheticLambda1(10);
                splitToggleHelper$$ExternalSyntheticLambda14.f$0 = splitToggleHelper;
                VarHandle.storeStoreFence();
                shellExecutor5.execute(splitToggleHelper$$ExternalSyntheticLambda14);
                break;
            case 6:
                ShellExecutor shellExecutor6 = splitToggleHelper.mMainExecutor;
                SplitToggleHelper$$ExternalSyntheticLambda1 splitToggleHelper$$ExternalSyntheticLambda15 = new SplitToggleHelper$$ExternalSyntheticLambda1(14);
                splitToggleHelper$$ExternalSyntheticLambda15.f$0 = splitToggleHelper;
                VarHandle.storeStoreFence();
                shellExecutor6.execute(splitToggleHelper$$ExternalSyntheticLambda15);
                break;
            case 7:
                ShellExecutor shellExecutor7 = splitToggleHelper.mMainExecutor;
                SplitToggleHelper$$ExternalSyntheticLambda1 splitToggleHelper$$ExternalSyntheticLambda16 = new SplitToggleHelper$$ExternalSyntheticLambda1(11);
                splitToggleHelper$$ExternalSyntheticLambda16.f$0 = splitToggleHelper;
                VarHandle.storeStoreFence();
                shellExecutor7.execute(splitToggleHelper$$ExternalSyntheticLambda16);
                break;
            case 8:
                ShellExecutor shellExecutor8 = splitToggleHelper.mMainExecutor;
                SplitToggleHelper$$ExternalSyntheticLambda1 splitToggleHelper$$ExternalSyntheticLambda17 = new SplitToggleHelper$$ExternalSyntheticLambda1(7);
                splitToggleHelper$$ExternalSyntheticLambda17.f$0 = splitToggleHelper;
                VarHandle.storeStoreFence();
                shellExecutor8.execute(splitToggleHelper$$ExternalSyntheticLambda17);
                break;
            case 9:
                ShellExecutor shellExecutor9 = splitToggleHelper.mMainExecutor;
                SplitToggleHelper$$ExternalSyntheticLambda1 splitToggleHelper$$ExternalSyntheticLambda18 = new SplitToggleHelper$$ExternalSyntheticLambda1(6);
                splitToggleHelper$$ExternalSyntheticLambda18.f$0 = splitToggleHelper;
                VarHandle.storeStoreFence();
                shellExecutor9.execute(splitToggleHelper$$ExternalSyntheticLambda18);
                break;
        }
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void startIntent(PendingIntent pendingIntent, Intent intent, int i, Bundle bundle) {
        LogUtil.debugD(TAG, "startIntent");
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        if (splitScreenController == null || splitScreenController.getExtImpl().startIntentInMinimize(pendingIntent, intent, i, bundle)) {
            return;
        }
        AppLockManager.getInstance().updateStartFromSafeControl(bundle);
        SplitToggleHelper.getInstance().setEnterMinimizedType(1);
        ShellExecutor remoteCallExecutor = splitScreenController.getRemoteCallExecutor();
        StackDividerService$$ExternalSyntheticLambda7 stackDividerService$$ExternalSyntheticLambda7 = new StackDividerService$$ExternalSyntheticLambda7();
        stackDividerService$$ExternalSyntheticLambda7.f$0 = splitScreenController;
        stackDividerService$$ExternalSyntheticLambda7.f$1 = pendingIntent;
        stackDividerService$$ExternalSyntheticLambda7.f$2 = intent;
        stackDividerService$$ExternalSyntheticLambda7.f$3 = i;
        stackDividerService$$ExternalSyntheticLambda7.f$4 = bundle;
        VarHandle.storeStoreFence();
        remoteCallExecutor.execute(stackDividerService$$ExternalSyntheticLambda7);
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void startPairIntent(Intent intent, Intent intent2, int i, int i2, Bundle bundle) {
        LogUtil.debugD(TAG, "startPairIntent");
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        if (splitScreenController != null) {
            ShellExecutor remoteCallExecutor = splitScreenController.getRemoteCallExecutor();
            StackDividerService$$ExternalSyntheticLambda4 stackDividerService$$ExternalSyntheticLambda4 = new StackDividerService$$ExternalSyntheticLambda4(1);
            stackDividerService$$ExternalSyntheticLambda4.f$4 = bundle;
            stackDividerService$$ExternalSyntheticLambda4.f$0 = splitScreenController;
            stackDividerService$$ExternalSyntheticLambda4.f$3 = intent;
            stackDividerService$$ExternalSyntheticLambda4.f$2 = intent2;
            stackDividerService$$ExternalSyntheticLambda4.f$1 = i;
            stackDividerService$$ExternalSyntheticLambda4.f$5 = i2;
            VarHandle.storeStoreFence();
            remoteCallExecutor.execute(stackDividerService$$ExternalSyntheticLambda4);
        }
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void startTask(int i, int i2, Bundle bundle) {
        LogUtil.debugD(TAG, "startTask taskId=" + i);
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        if (splitScreenController != null) {
            AppLockManager.getInstance().updateStartFromSafeControl(bundle);
            bundle.putInt("TYPE_ENTER_NIMIMIZED", 3);
            ShellExecutor remoteCallExecutor = splitScreenController.getRemoteCallExecutor();
            StackDividerService$$ExternalSyntheticLambda5 stackDividerService$$ExternalSyntheticLambda5 = new StackDividerService$$ExternalSyntheticLambda5();
            stackDividerService$$ExternalSyntheticLambda5.f$0 = splitScreenController;
            stackDividerService$$ExternalSyntheticLambda5.f$1 = i;
            stackDividerService$$ExternalSyntheticLambda5.f$2 = i2;
            stackDividerService$$ExternalSyntheticLambda5.f$3 = bundle;
            VarHandle.storeStoreFence();
            remoteCallExecutor.execute(stackDividerService$$ExternalSyntheticLambda5);
            StackDividerStatisticUtils.onSplitScreenLaunched(3, splitScreenController.getContext());
        }
    }

    @Override // com.oplus.splitscreen.IOplusStackDividerConnection
    public void toggleSplitScreen(int i) {
        SplitToggleHelper.getInstance().toggleSplitScreenMode(i);
    }

    private StackDividerService() {
    }
}
