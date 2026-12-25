package com.android.systemui.assist;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.os.RemoteException;
import com.android.systemui.BootCompleteCache;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.shared.system.PackageManagerWrapper;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PhoneStateMonitor {
    public static final String[] DEFAULT_HOME_CHANGE_ACTIONS = {"android.intent.action.ACTION_PREFERRED_ACTIVITY_CHANGED", "android.intent.action.PACKAGE_ADDED", "android.intent.action.PACKAGE_CHANGED", "android.intent.action.PACKAGE_REMOVED"};
    public final Lazy mCentralSurfacesOptionalLazy;
    public final Context mContext;
    public ComponentName mDefaultHome = getCurrentDefaultHome();
    public boolean mLauncherShowing;
    public final StatusBarStateController mStatusBarStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.assist.PhoneStateMonitor$2, reason: invalid class name */
    public final class AnonymousClass2 implements TaskStackChangeListener {
        public /* synthetic */ PhoneStateMonitor this$0;

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
            ComponentName componentName;
            PhoneStateMonitor phoneStateMonitor = this.this$0;
            phoneStateMonitor.mLauncherShowing = (runningTaskInfo == null || (componentName = runningTaskInfo.topActivity) == null) ? false : componentName.equals(phoneStateMonitor.mDefaultHome);
        }
    }

    public PhoneStateMonitor(Context context, BroadcastDispatcher broadcastDispatcher, Lazy lazy, BootCompleteCache bootCompleteCache, Executor executor, StatusBarStateController statusBarStateController) {
        ComponentName componentName;
        this.mContext = context;
        this.mCentralSurfacesOptionalLazy = lazy;
        this.mStatusBarStateController = statusBarStateController;
        PhoneStateMonitor$$ExternalSyntheticLambda0 phoneStateMonitor$$ExternalSyntheticLambda0 = new PhoneStateMonitor$$ExternalSyntheticLambda0();
        phoneStateMonitor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        bootCompleteCache.addListener(phoneStateMonitor$$ExternalSyntheticLambda0);
        IntentFilter intentFilter = new IntentFilter();
        boolean zEquals = false;
        for (int i = 0; i < 4; i++) {
            intentFilter.addAction(DEFAULT_HOME_CHANGE_ACTIONS[i]);
        }
        broadcastDispatcher.registerReceiver(new BroadcastReceiver() { // from class: com.android.systemui.assist.PhoneStateMonitor.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                PhoneStateMonitor.this.mDefaultHome = PhoneStateMonitor.getCurrentDefaultHome();
                if (LogUtil.getNormalDebug()) {
                    StringBuilder sb = new StringBuilder("default_H: ");
                    sb.append(PhoneStateMonitor.this.mDefaultHome);
                    sb.append(", showing: ");
                    ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_ASSIST, "PhoneStateMonitor", sb, PhoneStateMonitor.this.mLauncherShowing);
                }
            }
        }, intentFilter, executor);
        ActivityManager.RunningTaskInfo runningTask = ActivityManagerWrapper.getInstance().getRunningTask();
        if (runningTask != null && (componentName = runningTask.topActivity) != null) {
            zEquals = componentName.equals(this.mDefaultHome);
        }
        this.mLauncherShowing = zEquals;
        TaskStackChangeListeners taskStackChangeListeners = TaskStackChangeListeners.getInstance();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        taskStackChangeListeners.registerTaskStackListener(anonymousClass2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ComponentName getCurrentDefaultHome() {
        ComponentName homeActivities;
        ArrayList arrayList = new ArrayList();
        PackageManagerWrapper.getInstance().getClass();
        try {
            homeActivities = PackageManagerWrapper.mIPackageManager.getHomeActivities(arrayList);
        } catch (RemoteException e) {
            e.printStackTrace();
            homeActivities = null;
        }
        if (homeActivities != null) {
            return homeActivities;
        }
        int size = arrayList.size();
        int i = Integer.MIN_VALUE;
        int i2 = 0;
        while (true) {
            ComponentName componentName = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ResolveInfo resolveInfo = (ResolveInfo) obj;
                int i3 = resolveInfo.priority;
                if (i3 > i) {
                    componentName = resolveInfo.activityInfo.getComponentName();
                    i = resolveInfo.priority;
                } else if (i3 == i) {
                    break;
                }
            }
            return componentName;
        }
    }

    private int getPhoneLauncherState() {
        return 5;
    }

    private int getPhoneLockscreenState() {
        if (this.mStatusBarStateController.isDozing()) {
            return 1;
        }
        if (((Boolean) ((Optional) this.mCentralSurfacesOptionalLazy.get()).map(new PhoneStateMonitor$$ExternalSyntheticLambda1()).orElse(Boolean.FALSE)).booleanValue()) {
            return 3;
        }
        KeyguardManager keyguardManager = (KeyguardManager) this.mContext.getSystemService(KeyguardManager.class);
        return (keyguardManager == null || !keyguardManager.isKeyguardLocked()) ? 4 : 2;
    }

    public int getPhoneState() {
        int state = this.mStatusBarStateController.getState();
        if (state == 1 || state == 2) {
            return getPhoneLockscreenState();
        }
        if (this.mLauncherShowing) {
            return getPhoneLauncherState();
        }
        return 9;
    }
}
