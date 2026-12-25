package com.android.keyguard;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardUpdateMonitor$$ExternalSyntheticLambda24 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardUpdateMonitor f$0;

    public /* synthetic */ KeyguardUpdateMonitor$$ExternalSyntheticLambda24(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i) {
            case 0:
                keyguardUpdateMonitor.onBiometricAuthListeningStateForSecureLockDeviceUpdated(zBooleanValue);
                break;
            case 1:
                keyguardUpdateMonitor.onSecureLockDeviceEnabledUpdated(zBooleanValue);
                break;
            default:
                keyguardUpdateMonitor.onCommunalShowingChanged(zBooleanValue);
                break;
        }
    }
}
