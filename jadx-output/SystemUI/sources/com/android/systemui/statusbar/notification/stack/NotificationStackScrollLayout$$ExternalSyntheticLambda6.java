package com.android.systemui.statusbar.notification.stack;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackScrollLayout$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ NotificationStackScrollLayout f$0;
    public /* synthetic */ NotificationStackScrollLayout$$ExternalSyntheticLambda5 f$1;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$0;
        NotificationStackScrollLayout$$ExternalSyntheticLambda5 notificationStackScrollLayout$$ExternalSyntheticLambda5 = this.f$1;
        int i = NotificationStackScrollLayout.$r8$clinit;
        notificationStackScrollLayout.setClearAllInProgress(false);
        notificationStackScrollLayout$$ExternalSyntheticLambda5.accept(Boolean.FALSE);
    }
}
