package com.android.systemui.statusbar.notification;

import android.app.ActivityTaskManager;
import android.app.NotificationManager;
import android.content.pm.IPackageManager;
import android.os.RemoteException;
import android.util.ArraySet;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class InstantAppNotifier$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ InstantAppNotifier f$0;
    public /* synthetic */ NotificationManager f$1;
    public /* synthetic */ IPackageManager f$2;

    @Override // java.lang.Runnable
    public final void run() {
        int windowingMode;
        InstantAppNotifier instantAppNotifier = this.f$0;
        NotificationManager notificationManager = this.f$1;
        IPackageManager iPackageManager = this.f$2;
        ArraySet arraySet = new ArraySet(instantAppNotifier.mCurrentNotifs);
        try {
            ActivityTaskManager.RootTaskInfo focusedRootTaskInfo = ActivityTaskManager.getService().getFocusedRootTaskInfo();
            if (focusedRootTaskInfo != null && ((windowingMode = focusedRootTaskInfo.configuration.windowConfiguration.getWindowingMode()) == 1 || windowingMode == 6 || windowingMode == 5)) {
                instantAppNotifier.checkAndPostForStack(focusedRootTaskInfo, arraySet, notificationManager, iPackageManager);
            }
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
        InstantAppNotifier$$ExternalSyntheticLambda1 instantAppNotifier$$ExternalSyntheticLambda1 = new InstantAppNotifier$$ExternalSyntheticLambda1();
        instantAppNotifier$$ExternalSyntheticLambda1.f$0 = instantAppNotifier;
        instantAppNotifier$$ExternalSyntheticLambda1.f$1 = notificationManager;
        VarHandle.storeStoreFence();
        arraySet.forEach(instantAppNotifier$$ExternalSyntheticLambda1);
    }
}
