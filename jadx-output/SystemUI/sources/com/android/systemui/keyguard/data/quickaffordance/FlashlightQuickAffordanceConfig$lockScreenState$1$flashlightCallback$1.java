package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.keyguard.data.quickaffordance.FlashlightQuickAffordanceConfig;
import com.android.systemui.statusbar.policy.FlashlightController;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashlightQuickAffordanceConfig$lockScreenState$1$flashlightCallback$1 implements FlashlightController.FlashlightListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ FlashlightQuickAffordanceConfig this$0;

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightAvailabilityChanged(boolean z) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, !z ? FlashlightQuickAffordanceConfig.FlashlightState.Unavailable.INSTANCE.toLockScreenState() : ((FlashlightControllerImpl) this.this$0.flashlightController).isEnabled() ? FlashlightQuickAffordanceConfig.FlashlightState.On.INSTANCE.toLockScreenState() : FlashlightQuickAffordanceConfig.FlashlightState.OffAvailable.INSTANCE.toLockScreenState(), "FlashlightQuickAffordanceConfig", "updated state");
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightChanged(boolean z) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, z ? FlashlightQuickAffordanceConfig.FlashlightState.On.INSTANCE.toLockScreenState() : FlashlightQuickAffordanceConfig.FlashlightState.OffAvailable.INSTANCE.toLockScreenState(), "FlashlightQuickAffordanceConfig", "updated state");
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightError() {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, FlashlightQuickAffordanceConfig.FlashlightState.OffAvailable.INSTANCE.toLockScreenState(), "FlashlightQuickAffordanceConfig", "updated state");
    }
}
