package com.oplus.systemui.statusbar.notification.helper;

import android.content.Intent;
import com.oplusos.notification.INotificationCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationCenterHelper$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ Intent f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((INotificationCenter) obj).notifyBrodcast(this.f$0, this.f$1);
        return Unit.INSTANCE;
    }
}
