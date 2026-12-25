package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StatusBarRemoteInputCallback$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ StatusBarRemoteInputCallback f$0;
    public /* synthetic */ NotificationStackScrollLayout f$1;

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarRemoteInputCallback statusBarRemoteInputCallback = this.f$0;
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$1;
        statusBarRemoteInputCallback.mPendingWorkRemoteInputView.callOnClick();
        statusBarRemoteInputCallback.mPendingWorkRemoteInputView = null;
        notificationStackScrollLayout.setFinishScrollingCallback(null);
    }
}
