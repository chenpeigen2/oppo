package com.oplus.systemui.notification.lockscreen.notification;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class CapsuleNotificationViewModel$refreshCapsuleDataByMedia$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ CapsuleNotificationViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.getDataFlowHolder().setValue((CapsuleNotificationData) obj);
        return Unit.INSTANCE;
    }
}
