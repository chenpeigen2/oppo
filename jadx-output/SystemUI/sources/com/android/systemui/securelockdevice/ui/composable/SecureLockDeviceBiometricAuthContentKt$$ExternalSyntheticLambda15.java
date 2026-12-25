package com.android.systemui.securelockdevice.ui.composable;

import com.airbnb.lottie.compose.LottieAnimatableImpl;
import com.airbnb.lottie.compose.LottieAnimationState;
import com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda15 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((SecureLockDeviceBiometricAuthContentViewModel) obj).onConfirmButtonClicked();
                return Unit.INSTANCE;
            case 1:
                ((SecureLockDeviceBiometricAuthContentViewModel) obj).onDisappearAnimationFinished();
                return Unit.INSTANCE;
            default:
                return Float.valueOf(((Number) ((LottieAnimatableImpl) ((LottieAnimationState) obj)).getValue()).floatValue());
        }
    }
}
