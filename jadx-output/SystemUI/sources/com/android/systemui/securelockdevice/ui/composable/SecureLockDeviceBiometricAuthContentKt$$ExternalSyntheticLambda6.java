package com.android.systemui.securelockdevice.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.deviceentry.ui.viewmodel.AlternateBouncerUdfpsAccessibilityOverlayViewModel;
import com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = (SecureLockDeviceBiometricAuthContentViewModel) this.f$0;
                Modifier modifier = this.f$1;
                int i = this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).intValue();
                SecureLockDeviceBiometricAuthContentKt.ButtonArea(secureLockDeviceBiometricAuthContentViewModel, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            case 1:
                SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel2 = (SecureLockDeviceBiometricAuthContentViewModel) this.f$0;
                Modifier modifier2 = this.f$1;
                int i3 = this.f$2;
                int i4 = this.f$3;
                ((Integer) obj2).intValue();
                SecureLockDeviceBiometricAuthContentKt.SecureLockDeviceContent(secureLockDeviceBiometricAuthContentViewModel2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
            default:
                AlternateBouncerUdfpsAccessibilityOverlayViewModel alternateBouncerUdfpsAccessibilityOverlayViewModel = (AlternateBouncerUdfpsAccessibilityOverlayViewModel) this.f$0;
                Modifier modifier3 = this.f$1;
                int i5 = this.f$2;
                int i6 = this.f$3;
                ((Integer) obj2).intValue();
                SecureLockDeviceBiometricAuthContentKt.UdfpsA11yOverlay(alternateBouncerUdfpsAccessibilityOverlayViewModel, modifier3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), i6);
                break;
        }
        return Unit.INSTANCE;
    }
}
