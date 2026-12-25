package com.oplus.systemui.keyguard.wallpaper;

import android.content.res.Resources;
import android.provider.Settings;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.proxy.AodSettingsValueProxy;
import com.oplus.systemui.keyguard.data.personalise.PersonalityDataProvider;
import com.oplus.systemui.keyguard.data.personalise.observer.KeyguardClockThemeTypeObserver;
import com.oplus.systemui.keyguard.data.personalise.observer.KeyguardStyleClockEnabledSettingsObserver;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusLockScreenWallpaperController$mKeyguardUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusLockScreenWallpaperController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onDeviceProvisioned() {
        OplusLockScreenWallpaperController oplusLockScreenWallpaperController = this.this$0;
        OplusLockScreenWallpaperController.Companion companion = OplusLockScreenWallpaperController.Companion;
        oplusLockScreenWallpaperController.selectWallpaperHelper();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        PictorialWallpaperHelper pictorialWallpaperHelper;
        PictorialWallpaperHelper pictorialWallpaperHelper2;
        int currentUser;
        OplusLockScreenWallpaperController oplusLockScreenWallpaperController = this.this$0;
        if (oplusLockScreenWallpaperController.mPictorialMediator == null || oplusLockScreenWallpaperController.mKeyguardUpdateMonitor == null) {
            return;
        }
        oplusLockScreenWallpaperController.isKeyguardShowing = z;
        if (!z && oplusLockScreenWallpaperController.mPictorialMediator.isAutoPlaySwitchOn() && (currentUser = KeyguardUpdateMonitor.getCurrentUser()) == 0 && oplusLockScreenWallpaperController.mKeyguardUpdateMonitor.mUserManager.isUserUnlocked(currentUser) && oplusLockScreenWallpaperController.mKeyguardUpdateMonitor.mDeviceProvisioned) {
            KgdLogUtil.i("OplusLockScreenWallpaper", "check pictorial connect!");
            SystemUIThreadUtil.removeCallbacksInUiThread(oplusLockScreenWallpaperController.mRefreshHelperRunnable);
            oplusLockScreenWallpaperController.mRefreshHelperRunnable.run();
        }
        BaseWallpaperHelper baseWallpaperHelper = oplusLockScreenWallpaperController.mWallpaperHelper;
        if (baseWallpaperHelper != null) {
            if (z) {
                baseWallpaperHelper.show();
            } else {
                baseWallpaperHelper.hide();
            }
        }
        if (!(oplusLockScreenWallpaperController.mWallpaperHelper instanceof PictorialWallpaperHelper) && (pictorialWallpaperHelper2 = oplusLockScreenWallpaperController.mPictorialWallpaperHelper) != null && pictorialWallpaperHelper2.isEnable()) {
            if (z) {
                PictorialWallpaperHelper pictorialWallpaperHelper3 = oplusLockScreenWallpaperController.mPictorialWallpaperHelper;
                if (pictorialWallpaperHelper3 != null) {
                    pictorialWallpaperHelper3.show();
                }
            } else {
                PictorialWallpaperHelper pictorialWallpaperHelper4 = oplusLockScreenWallpaperController.mPictorialWallpaperHelper;
                if (pictorialWallpaperHelper4 != null) {
                    pictorialWallpaperHelper4.hide();
                }
            }
        }
        if (!oplusLockScreenWallpaperController.mPictorialMediator.isMainSwitchStatusOn() && oplusLockScreenWallpaperController.mPictorialMediator.isMainSwitchOffAndCanLeftSwipe() && (pictorialWallpaperHelper = oplusLockScreenWallpaperController.mPictorialWallpaperHelper) != null) {
            pictorialWallpaperHelper.updateWelcomeWallpaper();
        }
        FeatureOption.INSTANCE.getClass();
        if ((FeatureOption.isTablet() || FeatureOption.isFoldDevice()) && z) {
            oplusLockScreenWallpaperController.applyWallpaperWhenConfigurationChanged();
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onOSThemeChanged() throws Resources.NotFoundException {
        OplusLockScreenWallpaperController oplusLockScreenWallpaperController = this.this$0;
        oplusLockScreenWallpaperController.mRestoreUiEngineAfterPictorial = false;
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        if (companion.getKeyguardUtils(oplusLockScreenWallpaperController.context).isClockGlobalThemeEnable) {
            KeyguardClockThemeTypeObserver.Companion.saveClockThemeType(oplusLockScreenWallpaperController.context, 1, currentUser);
        }
        if (!companion.isDefaultKeyguardInSettings(oplusLockScreenWallpaperController.context)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusLockScreenWallpaper-->onOSThemeChanged third-party custom theme");
            }
            AodSettingsValueProxy.setAodType(0, oplusLockScreenWallpaperController.context);
            KeyguardStyleClockEnabledSettingsObserver.Companion.saveKeyguardStyleClockSwitch(oplusLockScreenWallpaperController.context, 0);
            return;
        }
        int integer = oplusLockScreenWallpaperController.context.getResources().getInteger(R.integer.aod_clock_theme_type);
        boolean zIsThirdThemeWithSmoothTransition = companion.isThirdThemeWithSmoothTransition(oplusLockScreenWallpaperController.context);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", MobileInputLogger$$ExternalSyntheticOutline0.m("onOSThemeChanged default aodThemeType = ", integer, ", isUsingThirdPartyOneshot = ", "OplusLockScreenWallpaper-->", zIsThirdThemeWithSmoothTransition));
        }
        if (integer != 0) {
            if (zIsThirdThemeWithSmoothTransition) {
                int aodType = AodSettingsValueProxy.getAodType(oplusLockScreenWallpaperController.context);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    KeyguardService$$ExternalSyntheticOutline0.m(aodType, "onOSThemeChanged using ThirdParty oneshot aodType：", "OplusLockScreenWallpaper-->", "SystemUi--Keyguard");
                }
                if (aodType == 2) {
                    AodSettingsValueProxy.setAodType(2, oplusLockScreenWallpaperController.context);
                } else {
                    AodSettingsValueProxy.setAodType(1, oplusLockScreenWallpaperController.context);
                }
            } else {
                AodSettingsValueProxy.setAodType(0, oplusLockScreenWallpaperController.context);
            }
        }
        PersonalityDataProvider.Companion.clearOplusLockscreenWallpaperPreviewFile(oplusLockScreenWallpaperController.context, currentUser);
        oplusLockScreenWallpaperController.refreshLockScreenWallpaperColor("preview_clear");
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSimStateChanged(int i, int i2, int i3) {
        BaseWallpaperHelper baseWallpaperHelper = this.this$0.mWallpaperHelper;
        if (baseWallpaperHelper != null) {
            baseWallpaperHelper.onSimStateChange(i3);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSuperPowerSaveChanged(boolean z) {
        OplusLockScreenWallpaperController oplusLockScreenWallpaperController = this.this$0;
        oplusLockScreenWallpaperController.setSuperPowerSave(z);
        oplusLockScreenWallpaperController.wallpaperServiceInteract.onSuperPowerSaveChanged(z);
        oplusLockScreenWallpaperController.selectWallpaperHelper();
        LocalWallpaperHelper localWallpaperHelper = oplusLockScreenWallpaperController.mLocalWallpaperHelper;
        if (localWallpaperHelper == null || !(oplusLockScreenWallpaperController.mWallpaperHelper instanceof LocalWallpaperHelper)) {
            return;
        }
        localWallpaperHelper.updateAndSetWallpaper();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        OplusLockScreenWallpaperController oplusLockScreenWallpaperController = this.this$0;
        OplusLockScreenWallpaperController.Companion companion = OplusLockScreenWallpaperController.Companion;
        oplusLockScreenWallpaperController.selectWallpaperHelper();
        LocalWallpaperHelper localWallpaperHelper = oplusLockScreenWallpaperController.mLocalWallpaperHelper;
        if (localWallpaperHelper != null && (oplusLockScreenWallpaperController.mWallpaperHelper instanceof LocalWallpaperHelper)) {
            localWallpaperHelper.updateAndSetWallpaper();
        }
        PictorialWallpaperHelper pictorialWallpaperHelper = oplusLockScreenWallpaperController.mPictorialWallpaperHelper;
        if (pictorialWallpaperHelper != null && (oplusLockScreenWallpaperController.mWallpaperHelper instanceof PictorialWallpaperHelper)) {
            pictorialWallpaperHelper.show();
        }
        oplusLockScreenWallpaperController.mIsDarkWallPaperSettingsEnable = MultiUserContentHelper.Companion.getSecureIntValue(oplusLockScreenWallpaperController.context, "oplus_customize_settings_dark_wallpaper", 0) == 1;
        ObserverDispatcher.getInstance().registerObserver(Settings.Secure.getUriFor("oplus_customize_settings_dark_wallpaper"), oplusLockScreenWallpaperController.mDarkWallPaperSettingsChangeObserver);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        ObserverDispatcher.getInstance().unregisterObserver(this.this$0.mDarkWallPaperSettingsChangeObserver);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserUnlocked() {
        OplusLockScreenWallpaperController oplusLockScreenWallpaperController = this.this$0;
        SystemUIThreadUtil.removeCallbacksInUiThread(oplusLockScreenWallpaperController.mRefreshHelperRunnable);
        if (OplusLockScreenWallpaperController.access$isNeedDelayUnlock(oplusLockScreenWallpaperController)) {
            SystemUIThreadUtil.runOnUiThreadDelay(oplusLockScreenWallpaperController.mRefreshHelperRunnable, 2000L);
        } else {
            oplusLockScreenWallpaperController.selectWallpaperHelper();
        }
        BaseWallpaperHelper unused = oplusLockScreenWallpaperController.mWallpaperHelper;
    }
}
