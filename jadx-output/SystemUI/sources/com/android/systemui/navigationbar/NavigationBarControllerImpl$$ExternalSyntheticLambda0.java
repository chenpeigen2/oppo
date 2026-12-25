package com.android.systemui.navigationbar;

import com.android.systemui.navigationbar.views.NavigationBar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NavigationBarControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NavigationBarControllerImpl f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        NavigationBarControllerImpl navigationBarControllerImpl = this.f$0;
        if (this.f$1 != navigationBarControllerImpl.mNavMode) {
            navigationBarControllerImpl.updateNavbarForTaskbar();
        }
        for (int i = 0; i < navigationBarControllerImpl.mNavigationBars.size(); i++) {
            NavigationBar navigationBarValueAt = navigationBarControllerImpl.mNavigationBars.valueAt(i);
            if (navigationBarValueAt != null) {
                navigationBarValueAt.getView().updateStates();
            }
        }
    }
}
