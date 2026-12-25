package com.oplus.systemui.navigationbar.eximpl;

import android.app.LocaleManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.os.LocaleListCompat;
import androidx.percentlayout.widget.PercentFrameLayout;
import com.android.systemui.R;
import com.android.systemui.navigationbar.NavigationBarViewControlEx;
import com.android.systemui.navigationbar.views.NavigationBarTransitions;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.navigationbar.views.buttons.NearestTouchFrame;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplus.systemui.navigationbar.positionview.PositionSwitchView;
import com.oplus.systemui.navigationbar.positionview.PositionSwitchViewController;
import com.oplus.systemui.navigationbar.utils.NavBarUtils;
import com.oplus.systemui.navigationbar.utils.OplusNavBarUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.observer.VirtualKeyCombinationTypeObserver;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NavigationBarViewControlExImpl extends NavigationBarViewControlEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NavigationBarViewControlExImpl";
    private final Context context;
    private PositionSwitchViewController mPositionSwitchViewController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public NavigationBarViewControlExImpl(Context context) {
        super(context);
        this.context = context;
    }

    public static int dpToPx(int i, Context context) {
        return (int) (i * context.getResources().getDisplayMetrics().density);
    }

    @Override // com.android.systemui.navigationbar.NavigationBarViewControlEx
    public String getAccessibilityPinningToast() {
        Context context = this.context;
        Object systemService = context.getSystemService("locale");
        if (systemService != null) {
            LocaleListCompat.wrap(((LocaleManager) systemService).getApplicationLocales());
        } else {
            LocaleListCompat.getEmptyLocaleList();
        }
        return context.getString(R.string.screen_pinning_toast_accessible);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.navigationbar.NavigationBarViewControlEx
    public final int getFoldOpenLayout(boolean z) {
        return z ? R.layout.navigation_layout_fold_open : R.layout.navigation_layout_vertical_fold_open;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e8  */
    @Override // com.android.systemui.navigationbar.NavigationBarViewControlEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getNavBarPaddingP2(android.content.Context r18, int r19, int r20, int r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.navigationbar.eximpl.NavigationBarViewControlExImpl.getNavBarPaddingP2(android.content.Context, int, int, int):int");
    }

    @Override // com.android.systemui.navigationbar.NavigationBarViewControlEx
    public int getNavbarLayout() {
        VirtualKeyCombinationTypeObserver virtualKeyCombinationTypeObserver = VirtualKeyCombinationTypeObserver.INSTANCE;
        return virtualKeyCombinationTypeObserver.getVirtualKeyCombinationType() == 0 ? OplusNavBarUtils.isFoldOpenNavigationLayout(this.context) ? R.string.oplus_config_navBarLayout_recent_left_fold : R.string.oplus_config_navBarLayout_recent_left : virtualKeyCombinationTypeObserver.getVirtualKeyCombinationType() == 1 ? OplusNavBarUtils.isFoldOpenNavigationLayout(this.context) ? R.string.oplus_config_navBarLayout_recent_right_fold : R.string.oplus_config_navBarLayout_recent_right : R.string.oplus_config_navBarLayout_recent_left;
    }

    @Override // com.android.systemui.navigationbar.NavigationBarViewControlEx
    public void getSwitchViewRegion(Region region) {
        int width;
        int height;
        PositionSwitchViewController positionSwitchViewController = this.mPositionSwitchViewController;
        if (positionSwitchViewController == null || positionSwitchViewController.mIsDisableSwitchView) {
            return;
        }
        Context context = positionSwitchViewController.mContext;
        if (context == null) {
            LogUtil.w(LogUtil.TAG_NAVBAR, "PositionSwitchViewController", "getSwitchViewRegion mContext is null");
            return;
        }
        if (!OplusNavBarUtils.isFoldOpenNavigationLayout(context)) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NAVBAR, "PositionSwitchViewController", "getSwitchViewRegion return FoldOpenNavigationLayout");
                return;
            }
            return;
        }
        Rect rect = new Rect();
        int[] iArr = new int[2];
        boolean z = NavBarSettingsValueProxy.getNavButtonsSwitchDirect(positionSwitchViewController.mNavButtons.getContext()) == 0;
        if (z) {
            positionSwitchViewController.mRightSwitchView.getLocationInWindow(iArr);
            width = positionSwitchViewController.mRightSwitchView.getWidth();
            height = positionSwitchViewController.mRightSwitchView.getHeight();
        } else {
            positionSwitchViewController.mLeftSwitchView.getLocationInWindow(iArr);
            width = positionSwitchViewController.mLeftSwitchView.getWidth();
            height = positionSwitchViewController.mLeftSwitchView.getHeight();
        }
        if (z) {
            int i = iArr[0];
            int i2 = iArr[1];
            rect.set(i - width, i2 - height, i, i2);
        } else {
            int i3 = iArr[0];
            int i4 = iArr[1];
            rect.set(i3, i4, width + i3, height + i4);
        }
        region.op(rect, Region.Op.UNION);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "PositionSwitchViewController", "getSwitchViewRegion " + region + " bounds: " + rect);
        }
    }

    @Override // com.android.systemui.navigationbar.NavigationBarViewControlEx
    public int getVirtualKeyCombinationType() {
        return VirtualKeyCombinationTypeObserver.INSTANCE.getVirtualKeyCombinationType();
    }

    @Override // com.android.systemui.navigationbar.NavigationBarViewControlEx
    public void inflatePositionSwitchView(View view, NavigationBarView navigationBarView, boolean z) {
        if (view == null || !(view instanceof PercentFrameLayout)) {
            return;
        }
        PercentFrameLayout percentFrameLayout = (PercentFrameLayout) view;
        removePositionsSwitchControllerListener(navigationBarView);
        Context context = this.context;
        PositionSwitchViewController positionSwitchViewController = new PositionSwitchViewController();
        positionSwitchViewController.mIsAnimRunning = false;
        positionSwitchViewController.mIsDisableSwitchView = false;
        positionSwitchViewController.mContext = context;
        PositionSwitchView positionSwitchView = (PositionSwitchView) percentFrameLayout.findViewById(R.id.switch_position_left);
        positionSwitchViewController.mLeftSwitchView = positionSwitchView;
        PositionSwitchView positionSwitchView2 = (PositionSwitchView) percentFrameLayout.findViewById(R.id.switch_position_right);
        positionSwitchViewController.mRightSwitchView = positionSwitchView2;
        NearestTouchFrame nearestTouchFrame = (NearestTouchFrame) percentFrameLayout.findViewById(R.id.nav_buttons);
        positionSwitchViewController.mNavButtons = nearestTouchFrame;
        positionSwitchViewController.mIsDisableSwitchView = z;
        if (positionSwitchView != null) {
            positionSwitchView.setOnClickListener(positionSwitchViewController);
        }
        if (positionSwitchView2 != null) {
            positionSwitchView2.setOnClickListener(positionSwitchViewController);
        }
        boolean z2 = NavBarSettingsValueProxy.getNavButtonsSwitchDirect(nearestTouchFrame.getContext()) == 0;
        if (positionSwitchViewController.mIsDisableSwitchView) {
            if (positionSwitchView != null && positionSwitchView2 != null) {
                positionSwitchView.setVisibility(8);
                positionSwitchView2.setVisibility(8);
            }
        } else if (positionSwitchView != null && positionSwitchView2 != null) {
            positionSwitchView.setVisibility(z2 ? 8 : 0);
            positionSwitchView2.setVisibility(z2 ? 0 : 8);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nearestTouchFrame.getLayoutParams();
        layoutParams.gravity = z2 ? 8388611 : 8388613;
        nearestTouchFrame.setLayoutParams(layoutParams);
        VarHandle.storeStoreFence();
        this.mPositionSwitchViewController = positionSwitchViewController;
        if (navigationBarView == null || navigationBarView.getBarTransitions() == null) {
            return;
        }
        NavigationBarTransitions barTransitions = navigationBarView.getBarTransitions();
        barTransitions.mDarkIntensityListeners.add(this.mPositionSwitchViewController);
        float currentDarkIntensity = barTransitions.mLightTransitionsController.getCurrentDarkIntensity();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("inflatePositionSwitchView: add listener, currentDarkIntensity = ", currentDarkIntensity, "NavigationBarViewControlExImpl-->", "SystemUi--NavBar");
        }
        PositionSwitchViewController positionSwitchViewController2 = this.mPositionSwitchViewController;
        if (positionSwitchViewController2 != null) {
            positionSwitchViewController2.onDarkIntensity(currentDarkIntensity);
        }
    }

    @Override // com.android.systemui.navigationbar.NavigationBarViewControlEx
    public boolean isGetFoldOpenNavigationLayout(Context context) {
        return OplusNavBarUtils.isFoldOpenNavigationLayout(context);
    }

    @Override // com.android.systemui.navigationbar.NavigationBarViewControlEx
    public boolean isLargeScreenGravitySpacer(Context context) {
        return context.getResources().getBoolean(R.bool.navbar_layout_space_large_screen);
    }

    @Override // com.android.systemui.navigationbar.NavigationBarViewControlEx
    public boolean isSupportHotZoneAvoid(Context context) {
        return NavBarUtils.isSupportHotZoneAvoid(context);
    }

    @Override // com.android.systemui.navigationbar.NavigationBarViewControlEx
    public final void onDirectChanged(int i) {
        PositionSwitchViewController positionSwitchViewController = this.mPositionSwitchViewController;
        if (positionSwitchViewController != null) {
            if (positionSwitchViewController.mIsAnimRunning) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NAVBAR, "PositionSwitchViewController", "onDirectChanged return for the anim is running");
                }
            } else if (i == 0 && positionSwitchViewController.mLeftSwitchView.getVisibility() == 0) {
                positionSwitchViewController.startAnimation(positionSwitchViewController.mLeftSwitchView, positionSwitchViewController.mRightSwitchView, positionSwitchViewController.mNavButtons, true);
            } else if (i == 1 && positionSwitchViewController.mRightSwitchView.getVisibility() == 0) {
                positionSwitchViewController.startAnimation(positionSwitchViewController.mLeftSwitchView, positionSwitchViewController.mRightSwitchView, positionSwitchViewController.mNavButtons, false);
            }
        }
    }

    @Override // com.android.systemui.navigationbar.NavigationBarViewControlEx
    public void removePositionsSwitchControllerListener(NavigationBarView navigationBarView) {
        NavigationBarTransitions barTransitions;
        PositionSwitchViewController positionSwitchViewController = this.mPositionSwitchViewController;
        if (positionSwitchViewController != null && navigationBarView != null && (barTransitions = navigationBarView.getBarTransitions()) != null) {
            barTransitions.mDarkIntensityListeners.remove(positionSwitchViewController);
        }
        this.mPositionSwitchViewController = null;
    }

    @Override // com.android.systemui.navigationbar.NavigationBarViewControlEx
    public final void updatePositionSwitchView(boolean z) {
        PositionSwitchViewController positionSwitchViewController = this.mPositionSwitchViewController;
        if (positionSwitchViewController == null || positionSwitchViewController.mIsDisableSwitchView == z) {
            return;
        }
        positionSwitchViewController.mIsDisableSwitchView = z;
        if (z) {
            positionSwitchViewController.mLeftSwitchView.setVisibility(8);
            positionSwitchViewController.mRightSwitchView.setVisibility(8);
        } else {
            boolean z2 = NavBarSettingsValueProxy.getNavButtonsSwitchDirect(positionSwitchViewController.mNavButtons.getContext()) == 0;
            positionSwitchViewController.mLeftSwitchView.setVisibility(z2 ? 8 : 0);
            positionSwitchViewController.mRightSwitchView.setVisibility(z2 ? 0 : 8);
        }
    }
}
