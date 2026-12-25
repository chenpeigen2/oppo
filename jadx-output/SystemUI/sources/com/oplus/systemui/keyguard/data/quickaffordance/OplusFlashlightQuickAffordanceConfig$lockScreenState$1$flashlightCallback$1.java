package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.statusbar.policy.FlashlightController;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl;
import com.oplus.systemui.keyguard.data.quickaffordance.OplusFlashlightQuickAffordanceConfig;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusFlashlightQuickAffordanceConfig$lockScreenState$1$flashlightCallback$1 implements FlashlightController.FlashlightListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ OplusFlashlightQuickAffordanceConfig this$0;

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightAvailabilityChanged(boolean z) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, !z ? OplusFlashlightQuickAffordanceConfig.FlashlightState.Unavailable.INSTANCE.toLockScreenState() : ((FlashlightControllerImpl) ((FlashlightController) this.this$0.flashlightController.get())).isEnabled() ? OplusFlashlightQuickAffordanceConfig.FlashlightState.On.INSTANCE.toLockScreenState() : OplusFlashlightQuickAffordanceConfig.FlashlightState.OffAvailable.INSTANCE.toLockScreenState(), "FlashlightQuickAffordanceConfig", "updated state");
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightChanged(boolean z) {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, z ? OplusFlashlightQuickAffordanceConfig.FlashlightState.On.INSTANCE.toLockScreenState() : OplusFlashlightQuickAffordanceConfig.FlashlightState.OffAvailable.INSTANCE.toLockScreenState(), "FlashlightQuickAffordanceConfig", "updated state");
    }

    @Override // com.android.systemui.statusbar.policy.FlashlightController.FlashlightListener
    public final void onFlashlightError() {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, OplusFlashlightQuickAffordanceConfig.FlashlightState.OffAvailable.INSTANCE.toLockScreenState(), "FlashlightQuickAffordanceConfig", "updated state");
    }
}
