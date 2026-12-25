package com.android.systemui.display.data.repository;

import android.content.Context;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import android.view.Display;
import com.android.systemui.statusbar.policy.ConfigurationController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayMetricsRepository$displayMetrics$1$callback$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ Context $context;
    public /* synthetic */ DisplayMetrics $displayMetricsHolder;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        Display display = this.$context.getDisplay();
        if (display != null) {
            display.getMetrics(this.$displayMetricsHolder);
        }
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(this.$displayMetricsHolder);
    }
}
