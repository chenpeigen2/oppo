package com.oplus.systemui.statusbar.notification.helper;

import com.oplusos.notification.INotificationCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationCenterHelper$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((INotificationCenter) obj).switchNotificationChannel(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5);
        return Unit.INSTANCE;
    }
}
