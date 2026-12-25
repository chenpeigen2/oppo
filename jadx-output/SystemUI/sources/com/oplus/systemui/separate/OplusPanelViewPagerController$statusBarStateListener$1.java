package com.oplus.systemui.separate;

import com.android.systemui.plugins.statusbar.StatusBarStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPanelViewPagerController$statusBarStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ OplusPanelViewPagerController this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        OplusPanelViewPagerController oplusPanelViewPagerController = this.this$0;
        super.onStateChanged(i);
        if (i == 0) {
            OplusPanelViewPagerController.access$resetStateForShade(oplusPanelViewPagerController);
        } else {
            if (i != 1) {
                return;
            }
            OplusPanelViewPagerController.access$resetStateForKg(oplusPanelViewPagerController);
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStatePreChange(int i, int i2) {
        if (i == 2 && i2 == 1) {
            this.this$0.skipHorizontalScrollResetFromShadeLocked = true;
        }
    }
}
