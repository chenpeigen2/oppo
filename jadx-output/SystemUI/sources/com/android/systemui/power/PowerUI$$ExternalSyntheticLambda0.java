package com.android.systemui.power;

import com.android.systemui.power.PowerUI;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PowerUI$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                PowerUI powerUI = (PowerUI) obj;
                boolean z = PowerUI.DEBUG;
                powerUI.doSkinThermalEventListenerRegistration();
                powerUI.doUsbThermalEventListenerRegistration();
                return;
            default:
                if (((PowerUI.Receiver) obj).this$0.mPowerManager.isPowerSaveMode()) {
                    throw null;
                }
                return;
        }
    }
}
