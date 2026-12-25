package com.oplus.systemui.keyguard.clockstyle;

import android.content.res.Resources;
import android.provider.Settings;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewControllerEx;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl;
import com.oplus.systemui.keyguard.data.personalise.observer.AssociatedSignalHub;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimState;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController$mRefreshHelperRunnable$1;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainer;
import com.oplus.systemui.util.SettingsStyleDataUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.TimeZone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardStyleClockControllerImpl$keyguardUpdateMonitorCB$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardOccludeChange(boolean z, boolean z2) {
        if (z) {
            this.this$0.clearFaceBouncerClockFade("occluded");
            ((NotificationPanelViewControllerEx) this.this$0.notificationPanelViewControllerEx.get()).resetOneshotHandleState("onKeyguardOccludeChange");
        }
        if (z2) {
            return;
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onKeyguardOccludeChange occluded=", "KeyguardStyleClockController", z);
        this.this$0.isKeyguardOccluded = z;
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        KeyguardStyleClockControllerImpl.setKeyguardStyleClockVisibility$default(keyguardStyleClockControllerImpl, ((StatusBarStateControllerImpl) keyguardStyleClockControllerImpl.statusBarStateControllerImpl.get()).getState(), ((KeyguardStateControllerImpl) ((KeyguardStateController) this.this$0.keyguardStateController.get())).mKeyguardFadingAway, OplusLockIconView$$ExternalSyntheticOutline0.m("onKeyguardOccludeChange(", ")", z), 8);
        if (z || ((StatusBarStateControllerImpl) this.this$0.statusBarStateControllerImpl.get()).getState() != 1 || ((Number) ((ShadeInteractor) this.this$0.shadeInteractor.get()).getQsExpansion().getValue()).floatValue() > 0.0f) {
            return;
        }
        ((OplusPanelKeyguardAnimControllerImpl) this.this$0.oplusPanelKeyguardAnimControllerImpl.get()).restoreClockAnimAlpha("onKeyguardOccludeChange(false)");
        if (((KeyguardStateControllerImpl) ((KeyguardStateController) this.this$0.keyguardStateController.get())).mPrimaryBouncerShowing || ((Number) ((OplusLockscreenShadeTransitionControllerEx) this.this$0.lockscreenShadeTransitionControllerEx.get()).getLockscreenAnimFraction().getValue()).floatValue() < 1.0f) {
            return;
        }
        this.this$0.setKeyguardStyleClockAlpha("onKeyguardOccludeChange(false)", 1.0f);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) throws Resources.NotFoundException {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        if (z) {
            keyguardStyleClockControllerImpl.clockPlugin.setTime(System.currentTimeMillis());
            keyguardStyleClockControllerImpl.setFpStateInCapsule((ILockScreenExtStateController.ExtStateEvent) keyguardStyleClockControllerImpl.lockScreenNotificationExtStateManager.getExtStateEvent().getValue(), ((Number) ((NotificationCapsuleContainer) keyguardStyleClockControllerImpl.capsuleContainer.get()).getPreChildCountFlow().getValue()).intValue());
        } else if (!((OneShotAnimState) keyguardStyleClockControllerImpl.oneShotAnimStateLazy.get()).isInOneShotAnimScene()) {
            keyguardStyleClockControllerImpl.oneShotWallpaperLayerCapture.stopCapture("KeyguardInvisibleInNormalScene");
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isTablet() && (keyguardStyleClockControllerImpl.needRefreshTabletClockConfigChange || keyguardStyleClockControllerImpl.needRefreshTabletDepthSceneChange)) {
            keyguardStyleClockControllerImpl.applyClockConfigChange();
        }
        if (keyguardStyleClockControllerImpl.needRefreshClockExpectedHeight) {
            keyguardStyleClockControllerImpl.suppressClockExpectedState = 0;
            KeyguardStyleClockControllerImpl.sendExpectedClockHeight$default(keyguardStyleClockControllerImpl, false, 4, 1);
            keyguardStyleClockControllerImpl.needRefreshClockExpectedHeight = false;
        }
        keyguardStyleClockControllerImpl.wallpaperDeliveryController.setLiveWallpaperBitmapFactoryObserver(z);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeChanged() {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        keyguardStyleClockControllerImpl.updateSystemClockTime(System.currentTimeMillis());
        if (((KeyguardUpdateMonitor) keyguardStyleClockControllerImpl.keyguardUpdateMonitor.get()).isKeyguardVisible$1()) {
            keyguardStyleClockControllerImpl.clockPlugin.setTime(System.currentTimeMillis());
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeFormatChanged() {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        keyguardStyleClockControllerImpl.updateSystemClockTime(System.currentTimeMillis());
        keyguardStyleClockControllerImpl.clockPlugin.setTime(System.currentTimeMillis());
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeZoneChanged(TimeZone timeZone) {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        keyguardStyleClockControllerImpl.updateSystemClockTime(System.currentTimeMillis());
        keyguardStyleClockControllerImpl.clockPlugin.setTime(System.currentTimeMillis());
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->onUserSwitchComplete");
        }
        keyguardStyleClockControllerImpl.clockSizeChangeWrapper.setClockSize((OplusKeyguardClockViewModel.ClockSizeState) keyguardStyleClockControllerImpl.keyguardClockViewModel.getClockSizeStateFlow().getValue(), true);
        SettingsStyleDataUtil.migrateSettingsDataToFile(keyguardStyleClockControllerImpl.context, keyguardStyleClockControllerImpl.userFileManagerImpl);
        ObserverDispatcher.getInstance().registerObserver(Settings.Secure.getUriFor("oplus_customize_settings_dark_wallpaper"), keyguardStyleClockControllerImpl.darkWallpaperObserver);
        keyguardStyleClockControllerImpl.lastUserId = i;
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        keyguardStyleClockControllerImpl.clearFaceBouncerClockFade("userSwitch");
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->onUserSwitching");
        }
        keyguardStyleClockControllerImpl.lastNotifiedPluginClockSize = null;
        keyguardStyleClockControllerImpl.clockSizeChangeWrapper.setClockSize((OplusKeyguardClockViewModel.ClockSizeState) keyguardStyleClockControllerImpl.keyguardClockViewModel.getClockSizeStateFlow().getValue(), true);
        AssociatedSignalHub associatedSignalHub = keyguardStyleClockControllerImpl.getAssociatedSignalHub();
        associatedSignalHub.recordStateSwitchState();
        associatedSignalHub.recordDataSwitchState();
        associatedSignalHub.recordDataSecondaryDislaySwitchState();
        OplusLockScreenWallpaperController oplusLockScreenWallpaperController = (OplusLockScreenWallpaperController) keyguardStyleClockControllerImpl.oplusLockScreenWallpaperController.get();
        oplusLockScreenWallpaperController.getClass();
        OplusLockScreenWallpaperController$mRefreshHelperRunnable$1 oplusLockScreenWallpaperController$mRefreshHelperRunnable$1 = new OplusLockScreenWallpaperController$mRefreshHelperRunnable$1(1);
        oplusLockScreenWallpaperController$mRefreshHelperRunnable$1.this$0 = oplusLockScreenWallpaperController;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnWorkThread(oplusLockScreenWallpaperController$mRefreshHelperRunnable$1);
        keyguardStyleClockControllerImpl.recordPersonalityData(keyguardStyleClockControllerImpl.getPersonalityDataWithDisplay());
        ObserverDispatcher.getInstance().unregisterObserver(keyguardStyleClockControllerImpl.darkWallpaperObserver);
        keyguardStyleClockControllerImpl.materialImageCache.clearCache();
        KeyguardFingerprintUtils.initFpIconInfoSettings(keyguardStyleClockControllerImpl.context);
        if (keyguardStyleClockControllerImpl.isPluginLoaded) {
            KeyguardStyleClockControllerImpl.access$reloadPluginOnMainThread(keyguardStyleClockControllerImpl);
        } else {
            keyguardStyleClockControllerImpl.keyguardPlugin.release();
            keyguardStyleClockControllerImpl.loadPluginOnMainThread();
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserUnlocked() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->onUserUnlocked");
        }
        KeyguardStyleClockControllerImpl.access$scheduleReapplyCurrentThemeAfterUnlock(this.this$0);
    }
}
