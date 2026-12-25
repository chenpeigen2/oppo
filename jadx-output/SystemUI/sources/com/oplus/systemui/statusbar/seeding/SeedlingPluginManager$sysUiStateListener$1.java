package com.oplus.systemui.statusbar.seeding;

import com.android.systemui.plugins.statusbar.SysUiStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SeedlingPluginManager$sysUiStateListener$1 implements SysUiStateController.ISysUiStateListener {
    public /* synthetic */ SeedlingPluginManager this$0;

    @Override // com.android.systemui.plugins.statusbar.SysUiStateController.ISysUiStateListener
    public final void onExpandFractionNoAnimAfter() {
        this.this$0.onExpandFractionNoAnimAfter();
    }

    @Override // com.android.systemui.plugins.statusbar.SysUiStateController.ISysUiStateListener
    public final void onExpandFractionNoAnimBefore() {
        this.this$0.onExpandFractionNoAnimBefore();
    }

    @Override // com.android.systemui.plugins.statusbar.SysUiStateController.ISysUiStateListener
    public final void onPanelExpandFractionChange(float f, int i) {
        this.this$0.onPanelExpandFractionChange(f, i);
    }
}
