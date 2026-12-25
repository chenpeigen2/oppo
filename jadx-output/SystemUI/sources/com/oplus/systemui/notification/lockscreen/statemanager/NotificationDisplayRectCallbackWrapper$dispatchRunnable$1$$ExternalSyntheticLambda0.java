package com.oplus.systemui.notification.lockscreen.statemanager;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationDisplayRectCallbackWrapper$dispatchRunnable$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((NotificationDisplayRectCallback) obj).onNotificationDisplayRectChanged(this.f$0, this.f$1);
        return Unit.INSTANCE;
    }
}
