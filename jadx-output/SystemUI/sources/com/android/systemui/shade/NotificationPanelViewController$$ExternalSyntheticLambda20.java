package com.android.systemui.shade;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda20 implements Function2 {
    public /* synthetic */ NotificationPanelViewController f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        NotificationPanelViewController notificationPanelViewController = this.f$0;
        boolean z = NotificationPanelViewController.DEBUG_LOGCAT;
        notificationPanelViewController.onEmptySpaceClick(((Integer) obj).intValue(), ((Integer) obj2).intValue());
        return Unit.INSTANCE;
    }
}
