package com.oplus.systemui.statusbar.notification.dependence;

import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardBottomAreaViewModel;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationDependOnKeyguardImpl$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationDependOnKeyguardImpl f$0;

    public /* synthetic */ NotificationDependOnKeyguardImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        NotificationDependOnKeyguardImpl notificationDependOnKeyguardImpl = this.f$0;
        switch (i) {
            case 0:
                return ((OplusKeyguardClockViewModel) notificationDependOnKeyguardImpl.oplusKeyguardClockViewModel.get()).getClockAlphaFromPanel();
            default:
                return ((OplusKeyguardBottomAreaViewModel) notificationDependOnKeyguardImpl.oplusKeyguardBottomAreaViewModel.get()).getButtonAlpha();
        }
    }
}
