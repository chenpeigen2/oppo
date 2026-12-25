package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.hardware.display.AmbientDisplayConfiguration;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.view.View;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.ActiveUnlockConfig;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFingerprintAuthInteractor;
import com.android.systemui.doze.DozeHost;
import com.android.systemui.doze.DozeLog;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.doze.DozeScreenState$$ExternalSyntheticLambda1;
import com.android.systemui.doze.DozeUi;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.AodDimInteractor;
import com.android.systemui.keyguard.domain.interactor.DozeInteractor;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowViewController;
import com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.PulseExpansionHandler;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.Assert;
import com.android.systemui.util.CopyOnLoopListenerSet;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DozeServiceHost implements DozeHost {
    public boolean mAlwaysOnSuppressed;
    public final AmbientDisplayConfiguration mAmbientDisplayConfiguration;
    public View mAmbientIndicationContainer;
    public boolean mAnimateWakeup;
    public final Lazy mAssistManagerLazy;
    public final AuthController mAuthController;
    public final BatteryController mBatteryController;
    public final Lazy mBiometricUnlockControllerLazy;
    public final CopyOnLoopListenerSet mCallbacks = new CopyOnLoopListenerSet();
    public CentralSurfacesImpl mCentralSurfaces;
    public final Context mContext;
    public final DozeServiceHost$$ExternalSyntheticLambda1 mDefaultHasPendingScreenOffCallbackChangeListener;
    public final DeviceEntryFingerprintAuthInteractor mDeviceEntryFingerprintAuthInteractor;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public final DozeInteractor mDozeInteractor;
    public final DozeLog mDozeLog;
    public final DozeScrimController mDozeScrimController;
    public boolean mDozingRequested;
    public HasPendingScreenOffCallbackChangeListener mHasPendingScreenOffCallbackChangeListener;
    public final HeadsUpManager mHeadsUpManager;
    public boolean mIgnoreTouchWhilePulsing;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public NotificationShadeWindowViewController mNotificationShadeWindowViewController;
    public final NotificationWakeUpCoordinator mNotificationWakeUpCoordinator;
    public final AnonymousClass2 mOnHeadsUpChangedListener;
    public DozeScreenState$$ExternalSyntheticLambda1 mPendingScreenOffCallback;
    public final PowerManager mPowerManager;
    public final PulseExpansionHandler mPulseExpansionHandler;
    public boolean mPulsePending;
    public boolean mPulsing;
    public final CoroutineScope mScope;
    public final ScrimController mScrimController;
    public final SelectedUserInteractor mSelectedUserInteractor;
    public final ShadeLockscreenInteractor mShadeLockscreenInteractor;
    public StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public final SysuiStatusBarStateController mStatusBarStateController;
    public Job mUdfpsScreenOffFingerprintPulseEventCollectingJob;

    @VisibleForTesting
    boolean mWakeLockScreenPerformsAuth;
    public final WakefulnessLifecycle mWakefulnessLifecycle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.DozeServiceHost$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 {
        public /* synthetic */ DozeServiceHost this$0;
        public /* synthetic */ DozeUi.AnonymousClass2 val$callback;
        public /* synthetic */ boolean val$passiveAuthInterrupt;

        private void setPulsing(boolean z) {
            DozeServiceHost dozeServiceHost = this.this$0;
            dozeServiceHost.mStatusBarKeyguardViewManager.setPulsing(z);
            dozeServiceHost.mShadeLockscreenInteractor.setPulsing(z);
            dozeServiceHost.mStatusBarStateController.setPulsing(z);
            dozeServiceHost.mIgnoreTouchWhilePulsing = false;
            KeyguardUpdateMonitor keyguardUpdateMonitor = dozeServiceHost.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor != null && this.val$passiveAuthInterrupt) {
                keyguardUpdateMonitor.mLogger.logAuthInterruptDetected(z);
                if (keyguardUpdateMonitor.mAuthInterruptActive != z) {
                    keyguardUpdateMonitor.mAuthInterruptActive = z;
                    keyguardUpdateMonitor.requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.WAKE, "onReach");
                }
            }
            dozeServiceHost.mCentralSurfaces.updateScrimController();
            dozeServiceHost.mPulseExpansionHandler.setPulsing(z);
            dozeServiceHost.mNotificationWakeUpCoordinator.setPulsing(z);
        }

        public final void onPulseFinished() {
            DozeServiceHost dozeServiceHost = this.this$0;
            dozeServiceHost.mPulsing = false;
            this.val$callback.this$0.mMachine.requestState(DozeMachine.State.DOZE_PULSE_DONE);
            dozeServiceHost.mCentralSurfaces.updateNotificationPanelTouchState();
            ScrimController scrimController = dozeServiceHost.mScrimController;
            if (scrimController != null) {
                scrimController.setWakeLockScreenSensorActive(false);
            }
            setPulsing(false);
        }

        public final void onPulseStarted() {
            DozeUi.AnonymousClass2 anonymousClass2 = this.val$callback;
            try {
                DozeMachine.State state = DozeMachine.State.DOZE_PULSING;
                int i = anonymousClass2.val$reason;
                if (i == 8) {
                    state = DozeMachine.State.DOZE_PULSING_BRIGHT;
                } else if (i == 10 || i == 11) {
                    state = DozeMachine.State.DOZE_PULSING_WITHOUT_UI;
                } else if (i == 13) {
                    state = DozeMachine.State.DOZE_PULSING_AUTH_UI;
                }
                anonymousClass2.this$0.mMachine.requestState(state);
            } catch (IllegalStateException unused) {
            }
            this.this$0.mCentralSurfaces.updateNotificationPanelTouchState();
            setPulsing(true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.DozeServiceHost$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements OnHeadsUpChangedListener {
        public /* synthetic */ DozeServiceHost this$0;

        @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
        public final void onHeadsUpStateChanged(NotificationEntry notificationEntry, boolean z) {
            DozeServiceHost dozeServiceHost = this.this$0;
            DozeScrimController dozeScrimController = dozeServiceHost.mDozeScrimController;
            if (dozeServiceHost.mStatusBarStateController.isDozing() && z) {
                notificationEntry.setPulseSuppressed(false);
                DozeServiceHost$$ExternalSyntheticLambda2 dozeServiceHost$$ExternalSyntheticLambda2 = new DozeServiceHost$$ExternalSyntheticLambda2();
                dozeServiceHost$$ExternalSyntheticLambda2.f$0 = dozeServiceHost;
                dozeServiceHost$$ExternalSyntheticLambda2.f$1 = notificationEntry;
                VarHandle.storeStoreFence();
                Assert.isMainThread();
                Iterator it = dozeServiceHost.mCallbacks.iterator();
                while (it.hasNext()) {
                    ((DozeHost.Callback) it.next()).onNotificationAlerted(dozeServiceHost$$ExternalSyntheticLambda2);
                }
                if (dozeServiceHost.mPulsing) {
                    Handler handler = dozeScrimController.mHandler;
                    handler.removeCallbacks(dozeScrimController.mPulseOut);
                    handler.removeCallbacks(dozeScrimController.mPulseOutExtended);
                }
            }
            if (z || dozeServiceHost.mHeadsUpManager.hasNotifications()) {
                return;
            }
            dozeServiceHost.setPulsePending(false);
            dozeScrimController.mPulseOut.run();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface HasPendingScreenOffCallbackChangeListener {
    }

    public DozeServiceHost(DozeLog dozeLog, PowerManager powerManager, WakefulnessLifecycle wakefulnessLifecycle, SysuiStatusBarStateController sysuiStatusBarStateController, DeviceProvisionedController deviceProvisionedController, HeadsUpManager headsUpManager, BatteryController batteryController, Lazy lazy, Lazy lazy2, Lazy lazy3, DozeScrimController dozeScrimController, KeyguardUpdateMonitor keyguardUpdateMonitor, PulseExpansionHandler pulseExpansionHandler, NotificationShadeWindowController notificationShadeWindowController, NotificationWakeUpCoordinator notificationWakeUpCoordinator, AuthController authController, ShadeLockscreenInteractor shadeLockscreenInteractor, DozeInteractor dozeInteractor, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, CoroutineScope coroutineScope, Context context, AmbientDisplayConfiguration ambientDisplayConfiguration, AodDimInteractor aodDimInteractor, SelectedUserInteractor selectedUserInteractor) {
        DozeServiceHost$$ExternalSyntheticLambda1 dozeServiceHost$$ExternalSyntheticLambda1 = new DozeServiceHost$$ExternalSyntheticLambda1();
        this.mDefaultHasPendingScreenOffCallbackChangeListener = dozeServiceHost$$ExternalSyntheticLambda1;
        this.mHasPendingScreenOffCallbackChangeListener = dozeServiceHost$$ExternalSyntheticLambda1;
        this.mWakeLockScreenPerformsAuth = SystemProperties.getBoolean("persist.sysui.wake_performs_auth", true);
        this.mUdfpsScreenOffFingerprintPulseEventCollectingJob = null;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDozeLog = dozeLog;
        this.mPowerManager = powerManager;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mStatusBarStateController = sysuiStatusBarStateController;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mHeadsUpManager = headsUpManager;
        this.mBatteryController = batteryController;
        this.mScrimController = (ScrimController) lazy.get();
        this.mBiometricUnlockControllerLazy = lazy2;
        this.mAssistManagerLazy = lazy3;
        this.mDozeScrimController = dozeScrimController;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mPulseExpansionHandler = pulseExpansionHandler;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        this.mNotificationWakeUpCoordinator = notificationWakeUpCoordinator;
        this.mAuthController = authController;
        this.mShadeLockscreenInteractor = shadeLockscreenInteractor;
        headsUpManager.addListener(anonymousClass2);
        this.mDozeInteractor = dozeInteractor;
        this.mDeviceEntryFingerprintAuthInteractor = deviceEntryFingerprintAuthInteractor;
        this.mScope = coroutineScope;
        this.mContext = context;
        this.mAmbientDisplayConfiguration = ambientDisplayConfiguration;
        this.mSelectedUserInteractor = selectedUserInteractor;
    }

    public final void extendPulse(int i) {
        ScrimController scrimController = this.mScrimController;
        if (scrimController != null && i == 8) {
            scrimController.setWakeLockScreenSensorActive(true);
        }
        DozeScrimController dozeScrimController = this.mDozeScrimController;
        if (dozeScrimController.mPulseCallback != null) {
            HeadsUpManager headsUpManager = this.mHeadsUpManager;
            if (headsUpManager.hasNotifications()) {
                headsUpManager.extendHeadsUp();
                return;
            }
        }
        dozeScrimController.mHandler.removeCallbacks(dozeScrimController.mPulseOut);
    }

    public boolean getDozingRequested() {
        return this.mDozingRequested;
    }

    public boolean getIgnoreTouchWhilePulsing() {
        return this.mIgnoreTouchWhilePulsing;
    }

    public final boolean listenForScreenOffFingerprintPulseEvents() {
        if (!((Boolean) this.mDeviceEntryFingerprintAuthInteractor.isSensorUnderDisplay().getValue()).booleanValue()) {
            return false;
        }
        AmbientDisplayConfiguration ambientDisplayConfiguration = this.mAmbientDisplayConfiguration;
        SelectedUserInteractor selectedUserInteractor = this.mSelectedUserInteractor;
        if (ambientDisplayConfiguration.screenOffUdfpsEnabled(selectedUserInteractor.getSelectedUserId())) {
            return !this.mAmbientDisplayConfiguration.alwaysOnEnabled(selectedUserInteractor.getSelectedUserId()) || ((BatteryControllerImpl) this.mBatteryController).mAodPowerSave;
        }
        return false;
    }

    public final void pulseWhileDozing(DozeUi.AnonymousClass2 anonymousClass2, int i) {
        if (i == 5) {
            this.mPowerManager.wakeUp(SystemClock.uptimeMillis(), 4, "com.android.systemui:LONG_PRESS");
            ((AssistManager) this.mAssistManagerLazy.get()).startAssist$1(new Bundle());
            return;
        }
        ScrimController scrimController = this.mScrimController;
        if (scrimController != null && i == 8) {
            scrimController.setWakeLockScreenSensorActive(true);
        }
        boolean z = i == 8 && this.mWakeLockScreenPerformsAuth;
        this.mPulsing = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$callback = anonymousClass2;
        anonymousClass1.val$passiveAuthInterrupt = z;
        VarHandle.storeStoreFence();
        DozeScrimController dozeScrimController = this.mDozeScrimController;
        if (dozeScrimController.mDozing && dozeScrimController.mPulseCallback == null) {
            dozeScrimController.mPulseCallback = anonymousClass1;
            dozeScrimController.mPulseReason = i;
        } else {
            anonymousClass1.onPulseFinished();
            boolean z2 = dozeScrimController.mDozing;
            DozeLog dozeLog = dozeScrimController.mDozeLog;
            if (z2) {
                dozeLog.tracePulseDropped("pulse - already has pulse callback mPulseCallback=" + dozeScrimController.mPulseCallback);
            } else {
                dozeLog.tracePulseDropped("pulse - device isn't dozing");
            }
        }
        this.mCentralSurfaces.updateScrimController();
    }

    public void setAlwaysOnSuppressed(boolean z) {
        if (z == this.mAlwaysOnSuppressed) {
            return;
        }
        this.mAlwaysOnSuppressed = z;
        Assert.isMainThread();
        Iterator it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            ((DozeHost.Callback) it.next()).onAlwaysOnSuppressedChanged(z);
        }
    }

    @Override // com.android.systemui.doze.DozeHost
    public void setAnimateWakeup(boolean z) {
        WakefulnessLifecycle wakefulnessLifecycle = this.mWakefulnessLifecycle;
        if (wakefulnessLifecycle.getWakefulness() == 2 || wakefulnessLifecycle.getWakefulness() == 1) {
            return;
        }
        this.mAnimateWakeup = z;
    }

    @Override // com.android.systemui.doze.DozeHost
    public void setAodDimmingScrim(float f) {
        this.mDozeLog.mLogger.logSetAodDimmingScrim(f);
        this.mScrimController.setAodFrontScrimAlpha(f);
    }

    @Override // com.android.systemui.doze.DozeHost
    public void setAodWallpaperDimmingScrim(float f) {
    }

    @Override // com.android.systemui.doze.DozeHost
    public void setDozeScreenBrightness(float f) {
        this.mNotificationShadeWindowController.setDozeScreenBrightness(f);
    }

    public void setHasPendingScreenOffCallbackChangeListener(HasPendingScreenOffCallbackChangeListener hasPendingScreenOffCallbackChangeListener) {
        if (hasPendingScreenOffCallbackChangeListener == null) {
            hasPendingScreenOffCallbackChangeListener = this.mDefaultHasPendingScreenOffCallbackChangeListener;
        }
        this.mHasPendingScreenOffCallbackChangeListener = hasPendingScreenOffCallbackChangeListener;
        hasPendingScreenOffCallbackChangeListener.getClass();
    }

    @Override // com.android.systemui.doze.DozeHost
    public void setPulsePending(boolean z) {
        this.mPulsePending = z;
    }

    public final void startCollectingScreenOffFingerprintPulseEvents() {
        if (listenForScreenOffFingerprintPulseEvents() && this.mUdfpsScreenOffFingerprintPulseEventCollectingJob == null) {
            CoroutineScope coroutineScope = this.mScope;
            CoroutineContext coroutineContext = coroutineScope.getCoroutineContext();
            Flow fingerprintHelp = this.mDeviceEntryFingerprintAuthInteractor.getFingerprintHelp();
            DozeServiceHost$$ExternalSyntheticLambda0 dozeServiceHost$$ExternalSyntheticLambda0 = new DozeServiceHost$$ExternalSyntheticLambda0();
            dozeServiceHost$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mUdfpsScreenOffFingerprintPulseEventCollectingJob = JavaAdapterKt.collectFlow(coroutineScope, coroutineContext, fingerprintHelp, dozeServiceHost$$ExternalSyntheticLambda0);
        }
    }

    public final void startDozing() {
        CentralSurfacesImpl centralSurfacesImpl;
        if (this.mDozingRequested) {
            return;
        }
        this.mDozingRequested = true;
        updateDozing();
        startCollectingScreenOffFingerprintPulseEvents();
        boolean zIsDozing = this.mStatusBarStateController.isDozing();
        DozeLog dozeLog = this.mDozeLog;
        dozeLog.mLogger.logDozing(zIsDozing);
        dozeLog.mPulsing = false;
        if (((NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) Dependency.sDependency.getDependencyInner(NotificationShadeWindowController.class))).mCurrentState.shadeFadingIn || (centralSurfacesImpl = this.mCentralSurfaces) == null) {
            return;
        }
        centralSurfacesImpl.updateIsKeyguard(false);
    }

    public final void stopDozing() {
        if (this.mDozingRequested) {
            this.mDozingRequested = false;
            updateDozing();
            Job job = this.mUdfpsScreenOffFingerprintPulseEventCollectingJob;
            if (job != null) {
                job.cancel(new CancellationException("Stop monitoring"));
                this.mUdfpsScreenOffFingerprintPulseEventCollectingJob = null;
            }
            boolean zIsDozing = this.mStatusBarStateController.isDozing();
            DozeLog dozeLog = this.mDozeLog;
            dozeLog.mLogger.logDozing(zIsDozing);
            dozeLog.mPulsing = false;
        }
    }

    public final String toString() {
        return "PSB.DozeServiceHost[mCallbacks=" + this.mCallbacks.getSize() + "]";
    }

    public final void updateDozing() {
        Assert.isMainThread();
        boolean z = this.mDozingRequested;
        SysuiStatusBarStateController sysuiStatusBarStateController = this.mStatusBarStateController;
        boolean z2 = ((BiometricUnlockController) this.mBiometricUnlockControllerLazy.get()).getMode() != 1 ? z && sysuiStatusBarStateController.getState() == 1 : false;
        Iterator it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            ((DozeHost.Callback) it.next()).getClass();
        }
        this.mDozeInteractor.setIsDozing(z2);
        sysuiStatusBarStateController.setIsDozing(z2);
    }
}
