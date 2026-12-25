package com.android.systemui.statusbar.notification.interruption;

import android.hardware.display.AmbientDisplayConfiguration;
import com.android.systemui.settings.UserTracker;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PulseDisabledSuppressor extends VisualInterruptionCondition {
    private final AmbientDisplayConfiguration ambientDisplayConfiguration;
    private final UserTracker userTracker;

    public PulseDisabledSuppressor(AmbientDisplayConfiguration ambientDisplayConfiguration, UserTracker userTracker) {
        super(SetsKt__SetsJVMKt.setOf(VisualInterruptionType.PULSE), "pulse disabled by user setting");
        this.ambientDisplayConfiguration = ambientDisplayConfiguration;
        this.userTracker = userTracker;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition
    public final boolean shouldSuppress() {
        return !this.ambientDisplayConfiguration.pulseOnNotificationEnabled(this.userTracker.getUserId());
    }
}
