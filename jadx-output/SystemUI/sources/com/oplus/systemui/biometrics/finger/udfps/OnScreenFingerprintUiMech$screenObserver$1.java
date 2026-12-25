package com.oplus.systemui.biometrics.finger.udfps;

import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OnScreenFingerprintUiMech$screenObserver$1 implements ScreenLifecycle.Observer {
    public /* synthetic */ OnScreenFingerprintUiMech this$0;

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOff() {
        KgdLogUtil.i("OnScreenFingerprintUiMech", "onScreenTurnedOff");
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        onScreenFingerprintUiMech.screenTurnedOff = true;
        OnScreenFingerprintUiMech.access$onScreenTurnedOff(onScreenFingerprintUiMech);
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        onScreenFingerprintUiMech.screenTurnedOff = false;
        OnScreenFingerprintUiMech.access$onScreenTurnedOn(onScreenFingerprintUiMech);
        onScreenFingerprintUiMech.updateFpIconColor();
    }
}
