package com.android.systemui.display.data.repository;

import android.content.Context;
import android.util.DisplayMetrics;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayMetricsRepository {
    private final StateFlow displayMetrics;

    public DisplayMetricsRepository(CoroutineScope coroutineScope, ConfigurationController configurationController, DisplayMetrics displayMetrics, Context context, LogBuffer logBuffer) {
        this.displayMetrics = FlowKt.stateIn(FlowKt.onEach(FlowConflatedKt.conflatedCallbackFlow(new DisplayMetricsRepository$displayMetrics$1(configurationController, context, displayMetrics, null)), new DisplayMetricsRepository$displayMetrics$2(logBuffer, null)), coroutineScope, SharingStarted.Companion.getEagerly(), displayMetrics);
    }

    public final int getHeightPixels() {
        return ((DisplayMetrics) this.displayMetrics.getValue()).heightPixels;
    }
}
