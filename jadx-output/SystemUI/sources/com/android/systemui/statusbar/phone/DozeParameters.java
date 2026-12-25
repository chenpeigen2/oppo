package com.android.systemui.statusbar.phone;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.hardware.display.AmbientDisplayConfiguration;
import android.net.Uri;
import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.MathUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.Dumpable;
import com.android.systemui.display.flags.DisplayComponentRepositoryFlag;
import com.android.systemui.doze.AlwaysOnDisplayPolicy;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.DozeInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.minmode.MinModeManager;
import com.android.systemui.minmode.MinModeManagerUtilsKt;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.unfold.FoldAodAnimationController;
import com.android.systemui.unfold.SysUIUnfoldComponent;
import com.android.systemui.util.settings.SecureSettings;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class DozeParameters implements TunerService.Tunable, com.android.systemui.plugins.statusbar.DozeParameters, Dumpable, ConfigurationController.ConfigurationListener, StatusBarStateController.StateListener, FoldAodAnimationController.FoldAodAnimationStatus {
    public final AlwaysOnDisplayPolicy mAlwaysOnPolicy;
    public final AmbientDisplayConfiguration mAmbientDisplayConfiguration;
    public final BatteryController mBatteryController;
    public boolean mControlScreenOffAnimation;
    public boolean mDozeAlwaysOn;
    public final DozeInteractor mDozeInteractor;
    public boolean mIsQuickPickupEnabled;
    final KeyguardUpdateMonitorCallback mKeyguardVisibilityCallback;
    public boolean mKeyguardVisible;
    public final Optional mMinModeManager;
    public final PowerManager mPowerManager;
    public final Resources mResources;
    public final ScreenOffAnimationController mScreenOffAnimationController;
    public final StatusBarStateController mStatusBarStateController;
    public final KeyguardTransitionInteractor mTransitionInteractor;
    public final UnlockedScreenOffAnimationController mUnlockedScreenOffAnimationController;
    public final UserTracker mUserTracker;
    public static final boolean FORCE_NO_BLANKING = SystemProperties.getBoolean("debug.force_no_blanking", false);
    public static final boolean FORCE_BLANKING = SystemProperties.getBoolean("debug.force_blanking", false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.DozeParameters$1, reason: invalid class name */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ DozeParameters this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            DozeParameters dozeParameters = this.this$0;
            dozeParameters.mKeyguardVisible = z;
            dozeParameters.updateControlScreenOff();
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onShadeExpandedChanged(boolean z) {
            this.this$0.updateControlScreenOff();
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserSwitchComplete(int i) {
            DozeParameters dozeParameters = this.this$0;
            dozeParameters.mIsQuickPickupEnabled = dozeParameters.mAmbientDisplayConfiguration.quickPickupSensorEnabled(dozeParameters.mUserTracker.getUserId());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.DozeParameters$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements BatteryController.BatteryStateChangeCallback {
        public /* synthetic */ DozeParameters this$0;

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onPowerSaveChanged(boolean z) {
            DozeParameters dozeParameters = this.this$0;
            boolean z2 = DozeParameters.FORCE_NO_BLANKING;
            dozeParameters.mScreenOffAnimationController.onAlwaysOnChanged(dozeParameters.getAlwaysOn());
            dozeParameters.mDozeInteractor.setAodAvailable(dozeParameters.getAlwaysOn());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class SettingsObserver extends ContentObserver {
        public final Uri mAlwaysOnEnabled;
        public final Handler mHandler;
        public final Uri mPickupGesture;
        public final Uri mQuickPickupGesture;
        public final SecureSettings mSecureSettings;

        public SettingsObserver(Handler handler, SecureSettings secureSettings) {
            super(handler);
            this.mQuickPickupGesture = Settings.Secure.getUriFor("doze_quick_pickup_gesture");
            this.mPickupGesture = Settings.Secure.getUriFor("doze_pulse_on_pick_up");
            this.mAlwaysOnEnabled = Settings.Secure.getUriFor("doze_always_on");
            this.mHandler = handler;
            this.mSecureSettings = secureSettings;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            update(uri);
        }

        public final void update(Uri uri) {
            if (uri == null || this.mQuickPickupGesture.equals(uri) || this.mPickupGesture.equals(uri) || this.mAlwaysOnEnabled.equals(uri)) {
                DozeParameters dozeParameters = DozeParameters.this;
                dozeParameters.mIsQuickPickupEnabled = dozeParameters.mAmbientDisplayConfiguration.quickPickupSensorEnabled(dozeParameters.mUserTracker.getUserId());
            }
        }
    }

    public DozeParameters(Context context, Handler handler, Executor executor, Resources resources, AmbientDisplayConfiguration ambientDisplayConfiguration, AlwaysOnDisplayPolicy alwaysOnDisplayPolicy, PowerManager powerManager, BatteryController batteryController, TunerService tunerService, DumpManager dumpManager, ScreenOffAnimationController screenOffAnimationController, Optional<SysUIUnfoldComponent> optional, UnlockedScreenOffAnimationController unlockedScreenOffAnimationController, KeyguardUpdateMonitor keyguardUpdateMonitor, ConfigurationController configurationController, StatusBarStateController statusBarStateController, UserTracker userTracker, DozeInteractor dozeInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, SecureSettings secureSettings, Optional<MinModeManager> optional2) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardVisibilityCallback = anonymousClass1;
        this.mResources = resources;
        this.mAmbientDisplayConfiguration = ambientDisplayConfiguration;
        this.mAlwaysOnPolicy = alwaysOnDisplayPolicy;
        this.mBatteryController = batteryController;
        dumpManager.registerDumpable("DozeParameters", this);
        boolean displayNeedsBlanking = getDisplayNeedsBlanking();
        this.mControlScreenOffAnimation = !displayNeedsBlanking;
        this.mPowerManager = powerManager;
        powerManager.setDozeAfterScreenOff(displayNeedsBlanking);
        this.mScreenOffAnimationController = screenOffAnimationController;
        this.mUnlockedScreenOffAnimationController = unlockedScreenOffAnimationController;
        this.mStatusBarStateController = statusBarStateController;
        this.mUserTracker = userTracker;
        this.mDozeInteractor = dozeInteractor;
        this.mTransitionInteractor = keyguardTransitionInteractor;
        this.mMinModeManager = optional2;
        DisplayComponentRepositoryFlag.INSTANCE.getClass();
        DozeParameters$$ExternalSyntheticLambda0 dozeParameters$$ExternalSyntheticLambda0 = new DozeParameters$$ExternalSyntheticLambda0();
        dozeParameters$$ExternalSyntheticLambda0.f$0 = this;
        dozeParameters$$ExternalSyntheticLambda0.f$1 = keyguardUpdateMonitor;
        VarHandle.storeStoreFence();
        executor.execute(dozeParameters$$ExternalSyntheticLambda0);
        tunerService.addTunable(this, "doze_always_on", "accessibility_display_inversion_enabled");
        configurationController.addCallback(this);
        statusBarStateController.addCallback(this);
        FoldAodAnimationController foldAodAnimationController = (FoldAodAnimationController) optional.map(new DozeParameters$$ExternalSyntheticLambda1()).orElse(null);
        if (foldAodAnimationController != null) {
            foldAodAnimationController.addCallback((FoldAodAnimationController.FoldAodAnimationStatus) this);
        }
        SettingsObserver settingsObserver = new SettingsObserver(handler, secureSettings);
        settingsObserver.mSecureSettings.registerContentObserverForUserAsync(settingsObserver.mQuickPickupGesture, settingsObserver, -1);
        settingsObserver.mSecureSettings.registerContentObserverForUserAsync(settingsObserver.mPickupGesture, settingsObserver, -1);
        SecureSettings secureSettings2 = settingsObserver.mSecureSettings;
        Uri uri = settingsObserver.mAlwaysOnEnabled;
        DozeParameters$SettingsObserver$$ExternalSyntheticLambda0 dozeParameters$SettingsObserver$$ExternalSyntheticLambda0 = new DozeParameters$SettingsObserver$$ExternalSyntheticLambda0(0);
        dozeParameters$SettingsObserver$$ExternalSyntheticLambda0.f$0 = settingsObserver;
        VarHandle.storeStoreFence();
        secureSettings2.registerContentObserverForUserAsync(uri, settingsObserver, -1, dozeParameters$SettingsObserver$$ExternalSyntheticLambda0);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        ((BatteryControllerImpl) batteryController).addCallback(anonymousClass2);
    }

    public final boolean canControlUnlockedScreenOff() {
        return getAlwaysOn() && !getDisplayNeedsBlanking();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.print("getAlwaysOn(): ");
        printWriter.println(getAlwaysOn());
        printWriter.print("getDisplayStateSupported(): ");
        printWriter.println(getDisplayStateSupported());
        printWriter.print("getPulseDuration(): ");
        printWriter.println(getPulseDuration());
        printWriter.print("getPulseInDuration(): ");
        printWriter.println(getPulseInDuration());
        printWriter.print("getPulseInVisibleDuration(): ");
        printWriter.println(getPulseVisibleDuration());
        printWriter.print("getPulseOutDuration(): ");
        printWriter.println(getPulseOutDuration());
        printWriter.print("getPulseOnSigMotion(): ");
        printWriter.println(getPulseOnSigMotion());
        printWriter.print("getVibrateOnSigMotion(): ");
        printWriter.println(getVibrateOnSigMotion());
        printWriter.print("getVibrateOnPickup(): ");
        printWriter.println(getVibrateOnPickup());
        printWriter.print("getProxCheckBeforePulse(): ");
        printWriter.println(getProxCheckBeforePulse());
        printWriter.print("getPickupVibrationThreshold(): ");
        printWriter.println(getPickupVibrationThreshold());
        printWriter.print("getSelectivelyRegisterSensorsUsingProx(): ");
        printWriter.println(getSelectivelyRegisterSensorsUsingProx());
        printWriter.print("isQuickPickupEnabled(): ");
        printWriter.println(this.mIsQuickPickupEnabled);
        printWriter.print("isMinModeActive(): ");
        printWriter.println(isMinModeActive());
    }

    public boolean getAlwaysOn() {
        return (this.mDozeAlwaysOn && !((BatteryControllerImpl) this.mBatteryController).mAodPowerSave) || isMinModeActive();
    }

    public boolean getDisplayNeedsBlanking() {
        if (FORCE_BLANKING) {
            return true;
        }
        return !FORCE_NO_BLANKING && this.mResources.getBoolean(R.bool.config_duplicate_port_omadm_wappush);
    }

    public boolean getDisplayStateSupported() {
        return SystemProperties.getBoolean("doze.display.supported", this.mResources.getBoolean(com.android.systemui.R.bool.doze_display_state_supported));
    }

    public boolean getDozeSuspendDisplayStateSupported() {
        return this.mResources.getBoolean(com.android.systemui.R.bool.doze_suspend_display_state_supported);
    }

    public final int getInt(String str, int i) {
        return MathUtils.constrain(SystemProperties.getInt(str, this.mResources.getInteger(i)), 0, 60000);
    }

    public int getPickupVibrationThreshold() {
        return getInt("doze.pickup.vibration.threshold", com.android.systemui.R.integer.doze_pickup_vibration_threshold);
    }

    public boolean getProxCheckBeforePulse() {
        return SystemProperties.getBoolean("doze.pulse.proxcheck", this.mResources.getBoolean(com.android.systemui.R.bool.doze_proximity_check_before_pulse));
    }

    public int getPulseDuration() {
        return getPulseOutDuration() + getPulseVisibleDuration() + getPulseInDuration();
    }

    public int getPulseInDuration() {
        return getInt("doze.pulse.duration.in", com.android.systemui.R.integer.doze_pulse_duration_in);
    }

    public boolean getPulseOnSigMotion() {
        return SystemProperties.getBoolean("doze.pulse.sigmotion", this.mResources.getBoolean(com.android.systemui.R.bool.doze_pulse_on_significant_motion));
    }

    public int getPulseOutDuration() {
        return getInt("doze.pulse.duration.out", com.android.systemui.R.integer.doze_pulse_duration_out);
    }

    public int getPulseVisibleDuration() {
        return getInt("doze.pulse.duration.visible", com.android.systemui.R.integer.doze_pulse_duration_visible);
    }

    public int getPulseVisibleDurationExtended() {
        return getPulseVisibleDuration() * 2;
    }

    public int getQuickPickupAodDuration() {
        return getInt("doze.gesture.quickpickup.duration", com.android.systemui.R.integer.doze_quick_pickup_aod_duration);
    }

    public float getScreenBrightnessDoze() {
        return this.mResources.getInteger(R.integer.device_idle_idle_after_inactive_to_ms) / 255.0f;
    }

    public boolean getSelectivelyRegisterSensorsUsingProx() {
        return SystemProperties.getBoolean("doze.prox.selectively_register", this.mResources.getBoolean(com.android.systemui.R.bool.doze_selectively_register_prox));
    }

    public boolean getVibrateOnPickup() {
        return SystemProperties.getBoolean("doze.vibrate.pickup", false);
    }

    public boolean getVibrateOnSigMotion() {
        return SystemProperties.getBoolean("doze.vibrate.sigmotion", false);
    }

    public long getWallpaperAodDuration() {
        if (this.mControlScreenOffAnimation) {
            return 2500L;
        }
        return this.mAlwaysOnPolicy.wallpaperVisibilityDuration;
    }

    public long getWallpaperFadeOutDuration() {
        return this.mAlwaysOnPolicy.wallpaperFadeOutDuration;
    }

    public final boolean isMinModeActive() {
        return this.mMinModeManager.isPresent() && MinModeManagerUtilsKt.isMinModeAvailable((MinModeManager) this.mMinModeManager.get());
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        updateControlScreenOff();
    }

    @Override // com.android.systemui.unfold.FoldAodAnimationController.FoldAodAnimationStatus
    public final void onFoldToAodAnimationChanged() {
        updateControlScreenOff();
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStatePostChange() {
        updateControlScreenOff();
    }

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        this.mDozeAlwaysOn = this.mAmbientDisplayConfiguration.alwaysOnEnabled(this.mUserTracker.getUserId());
        if (str.equals("doze_always_on")) {
            updateControlScreenOff();
        }
        this.mScreenOffAnimationController.onAlwaysOnChanged(getAlwaysOn());
        this.mDozeInteractor.setAodAvailable(getAlwaysOn());
    }

    public void setControlScreenOffAnimation(boolean z) {
        if (this.mControlScreenOffAnimation == z) {
            return;
        }
        this.mControlScreenOffAnimation = z;
        this.mPowerManager.setDozeAfterScreenOff(!z);
    }

    @Override // com.android.systemui.plugins.statusbar.DozeParameters
    public final boolean shouldControlScreenOff() {
        return this.mControlScreenOffAnimation;
    }

    public final void updateControlScreenOff() {
        if (getDisplayNeedsBlanking()) {
            return;
        }
        setControlScreenOffAnimation(getAlwaysOn() && (this.mKeyguardVisible || this.mUnlockedScreenOffAnimationController.shouldPlayUnlockedScreenOffAnimation()));
    }
}
