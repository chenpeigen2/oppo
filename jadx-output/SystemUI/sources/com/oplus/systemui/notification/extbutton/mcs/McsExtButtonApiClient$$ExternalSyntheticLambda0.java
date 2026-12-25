package com.oplus.systemui.notification.extbutton.mcs;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class McsExtButtonApiClient$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return "phase=GroupNotificationApi.bind result=skip reason=init_failed";
            case 1:
                return "phase=GroupNotificationApi.bind result=ok";
            case 2:
                return "phase=GroupNotificationApi.init result=skip reason=already_initialized";
            case 3:
                return "phase=GroupNotificationApi.init result=ok";
            default:
                return "phase=aar.callback.onMcsDataReport";
        }
    }
}
