package com.android.systemui.statusbar.phone;

import android.app.ActivityManager;
import android.app.PendingIntent;
import android.os.RemoteException;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.NotificationRemoteInputManager$1$$ExternalSyntheticLambda0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StatusBarRemoteInputCallback$$ExternalSyntheticLambda1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ StatusBarRemoteInputCallback f$0;
    public /* synthetic */ PendingIntent f$1;
    public /* synthetic */ Integer f$2;
    public /* synthetic */ NotificationRemoteInputManager$1$$ExternalSyntheticLambda0 f$3;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        StatusBarRemoteInputCallback statusBarRemoteInputCallback = this.f$0;
        PendingIntent pendingIntent = this.f$1;
        Integer num = this.f$2;
        NotificationRemoteInputManager$1$$ExternalSyntheticLambda0 notificationRemoteInputManager$1$$ExternalSyntheticLambda0 = this.f$3;
        statusBarRemoteInputCallback.mActionClickLogger.logKeyguardGone(pendingIntent, num);
        try {
            ActivityManager.getService().resumeAppSwitches();
        } catch (RemoteException unused) {
        }
        if (!notificationRemoteInputManager$1$$ExternalSyntheticLambda0.handleClick()) {
            return false;
        }
        statusBarRemoteInputCallback.mShadeController.closeShadeIfOpen();
        return false;
    }
}
