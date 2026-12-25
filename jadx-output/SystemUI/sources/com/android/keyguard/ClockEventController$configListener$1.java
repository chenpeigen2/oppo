package com.android.keyguard;

import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockEventController$configListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ ClockEventController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        ClockEventController clockEventController = this.this$0;
        Logger.i$default(clockEventController.getLogger(), "onDensityOrFontScaleChanged", null, 2, null);
        clockEventController.updateFontSizes();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        ClockEventController clockEventController = this.this$0;
        Logger.i$default(clockEventController.getLogger(), "onThemeChanged", null, 2, null);
        clockEventController.updateColors();
    }
}
