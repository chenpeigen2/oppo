package com.oplus.systemui.biometrics.finger.udfps;

import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OnScreenFpSwitchHelper$handleOSCustomFPSwitchChage$1$2 implements Runnable {
    public static final OnScreenFpSwitchHelper$handleOSCustomFPSwitchChage$1$2 INSTANCE = new OnScreenFpSwitchHelper$handleOSCustomFPSwitchChage$1$2();

    @Override // java.lang.Runnable
    public final void run() {
        OplusBiometricAuthControllerEx oplusBiometricAuthController;
        OplusKeyguardDependencyEx oplusKeyguardDependencyEx = (OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class);
        if (oplusKeyguardDependencyEx == null || (oplusBiometricAuthController = oplusKeyguardDependencyEx.getOplusBiometricAuthController()) == null) {
            return;
        }
        oplusBiometricAuthController.loadAnimDrawables();
    }
}
