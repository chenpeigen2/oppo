package com.android.systemui.navigationbar.views;

import android.view.Display;
import android.view.View;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NavigationBar$$ExternalSyntheticLambda23 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NavigationBar f$0;

    public /* synthetic */ NavigationBar$$ExternalSyntheticLambda23(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        NavigationBar navigationBar = this.f$0;
        switch (i) {
            case 0:
                navigationBar.mNavBarButtonClickLogger.logRecentsButtonClick();
                ((Optional) navigationBar.mCentralSurfacesOptionalLazy.get()).ifPresent(new NavigationBar$$ExternalSyntheticLambda4(0));
                navigationBar.mCommandQueue.toggleRecentApps();
                break;
            case 1:
                navigationBar.mNavBarButtonClickLogger.logAccessibilityButtonClick();
                Display display = view.getDisplay();
                navigationBar.mAccessibilityManager.notifyAccessibilityButtonClicked(display != null ? display.getDisplayId() : navigationBar.mDisplayTracker.getDefaultDisplayId());
                break;
            default:
                navigationBar.onImeSwitcherClick(view);
                break;
        }
    }
}
