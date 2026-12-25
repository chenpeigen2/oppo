package com.android.systemui.statusbar.notification.stack;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackScrollLayout$$ExternalSyntheticLambda7 implements Consumer {
    public /* synthetic */ NotificationStackScrollLayout f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ NotificationStackScrollLayout$$ExternalSyntheticLambda5 f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$0;
        boolean z = this.f$1;
        NotificationStackScrollLayout$$ExternalSyntheticLambda5 notificationStackScrollLayout$$ExternalSyntheticLambda5 = this.f$2;
        Boolean bool = (Boolean) obj;
        if (z) {
            notificationStackScrollLayout.mShadeController.animateCollapseShade(0);
            return;
        }
        int i = NotificationStackScrollLayout.$r8$clinit;
        notificationStackScrollLayout.setClearAllInProgress(false);
        notificationStackScrollLayout$$ExternalSyntheticLambda5.accept(bool);
    }
}
