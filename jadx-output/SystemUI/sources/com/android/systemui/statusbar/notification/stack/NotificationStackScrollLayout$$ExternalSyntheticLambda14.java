package com.android.systemui.statusbar.notification.stack;

import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class NotificationStackScrollLayout$$ExternalSyntheticLambda14 implements Runnable {
    public /* synthetic */ NotificationStackScrollLayout f$0;
    public /* synthetic */ ArrayList f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$0;
        ArrayList arrayList = this.f$1;
        int i = this.f$2;
        int i2 = NotificationStackScrollLayout.$r8$clinit;
        notificationStackScrollLayout.onClearAllAnimationsEnd(i, arrayList);
    }
}
