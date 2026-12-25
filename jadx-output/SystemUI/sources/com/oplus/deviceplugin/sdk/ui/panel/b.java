package com.oplus.deviceplugin.sdk.ui.panel;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.deviceplugin.sdk.utils.PluginLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class b extends RecyclerView.AdapterDataObserver {
    public /* synthetic */ h a;

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeInserted(int i, int i2) {
        PluginLog.INSTANCE.i("ClassicModePanel", "onItemRangeInserted");
        this.a.i.scrollToPosition(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeMoved(int i, int i2) {
        PluginLog.INSTANCE.i("ClassicModePanel", "onItemRangeMoved");
        this.a.i.scrollToPosition(0);
    }
}
