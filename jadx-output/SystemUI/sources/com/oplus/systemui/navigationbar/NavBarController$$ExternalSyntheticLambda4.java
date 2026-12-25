package com.oplus.systemui.navigationbar;

import com.android.systemui.DependencyEx;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.NavigationBarController;
import com.android.systemui.navigationbar.NavigationBarDependencyEx;
import com.android.systemui.navigationbar.views.NavigationBar;
import com.oplus.systemui.navigationbar.utils.NavBarUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.OplusNavigationBarView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NavBarController$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NavBarController f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ NavBarController$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        int i = 0;
        switch (this.$r8$classId) {
            case 0:
                NavBarController navBarController = this.f$0;
                int i2 = this.f$1;
                NavigationBarController navigationBarController = navBarController.mNavigationBarController;
                while (i < navigationBarController.getNavigationBars().size()) {
                    NavigationBar navigationBarValueAt = navigationBarController.getNavigationBars().valueAt(i);
                    if (navigationBarValueAt != null) {
                        OplusNavigationBarView oplusNavigationBarView = (OplusNavigationBarView) navigationBarValueAt.getView();
                        if (oplusNavigationBarView != null) {
                            if (LogUtil.getNormalDebug()) {
                                LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarController", "onUpGestureBarTypeChange: update");
                            }
                            oplusNavigationBarView.updateSwipeUpGestureBarVisible(i2);
                        }
                    } else if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarController", "onUpGestureBarTypeChange: navbar is null");
                    }
                    i++;
                }
                break;
            case 1:
                NavBarController navBarController2 = this.f$0;
                int i3 = this.f$1;
                NavigationBarController navigationBarController2 = navBarController2.mNavigationBarController;
                while (i < navigationBarController2.getNavigationBars().size()) {
                    NavigationBar navigationBarValueAt2 = navigationBarController2.getNavigationBars().valueAt(i);
                    if (navigationBarValueAt2 == null) {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarController", "onNavButtonsSwitchDirectChange: navbar is null");
                        }
                    } else if (((OplusNavigationBarView) navigationBarValueAt2.getView()) != null) {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarController", "onNavButtonsSwitchDirectChange: update");
                        }
                        if (LogUtil.getNormalDebug()) {
                            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i3, "navButtonsSwitchDirectChange(): direct = ", LogUtil.TAG_NAVBAR, "OplusNavigationBarView");
                        }
                        ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getNarBarViewControlEx().onDirectChanged(i3);
                    }
                    i++;
                }
                break;
            case 2:
                NavBarController navBarController3 = this.f$0;
                int i4 = this.f$1;
                NavigationBarController navigationBarController3 = navBarController3.mNavigationBarController;
                while (i < navigationBarController3.getNavigationBars().size()) {
                    NavigationBar navigationBarValueAt3 = navigationBarController3.getNavigationBars().valueAt(i);
                    if (navigationBarValueAt3 != null) {
                        OplusNavigationBarView oplusNavigationBarView2 = (OplusNavigationBarView) navigationBarValueAt3.getView();
                        if (oplusNavigationBarView2 != null) {
                            if (LogUtil.getNormalDebug()) {
                                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i4, "onNavButtonsPositionChange: update, direct = ", LogUtil.TAG_NAVBAR, "NavBarController");
                            }
                            if (LogUtil.getNormalDebug()) {
                                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i4, "navButtonsPositionChange(): direct = ", LogUtil.TAG_NAVBAR, "OplusNavigationBarView");
                            }
                            oplusNavigationBarView2.getInflaterView().resizeLayout();
                        }
                    } else if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarController", "onNavButtonsPositionChange: navbar is null");
                    }
                    i++;
                }
                break;
            default:
                NavBarController navBarController4 = this.f$0;
                int i5 = this.f$1;
                NavigationBarController navigationBarController4 = navBarController4.mNavigationBarController;
                for (int i6 = 0; i6 < navigationBarController4.getNavigationBars().size(); i6++) {
                    if (navigationBarController4.getNavigationBars().valueAt(i6) == null) {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarController", "onSideGestureBarTypeChange: navbarValue is null");
                            break;
                        }
                    } else {
                        NavigationBar navigationBarValueAt4 = navigationBarController4.getNavigationBars().valueAt(i6);
                        if (navigationBarValueAt4 != null) {
                            OplusNavigationBarView oplusNavigationBarView3 = (OplusNavigationBarView) navigationBarValueAt4.getView();
                            if (oplusNavigationBarView3 != null) {
                                if (LogUtil.getNormalDebug()) {
                                    LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarController", "onSideGestureBarTypeChange: update");
                                }
                                oplusNavigationBarView3.updateSideGestureBarVisible(i5);
                                if (NavBarUtils.isGestureSideMode()) {
                                    if (i5 == 0) {
                                        navigationBarValueAt4.setNavigationBarLumaSamplingEnabled(true);
                                    } else {
                                        navigationBarValueAt4.setNavigationBarLumaSamplingEnabled(false);
                                        if (LogUtil.getNormalDebug()) {
                                            LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarController", "View is hidden, stopSampling");
                                        }
                                    }
                                }
                            }
                        } else if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarController", "onSideGestureBarTypeChange: navbar is null");
                        }
                    }
                }
                break;
        }
    }
}
