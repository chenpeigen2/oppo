package com.oplus.systemui.keyguard.clockstyle;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplusos.systemui.common.util.LogUtil;
import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardStyleBaseUIControllerImpl$fingerSwitchChangeCallback$1 implements FingerSwitchHelper.FingerSwitchChangeCallback {
    public /* synthetic */ OplusKeyguardStyleBaseUIControllerImpl this$0;

    @Override // com.oplus.systemui.biometrics.finger.FingerSwitchHelper.FingerSwitchChangeCallback
    public final void onFingerprintSwitchChange(boolean z) throws JSONException {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onFingerprintSwitchChange isFingerprintSwitchOn=", "OplusKeyguardStyleBaseUIController-->", "SystemUi--Keyguard", z);
        }
        if (this.this$0.recordIsFingerprintSwitchOn != z) {
            this.this$0.recordIsFingerprintSwitchOn = z;
            OplusKeyguardStyleBaseUIControllerImpl oplusKeyguardStyleBaseUIControllerImpl = this.this$0;
            oplusKeyguardStyleBaseUIControllerImpl.initFpInfoAndUpdateCapsulePosition(oplusKeyguardStyleBaseUIControllerImpl.getLatestBaseDisplayWidth());
            this.this$0.updateKeyguardNotificationMinBottomPaddingForOverlay(false);
        }
    }
}
