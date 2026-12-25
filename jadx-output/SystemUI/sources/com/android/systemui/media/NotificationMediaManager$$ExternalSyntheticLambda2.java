package com.android.systemui.media;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationMediaManager$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ NotificationMediaManager f$0;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationMediaManager notificationMediaManager = this.f$0;
        notificationMediaManager.mMediaNotificationKey = null;
        notificationMediaManager.clearCurrentMediaNotificationSession();
    }
}
