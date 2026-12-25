package com.oplus.systemui.statusbar.clock;

import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockSecondsTipHelper$configListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ ClockSecondsTipHelper this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        ClockSecondsTipHelper.access$rebuildShowingDialog(this.this$0, "densityOrFontScale");
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onMaxBoundsChanged() {
        ClockSecondsTipHelper.access$rebuildShowingDialog(this.this$0, "onMaxBoundsChanged");
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        ClockSecondsTipHelper.access$rebuildShowingDialog(this.this$0, "uiModeChanged");
    }
}
