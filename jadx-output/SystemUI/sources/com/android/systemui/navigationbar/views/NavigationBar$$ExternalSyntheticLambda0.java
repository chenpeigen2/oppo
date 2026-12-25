package com.android.systemui.navigationbar.views;

import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.shared.system.QuickStepContract;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.util.OpUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NavigationBar$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ NavigationBar$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((NavigationBarView) obj).updateStates();
                break;
            case 1:
                ((NavigationBar) obj).setCanUpdateIcon(true);
                break;
            case 2:
                NavigationBar navigationBar = (NavigationBar) obj;
                if (LogUtil.getNormalDebug()) {
                    ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_NAVBAR, "NavigationBar", new StringBuilder("onRegionDarknessChanged, mIsRegionDarkWhenNotUpdate = "), navigationBar.mIsRegionDarkWhenNotUpdate);
                }
                if (!OpUtils.sIsClosedSuperFirewall) {
                    navigationBar.getBarTransitions().getLightTransitionsController().setIconsDark(!navigationBar.mIsRegionDarkWhenNotUpdate, true);
                    break;
                }
                break;
            case 3:
                NavigationBar navigationBar2 = (NavigationBar) obj;
                if (LogUtil.getNormalDebug()) {
                    ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_NAVBAR, "NavigationBar", new StringBuilder("onRegionDarknessChanged, mIsRegionDarkSplitScreen = "), navigationBar2.mIsRegionDarkSplitScreen);
                }
                if (!OpUtils.sIsClosedSuperFirewall && QuickStepContract.isGesturalMode(navigationBar2.mNavBarMode)) {
                    navigationBar2.getBarTransitions().getLightTransitionsController().setIconsDark(!navigationBar2.mIsRegionDarkSplitScreen, true);
                    break;
                }
                break;
            case 4:
                NavigationBar navigationBar3 = (NavigationBar) obj;
                if (navigationBar3.getBarTransitions() != null) {
                    navigationBar3.getBarTransitions().setAutoDim(true);
                    break;
                }
                break;
            case 5:
                ((NavigationBarView) ((NavigationBar) obj).mView).setLayoutTransitionsEnabled(true);
                break;
            default:
                NavigationBar navigationBar4 = (NavigationBar) obj;
                if (navigationBar4.onHomeLongClick(((NavigationBarView) navigationBar4.mView).getHomeButton().getCurrentView()) && navigationBar4.mHomeButtonLongPressHapticEnabled) {
                    ((NavigationBarView) navigationBar4.mView).getHomeButton().getCurrentView().performHapticFeedback(0, 1);
                    break;
                }
                break;
        }
    }
}
