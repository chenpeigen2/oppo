package com.android.systemui.statusbar.phone;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.service.quickaccesswallet.QuickAccessWalletClient;
import android.util.Log;
import android.util.Slog;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import com.android.app.animation.Interpolators;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.assist.AssistDisclosure;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.camera.CameraIntents;
import com.android.systemui.camera.domain.interactor.CameraNotifyWarmUpInteractor;
import com.android.systemui.charging.WirelessChargingAnimation;
import com.android.systemui.charging.WirelessChargingLayout;
import com.android.systemui.emergency.EmergencyGestureModule;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.QSHost;
import com.android.systemui.recents.ScreenPinningRequest;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.BaseShadeControllerImpl;
import com.android.systemui.shade.CameraLauncher;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.QuickSettingsController;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.ShadeHeaderController;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shared.recents.utilities.Utilities;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.RemoteInputQuickSettingsDisabler;
import com.android.systemui.surfaceeffects.core.ripple.RippleShader;
import com.android.systemui.surfaceeffects.view.ripple.RippleView;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.MessageRouter;
import com.android.systemui.util.concurrency.MessageRouterImpl;
import com.android.systemui.util.concurrency.MessageRouterImpl$$ExternalSyntheticLambda1;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import com.android.systemui.wallet.controller.QuickAccessWalletController;
import com.android.systemui.wallet.controller.QuickAccessWalletController$$ExternalSyntheticLambda3;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import com.oplus.transition.OplusAnimationController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class CentralSurfacesCommandQueueCallbacks implements CommandQueue.Callbacks {
    public static final VibrationAttributes HARDWARE_FEEDBACK_VIBRATION_ATTRIBUTES = VibrationAttributes.createForUsage(50);
    public final ActivityStarter mActivityStarter;
    public final AssistManager mAssistManager;
    public final VibrationEffect mCameraLaunchGestureVibrationEffect;
    public final Lazy mCameraLauncherLazy;
    public final CameraNotifyWarmUpInteractor mCameraNotifyWarmUpInteractor;
    public final CentralSurfaces mCentralSurfaces;
    public final CommandQueue mCommandQueue;
    public final Context mContext;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public int mDisabled1;
    public int mDisabled2;
    public final int mDisplayId;
    public final DozeServiceHost mDozeServiceHost;
    public final EmergencyGestureModule.EmergencyGestureIntentFactory mEmergencyGestureIntentFactory;
    public final HeadsUpManager mHeadsUpManager;
    public final KeyguardInteractor mKeyguardInteractor;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final MetricsLogger mMetricsLogger;
    public final NotificationStackScrollLayoutController mNotificationStackScrollLayoutController;
    public final PanelExpansionInteractor mPanelExpansionInteractor;
    public final PowerManager mPowerManager;
    public final QSHost mQSHost;
    public final QuickSettingsController mQsController;
    public final RemoteInputQuickSettingsDisabler mRemoteInputQuickSettingsDisabler;
    public final ScreenPinningRequest mScreenPinningRequest;
    public final ShadeController mShadeController;
    public final ShadeHeaderController mShadeHeaderController;
    public final Lazy mShadeInteractorLazy;
    public final StatusBarHideIconsForBouncerManager mStatusBarHideIconsForBouncerManager;
    public final StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public final UserTracker mUserTracker;
    public final boolean mVibrateOnOpening;
    public final Optional mVibratorOptional;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final QuickAccessWalletController mWalletController;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class PowerButtonLaunchGestureTarget {
        public static final /* synthetic */ PowerButtonLaunchGestureTarget[] $VALUES;
        public static final PowerButtonLaunchGestureTarget LAUNCH_CAMERA_ON_GESTURE;
        public static final PowerButtonLaunchGestureTarget LAUNCH_WALLET_ON_GESTURE;

        static {
            PowerButtonLaunchGestureTarget powerButtonLaunchGestureTarget = new PowerButtonLaunchGestureTarget("LAUNCH_CAMERA_ON_GESTURE", 0);
            LAUNCH_CAMERA_ON_GESTURE = powerButtonLaunchGestureTarget;
            PowerButtonLaunchGestureTarget powerButtonLaunchGestureTarget2 = new PowerButtonLaunchGestureTarget("LAUNCH_WALLET_ON_GESTURE", 1);
            LAUNCH_WALLET_ON_GESTURE = powerButtonLaunchGestureTarget2;
            $VALUES = new PowerButtonLaunchGestureTarget[]{powerButtonLaunchGestureTarget, powerButtonLaunchGestureTarget2};
        }

        public static PowerButtonLaunchGestureTarget valueOf(String str) {
            return (PowerButtonLaunchGestureTarget) Enum.valueOf(PowerButtonLaunchGestureTarget.class, str);
        }

        public static PowerButtonLaunchGestureTarget[] values() {
            return (PowerButtonLaunchGestureTarget[]) $VALUES.clone();
        }
    }

    public CentralSurfacesCommandQueueCallbacks(CentralSurfaces centralSurfaces, QuickSettingsController quickSettingsController, Context context, Resources resources, ScreenPinningRequest screenPinningRequest, ShadeController shadeController, CommandQueue commandQueue, PanelExpansionInteractor panelExpansionInteractor, Lazy lazy, ShadeHeaderController shadeHeaderController, RemoteInputQuickSettingsDisabler remoteInputQuickSettingsDisabler, MetricsLogger metricsLogger, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardStateController keyguardStateController, HeadsUpManager headsUpManager, WakefulnessLifecycle wakefulnessLifecycle, DeviceProvisionedController deviceProvisionedController, StatusBarKeyguardViewManager statusBarKeyguardViewManager, AssistManager assistManager, DozeServiceHost dozeServiceHost, NotificationStackScrollLayoutController notificationStackScrollLayoutController, StatusBarHideIconsForBouncerManager statusBarHideIconsForBouncerManager, PowerManager powerManager, CameraNotifyWarmUpInteractor cameraNotifyWarmUpInteractor, Optional<Vibrator> optional, int i, Lazy lazy2, UserTracker userTracker, QSHost qSHost, ActivityStarter activityStarter, KeyguardInteractor keyguardInteractor, EmergencyGestureModule.EmergencyGestureIntentFactory emergencyGestureIntentFactory, QuickAccessWalletController quickAccessWalletController) throws Resources.NotFoundException {
        VibrationEffect vibrationEffectCreateWaveform;
        this.mCentralSurfaces = centralSurfaces;
        this.mQsController = quickSettingsController;
        this.mContext = context;
        this.mScreenPinningRequest = screenPinningRequest;
        this.mShadeController = shadeController;
        this.mCommandQueue = commandQueue;
        this.mPanelExpansionInteractor = panelExpansionInteractor;
        this.mShadeInteractorLazy = lazy;
        this.mShadeHeaderController = shadeHeaderController;
        this.mRemoteInputQuickSettingsDisabler = remoteInputQuickSettingsDisabler;
        this.mMetricsLogger = metricsLogger;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mKeyguardStateController = keyguardStateController;
        this.mHeadsUpManager = headsUpManager;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.mAssistManager = assistManager;
        this.mDozeServiceHost = dozeServiceHost;
        this.mNotificationStackScrollLayoutController = notificationStackScrollLayoutController;
        this.mStatusBarHideIconsForBouncerManager = statusBarHideIconsForBouncerManager;
        this.mPowerManager = powerManager;
        this.mCameraNotifyWarmUpInteractor = cameraNotifyWarmUpInteractor;
        this.mVibratorOptional = optional;
        this.mDisplayId = i;
        this.mCameraLauncherLazy = lazy2;
        this.mUserTracker = userTracker;
        this.mQSHost = qSHost;
        this.mKeyguardInteractor = keyguardInteractor;
        this.mVibrateOnOpening = resources.getBoolean(R.bool.config_vibrateOnIconAnimation);
        if (optional.isPresent() && optional.get().areAllPrimitivesSupported(4, 1)) {
            vibrationEffectCreateWaveform = VibrationEffect.startComposition().addPrimitive(4).addPrimitive(1, 1.0f, 50).compose();
        } else if (optional.isPresent() && optional.get().hasAmplitudeControl()) {
            vibrationEffectCreateWaveform = VibrationEffect.createWaveform(CentralSurfaces.CAMERA_LAUNCH_GESTURE_VIBRATION_TIMINGS, CentralSurfaces.CAMERA_LAUNCH_GESTURE_VIBRATION_AMPLITUDES, -1);
        } else {
            int[] intArray = resources.getIntArray(R.array.config_cameraLaunchGestureVibePattern);
            long[] jArr = new long[intArray.length];
            for (int i2 = 0; i2 < intArray.length; i2++) {
                jArr[i2] = intArray[i2];
            }
            vibrationEffectCreateWaveform = VibrationEffect.createWaveform(jArr, -1);
        }
        this.mCameraLaunchGestureVibrationEffect = vibrationEffectCreateWaveform;
        this.mActivityStarter = activityStarter;
        this.mEmergencyGestureIntentFactory = emergencyGestureIntentFactory;
        this.mWalletController = quickAccessWalletController;
    }

    private void setLaunchAppOnFinishedGoingToSleep(PowerButtonLaunchGestureTarget powerButtonLaunchGestureTarget) {
        int iOrdinal = powerButtonLaunchGestureTarget.ordinal();
        CentralSurfaces centralSurfaces = this.mCentralSurfaces;
        if (iOrdinal == 0) {
            Slog.d("CentralSurfaces", "setLaunchCameraOnFinishedGoingToSleep");
            centralSurfaces.setLaunchCameraOnFinishedGoingToSleep(true);
        } else {
            if (iOrdinal != 1) {
                return;
            }
            Slog.d("CentralSurfaces", "setLaunchWalletOnFinishedGoingToSleep");
            centralSurfaces.setLaunchWalletOnFinishedGoingToSleep(true);
        }
    }

    private void setLaunchAppOnFinishedWaking(PowerButtonLaunchGestureTarget powerButtonLaunchGestureTarget) {
        int iOrdinal = powerButtonLaunchGestureTarget.ordinal();
        CentralSurfaces centralSurfaces = this.mCentralSurfaces;
        if (iOrdinal == 0) {
            centralSurfaces.setLaunchCameraOnFinishedWaking(true);
        } else {
            if (iOrdinal != 1) {
                return;
            }
            centralSurfaces.setLaunchWalletOnFinishedWaking(true);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void addQsTileToFrontOrEnd(ComponentName componentName, boolean z) {
        this.mQSHost.addTile(componentName, z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void animateCollapsePanels(int i, boolean z) {
        this.mShadeController.animateCollapseShade(1.0f, i, z, false);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void animateExpandNotificationsPanel() {
        ((BaseShadeControllerImpl) this.mShadeController).animateExpandShade();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void animateExpandSettingsPanel(String str) {
        ((BaseShadeControllerImpl) this.mShadeController).animateExpandQs();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionCancelled(int i) {
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionFinished(int i) {
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void clickTile(ComponentName componentName) {
        OplusSeparateNotificationAndQSEx separateNotificationAndQS = this.mCentralSurfaces.getSeparateNotificationAndQS();
        if (separateNotificationAndQS != null && separateNotificationAndQS.enableSeparateNotificationAndQS()) {
            separateNotificationAndQS.clickTile(componentName);
        } else if (componentName != null) {
            this.mQSHost.clickTile(componentName);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void disable(int i, int i2, int i3, boolean z) {
        if (i != this.mDisplayId) {
            return;
        }
        int i4 = this.mDisabled1 ^ i2;
        this.mDisabled1 = i2;
        int iAdjustDisableFlags = this.mRemoteInputQuickSettingsDisabler.adjustDisableFlags(i3);
        int i5 = this.mDisabled2 ^ iAdjustDisableFlags;
        this.mDisabled2 = iAdjustDisableFlags;
        int i6 = i4 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        ShadeController shadeController = this.mShadeController;
        if (i6 != 0 && (65536 & i2) != 0) {
            shadeController.animateCollapseShade(0);
        }
        if ((i4 & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0 && (i2 & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0) {
            this.mHeadsUpManager.releaseAllImmediately("CentralSurfacesCommandQueueCallbacks");
        }
        if ((i5 & 4) != 0 && (iAdjustDisableFlags & 4) != 0) {
            shadeController.animateCollapseShade(0);
        }
        ShadeHeaderController shadeHeaderController = this.mShadeHeaderController;
        shadeHeaderController.getClass();
        boolean z2 = (iAdjustDisableFlags & 1) != 0;
        if (z2 == shadeHeaderController.qsDisabled) {
            return;
        }
        shadeHeaderController.qsDisabled = z2;
        shadeHeaderController.updateVisibility$8();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void dismissKeyboardShortcutsMenu() {
        MessageRouter messageRouter = ((CentralSurfacesImpl) this.mCentralSurfaces).mMessageRouter;
        ((MessageRouterImpl) messageRouter).cancelMessages(1027);
        messageRouter.getClass();
        ((MessageRouterImpl) messageRouter).sendMessageDelayed(1027, 0L);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void handleSystemKey(KeyEvent keyEvent) {
        if (this.mCommandQueue.panelsEnabled() && this.mKeyguardUpdateMonitor.mDeviceInteractive) {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
            if ((!keyguardStateControllerImpl.mShowing || keyguardStateControllerImpl.mOccluded) && ((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).isCurrentUserSetup()) {
                int keyCode = keyEvent.getKeyCode();
                ShadeController shadeController = this.mShadeController;
                if (280 == keyCode) {
                    this.mMetricsLogger.action(493);
                    shadeController.animateCollapseShade(0);
                    return;
                }
                if (281 == keyEvent.getKeyCode()) {
                    this.mMetricsLogger.action(494);
                    if (!this.mPanelExpansionInteractor.isFullyCollapsed()) {
                        if (this.mQsController.getExpanded() || shadeController.isExpandingOrCollapsing()) {
                            return;
                        }
                        ((BaseShadeControllerImpl) shadeController).animateExpandQs();
                        this.mMetricsLogger.count("panel_open_qs", 1);
                        return;
                    }
                    if (this.mVibrateOnOpening) {
                        vibrateOnNavigationKeyDown();
                    }
                    ((BaseShadeControllerImpl) shadeController).animateExpandShade();
                    this.mNotificationStackScrollLayoutController.setWillExpand(true);
                    this.mHeadsUpManager.unpinAll(true, "CentralSurfaces");
                    this.mMetricsLogger.count("panel_open", 1);
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onCameraLaunchGestureDetected(int i) {
        onPowerButtonLaunchGestureTriggered(PowerButtonLaunchGestureTarget.LAUNCH_CAMERA_ON_GESTURE, i);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onEmergencyActionLaunchGestureDetected() {
        Intent intentInvoke = ((EmergencyGestureModule.AnonymousClass1) this.mEmergencyGestureIntentFactory).invoke("com.android.systemui.action.LAUNCH_EMERGENCY");
        if (intentInvoke == null) {
            Log.wtf("CentralSurfaces", "Couldn't find an app to process the emergency intent.");
            return;
        }
        WakefulnessLifecycle wakefulnessLifecycle = this.mWakefulnessLifecycle;
        int wakefulness = wakefulnessLifecycle.getWakefulness();
        CentralSurfaces centralSurfaces = this.mCentralSurfaces;
        if (wakefulness == 3) {
            centralSurfaces.setLaunchEmergencyActionOnFinishedGoingToSleep(true);
            return;
        }
        CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) centralSurfaces;
        if (!centralSurfacesImpl.mDeviceInteractive) {
            this.mPowerManager.wakeUp(SystemClock.uptimeMillis(), 4, "com.android.systemui:EMERGENCY_GESTURE");
        }
        boolean z = ((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing;
        UserTracker userTracker = this.mUserTracker;
        if (!z) {
            this.mActivityStarter.startActivityDismissingKeyguard(intentInvoke, false, true, true, null, 0, null, userTracker.getUserHandle());
            return;
        }
        if (!centralSurfacesImpl.mDeviceInteractive) {
            centralSurfacesImpl.mGestureWakeLock.acquire(6000L);
        }
        if (wakefulnessLifecycle.getWakefulness() != 2 && wakefulnessLifecycle.getWakefulness() != 1) {
            centralSurfaces.setLaunchEmergencyActionOnFinishedWaking(true);
            return;
        }
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.mStatusBarKeyguardViewManager;
        if (statusBarKeyguardViewManager.isBouncerShowing()) {
            statusBarKeyguardViewManager.reset(true);
        }
        this.mContext.startActivityAsUser(intentInvoke, userTracker.getUserHandle());
    }

    public final void onPowerButtonLaunchGestureTriggered(PowerButtonLaunchGestureTarget powerButtonLaunchGestureTarget, int i) {
        CentralSurfaces centralSurfaces = this.mCentralSurfaces;
        PowerButtonLaunchGestureTarget powerButtonLaunchGestureTarget2 = PowerButtonLaunchGestureTarget.LAUNCH_CAMERA_ON_GESTURE;
        if (powerButtonLaunchGestureTarget == powerButtonLaunchGestureTarget2) {
            centralSurfaces.setLastCameraLaunchSource(i);
        }
        CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) centralSurfaces;
        if (centralSurfacesImpl.isGoingToSleep()) {
            setLaunchAppOnFinishedGoingToSleep(powerButtonLaunchGestureTarget);
            return;
        }
        Lazy lazy = this.mCameraLauncherLazy;
        CameraLauncher cameraLauncher = (CameraLauncher) lazy.get();
        PanelExpansionInteractor panelExpansionInteractor = this.mPanelExpansionInteractor;
        if (cameraLauncher.mCameraGestureHelper.canCameraGestureBeLaunched(panelExpansionInteractor.getBarState())) {
            if (powerButtonLaunchGestureTarget == powerButtonLaunchGestureTarget2) {
                this.mKeyguardInteractor.onCameraLaunchDetected(i, CameraIntents.isSecureCameraIntent(((CameraLauncher) lazy.get()).mCameraGestureHelper.getStartCameraIntent()));
            }
            if (!centralSurfacesImpl.mDeviceInteractive) {
                this.mPowerManager.wakeUp(SystemClock.uptimeMillis(), powerButtonLaunchGestureTarget == powerButtonLaunchGestureTarget2 ? 5 : 4, powerButtonLaunchGestureTarget == powerButtonLaunchGestureTarget2 ? "com.android.systemui:CAMERA_GESTURE" : "com.android.systemui:WALLET_GESTURE");
            }
            Optional optional = this.mVibratorOptional;
            CentralSurfacesCommandQueueCallbacks$$ExternalSyntheticLambda0 centralSurfacesCommandQueueCallbacks$$ExternalSyntheticLambda0 = new CentralSurfacesCommandQueueCallbacks$$ExternalSyntheticLambda0();
            centralSurfacesCommandQueueCallbacks$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            optional.ifPresent(centralSurfacesCommandQueueCallbacks$$ExternalSyntheticLambda0);
            if (powerButtonLaunchGestureTarget == powerButtonLaunchGestureTarget2 && i == 1) {
                KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
                keyguardUpdateMonitor.mSecureCameraLaunched = true;
                keyguardUpdateMonitor.updateFingerprintListeningState(2);
            }
            boolean z = ((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing;
            ActivityStarter activityStarter = this.mActivityStarter;
            QuickAccessWalletController quickAccessWalletController = this.mWalletController;
            if (!z) {
                int iOrdinal = powerButtonLaunchGestureTarget.ordinal();
                if (iOrdinal == 0) {
                    this.mCameraNotifyWarmUpInteractor.notifyCameraWarmUp();
                    Context context = this.mContext;
                    UserTracker userTracker = this.mUserTracker;
                    Intent insecureCameraIntent = CameraIntents.getInsecureCameraIntent(context, userTracker.getUserId());
                    insecureCameraIntent.putExtra(CameraIntents.EXTRA_LAUNCH_SOURCE, i);
                    this.mActivityStarter.startActivityDismissingKeyguard(insecureCameraIntent, false, true, true, null, 0, null, userTracker.getUserHandle());
                    return;
                }
                if (iOrdinal != 1) {
                    return;
                }
                QuickAccessWalletClient quickAccessWalletClient = quickAccessWalletController.mQuickAccessWalletClient;
                Executor executor = quickAccessWalletController.mExecutor;
                QuickAccessWalletController$$ExternalSyntheticLambda3 quickAccessWalletController$$ExternalSyntheticLambda3 = new QuickAccessWalletController$$ExternalSyntheticLambda3();
                quickAccessWalletController$$ExternalSyntheticLambda3.f$0 = quickAccessWalletController;
                quickAccessWalletController$$ExternalSyntheticLambda3.f$1 = activityStarter;
                VarHandle.storeStoreFence();
                quickAccessWalletClient.getGestureTargetActivityPendingIntent(executor, quickAccessWalletController$$ExternalSyntheticLambda3);
                return;
            }
            if (!centralSurfacesImpl.mDeviceInteractive) {
                centralSurfacesImpl.mGestureWakeLock.acquire(6000L);
            }
            WakefulnessLifecycle wakefulnessLifecycle = this.mWakefulnessLifecycle;
            if (wakefulnessLifecycle.getWakefulness() != 2 && wakefulnessLifecycle.getWakefulness() != 1) {
                setLaunchAppOnFinishedWaking(powerButtonLaunchGestureTarget);
                return;
            }
            StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.mStatusBarKeyguardViewManager;
            if (statusBarKeyguardViewManager.isBouncerShowing()) {
                statusBarKeyguardViewManager.reset(true);
            }
            ((MessageRouterImpl) centralSurfacesImpl.mMessageRouter).sendMessageDelayed(1003, 5000L);
            int iOrdinal2 = powerButtonLaunchGestureTarget.ordinal();
            if (iOrdinal2 == 0) {
                CameraLauncher cameraLauncher2 = (CameraLauncher) lazy.get();
                if (!panelExpansionInteractor.isFullyCollapsed()) {
                    cameraLauncher2.setLaunchingAffordance(true);
                }
                cameraLauncher2.mCameraGestureHelper.launchCamera(i);
            } else if (iOrdinal2 == 1) {
                QuickAccessWalletClient quickAccessWalletClient2 = quickAccessWalletController.mQuickAccessWalletClient;
                Executor executor2 = quickAccessWalletController.mExecutor;
                QuickAccessWalletController$$ExternalSyntheticLambda3 quickAccessWalletController$$ExternalSyntheticLambda32 = new QuickAccessWalletController$$ExternalSyntheticLambda3();
                quickAccessWalletController$$ExternalSyntheticLambda32.f$0 = quickAccessWalletController;
                quickAccessWalletController$$ExternalSyntheticLambda32.f$1 = activityStarter;
                VarHandle.storeStoreFence();
                quickAccessWalletClient2.getGestureTargetActivityPendingIntent(executor2, quickAccessWalletController$$ExternalSyntheticLambda32);
            }
            centralSurfaces.updateScrimController();
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onRecentsAnimationStateChanged(boolean z) {
        ((CentralSurfacesImpl) this.mCentralSurfaces).setInteracting(2, z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onWalletLaunchGestureDetected() {
        onPowerButtonLaunchGestureTriggered(PowerButtonLaunchGestureTarget.LAUNCH_WALLET_ON_GESTURE, -1);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void remQsTile(ComponentName componentName) {
        this.mQSHost.removeTileByUser(componentName);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        super.setBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public void setQsTiles(String[] strArr) {
        QSHost qSHost = this.mQSHost;
        qSHost.changeTilesByUser(qSHost.getSpecs(), Arrays.stream(strArr).toList());
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
        super.setSplitscreenFocus(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public void setTopAppHidesStatusBar(boolean z) {
        this.mStatusBarHideIconsForBouncerManager.setTopAppHidesStatusBarAndTriggerUpdate(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showAssistDisclosure() {
        AssistDisclosure assistDisclosure = this.mAssistManager.mAssistDisclosure;
        Handler handler = assistDisclosure.mHandler;
        AssistDisclosure.AnonymousClass1 anonymousClass1 = assistDisclosure.mShowRunnable;
        handler.removeCallbacks(anonymousClass1);
        handler.post(anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showScreenPinningRequest(int i) {
        if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing) {
            return;
        }
        this.mScreenPinningRequest.showPrompt(i, true);
    }

    /* JADX WARN: Type inference failed for: r1v19, types: [android.os.Handler, com.android.systemui.charging.WirelessChargingAnimation$WirelessChargingView$1] */
    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showWirelessChargingAnimation(int i) {
        CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) this.mCentralSurfaces;
        Context context = centralSurfacesImpl.mContext;
        CentralSurfacesImpl.AnonymousClass6 anonymousClass6 = new CentralSurfacesImpl.AnonymousClass6();
        anonymousClass6.this$0 = centralSurfacesImpl;
        VarHandle.storeStoreFence();
        RippleShader.RippleShape rippleShape = RippleShader.RippleShape.CIRCLE;
        UiEventLogger uiEventLogger = CentralSurfacesImpl.sUiEventLogger;
        WindowManager windowManager = centralSurfacesImpl.mWindowManager;
        WindowManagerProvider windowManagerProvider = centralSurfacesImpl.mWindowManagerProvider;
        final WirelessChargingAnimation.WirelessChargingView wirelessChargingView = new WirelessChargingAnimation.WirelessChargingView();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        wirelessChargingView.mParams = layoutParams;
        wirelessChargingView.mCallback = anonymousClass6;
        WirelessChargingLayout wirelessChargingLayout = new WirelessChargingLayout(context);
        FrameLayout.inflate(new ContextThemeWrapper(context, R.style.ChargingAnim_WallpaperBackground), R.layout.wireless_charging_layout, wirelessChargingLayout);
        TextView textView = (TextView) wirelessChargingLayout.findViewById(R.id.wireless_charging_percentage);
        if (i != -1) {
            textView.setText(NumberFormat.getPercentInstance().format(i / 100.0f));
            textView.setAlpha(0.0f);
        }
        long integer = context.getResources().getInteger(R.integer.wireless_charging_fade_offset);
        long integer2 = context.getResources().getInteger(R.integer.wireless_charging_fade_duration);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "textSize", context.getResources().getFloat(R.dimen.wireless_charging_anim_battery_level_text_size_start), context.getResources().getFloat(R.dimen.wireless_charging_anim_battery_level_text_size_end) * 1.0f);
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f));
        objectAnimatorOfFloat.setDuration(context.getResources().getInteger(R.integer.wireless_charging_battery_level_text_scale_animation_duration));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
        Interpolator interpolator = Interpolators.LINEAR;
        objectAnimatorOfFloat2.setInterpolator(interpolator);
        objectAnimatorOfFloat2.setDuration(context.getResources().getInteger(R.integer.wireless_charging_battery_level_text_opacity_duration));
        objectAnimatorOfFloat2.setStartDelay(context.getResources().getInteger(R.integer.wireless_charging_anim_opacity_offset));
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat3.setDuration(integer2);
        objectAnimatorOfFloat3.setInterpolator(interpolator);
        objectAnimatorOfFloat3.setStartDelay(integer);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        if (!Utilities.isLargeScreen(WindowManagerUtils.getWindowManager(context), context.getResources())) {
            ObjectAnimator objectAnimatorOfArgb = ObjectAnimator.ofArgb(wirelessChargingLayout, "backgroundColor", 0, 1275068416);
            objectAnimatorOfArgb.setDuration(300L);
            objectAnimatorOfArgb.setInterpolator(interpolator);
            ObjectAnimator objectAnimatorOfArgb2 = ObjectAnimator.ofArgb(wirelessChargingLayout, "backgroundColor", 1275068416, 0);
            objectAnimatorOfArgb2.setDuration(300L);
            objectAnimatorOfArgb2.setInterpolator(interpolator);
            objectAnimatorOfArgb2.setStartDelay(1200L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(objectAnimatorOfArgb, objectAnimatorOfArgb2);
            animatorSet2.start();
        }
        RippleView rippleView = (RippleView) wirelessChargingLayout.findViewById(R.id.wireless_charging_ripple);
        wirelessChargingLayout.mRippleView = rippleView;
        rippleView.setupShader(rippleShape);
        int defaultColor = Utils.getColorAttr(android.R.attr.colorAccent, wirelessChargingLayout.mRippleView.getContext()).getDefaultColor();
        RippleShader.RippleShape rippleShape2 = wirelessChargingLayout.mRippleView.getRippleShape();
        RippleShader.RippleShape rippleShape3 = RippleShader.RippleShape.ROUNDED_BOX;
        RippleView rippleView2 = wirelessChargingLayout.mRippleView;
        if (rippleShape2 == rippleShape3) {
            rippleView2.setDuration(3000L);
            wirelessChargingLayout.mRippleView.setSparkleStrength(0.22f);
            wirelessChargingLayout.mRippleView.getRippleShader().setColor(ColorUtils.setAlphaComponent(defaultColor, 102));
            RippleShader.FadeParams baseRingFadeParams = wirelessChargingLayout.mRippleView.getRippleShader().getBaseRingFadeParams();
            baseRingFadeParams.setFadeInStart(0.0f);
            baseRingFadeParams.setFadeInEnd(0.0f);
            baseRingFadeParams.setFadeOutStart(0.2f);
            baseRingFadeParams.setFadeOutEnd(0.47f);
            RippleShader.FadeParams sparkleRingFadeParams = wirelessChargingLayout.mRippleView.getRippleShader().getSparkleRingFadeParams();
            sparkleRingFadeParams.setFadeInStart(0.0f);
            sparkleRingFadeParams.setFadeInEnd(0.0f);
            sparkleRingFadeParams.setFadeOutStart(0.2f);
            sparkleRingFadeParams.setFadeOutEnd(1.0f);
            RippleShader.FadeParams centerFillFadeParams = wirelessChargingLayout.mRippleView.getRippleShader().getCenterFillFadeParams();
            centerFillFadeParams.setFadeInStart(0.0f);
            centerFillFadeParams.setFadeInEnd(0.0f);
            centerFillFadeParams.setFadeOutStart(0.0f);
            centerFillFadeParams.setFadeOutEnd(0.2f);
            RippleView rippleView3 = wirelessChargingLayout.mRippleView;
            rippleView3.getRippleShader().setBlurStart(6.5f);
            rippleView3.getRippleShader().setBlurEnd(2.5f);
        } else {
            rippleView2.setDuration(1500L);
            wirelessChargingLayout.mRippleView.getRippleShader().setColor(ColorUtils.setAlphaComponent(defaultColor, AFConstants.ACTION_DEVICE_DETACHED));
        }
        WirelessChargingLayout.AnonymousClass1 anonymousClass1 = new WirelessChargingLayout.AnonymousClass1();
        anonymousClass1.this$0 = wirelessChargingLayout;
        VarHandle.storeStoreFence();
        wirelessChargingLayout.mRippleView.addOnAttachStateChangeListener(anonymousClass1);
        animatorSet.start();
        wirelessChargingView.mNextView = wirelessChargingLayout;
        wirelessChargingView.mUiEventLogger = uiEventLogger;
        wirelessChargingView.mWM = windowManager;
        wirelessChargingView.mWindowManagerProvider = windowManagerProvider;
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.format = -3;
        layoutParams.type = 2009;
        layoutParams.setTitle("Charging Animation");
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.flags = 24;
        layoutParams.setTrustedOverlay();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            a$$ExternalSyntheticBUOutline0.m("Can't display wireless animation on a thread that has not called Looper.prepare()");
            return;
        }
        ?? r1 = new Handler(looperMyLooper) { // from class: com.android.systemui.charging.WirelessChargingAnimation.WirelessChargingView.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i2 = message.what;
                WirelessChargingView wirelessChargingView2 = WirelessChargingView.this;
                if (i2 != 0) {
                    if (i2 != 1) {
                        return;
                    }
                    wirelessChargingView2.handleHide();
                    wirelessChargingView2.mNextView = null;
                    return;
                }
                boolean z = WirelessChargingAnimation.DEBUG;
                if (z) {
                    Slog.d("WirelessChargingView", "HANDLE SHOW: " + wirelessChargingView2 + " mView=" + wirelessChargingView2.mView + " mNextView=" + wirelessChargingView2.mNextView);
                }
                if (wirelessChargingView2.mView != wirelessChargingView2.mNextView) {
                    wirelessChargingView2.handleHide();
                    WirelessChargingLayout wirelessChargingLayout2 = wirelessChargingView2.mNextView;
                    wirelessChargingView2.mView = wirelessChargingLayout2;
                    Context applicationContext = wirelessChargingLayout2.getContext().getApplicationContext();
                    String opPackageName = wirelessChargingView2.mView.getContext().getOpPackageName();
                    if (applicationContext == null) {
                        applicationContext = wirelessChargingView2.mView.getContext();
                    }
                    wirelessChargingView2.mWM = ((WindowManagerProviderImpl) wirelessChargingView2.mWindowManagerProvider).getWindowManager(applicationContext);
                    WindowManager.LayoutParams layoutParams2 = wirelessChargingView2.mParams;
                    layoutParams2.packageName = opPackageName;
                    layoutParams2.hideTimeoutMilliseconds = 1500L;
                    if (wirelessChargingView2.mView.getParent() != null) {
                        if (z) {
                            Slog.d("WirelessChargingView", "REMOVE! " + wirelessChargingView2.mView + " in " + wirelessChargingView2);
                        }
                        wirelessChargingView2.mWM.removeView(wirelessChargingView2.mView);
                    }
                    if (z) {
                        Slog.d("WirelessChargingView", "ADD! " + wirelessChargingView2.mView + " in " + wirelessChargingView2);
                    }
                    try {
                        CentralSurfacesImpl.AnonymousClass6 anonymousClass62 = wirelessChargingView2.mCallback;
                        if (anonymousClass62 != null) {
                            anonymousClass62.this$0.mTopUiController.setRequestTopUi(true, "CentralSurfaces");
                        }
                        wirelessChargingView2.mWM.addView(wirelessChargingView2.mView, wirelessChargingView2.mParams);
                        wirelessChargingView2.mUiEventLogger.log(WirelessChargingRippleEvent.WIRELESS_RIPPLE_PLAYED);
                    } catch (WindowManager.BadTokenException e) {
                        Slog.d("WirelessChargingView", "Unable to add wireless charging view. " + e);
                    }
                }
            }
        };
        wirelessChargingView.mHandler = r1;
        VarHandle.storeStoreFence();
        if (wirelessChargingView.mNextView == null) {
            a$$ExternalSyntheticBUOutline0.m("setView must have been called");
            return;
        }
        WirelessChargingAnimation.WirelessChargingView wirelessChargingView2 = WirelessChargingAnimation.mPreviousWirelessChargingView;
        if (wirelessChargingView2 != null) {
            wirelessChargingView2.hide(0L);
        }
        WirelessChargingAnimation.mPreviousWirelessChargingView = wirelessChargingView;
        if (WirelessChargingAnimation.DEBUG) {
            Slog.d("WirelessChargingView", "SHOW: " + wirelessChargingView);
        }
        r1.sendMessageDelayed(Message.obtain((Handler) r1, 0), 0L);
        wirelessChargingView.hide(1500L);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void startAssist(Bundle bundle) {
        this.mAssistManager.startAssist$1(bundle);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void suppressAmbientDisplay(boolean z) {
        this.mDozeServiceHost.setAlwaysOnSuppressed(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void toggleKeyboardShortcutsMenu(int i) {
        CentralSurfaces centralSurfaces = this.mCentralSurfaces;
        CentralSurfaces.KeyboardShortcutsMessage keyboardShortcutsMessage = new CentralSurfaces.KeyboardShortcutsMessage();
        CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) centralSurfaces;
        MessageRouterImpl messageRouterImpl = (MessageRouterImpl) centralSurfacesImpl.mMessageRouter;
        synchronized (messageRouterImpl.mDataMessageCancelers) {
            try {
                if (messageRouterImpl.mDataMessageCancelers.containsKey(CentralSurfaces.KeyboardShortcutsMessage.class)) {
                    Iterator it = ((List) messageRouterImpl.mDataMessageCancelers.get(CentralSurfaces.KeyboardShortcutsMessage.class)).iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    messageRouterImpl.mDataMessageCancelers.remove(CentralSurfaces.KeyboardShortcutsMessage.class);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        MessageRouter messageRouter = centralSurfacesImpl.mMessageRouter;
        messageRouter.getClass();
        MessageRouterImpl messageRouterImpl2 = (MessageRouterImpl) messageRouter;
        DelayableExecutor delayableExecutor = messageRouterImpl2.mDelayableExecutor;
        MessageRouterImpl$$ExternalSyntheticLambda1 messageRouterImpl$$ExternalSyntheticLambda1 = new MessageRouterImpl$$ExternalSyntheticLambda1();
        messageRouterImpl$$ExternalSyntheticLambda1.f$0 = messageRouterImpl2;
        messageRouterImpl$$ExternalSyntheticLambda1.f$1 = keyboardShortcutsMessage;
        VarHandle.storeStoreFence();
        ExecutorImpl.ExecutionToken executionTokenExecuteDelayed = delayableExecutor.executeDelayed(messageRouterImpl$$ExternalSyntheticLambda1, 0L);
        synchronized (messageRouterImpl2.mDataMessageCancelers) {
            ((HashMap) messageRouterImpl2.mDataMessageCancelers).putIfAbsent(CentralSurfaces.KeyboardShortcutsMessage.class, new ArrayList());
            ((List) messageRouterImpl2.mDataMessageCancelers.get(CentralSurfaces.KeyboardShortcutsMessage.class)).add(executionTokenExecuteDelayed);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void toggleNotificationsPanel() {
        boolean zBooleanValue = ((Boolean) ((ShadeInteractor) this.mShadeInteractorLazy.get()).isAnyExpanded().getValue()).booleanValue();
        ShadeController shadeController = this.mShadeController;
        if (zBooleanValue) {
            shadeController.animateCollapseShade(0);
        } else {
            ((BaseShadeControllerImpl) shadeController).animateExpandShade();
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void toggleQuickSettingsPanel() {
        boolean zBooleanValue = ((Boolean) ((ShadeInteractor) this.mShadeInteractorLazy.get()).isQsExpanded().getValue()).booleanValue();
        ShadeController shadeController = this.mShadeController;
        if (zBooleanValue) {
            shadeController.animateCollapseShade(0);
        } else {
            ((BaseShadeControllerImpl) shadeController).animateExpandQs();
        }
    }

    public void vibrateOnNavigationKeyDown() {
        this.mShadeController.performHapticFeedback(12);
    }
}
