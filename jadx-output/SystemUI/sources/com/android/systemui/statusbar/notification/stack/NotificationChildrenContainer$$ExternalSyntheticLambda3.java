package com.android.systemui.statusbar.notification.stack;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class NotificationChildrenContainer$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ NotificationChildrenContainer f$0;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationChildrenContainer notificationChildrenContainer = this.f$0;
        int i = NotificationChildrenContainer.NUMBER_OF_CHILDREN_WHEN_COLLAPSED;
        notificationChildrenContainer.updateHeaderVisibility(false);
    }
}
