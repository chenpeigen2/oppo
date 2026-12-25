package com.oplus.systemui.keyguard;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusKeyguardBottomAreaController f$0;
    public /* synthetic */ KeyguardUpdateMonitorCallback f$1;

    public /* synthetic */ OplusKeyguardBottomAreaController$updateCameraFlow$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController = this.f$0;
                oplusKeyguardBottomAreaController.keyguardUpdateMonitor.removeCallback((OplusKeyguardBottomAreaController$updateCameraFlow$1$callback$1) this.f$1);
                break;
            case 1:
                OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController2 = this.f$0;
                oplusKeyguardBottomAreaController2.keyguardUpdateMonitor.removeCallback((OplusKeyguardBottomAreaController$superPowerChangeFLow$1$callback$1) this.f$1);
                break;
            default:
                OplusKeyguardBottomAreaController oplusKeyguardBottomAreaController3 = this.f$0;
                oplusKeyguardBottomAreaController3.keyguardUpdateMonitor.removeCallback((OplusKeyguardBottomAreaController$updateQuickAffordanceFlow$1$callback$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
