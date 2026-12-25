package com.oplus.systemui.keyguard.charginganim;

import com.oplus.systemui.keyguard.ChargeUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ChargingAnimationImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ChargingAnimationImpl f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ChargingAnimationImpl chargingAnimationImpl = this.f$0;
        boolean z = this.f$1;
        chargingAnimationImpl.mIsHomeCardVisible = z;
        if (z || chargingAnimationImpl.mIsOpen) {
            return;
        }
        chargingAnimationImpl.updateAnimeState(4, ChargeUtils.UPDATE_ANIM_HOME_CARD_HIDE);
    }
}
