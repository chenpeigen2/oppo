package com.oplus.systemui.biometrics.finger.udfps;

import android.hardware.display.DisplayManagerGlobal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OnScreenFingerprintUiMech$Companion$resetDisplayPowerOnAuthFailureIfNeeded$1 implements Runnable {
    public static final OnScreenFingerprintUiMech$Companion$resetDisplayPowerOnAuthFailureIfNeeded$1 INSTANCE = new OnScreenFingerprintUiMech$Companion$resetDisplayPowerOnAuthFailureIfNeeded$1();

    @Override // java.lang.Runnable
    public final void run() {
        DisplayManagerGlobal.getInstance().requestDisplayPower(0, 3);
    }
}
