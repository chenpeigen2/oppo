package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.ScreenDecorations;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher;
import com.android.systemui.statusbar.phone.userswitcher.StatusBarUserSwitcherContainer;
import com.android.systemui.util.Utils;
import com.oplus.systemui.statusbar.phone.KeyguardStatusBarViewExImpl;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Objects;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class KeyguardStatusBarView extends RelativeLayout {
    public TextView mCarrierLabel;
    public final Rect mClipRect;
    public int mCutoutSideNudge;
    public View mCutoutSpace;
    public final MutableStateFlow mDarkChange;
    public DisplayCutout mDisplayCutout;
    public KeyguardStatusBarViewEx mKeyguardStatusBarViewEx;
    public boolean mKeyguardUserAvatarEnabled;
    public boolean mKeyguardUserSwitcherEnabled;
    public int mLayoutState;
    public ImageView mMultiUserAvatar;
    public final Insets mPadding;
    public WindowInsets mPreviousInsets;
    public ViewGroup mStatusIconArea;
    public StatusIconContainer mStatusIconContainer;
    public View mSystemIcons;
    public View mSystemIconsContainer;
    public int mTopClipping;
    public StatusBarUserSwitcherContainer mUserSwitcherContainer;

    public KeyguardStatusBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new ArrayList();
        this.mDarkChange = StateFlowKt.MutableStateFlow(SysuiDarkIconDispatcher.DarkChange.EMPTY);
        this.mLayoutState = 0;
        this.mCutoutSideNudge = 0;
        this.mPreviousInsets = null;
        this.mPadding = Insets.of(0, 0, 0, 0);
        this.mClipRect = new Rect(0, 0, 0, 0);
    }

    private KeyguardStatusBarViewEx getOplusKeyguardStatusBarViewEx() {
        if (this.mKeyguardStatusBarViewEx == null) {
            this.mKeyguardStatusBarViewEx = OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusKeyguardStatusBarViewEx();
        }
        return this.mKeyguardStatusBarViewEx;
    }

    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("KeyguardStatusBarView:", "  mLayoutState: ", printWriter), this.mLayoutState, printWriter, "  mKeyguardUserSwitcherEnabled: "), this.mKeyguardUserSwitcherEnabled, printWriter, "  mPadding: ");
        sbM.append(this.mPadding.left);
        sbM.append(",");
        StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(sbM, this.mPadding.right, printWriter, "  mDisplayCutout: ");
        sbM2.append(this.mDisplayCutout);
        printWriter.println(sbM2.toString());
        if (this.mPreviousInsets != null) {
            printWriter.println("  mPreviousInsets: " + this.mPreviousInsets.getDisplayCutout());
        }
        WindowInsets rootWindowInsets = getRootWindowInsets();
        if (rootWindowInsets != null) {
            printWriter.println("  rootWindowInsets: " + rootWindowInsets.getDisplayCutout());
        }
        getOplusKeyguardStatusBarViewEx().dump(printWriter, strArr);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public boolean isKeyguardUserAvatarEnabled() {
        return this.mKeyguardUserAvatarEnabled;
    }

    public final void loadDimens() throws Resources.NotFoundException {
        Resources resources = getResources();
        resources.getDimensionPixelSize(R.dimen.system_icons_switcher_hidden_expanded_margin);
        resources.getDimensionPixelSize(R.dimen.status_bar_padding_end);
        resources.getDimensionPixelSize(R.dimen.ongoing_appops_dot_min_padding);
        this.mCutoutSideNudge = getResources().getDimensionPixelSize(R.dimen.display_cutout_margin_consumption);
        resources.getDimensionPixelSize(R.dimen.rounded_corner_content_padding);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getOplusKeyguardStatusBarViewEx().onAttachedToWindow();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        loadDimens();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mMultiUserAvatar.getLayoutParams();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.multi_user_avatar_keyguard_size);
        marginLayoutParams.height = dimensionPixelSize;
        marginLayoutParams.width = dimensionPixelSize;
        this.mMultiUserAvatar.setLayoutParams(marginLayoutParams);
        ViewGroup viewGroup = this.mStatusIconArea;
        viewGroup.setPaddingRelative(viewGroup.getPaddingStart(), getResources().getDimensionPixelSize(R.dimen.status_bar_padding_top), this.mStatusIconArea.getPaddingEnd(), this.mStatusIconArea.getPaddingBottom());
        StatusIconContainer statusIconContainer = this.mStatusIconContainer;
        statusIconContainer.setPaddingRelative(statusIconContainer.getPaddingStart(), this.mStatusIconContainer.getPaddingTop(), getResources().getDimensionPixelSize(R.dimen.signal_cluster_battery_padding), this.mStatusIconContainer.getPaddingBottom());
        this.mSystemIcons.setPaddingRelative(getResources().getDimensionPixelSize(R.dimen.status_bar_icons_padding_start), getResources().getDimensionPixelSize(R.dimen.status_bar_icons_padding_top), getResources().getDimensionPixelSize(R.dimen.status_bar_icons_padding_end), getResources().getDimensionPixelSize(R.dimen.status_bar_icons_padding_bottom));
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mCarrierLabel.getLayoutParams();
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.keyguard_carrier_text_margin);
        int i = this.mPadding.left;
        marginLayoutParams2.setMarginStart(i >= dimensionPixelSize2 ? 0 : dimensionPixelSize2 - i);
        this.mCarrierLabel.setLayoutParams(marginLayoutParams2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = Utils.getStatusBarHeaderHeightKeyguard(((RelativeLayout) this).mContext);
        getOplusKeyguardStatusBarViewEx().updateCustKeyguardStatusBarHeight(layoutParams, this.mDisplayCutout);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getOplusKeyguardStatusBarViewEx().onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        this.mSystemIconsContainer = findViewById(R.id.system_icons_container);
        this.mSystemIcons = findViewById(R.id.system_icons);
        this.mMultiUserAvatar = (ImageView) findViewById(R.id.multi_user_avatar);
        this.mCarrierLabel = (TextView) findViewById(R.id.keyguard_carrier_text);
        this.mCutoutSpace = findViewById(R.id.cutout_space_view);
        this.mStatusIconArea = (ViewGroup) findViewById(R.id.status_icon_area);
        this.mStatusIconContainer = (StatusIconContainer) findViewById(R.id.statusIcons);
        this.mUserSwitcherContainer = (StatusBarUserSwitcherContainer) findViewById(R.id.user_switcher_container);
        ((RelativeLayout) this).mContext.getResources().getBoolean(R.bool.config_enablePrivacyDot);
        loadDimens();
        getOplusKeyguardStatusBarViewEx().onFinishInflate(this);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mClipRect.set(0, this.mTopClipping, getWidth(), getHeight());
        setClipBounds(this.mClipRect);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Trace.beginSection("KeyguardStatusBarView#onMeasure");
        super.onMeasure(i, i2);
        Trace.endSection();
    }

    public final void onOverlayChanged() {
        KeyguardStatusBarViewEx oplusKeyguardStatusBarViewEx = getOplusKeyguardStatusBarViewEx();
        oplusKeyguardStatusBarViewEx.getClass();
        if (oplusKeyguardStatusBarViewEx instanceof KeyguardStatusBarViewExImpl) {
            return;
        }
        com.android.settingslib.Utils.getThemeAttr(android.R.attr.textAppearanceSmall, ((RelativeLayout) this).mContext);
        this.mCarrierLabel.setTextAppearance(R.style.TextAppearance_StatusBar_Default);
        TextView textView = (TextView) this.mUserSwitcherContainer.findViewById(R.id.current_user_name);
        if (textView != null) {
            textView.setTextAppearance(R.style.TextAppearance_StatusBar_UserChip);
        }
    }

    public final boolean setDisplayCutout(DisplayCutout displayCutout, StatusBarContentInsetsProvider statusBarContentInsetsProvider) {
        this.mDisplayCutout = displayCutout;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = Utils.getStatusBarHeaderHeightKeyguard(((RelativeLayout) this).mContext);
        getOplusKeyguardStatusBarViewEx().updateCustKeyguardStatusBarHeight(layoutParams, this.mDisplayCutout);
        getOplusKeyguardStatusBarViewEx().setKeyguardStatusBarPadding();
        if (this.mDisplayCutout == null || ((StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider).currentRotationHasCornerCutout()) {
            return updateLayoutParamsNoCutout();
        }
        if (this.mLayoutState == 1) {
            return false;
        }
        this.mLayoutState = 1;
        if (this.mCutoutSpace == null) {
            updateLayoutParamsNoCutout();
        }
        Rect rect = new Rect();
        ScreenDecorations.DisplayCutoutView.boundsFromDirection(48, rect, this.mDisplayCutout);
        this.mCutoutSpace.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.mCutoutSpace.getLayoutParams();
        int i = rect.left;
        int i2 = this.mCutoutSideNudge;
        rect.left = i + i2;
        rect.right -= i2;
        layoutParams2.width = rect.width();
        layoutParams2.height = rect.height();
        layoutParams2.addRule(14);
        getOplusKeyguardStatusBarViewEx().updateLayoutParamsForCutout();
        ((RelativeLayout.LayoutParams) this.mStatusIconArea.getLayoutParams()).setMarginStart(0);
        return true;
    }

    public void setKeyguardUserAvatarEnabled(boolean z) {
        this.mKeyguardUserAvatarEnabled = z;
    }

    public void setKeyguardUserSwitcherEnabled(boolean z) {
        this.mKeyguardUserSwitcherEnabled = z;
    }

    public void setNotificationPanelController(NotificationPanelViewController notificationPanelViewController) {
        getOplusKeyguardStatusBarViewEx().setNotificationPanelController(notificationPanelViewController);
    }

    public void setTopClipping(int i) {
        if (i != this.mTopClipping) {
            this.mTopClipping = i;
            this.mClipRect.set(0, i, getWidth(), getHeight());
            setClipBounds(this.mClipRect);
        }
    }

    public void setUserSwitcherEnabled(boolean z) {
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            this.mSystemIconsContainer.animate().cancel();
            this.mSystemIconsContainer.setTranslationX(0.0f);
            this.mSystemIconsContainer.setScaleX(1.0f);
            this.mSystemIconsContainer.setScaleY(1.0f);
            this.mMultiUserAvatar.animate().cancel();
            this.mMultiUserAvatar.setAlpha(1.0f);
        }
    }

    public final boolean updateLayoutParamsNoCutout() {
        if (this.mLayoutState == 2) {
            return false;
        }
        this.mLayoutState = 2;
        View view = this.mCutoutSpace;
        if (view != null) {
            view.setVisibility(8);
        }
        getOplusKeyguardStatusBarViewEx().updateLayoutParamsNoCutout();
        ((RelativeLayout.LayoutParams) this.mStatusIconArea.getLayoutParams()).setMarginStart(getResources().getDimensionPixelSize(R.dimen.system_icons_super_container_margin_start));
        return true;
    }

    public final WindowInsets updateWindowInsets(WindowInsets windowInsets, StatusBarContentInsetsProvider statusBarContentInsetsProvider) {
        DisplayCutout displayCutout = windowInsets.getDisplayCutout();
        if (!Objects.equals(this.mPreviousInsets, windowInsets) || displayCutout == null || displayCutout.getCutoutPathParserInfo().getRotation() != getOplusKeyguardStatusBarViewEx().getLastRotation()) {
            this.mLayoutState = 0;
            if (setDisplayCutout(getRootWindowInsets().getDisplayCutout(), statusBarContentInsetsProvider)) {
                requestLayout();
            }
            this.mPreviousInsets = new WindowInsets(windowInsets);
        }
        return super.onApplyWindowInsets(windowInsets);
    }
}
