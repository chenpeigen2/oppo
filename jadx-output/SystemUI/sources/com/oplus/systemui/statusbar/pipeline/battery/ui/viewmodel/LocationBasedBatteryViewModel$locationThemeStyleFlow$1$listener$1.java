package com.oplus.systemui.statusbar.pipeline.battery.ui.viewmodel;

import com.android.systemui.statusbar.policy.ConfigurationController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LocationBasedBatteryViewModel$locationThemeStyleFlow$1$listener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ LocationBasedBatteryViewModel this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        LocationBasedBatteryViewModel$locationThemeStyleFlow$1.invokeSuspend$sendThemeStyle(this.this$0, this.$$this$conflatedCallbackFlow, "onThemeChanged");
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        LocationBasedBatteryViewModel$locationThemeStyleFlow$1.invokeSuspend$sendThemeStyle(this.this$0, this.$$this$conflatedCallbackFlow, "onUiModeChanged");
    }
}
