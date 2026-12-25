package com.android.systemui.accessibility.floatingmenu;

import com.android.systemui.navigationbar.NavigationModeController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuViewLayer$$ExternalSyntheticLambda9 implements NavigationModeController.ModeChangedListener {
    public /* synthetic */ MenuViewLayer f$0;

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        this.f$0.mMenuView.onPositionChanged(false);
    }
}
