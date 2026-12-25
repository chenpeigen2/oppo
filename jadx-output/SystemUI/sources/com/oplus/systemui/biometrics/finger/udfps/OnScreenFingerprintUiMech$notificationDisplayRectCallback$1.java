package com.oplus.systemui.biometrics.finger.udfps;

import android.util.Log;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.lockscreen.statemanager.NotificationDisplayRectCallback;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OnScreenFingerprintUiMech$notificationDisplayRectCallback$1 implements NotificationDisplayRectCallback {
    public /* synthetic */ OnScreenFingerprintUiMech this$0;

    @Override // com.oplus.systemui.notification.lockscreen.statemanager.NotificationDisplayRectCallback
    public final void onNotificationDisplayRectChanged(float f, float f2) {
        this.this$0.notificationDisplayTop = f;
        this.this$0.notificationDisplayBottom = f2;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("onNotificationDisplayRectChanged top=", f, ", bottom=", f2, "OnScreenFingerprintUiMech-->"));
        }
        this.this$0.oplusBiometricAuthController.updateFpIconAlphaOnAnimEnd();
    }
}
