package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.plugins.qs.QSTile;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileViewModel$state$1$callback$1 implements QSTile.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.plugins.qs.QSTile.Callback
    public final void onStateChanged(QSTile.State state) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(state.copy());
    }
}
