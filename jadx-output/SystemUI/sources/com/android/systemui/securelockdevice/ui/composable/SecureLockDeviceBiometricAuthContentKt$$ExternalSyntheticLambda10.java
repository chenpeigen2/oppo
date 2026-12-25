package com.android.systemui.securelockdevice.ui.composable;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda10 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Pair f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue;
        int i = this.$r8$classId;
        Pair pair = this.f$0;
        switch (i) {
            case 0:
                iIntValue = ((Number) pair.getFirst()).intValue();
                break;
            default:
                iIntValue = ((Number) pair.getSecond()).intValue();
                break;
        }
        return Integer.valueOf(iIntValue);
    }
}
