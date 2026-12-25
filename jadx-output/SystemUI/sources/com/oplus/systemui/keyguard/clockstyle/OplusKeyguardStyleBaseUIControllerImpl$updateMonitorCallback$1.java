package com.oplus.systemui.keyguard.clockstyle;

import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;
import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardStyleBaseUIControllerImpl$updateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusKeyguardStyleBaseUIControllerImpl this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricRunningStateChanged(BiometricSourceType biometricSourceType, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardStyleBaseUIController-->".concat("onBiometricRunningStateChanged running=" + z + ", biometricSourceType=" + biometricSourceType));
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) throws Resources.NotFoundException {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onKeyguardVisibilityChanged showing=", "OplusKeyguardStyleBaseUIController-->", "SystemUi--Keyguard", z);
        }
        if (z) {
            OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl = this.this$0;
            OplusKeyguardStyleBaseUIControllerImpl.Companion companion = OplusKeyguardStyleBaseUIControllerImpl.Companion;
            oplusKeyguardStyleBaseUIControllerImpl.updateCapsulePosition();
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onResolutionChanged() throws JSONException {
        OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl = this.this$0;
        OplusKeyguardStyleBaseUIControllerImpl.Companion companion = OplusKeyguardStyleBaseUIControllerImpl.Companion;
        oplusKeyguardStyleBaseUIControllerImpl.refreshFpInfoOnDisplayChanged("onResolutionChanged");
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) throws JSONException {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardStyleBaseUIController-->onUserSwitchComplete");
        }
        OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl = this.this$0;
        oplusKeyguardStyleBaseUIControllerImpl.initFpInfoAndUpdateCapsulePosition(oplusKeyguardStyleBaseUIControllerImpl.getLatestBaseDisplayWidth());
    }
}
