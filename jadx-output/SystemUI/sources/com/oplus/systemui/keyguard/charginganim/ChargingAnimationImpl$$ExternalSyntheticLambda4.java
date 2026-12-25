package com.oplus.systemui.keyguard.charginganim;

import com.oplus.systemui.keyguard.ChargeUtils;
import com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ChargingAnimationImpl$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ChargingAnimationImpl$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ChargingAnimationImpl chargingAnimationImpl = (ChargingAnimationImpl) obj;
                if (!chargingAnimationImpl.isKeyguardShowing$1()) {
                    chargingAnimationImpl.updateAnimeState(4, ChargeUtils.UPDATE_ANIM_LAUNCHER_GONE);
                    break;
                }
                break;
            case 1:
                ((ChargingAnimationImpl) obj).getCurrentChargeProtectionState();
                break;
            default:
                ((ChargingAnimationImpl.AnonymousClass3) obj).this$0.updateAnimeState(4, ChargeUtils.UPDATE_ANIM_OCCLUDE_GONE);
                break;
        }
    }
}
