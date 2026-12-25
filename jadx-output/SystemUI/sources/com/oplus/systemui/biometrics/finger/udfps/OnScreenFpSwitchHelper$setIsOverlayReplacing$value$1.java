package com.oplus.systemui.biometrics.finger.udfps;

import java.util.function.IntUnaryOperator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OnScreenFpSwitchHelper$setIsOverlayReplacing$value$1 implements IntUnaryOperator {
    public static final OnScreenFpSwitchHelper$setIsOverlayReplacing$value$1 INSTANCE = new OnScreenFpSwitchHelper$setIsOverlayReplacing$value$1();

    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i) {
        if (i > 0) {
            return i - 1;
        }
        return 0;
    }
}
