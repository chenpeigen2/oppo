package com.android.systemui.statusbar.notification.stack;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationStackScrollLayout$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ NotificationStackScrollLayout f$0;
    public /* synthetic */ ArrayList f$1;
    public /* synthetic */ int f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$0;
        ArrayList arrayList = this.f$1;
        int i = this.f$2;
        int i2 = NotificationStackScrollLayout.$r8$clinit;
        if (!((Boolean) obj).booleanValue()) {
            notificationStackScrollLayout.onClearAllAnimationsEnd(i, arrayList);
            return;
        }
        NotificationStackScrollLayout$$ExternalSyntheticLambda14 notificationStackScrollLayout$$ExternalSyntheticLambda14 = new NotificationStackScrollLayout$$ExternalSyntheticLambda14();
        notificationStackScrollLayout$$ExternalSyntheticLambda14.f$0 = notificationStackScrollLayout;
        notificationStackScrollLayout$$ExternalSyntheticLambda14.f$1 = arrayList;
        notificationStackScrollLayout$$ExternalSyntheticLambda14.f$2 = i;
        VarHandle.storeStoreFence();
        notificationStackScrollLayout.post(notificationStackScrollLayout$$ExternalSyntheticLambda14);
    }
}
