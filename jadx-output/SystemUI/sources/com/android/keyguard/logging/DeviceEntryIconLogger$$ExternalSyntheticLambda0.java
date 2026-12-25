package com.android.keyguard.logging;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DeviceEntryIconLogger$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        boolean bool4 = logMessage.getBool4();
        boolean bool1 = logMessage.getBool1();
        boolean bool2 = logMessage.getBool2();
        boolean bool3 = logMessage.getBool3();
        boolean bool5 = logMessage.getBool5();
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("shouldHandleTouches=", " canTouchDeviceEntryViewAlpha=", " alternateBouncerVisible=", bool4, bool1);
        KeyguardLogger$$ExternalSyntheticOutline0.m(" hideAffordancesRequest=", " handleTouchesForSecureLockDeviceBiometricAuth=", sbM, bool2, bool3);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(" ", sbM, bool5);
    }
}
