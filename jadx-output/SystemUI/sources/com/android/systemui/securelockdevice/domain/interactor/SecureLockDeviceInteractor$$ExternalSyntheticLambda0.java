package com.android.systemui.securelockdevice.domain.interactor;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SecureLockDeviceInteractor$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onRetryAvailableChanged=", logMessage.getBool1());
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("onBiometricAuthenticatedStateUpdated: authState=", logMessage.getStr1());
            case 2:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onBiometricAuthUiHidden: isFullyUnlockedAndReadyToDismiss=", logMessage.getBool1());
            default:
                return KeyguardLogger$$ExternalSyntheticOutline0.m("onShowingError=", logMessage.getBool1());
        }
    }
}
