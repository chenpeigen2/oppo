package com.oplus.systemui.notification.extbutton.mcs;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationExtButtonMcsBridge$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return "phase=bridge.onChildrenContainerMembershipChanged skip flush reason=NotSameChannelId ";
            case 1:
                return "phase=onSilentGroupDone.fromChannel onRankingImportanceApplied start";
            case 2:
                return "phase=bridge.start";
            default:
                return "phase=localeListener.onLocaleListChanged";
        }
    }
}
