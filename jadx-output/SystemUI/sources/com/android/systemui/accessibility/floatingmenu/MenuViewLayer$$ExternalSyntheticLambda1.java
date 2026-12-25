package com.android.systemui.accessibility.floatingmenu;

import android.graphics.Rect;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowMetrics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuViewLayer$$ExternalSyntheticLambda1 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ MenuViewLayer f$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        MenuViewLayer menuViewLayer = this.f$0;
        WindowMetrics currentWindowMetrics = menuViewLayer.mWindowManager.getCurrentWindowMetrics();
        WindowInsets windowInsets2 = currentWindowMetrics.getWindowInsets();
        Rect rect = windowInsets2.getInsets(WindowInsets.Type.ime()).toRect();
        if (!rect.equals(menuViewLayer.mImeInsetsRect)) {
            float fHeight = (new Rect(currentWindowMetrics.getBounds()).height() - windowInsets2.getInsetsIgnoringVisibility(647).toRect().top) - rect.bottom;
            MenuViewAppearance menuViewAppearance = menuViewLayer.mMenuViewAppearance;
            menuViewAppearance.mIsImeShowing = windowInsets2.isVisible(WindowInsets.Type.ime());
            menuViewAppearance.mImeTop = fHeight;
            menuViewLayer.mMenuView.onEdgeChanged();
            menuViewLayer.mMenuView.onPositionChanged(true);
            menuViewLayer.mImeInsetsRect.set(rect);
        }
        menuViewLayer.mMenuViewAppearance.setIsNavBarVisible(windowInsets.isVisible(WindowInsets.Type.navigationBars()));
        return windowInsets;
    }
}
