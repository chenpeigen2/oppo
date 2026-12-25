package com.oplus.systemui.navigationbar;

import com.android.systemui.navigationbar.NavigationBarController;
import com.android.systemui.navigationbar.views.NavigationBar;
import com.android.systemui.navigationbar.views.NavigationBarInflaterView;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.OplusNavigationBarView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NavBarController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NavBarController f$0;

    public /* synthetic */ NavBarController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        int i2 = 0;
        NavBarController navBarController = this.f$0;
        switch (i) {
            case 0:
                NavigationBarController navigationBarController = navBarController.mNavigationBarController;
                while (i2 < navigationBarController.getNavigationBars().size()) {
                    NavigationBar navigationBarValueAt = navigationBarController.getNavigationBars().valueAt(i2);
                    if (navigationBarValueAt == null) {
                        LogUtil.i(LogUtil.TAG_NAVBAR, "NavBarController", "onNavStateChange: navbar is null");
                    } else {
                        OplusNavigationBarView oplusNavigationBarView = (OplusNavigationBarView) navigationBarValueAt.getView();
                        if (oplusNavigationBarView != null) {
                            LogUtil.i(LogUtil.TAG_NAVBAR, "NavBarController", "onNavStateChange: update");
                            oplusNavigationBarView.updateViewVisible$1();
                        }
                    }
                    i2++;
                }
                break;
            case 1:
                NavigationBarController navigationBarController2 = navBarController.mNavigationBarController;
                while (i2 < navigationBarController2.getNavigationBars().size()) {
                    NavigationBar navigationBarValueAt2 = navigationBarController2.getNavigationBars().valueAt(i2);
                    if (navigationBarValueAt2 != null) {
                        OplusNavigationBarView oplusNavigationBarView2 = (OplusNavigationBarView) navigationBarValueAt2.getView();
                        if (oplusNavigationBarView2 != null) {
                            if (LogUtil.getNormalDebug()) {
                                LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarController", "onVirtualKeyCombinationTypeChange: update");
                            }
                            NavigationBarInflaterView navigationBarInflaterView = oplusNavigationBarView2.mNavigationInflaterView;
                            if (navigationBarInflaterView != null) {
                                navigationBarInflaterView.onLikelyDefaultLayoutChange();
                            }
                        }
                    } else if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarController", "onVirtualKeyCombinationTypeChange: navbar is null");
                    }
                    i2++;
                }
                break;
            default:
                NavigationBarController navigationBarController3 = navBarController.mNavigationBarController;
                while (i2 < navigationBarController3.getNavigationBars().size()) {
                    NavigationBar navigationBarValueAt3 = navigationBarController3.getNavigationBars().valueAt(i2);
                    if (navigationBarValueAt3 != null) {
                        OplusNavigationBarView oplusNavigationBarView3 = (OplusNavigationBarView) navigationBarValueAt3.getView();
                        if (oplusNavigationBarView3 != null) {
                            if (LogUtil.getNormalDebug()) {
                                LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarController", "onUpGestureKeysModeChange: update");
                            }
                            oplusNavigationBarView3.updateSwipeUpGestureBarMode();
                        }
                    } else if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarController", "onUpGestureKeysModeChange: navbar is null");
                    }
                    i2++;
                }
                break;
        }
    }
}
