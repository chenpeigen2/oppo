package com.oplus.systemui.biometrics.finger.udfps;

import android.os.Handler;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OnScreenFingerprintUiMech$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ OnScreenFingerprintUiMech this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onOrientationChanged(int i) {
        Handler handler;
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        if (i != 1 || (handler = onScreenFingerprintUiMech.opticalUiUpdateHandler) == null) {
            return;
        }
        OnScreenFingerprintUiMech.AnonymousClass1 anonymousClass1 = new OnScreenFingerprintUiMech.AnonymousClass1(3);
        anonymousClass1.this$0 = onScreenFingerprintUiMech;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onOverlayChanged() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        if (!onScreenFingerprintUiMech.keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.isFingerprintUnlockPossible(KeyguardUpdateMonitor.getCurrentUser())) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                KeyguardService$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor.getCurrentUser(), "onOverlayChanged isFingerprintUnlockPossible false, getCurrentUser ", "OnScreenFingerprintUiMech-->", "SystemUi--Keyguard");
                return;
            }
            return;
        }
        KgdLogUtil.i("OnScreenFingerprintUiMech", "onOverlayChanged start load anim, getCurrentUser " + KeyguardUpdateMonitor.getCurrentUser());
        Handler handler = onScreenFingerprintUiMech.opticalUiUpdateHandler;
        if (handler != null) {
            OnScreenFingerprintUiMech.AnonymousClass1 anonymousClass1 = new OnScreenFingerprintUiMech.AnonymousClass1(4);
            anonymousClass1.this$0 = onScreenFingerprintUiMech;
            VarHandle.storeStoreFence();
            handler.postDelayed(anonymousClass1, 100L);
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        if (!onScreenFingerprintUiMech.keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.isFingerprintUnlockPossible(KeyguardUpdateMonitor.getCurrentUser())) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                KeyguardService$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor.getCurrentUser(), "onUiModeChanged isFingerprintUnlockPossible false, getCurrentUser ", "OnScreenFingerprintUiMech-->", "SystemUi--Keyguard");
                return;
            }
            return;
        }
        KgdLogUtil.i("OnScreenFingerprintUiMech", "onUiModeChanged start load anim, getCurrentUser " + KeyguardUpdateMonitor.getCurrentUser());
        Handler handler = onScreenFingerprintUiMech.opticalUiUpdateHandler;
        if (handler != null) {
            OnScreenFingerprintUiMech.AnonymousClass1 anonymousClass1 = new OnScreenFingerprintUiMech.AnonymousClass1(5);
            anonymousClass1.this$0 = onScreenFingerprintUiMech;
            VarHandle.storeStoreFence();
            handler.postDelayed(anonymousClass1, 100L);
        }
    }
}
