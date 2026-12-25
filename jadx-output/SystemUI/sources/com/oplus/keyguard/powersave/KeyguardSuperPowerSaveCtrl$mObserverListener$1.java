package com.oplus.keyguard.powersave;

import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplusos.systemui.common.observer.IObserverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardSuperPowerSaveCtrl$mObserverListener$1 implements IObserverListener {
    public /* synthetic */ KeyguardSuperPowerSaveCtrl this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        boolean z2 = SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState;
        OlockStateUtil$$ExternalSyntheticOutline0.m("superPowerSave state changed, old state = ", " new state = ", "KeyguardSuperPowerSaveCtrl", this.this$0.mIsSuperPowerSave, z2);
        KeyguardSuperPowerSaveCtrl keyguardSuperPowerSaveCtrl = this.this$0;
        if (keyguardSuperPowerSaveCtrl.mIsSuperPowerSave != z2) {
            keyguardSuperPowerSaveCtrl.mIsSuperPowerSave = z2;
            KeyguardSuperPowerSaveCtrl.access$updateKeyguardForPowerSave(keyguardSuperPowerSaveCtrl);
        }
    }
}
