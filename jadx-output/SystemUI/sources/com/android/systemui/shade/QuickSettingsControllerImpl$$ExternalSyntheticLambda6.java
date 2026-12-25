package com.android.systemui.shade;

import com.android.systemui.plugins.qs.QS;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$$ExternalSyntheticLambda6 implements QS.ScrollListener {
    public /* synthetic */ QuickSettingsControllerImpl f$0;

    @Override // com.android.systemui.plugins.qs.QS.ScrollListener
    public final void onQsPanelScrollChanged(int i) {
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.f$0;
        quickSettingsControllerImpl.mShadeHeaderController.setQsScrollY(i);
        if (i <= 0 || quickSettingsControllerImpl.mFullyExpanded) {
            return;
        }
        ((NotificationPanelViewController) quickSettingsControllerImpl.mPanelViewControllerLazy.get()).expandToQs();
    }
}
