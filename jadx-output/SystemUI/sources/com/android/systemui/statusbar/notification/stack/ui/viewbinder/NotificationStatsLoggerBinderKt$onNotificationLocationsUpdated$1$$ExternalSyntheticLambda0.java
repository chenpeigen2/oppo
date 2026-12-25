package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationStatsLoggerBinderKt$onNotificationLocationsUpdated$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NotificationStackScrollLayout f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.setNotificationLocationsChangedListener(null);
        return Unit.INSTANCE;
    }
}
