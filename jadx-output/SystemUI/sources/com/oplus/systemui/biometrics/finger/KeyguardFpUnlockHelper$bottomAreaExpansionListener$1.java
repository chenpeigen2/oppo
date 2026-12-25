package com.oplus.systemui.biometrics.finger;

import android.util.Log;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardFpUnlockHelper$bottomAreaExpansionListener$1 implements OplusKeyguardBottomAreaController.BottomAreaExpansionListener {
    public /* synthetic */ KeyguardFpUnlockHelper this$0;

    public final void onQuickAffordanceExpansionChanged(boolean z) {
        KeyguardFpUnlockHelper keyguardFpUnlockHelper = this.this$0;
        if (keyguardFpUnlockHelper.isAffordanceSwiping != z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FpUnlockHelper-->".concat("setAffordance(" + z + ")"));
            }
            keyguardFpUnlockHelper.isAffordanceSwiping = z;
            keyguardFpUnlockHelper.updateFingerprintListeningState();
        }
    }
}
