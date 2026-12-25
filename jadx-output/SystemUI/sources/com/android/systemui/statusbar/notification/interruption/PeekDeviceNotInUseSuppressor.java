package com.android.systemui.statusbar.notification.interruption;

import android.os.PowerManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PeekDeviceNotInUseSuppressor extends VisualInterruptionCondition {
    private final PowerManager powerManager;
    private final StatusBarStateController statusBarStateController;

    public PeekDeviceNotInUseSuppressor(PowerManager powerManager, StatusBarStateController statusBarStateController) {
        super(SetsKt__SetsJVMKt.setOf(VisualInterruptionType.PEEK), "device not in use");
        this.powerManager = powerManager;
        this.statusBarStateController = statusBarStateController;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition
    public final boolean shouldSuppress() {
        return !this.powerManager.isScreenOn() || this.statusBarStateController.isDreaming();
    }
}
