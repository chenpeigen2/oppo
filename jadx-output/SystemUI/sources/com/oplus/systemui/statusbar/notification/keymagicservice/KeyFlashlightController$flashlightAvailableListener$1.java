package com.oplus.systemui.statusbar.notification.keymagicservice;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.FlashlightController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyFlashlightController$flashlightAvailableListener$1 implements FlashlightController.FlashlightListener {
    public /* synthetic */ KeyFlashlightController this$0;

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightAvailabilityChanged(boolean z) {
        LogUtil.i$default(LogUtil.TAG_QS, "KeyFlashlightController", KeyguardLogger$$ExternalSyntheticOutline0.m("onFlashlightAvailabilityChanged, available=", z), null, 8);
        KeyFlashlightController keyFlashlightController = this.this$0;
        keyFlashlightController.flashlightAvailable = z;
        if (z) {
            return;
        }
        keyFlashlightController.closeFlashlight(2);
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightChanged(boolean z) {
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightError() {
    }
}
