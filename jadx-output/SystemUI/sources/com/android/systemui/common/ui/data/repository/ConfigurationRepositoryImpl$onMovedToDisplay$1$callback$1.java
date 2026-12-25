package com.android.systemui.common.ui.data.repository;

import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ConfigurationRepositoryImpl$onMovedToDisplay$1$callback$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onMovedToDisplay(int i, Configuration configuration) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Integer.valueOf(i));
    }
}
