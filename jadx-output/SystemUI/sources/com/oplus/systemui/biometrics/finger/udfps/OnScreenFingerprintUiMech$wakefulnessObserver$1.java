package com.oplus.systemui.biometrics.finger.udfps;

import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OnScreenFingerprintUiMech$wakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ OnScreenFingerprintUiMech this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        onScreenFingerprintUiMech.hasHideIconByQs = false;
        onScreenFingerprintUiMech.isGoingToSleep = true;
        OnScreenFingerprintUiMech onScreenFingerprintUiMech2 = this.this$0;
        OnScreenFingerprintUiMech.AnonymousClass1 anonymousClass1 = new OnScreenFingerprintUiMech.AnonymousClass1(16);
        anonymousClass1.this$0 = onScreenFingerprintUiMech2;
        VarHandle.storeStoreFence();
        KeyguardFingerprintUtils.updateOpticalUI(anonymousClass1);
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        onScreenFingerprintUiMech.hasHideIconByQs = false;
        onScreenFingerprintUiMech.isGoingToSleep = false;
        OnScreenFingerprintUiMech onScreenFingerprintUiMech2 = this.this$0;
        KgdLogUtil.i("OnScreenFingerprintUiMech", "onStartedWakingUp()");
        OnScreenFingerprintUiMech.AnonymousClass1 anonymousClass1 = new OnScreenFingerprintUiMech.AnonymousClass1(17);
        anonymousClass1.this$0 = onScreenFingerprintUiMech2;
        VarHandle.storeStoreFence();
        KeyguardFingerprintUtils.updateOpticalUI(anonymousClass1);
    }
}
