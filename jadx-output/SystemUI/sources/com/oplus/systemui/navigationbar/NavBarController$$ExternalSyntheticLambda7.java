package com.oplus.systemui.navigationbar;

import com.android.systemui.navigationbar.NavigationBarController;
import com.android.systemui.navigationbar.views.NavigationBar;
import com.android.systemui.navigationbar.views.NavigationBarInflaterView;
import com.oplus.systemui.navigationbar.taskbar.TaskbarUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.OplusNavigationBarView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NavBarController$$ExternalSyntheticLambda7 implements Runnable {
    public /* synthetic */ NavBarController f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        NavigationBarInflaterView navigationBarInflaterView;
        NavBarController navBarController = this.f$0;
        boolean z = this.f$1;
        NavigationBarController navigationBarController = navBarController.mNavigationBarController;
        for (int i = 0; i < navigationBarController.getNavigationBars().size(); i++) {
            NavigationBar navigationBarValueAt = navigationBarController.getNavigationBars().valueAt(i);
            if (navigationBarValueAt != null) {
                OplusNavigationBarView oplusNavigationBarView = (OplusNavigationBarView) navigationBarValueAt.getView();
                if (oplusNavigationBarView != null) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarController", "onSideGestureBarTypeChange: update");
                    }
                    if (z && (navigationBarInflaterView = oplusNavigationBarView.mNavigationInflaterView) != null) {
                        navigationBarInflaterView.onLikelyDefaultLayoutChange();
                    }
                    oplusNavigationBarView.openFoldChangeRefreshView();
                }
                if (!TaskbarUtils.isEnableTaskbar(navBarController.mContext)) {
                    navigationBarValueAt.onSystemFoldModeChange();
                }
            } else if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarController", "onSystemFoldModeChange() onSideGestureBarTypeChange: navbar is null");
            }
        }
    }
}
