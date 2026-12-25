package com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel;

import android.content.Context;
import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrivacySpeakerDynamicViewModel$configurationFlow$1$listener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ Context $context;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(configuration.getLocales());
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onLocaleListChanged() {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(this.$context.getResources().getConfiguration().getLocales());
    }
}
