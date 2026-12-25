package com.oplus.systemui.keyguard.clockstyle;

import android.os.Handler;
import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardStyleClockControllerImpl$fpVisibilityListener$1 implements OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener {
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener
    public final void onFingerprintVisibilityChange(boolean z) {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        Handler handler = keyguardStyleClockControllerImpl.mainHandler;
        KeyguardStyleClockControllerImpl.AnonymousClass5 anonymousClass5 = new KeyguardStyleClockControllerImpl.AnonymousClass5(5);
        anonymousClass5.this$0 = keyguardStyleClockControllerImpl;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass5);
    }
}
