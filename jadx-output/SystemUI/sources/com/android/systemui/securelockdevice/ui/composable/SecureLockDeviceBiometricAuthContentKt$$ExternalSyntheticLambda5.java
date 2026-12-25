package com.android.systemui.securelockdevice.ui.composable;

import com.android.systemui.bouncer.shared.model.SecureLockDeviceBouncerActionButtonModel;
import com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ SecureLockDeviceBouncerActionButtonModel f$0;
    public /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$1.onActionButtonClicked(this.f$0);
        return Unit.INSTANCE;
    }
}
