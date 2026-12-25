package com.oplusos.systemui.navigationbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.NavigationBarDependencyEx;
import com.android.systemui.navigationbar.NavigationBarViewControlEx;
import com.android.systemui.navigationbar.UtilsStaticToolsEx;
import com.android.systemui.navigationbar.views.NavigationBarInflaterView;
import com.android.systemui.shared.system.QuickStepContract;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusNavigationBarInflaterView extends NavigationBarInflaterView {
    public boolean mIsFoldOpen;
    public boolean mIsFoldOpenLayout;
    public boolean mIsGesturalMode;
    public NavigationBarViewControlEx mNavBarViewControlEx;
    public OplusNavigationBarView mOplusNavigationBarView;
    public UtilsStaticToolsEx mUtilsStaticToolsEx;

    public OplusNavigationBarInflaterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsFoldOpen = false;
        this.mIsFoldOpenLayout = false;
        this.mIsGesturalMode = false;
    }

    private NavigationBarViewControlEx getNavigationBarViewControlEx() {
        if (this.mNavBarViewControlEx == null) {
            this.mNavBarViewControlEx = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getNarBarViewControlEx();
        }
        return this.mNavBarViewControlEx;
    }

    private UtilsStaticToolsEx getUtilsStaticToolsEx() {
        if (this.mUtilsStaticToolsEx == null) {
            this.mUtilsStaticToolsEx = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getUtilsStaticToolsExImpl();
        }
        return this.mUtilsStaticToolsEx;
    }

    @Override // com.android.systemui.navigationbar.views.NavigationBarInflaterView
    public final void addGravitySpacer(LinearLayout linearLayout) {
        if (getNavigationBarViewControlEx().isGetFoldOpenNavigationLayout(((FrameLayout) this).mContext)) {
            linearLayout.addView(new Space(((FrameLayout) this).mContext), new LinearLayout.LayoutParams(0, 0, 0.0f));
            return;
        }
        if (!getNavigationBarViewControlEx().isLargeScreenGravitySpacer(((FrameLayout) this).mContext)) {
            linearLayout.addView(new Space(((FrameLayout) this).mContext), new LinearLayout.LayoutParams(0, 0, 86.0f));
            return;
        }
        OplusNavigationBarView oplusNavigationBarView = this.mOplusNavigationBarView;
        if (oplusNavigationBarView == null || !(oplusNavigationBarView.getCurrentRotation() == 0 || this.mOplusNavigationBarView.getCurrentRotation() == 2)) {
            linearLayout.addView(new Space(((FrameLayout) this).mContext), new LinearLayout.LayoutParams(0, 0, 72.0f));
        } else {
            linearLayout.addView(new Space(((FrameLayout) this).mContext), new LinearLayout.LayoutParams(0, 0, 106.0f));
        }
    }

    @Override // com.android.systemui.navigationbar.views.NavigationBarInflaterView
    public String getDefaultLayout() {
        int navbarLayout = getNavigationBarViewControlEx().getNavbarLayout();
        if (QuickStepContract.isGesturalMode(this.mNavBarMode)) {
            navbarLayout = R.string.config_navBarLayoutHandle;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "OplusNavigationBarInflaterView", "getDefaultLayout(): navbarLayout = " + ((FrameLayout) this).mContext.getString(navbarLayout));
        }
        return ((FrameLayout) this).mContext.getString(navbarLayout);
    }

    public boolean getIsFoldOpen() {
        return this.mIsFoldOpen;
    }

    @Override // com.android.systemui.navigationbar.views.NavigationBarInflaterView
    public final void inflateChildren() {
        removeAllViews();
        boolean zIsGetFoldOpenNavigationLayout = getNavigationBarViewControlEx().isGetFoldOpenNavigationLayout(((FrameLayout) this).mContext);
        this.mIsFoldOpen = zIsGetFoldOpenNavigationLayout;
        boolean zIsGesturalMode = QuickStepContract.isGesturalMode(this.mNavBarMode);
        this.mIsGesturalMode = zIsGesturalMode;
        boolean z = zIsGetFoldOpenNavigationLayout && !zIsGesturalMode;
        this.mIsFoldOpenLayout = z;
        FrameLayout frameLayout = (FrameLayout) this.mLayoutInflater.inflate(z ? getNavigationBarViewControlEx().getFoldOpenLayout(true) : R.layout.navigation_layout, (ViewGroup) this, false);
        this.mHorizontal = frameLayout;
        addView(frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.mLayoutInflater.inflate(this.mIsFoldOpenLayout ? getNavigationBarViewControlEx().getFoldOpenLayout(false) : R.layout.navigation_layout_vertical, (ViewGroup) this, false);
        this.mVertical = frameLayout2;
        addView(frameLayout2);
        updateAlternativeOrder();
        OplusNavigationBarView oplusNavigationBarView = this.mOplusNavigationBarView;
        if (oplusNavigationBarView != null) {
            oplusNavigationBarView.setIsFoldOpenLayout(this.mIsFoldOpenLayout);
        }
        LogUtil.i(LogUtil.TAG_NAVBAR, "OplusNavigationBarInflaterView", "inflateChildren:, mIsFoldOpen = " + this.mIsFoldOpen + "  ,mIsGesturalMode:" + this.mIsGesturalMode + " ,mOplusNavigationBarView:" + this.mOplusNavigationBarView);
    }

    @Override // com.android.systemui.navigationbar.views.NavigationBarInflaterView
    public final void onLikelyDefaultLayoutChange() throws NumberFormatException {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "OplusNavigationBarInflaterView", "onLikelyDefaultLayoutChange()");
        }
        if (getUtilsStaticToolsEx().getNavButtonsPosition() == 1) {
            if (!Objects.equals(this.mCurrentLayout, getDefaultLayout())) {
                resizeLayout();
            }
        } else {
            super.onLikelyDefaultLayoutChange();
        }
        super.onLikelyDefaultLayoutChange();
    }

    @Override // com.android.systemui.navigationbar.views.NavigationBarInflaterView
    public final void onNavigationModeChanged(int i) {
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "b/182478748 NavigationBarInflaterView.onNavModeChanged: mode=", LogUtil.TAG_NAVBAR, "OplusNavigationBarInflaterView");
        }
        this.mNavBarMode = i;
    }

    public final void resizeLayout() throws NumberFormatException {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "OplusNavigationBarInflaterView", "updateFoldLayout()");
        }
        setVisibility(getUtilsStaticToolsEx().isHideNavBarGestureMode() ? 8 : 0);
        inflateChildren();
        clearViews();
        OplusNavigationBarView oplusNavigationBarView = this.mOplusNavigationBarView;
        if (oplusNavigationBarView != null) {
            oplusNavigationBarView.mHorizontal = oplusNavigationBarView.findViewById(R.id.horizontal);
            oplusNavigationBarView.mVertical = oplusNavigationBarView.findViewById(R.id.vertical);
            oplusNavigationBarView.updateCurrentView();
        }
        inflateLayout(getDefaultLayout());
        LogUtil.i(LogUtil.TAG_NAVBAR, "OplusNavigationBarInflaterView", "resizeLayout:, mIsFoldOpen = " + this.mIsFoldOpen + "  ,mIsGesturalMode:" + this.mIsGesturalMode + " ,mOplusNavigationBarView:" + this.mOplusNavigationBarView);
        OplusNavigationBarView oplusNavigationBarView2 = this.mOplusNavigationBarView;
        if (oplusNavigationBarView2 == null || this.mIsFoldOpen || this.mIsGesturalMode) {
            return;
        }
        oplusNavigationBarView2.setNavBarPadding();
    }

    public void setNavBarPadding(int i) {
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setNavBarPadding:", ", mIsFoldOpen = ");
        sbM.append(this.mIsFoldOpen);
        sbM.append("  ,mIsGesturalMode:");
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_NAVBAR, "OplusNavigationBarInflaterView", sbM, this.mIsGesturalMode);
        if (this.mIsFoldOpen || this.mIsGesturalMode) {
            return;
        }
        FrameLayout frameLayout = this.mHorizontal;
        if (frameLayout != null) {
            frameLayout.setPadding(i, 0, i, 0);
        }
        FrameLayout frameLayout2 = this.mVertical;
        if (frameLayout2 != null) {
            frameLayout2.setPadding(0, i, 0, i);
        }
    }

    public void setParentView(OplusNavigationBarView oplusNavigationBarView) {
        this.mOplusNavigationBarView = oplusNavigationBarView;
        oplusNavigationBarView.setIsFoldOpenLayout(this.mIsFoldOpenLayout);
    }

    @Override // com.android.systemui.navigationbar.views.NavigationBarInflaterView
    public final void updateButtonDispatchersCurrentView() {
        super.updateButtonDispatchersCurrentView();
        OplusNavigationBarView oplusNavigationBarView = this.mOplusNavigationBarView;
        if (oplusNavigationBarView != null) {
            oplusNavigationBarView.mEdgeBackGestureHandler.setHomeButton((QuickStepContract.isGesturalMode(oplusNavigationBarView.mNavBarMode) ? oplusNavigationBarView.getHomeHandle() : oplusNavigationBarView.getHomeButton()).getCurrentView());
        }
    }
}
