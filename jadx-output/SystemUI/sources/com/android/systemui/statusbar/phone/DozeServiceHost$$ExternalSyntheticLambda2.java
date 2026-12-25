package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DozeServiceHost$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ DozeServiceHost f$0;
    public /* synthetic */ NotificationEntry f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.mHeadsUpManager.removeNotification(this.f$1.getKey(), true, false, "fireNotificationPulse");
    }
}
