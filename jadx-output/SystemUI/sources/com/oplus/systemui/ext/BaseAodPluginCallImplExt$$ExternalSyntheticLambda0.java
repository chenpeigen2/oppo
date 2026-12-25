package com.oplus.systemui.ext;

import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import com.oplusos.systemui.common.util.ReflectionUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class BaseAodPluginCallImplExt$$ExternalSyntheticLambda0 implements OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener {
    public /* synthetic */ BaseAodPluginCallImplExt f$0;

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener
    public final void onFingerprintVisibilityChange(boolean z) {
        Object obj = this.f$0.mFingerprintObserver;
        if (obj != null) {
            ReflectionUtils.methodInvoke(obj, "onRunningStateChanged", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }
}
