package com.oplus.systemui.separate;

import android.view.View;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPanelViewPagerController$panelAnimationFractionListener$1 implements PanelAnimationEx.ExpandedFractionChangeListener {
    public /* synthetic */ OplusPanelViewPagerController this$0;

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ExpandedFractionChangeListener
    public final void onFractionChanged(float f) {
        this.this$0.updateNotifyExpandFraction(f, false);
    }

    @Override // com.android.systemui.panelanimation.PanelAnimationEx.ExpandedFractionChangeListener
    public final void onFractionEnd(float f, boolean z) {
        OplusPanelViewPagerController oplusPanelViewPagerController = this.this$0;
        if (f != 0.0f || z) {
            return;
        }
        View view = oplusPanelViewPagerController.qsPanelView;
        if (view != null) {
            view.bringToFront();
        }
        OplusPanelViewPagerController.access$resetQsView(oplusPanelViewPagerController);
        TemporarilyInfoManager.Companion.getInstance().setStarted(true);
    }
}
