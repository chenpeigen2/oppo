package com.oplus.systemui.separate;

import android.content.Context;
import android.view.View;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.oplus.systemui.separate.OplusSeparateQSManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPanelViewPagerController$separateQSPluginListener$1 implements OplusSeparateQSManager.Listener {
    public /* synthetic */ OplusPanelViewPager $panelViewPager;
    public /* synthetic */ OplusPanelViewPagerController this$0;

    @Override // com.oplus.systemui.separate.OplusSeparateQSManager.Listener
    public final void onPluginAdded(OplusSeparateQSPlugin oplusSeparateQSPlugin, Context context) {
        OplusPanelViewPagerController.loadQSPanelView$default(this.this$0);
    }

    @Override // com.oplus.systemui.separate.OplusSeparateQSManager.Listener
    public final void onPluginRemove(OplusSeparateQSPlugin oplusSeparateQSPlugin) {
        OplusPanelViewPagerController oplusPanelViewPagerController = this.this$0;
        View view = oplusPanelViewPagerController.qsPanelView;
        if (view != null) {
            OplusPanelViewPager oplusPanelViewPager = this.$panelViewPager;
            OplusSeparateQSManager.collapseQSPanel$default(oplusPanelViewPagerController.separateQSManager, false, true, false, null, 12);
            oplusPanelViewPager.removeView(view);
        }
    }
}
