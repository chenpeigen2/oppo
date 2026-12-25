package com.oplus.systemui.keyguard;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardViewMediatorExImpl$enableDefaultFingerResApk$r$1 implements Runnable {
    public /* synthetic */ String $key;
    public /* synthetic */ String $style;
    public /* synthetic */ OplusKeyguardViewMediatorExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        KgdLogUtil.i("OplusKeyguardViewMediator", CarZone$$ExternalSyntheticOutline0.m("enableDefaultFingerResApk key=", this.$key, ", ", this.$style, " in background"));
        OnScreenFpSwitchHelper companion = OnScreenFpSwitchHelper.Companion.getInstance(this.this$0.context);
        if (companion != null) {
            companion.enableDefaultFingerResApk(this.$style, this.$key, false);
        }
    }
}
