package com.oplus.systemui.statusbar.notification.flashlight.seeding;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.FlashlightController;
import com.oplus.systemui.seedlingservice.flashlight.FlashlightTip;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FlashlightSeedling$flashlightListener$1 implements FlashlightController.FlashlightListener {
    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightAvailabilityChanged(boolean z) {
        LogUtil.i$default(LogUtil.TAG_COMMON, "FlashlightSeedling", KeyguardLogger$$ExternalSyntheticOutline0.m("flashlightListener, available=", z), null, 8);
        if (z) {
            return;
        }
        FlashlightTip.INSTANCE.setFlashlightOn(false);
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightChanged(boolean z) {
        LogUtil.i$default(LogUtil.TAG_COMMON, "FlashlightSeedling", KeyguardLogger$$ExternalSyntheticOutline0.m("flashlightListener, enabled=", z), null, 8);
        FlashlightTip.INSTANCE.setFlashlightOn(z);
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightError() {
    }
}
