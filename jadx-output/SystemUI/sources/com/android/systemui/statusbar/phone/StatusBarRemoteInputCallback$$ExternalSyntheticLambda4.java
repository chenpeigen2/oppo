package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StatusBarRemoteInputCallback$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ StatusBarRemoteInputCallback f$0;
    public /* synthetic */ NotificationStackScrollLayout f$1;
    public /* synthetic */ ExpandableNotificationRow f$2;

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarRemoteInputCallback statusBarRemoteInputCallback = this.f$0;
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$1;
        ExpandableNotificationRow expandableNotificationRow = this.f$2;
        StatusBarRemoteInputCallback$$ExternalSyntheticLambda5 statusBarRemoteInputCallback$$ExternalSyntheticLambda5 = new StatusBarRemoteInputCallback$$ExternalSyntheticLambda5();
        statusBarRemoteInputCallback$$ExternalSyntheticLambda5.f$0 = statusBarRemoteInputCallback;
        statusBarRemoteInputCallback$$ExternalSyntheticLambda5.f$1 = notificationStackScrollLayout;
        VarHandle.storeStoreFence();
        if (notificationStackScrollLayout.scrollTo(expandableNotificationRow)) {
            notificationStackScrollLayout.setFinishScrollingCallback(statusBarRemoteInputCallback$$ExternalSyntheticLambda5);
        } else {
            statusBarRemoteInputCallback$$ExternalSyntheticLambda5.run();
        }
    }
}
