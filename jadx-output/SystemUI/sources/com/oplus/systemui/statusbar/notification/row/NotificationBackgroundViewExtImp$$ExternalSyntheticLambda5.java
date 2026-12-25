package com.oplus.systemui.statusbar.notification.row;

import com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationBackgroundViewExtImp$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ NotificationBackgroundViewExtImp f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NotificationBackgroundViewExtImp notificationBackgroundViewExtImp = this.f$0;
        NotificationBackgroundViewExtImp.Companion companion = NotificationBackgroundViewExtImp.Companion;
        notificationBackgroundViewExtImp.updateOverlayColor();
        return Unit.INSTANCE;
    }
}
