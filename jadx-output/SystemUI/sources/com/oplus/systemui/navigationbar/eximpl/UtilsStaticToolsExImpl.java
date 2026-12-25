package com.oplus.systemui.navigationbar.eximpl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Display;
import com.android.systemui.navigationbar.UtilsStaticToolsEx;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplus.systemui.navigationbar.gesture.subdisplay.ConfigurationOnSubDisplay;
import com.oplus.systemui.navigationbar.observer.SwipeUpGestureBarTypeObserver;
import com.oplus.systemui.navigationbar.observer.SystemFoldModeObserver;
import com.oplus.systemui.navigationbar.taskbar.TaskbarUtils;
import com.oplus.systemui.navigationbar.utils.NavBarUtils;
import com.oplus.systemui.navigationbar.utils.OplusNavBarUtils;
import com.oplus.systemui.navigationbar.utils.SupportOutUtils;
import com.oplusos.systemui.common.feature.FeatureOption;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class UtilsStaticToolsExImpl extends UtilsStaticToolsEx {
    private final Context mContext;

    public UtilsStaticToolsExImpl(Context context) {
        this.mContext = context;
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public final boolean canSamplingRegionMode(int i) {
        return (NavBarUtils.isGestureUpMode() || NavBarUtils.isSideGestureBarHide() || i == 4 || i == 7 || i == 3 || i == 9) ? false : true;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public int getNavBarHeight(Context context) {
        return NavBarUtils.getNavBarHeight(context);
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public int getNavButtonsPosition() {
        return NavBarSettingsValueProxy.Companion.getNavButtonsPosition(this.mContext);
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public int getNavButtonsSwitchDirect() {
        return NavBarSettingsValueProxy.Companion.getNavButtonsSwitchDirect(this.mContext);
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public int getNavStateProxy() {
        return NavBarSettingsValueProxy.Companion.getNavState(this.mContext);
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public void getPackageIcon(String str, Function1 function1) {
        OplusNavBarUtils.getPackageIcon(str, function1);
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public Drawable getPackageIconBlock(String str) {
        return OplusNavBarUtils.getPackageIconBlock(str);
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public boolean isAssistantAvailable(Context context, int i, int i2) {
        return NavBarUtils.isAssistantAvailable(context, i, i2);
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public boolean isEnableExternalDisplay(Context context, int i) {
        return OplusNavBarUtils.isEnableExternalDisplay(context, i);
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public boolean isEnableTaskbar(Context context) {
        return TaskbarUtils.isEnableTaskbar(context);
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public final boolean isFoldOpenNavigationLayout() {
        return OplusNavBarUtils.isFoldOpenNavigationLayout(this.mContext);
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public final boolean isGestureSideMode() {
        return NavBarUtils.isGestureSideMode();
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public final boolean isGestureUpMode() {
        return NavBarUtils.isGestureUpMode();
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public final boolean isHideNavBarGestureMode() {
        return NavBarUtils.isGestureUpMode() || NavBarUtils.isSideGestureBarHide();
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public final boolean isLargeDevice() {
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isFoldDevice() && SystemFoldModeObserver.Companion.getInstance().isFoldOpen() && !FeatureOption.isFoldRemapDisabled();
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public boolean isLongPressHomeEnabled(Context context, int i) {
        return NavBarUtils.isLongPressHomeEnabled(context, i);
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public final boolean isNavColorReversalEnable() {
        return NavBarUtils.isNavColorReversalEnable;
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public boolean isSubDisplay(Context context, int i) {
        ConfigurationOnSubDisplay.Companion.getInstance(context).getClass();
        return ConfigurationOnSubDisplay.isSubDisplayId(i);
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public boolean isSystemUiSupportClearBottomGestureArea(Context context) {
        return SupportOutUtils.isSystemUiSupportClearBottomGestureArea(context);
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public final boolean isUpGestureBarHide() {
        return NavBarUtils.isGestureUpMode() && SwipeUpGestureBarTypeObserver.INSTANCE.getSwipeUpGestureBarType() == 1;
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public final boolean isVirtualKeyMode() {
        return NavBarUtils.isVirtualKeyMode();
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public void setNavBarWindowVisible(Context context, boolean z) {
        NavBarUtils.setNavBarWindowVisible(context, z);
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public void setTaskbarStatus(Context context, boolean z) {
        NavBarUtils.setTaskbarStatus(context, z);
    }

    @Override // com.android.systemui.navigationbar.UtilsStaticToolsEx
    public boolean isEnableExternalDisplay(Display display) {
        return OplusNavBarUtils.isEnableExternalDisplay(display);
    }
}
