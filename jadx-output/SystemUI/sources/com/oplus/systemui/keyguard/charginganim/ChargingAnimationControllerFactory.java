package com.oplus.systemui.keyguard.charginganim;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ChargingAnimationControllerFactory {
    public static ChargingAnimationControllerFactory sChargingAnimationControllerFactory;

    public static ChargingAnimationControllerFactory getInstance() {
        if (sChargingAnimationControllerFactory == null) {
            sChargingAnimationControllerFactory = new ChargingAnimationControllerFactory();
        }
        return sChargingAnimationControllerFactory;
    }
}
