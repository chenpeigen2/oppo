package com.oplus.systemui.keyguard.domain.interactor;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.statusbar.policy.ConfigurationController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardQuickAffordanceInteractor$language$1$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ OplusKeyguardQuickAffordanceInteractor this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onLocaleListChanged() {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, this.this$0.appContext.getResources().getConfiguration().getLocales(), "OplusKeyguardQuickAffordanceInteractor", "updated state");
    }
}
