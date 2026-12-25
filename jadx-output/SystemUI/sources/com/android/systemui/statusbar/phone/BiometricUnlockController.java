package com.android.systemui.statusbar.phone;

import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.metrics.LogMaker;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Trace;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.internal.util.LatencyTracker;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.KeyguardViewController;
import com.android.keyguard.logging.BiometricUnlockLogger;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.BiometricUnlockInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.BiometricUnlockSource;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class BiometricUnlockController extends KeyguardUpdateMonitorCallback implements Dumpable {
    public static final UiEventLogger UI_EVENT_LOGGER = new UiEventLoggerImpl();
    public final AuthController mAuthController;
    public BiometricSourceType mBiometricType;
    public final BiometricUnlockInteractor mBiometricUnlockInteractor;
    public final int mConsecutiveFpFailureThreshold;
    public final DozeScrimController mDozeScrimController;
    public boolean mFadedAwayAfterWakeAndUnlock;
    public final Handler mHandler;
    public final KeyguardBypassController mKeyguardBypassController;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardTransitionInteractor mKeyguardTransitionInteractor;
    public KeyguardViewController mKeyguardViewController;
    public final KeyguardViewMediator mKeyguardViewMediator;
    public long mLastFpFailureUptimeMillis;
    public final LatencyTracker mLatencyTracker;
    public final BiometricUnlockLogger mLogger;
    public final MetricsLogger mMetricsLogger;
    public int mMode;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public int mNumConsecutiveFpFailures;
    public final OplusBiometricUnlockControllerEx mOplusBiometricUnlockController;
    public final boolean mOrderUnlockAndWake;
    public final PowerManager mPowerManager;
    public final ScreenOffAnimationController mScreenOffAnimationController;
    public final Lazy mSecureLockDeviceInteractor;
    public final Lazy mSelectedUserInteractor;
    public final SessionTracker mSessionTracker;
    public final StatusBarStateController mStatusBarStateController;
    public final SystemClock mSystemClock;
    public final KeyguardUpdateMonitor mUpdateMonitor;
    public final VibratorHelper mVibratorHelper;
    public PowerManager.WakeLock mWakeLock;

    @VisibleForTesting
    final WakefulnessLifecycle.Observer mWakefulnessObserver;
    public PendingAuthenticated mPendingAuthenticated = null;
    public final Set mBiometricUnlockEventsListeners = new HashSet();
    public final AnonymousClass1 mReleaseBiometricWakeLockRunnable = new Runnable() { // from class: com.android.systemui.statusbar.phone.BiometricUnlockController.1
        @Override // java.lang.Runnable
        public final void run() {
            BiometricUnlockController.this.mLogger.i("biometric wakelock: TIMEOUT!!");
            BiometricUnlockController.this.releaseBiometricWakeLock();
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.BiometricUnlockController$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass3 implements WakefulnessLifecycle.Observer {
        public AnonymousClass3() {
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            Trace.beginSection("BiometricUnlockController#onFinishedGoingToSleep");
            BiometricUnlockController biometricUnlockController = BiometricUnlockController.this;
            if (biometricUnlockController.mPendingAuthenticated != null) {
                biometricUnlockController.mLogger.finishedGoingToSleepWithPendingAuth();
                BiometricUnlockController biometricUnlockController2 = BiometricUnlockController.this;
                PendingAuthenticated pendingAuthenticated = biometricUnlockController2.mPendingAuthenticated;
                Handler handler = biometricUnlockController2.mHandler;
                BiometricUnlockController$3$$ExternalSyntheticLambda0 biometricUnlockController$3$$ExternalSyntheticLambda0 = new BiometricUnlockController$3$$ExternalSyntheticLambda0();
                biometricUnlockController$3$$ExternalSyntheticLambda0.f$0 = this;
                biometricUnlockController$3$$ExternalSyntheticLambda0.f$1 = pendingAuthenticated;
                VarHandle.storeStoreFence();
                handler.post(biometricUnlockController$3$$ExternalSyntheticLambda0);
                BiometricUnlockController.this.mPendingAuthenticated = null;
            }
            Trace.endSection();
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            BiometricUnlockController.this.mOplusBiometricUnlockController.setWakeupBouncerImmersive(false);
            BiometricUnlockController.this.resetMode();
            BiometricUnlockController biometricUnlockController = BiometricUnlockController.this;
            biometricUnlockController.mFadedAwayAfterWakeAndUnlock = false;
            biometricUnlockController.mPendingAuthenticated = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.BiometricUnlockController$4, reason: invalid class name */
    /* loaded from: classes7.dex */
    public abstract /* synthetic */ class AnonymousClass4 {
        public static final /* synthetic */ int[] $SwitchMap$android$hardware$biometrics$BiometricSourceType;

        static {
            int[] iArr = new int[BiometricSourceType.values().length];
            $SwitchMap$android$hardware$biometrics$BiometricSourceType = iArr;
            try {
                iArr[BiometricSourceType.FINGERPRINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$hardware$biometrics$BiometricSourceType[BiometricSourceType.FACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$hardware$biometrics$BiometricSourceType[BiometricSourceType.IRIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.android.systemui.statusbar.phone.BiometricUnlockController$BiometricUiEvent, still in use, count: 1, list:
  (r0v0 com.android.systemui.statusbar.phone.BiometricUnlockController$BiometricUiEvent) from 0x0097: INVOKE 
  (r4v4 android.hardware.biometrics.BiometricSourceType)
  (r0v0 com.android.systemui.statusbar.phone.BiometricUnlockController$BiometricUiEvent)
  (r6v4 android.hardware.biometrics.BiometricSourceType)
  (r3v3 com.android.systemui.statusbar.phone.BiometricUnlockController$BiometricUiEvent)
  (r9v5 android.hardware.biometrics.BiometricSourceType)
  (r6v3 com.android.systemui.statusbar.phone.BiometricUnlockController$BiometricUiEvent)
 STATIC call: java.util.Map.of(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.util.Map A[MD:<K, V>:(K, V, K, V, K, V):java.util.Map<K, V> (c), WRAPPED]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class BiometricUiEvent implements UiEventLogger.UiEventEnum {
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_FINGERPRINT_SUCCESS(396),
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_FINGERPRINT_FAILURE(397),
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_FINGERPRINT_ERROR(398),
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_FACE_SUCCESS(399),
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_FACE_FAILURE(400),
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_FACE_ERROR(401),
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_IRIS_SUCCESS(HierarchySnapshot.CHANGED_PIP_PARAMS),
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_IRIS_FAILURE(403),
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_IRIS_ERROR(404),
        BIOMETRIC_BOUNCER_SHOWN(916),
        STARTED_WAKING_UP(1378);

        public static final Map ERROR_EVENT_BY_SOURCE_TYPE;
        public static final Map FAILURE_EVENT_BY_SOURCE_TYPE;
        public static final Map SUCCESS_EVENT_BY_SOURCE_TYPE;
        private final int mId;

        static {
            BiometricSourceType biometricSourceType = BiometricSourceType.FINGERPRINT;
            BiometricSourceType biometricSourceType2 = BiometricSourceType.FACE;
            BiometricSourceType biometricSourceType3 = BiometricSourceType.IRIS;
            ERROR_EVENT_BY_SOURCE_TYPE = Map.of(biometricSourceType, biometricUiEvent, biometricSourceType2, biometricUiEvent, biometricSourceType3, biometricUiEvent);
            SUCCESS_EVENT_BY_SOURCE_TYPE = Map.of(biometricSourceType, biometricUiEvent, biometricSourceType2, biometricUiEvent, biometricSourceType3, biometricUiEvent);
            FAILURE_EVENT_BY_SOURCE_TYPE = Map.of(biometricSourceType, biometricUiEvent, biometricSourceType2, biometricUiEvent, biometricSourceType3, biometricUiEvent);
        }

        public BiometricUiEvent(int i) {
            this.mId = i;
        }

        public static BiometricUiEvent valueOf(String str) {
            return (BiometricUiEvent) Enum.valueOf(BiometricUiEvent.class, str);
        }

        public static BiometricUiEvent[] values() {
            return (BiometricUiEvent[]) $VALUES.clone();
        }

        public int getId() {
            return this.mId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class PendingAuthenticated {
        public BiometricSourceType biometricSourceType;
        public boolean isStrongBiometric;
        public int userId;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.android.systemui.statusbar.phone.BiometricUnlockController$1] */
    public BiometricUnlockController(DozeScrimController dozeScrimController, KeyguardViewMediator keyguardViewMediator, NotificationShadeWindowController notificationShadeWindowController, KeyguardStateController keyguardStateController, Handler handler, KeyguardUpdateMonitor keyguardUpdateMonitor, Resources resources, KeyguardBypassController keyguardBypassController, MetricsLogger metricsLogger, DumpManager dumpManager, PowerManager powerManager, BiometricUnlockLogger biometricUnlockLogger, NotificationMediaManager notificationMediaManager, WakefulnessLifecycle wakefulnessLifecycle, AuthController authController, StatusBarStateController statusBarStateController, SessionTracker sessionTracker, LatencyTracker latencyTracker, ScreenOffAnimationController screenOffAnimationController, VibratorHelper vibratorHelper, SystemClock systemClock, Lazy lazy, BiometricUnlockInteractor biometricUnlockInteractor, JavaAdapter javaAdapter, KeyguardTransitionInteractor keyguardTransitionInteractor, OplusBiometricUnlockControllerEx oplusBiometricUnlockControllerEx, Lazy lazy2, Lazy lazy3) {
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        this.mWakefulnessObserver = anonymousClass3;
        this.mPowerManager = powerManager;
        this.mUpdateMonitor = keyguardUpdateMonitor;
        keyguardUpdateMonitor.registerCallback(this);
        this.mLatencyTracker = latencyTracker;
        wakefulnessLifecycle.mObservers.add(anonymousClass3);
        this.mBiometricUnlockInteractor = biometricUnlockInteractor;
        this.mSecureLockDeviceInteractor = lazy2;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        this.mDozeScrimController = dozeScrimController;
        this.mKeyguardViewMediator = keyguardViewMediator;
        this.mKeyguardStateController = keyguardStateController;
        this.mHandler = handler;
        this.mConsecutiveFpFailureThreshold = resources.getInteger(R.integer.fp_consecutive_failure_time_ms);
        this.mKeyguardBypassController = keyguardBypassController;
        keyguardBypassController.setUnlockController(this);
        this.mMetricsLogger = metricsLogger;
        this.mAuthController = authController;
        this.mStatusBarStateController = statusBarStateController;
        this.mSessionTracker = sessionTracker;
        this.mScreenOffAnimationController = screenOffAnimationController;
        this.mVibratorHelper = vibratorHelper;
        this.mLogger = biometricUnlockLogger;
        this.mSystemClock = systemClock;
        this.mOrderUnlockAndWake = resources.getBoolean(android.R.bool.config_supportsHardwareMicToggle);
        this.mSelectedUserInteractor = lazy;
        this.mKeyguardTransitionInteractor = keyguardTransitionInteractor;
        Flow flowTransition = keyguardTransitionInteractor.transition(Edge.create(Scenes.Gone, (KeyguardState) null), Edge.create(KeyguardState.GONE, (KeyguardState) null));
        BiometricUnlockController$$ExternalSyntheticLambda0 biometricUnlockController$$ExternalSyntheticLambda0 = new BiometricUnlockController$$ExternalSyntheticLambda0(0);
        biometricUnlockController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(flowTransition, biometricUnlockController$$ExternalSyntheticLambda0);
        this.mOplusBiometricUnlockController = oplusBiometricUnlockControllerEx;
        dumpManager.registerDumpable(this);
    }

    private InstanceId getSessionId() {
        return this.mSessionTracker.getSessionId(1);
    }

    public static int toSubtype(BiometricSourceType biometricSourceType) {
        int i = AnonymousClass4.$SwitchMap$android$hardware$biometrics$BiometricSourceType[biometricSourceType.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 3 : 2;
        }
        return 1;
    }

    @VisibleForTesting
    public void consumeFromGoneTransitions(TransitionStep transitionStep) {
        if (transitionStep.getTransitionState() == TransitionState.STARTED) {
            this.mBiometricUnlockInteractor.setBiometricUnlockState(0, null);
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(" BiometricUnlockController:");
        printWriter.print("   mMode=");
        printWriter.println(this.mMode);
        printWriter.print("   mWakeLock=");
        printWriter.println(this.mWakeLock);
        if (this.mUpdateMonitor.mAuthController.isUdfpsSupported()) {
            printWriter.print("   mNumConsecutiveFpFailures=");
            printWriter.println(this.mNumConsecutiveFpFailures);
            printWriter.print("   time since last failure=");
            ((SystemClockImpl) this.mSystemClock).getClass();
            printWriter.println(android.os.SystemClock.uptimeMillis() - this.mLastFpFailureUptimeMillis);
        }
    }

    public BiometricSourceType getBiometricType() {
        return this.mBiometricType;
    }

    public int getMode() {
        return this.mMode;
    }

    public final boolean isWakeAndUnlock() {
        int i = this.mMode;
        return i == 1 || i == 2 || i == 6;
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAcquired(BiometricSourceType biometricSourceType, int i) {
        if (BiometricSourceType.FINGERPRINT != biometricSourceType || i == 0) {
            BiometricSourceType biometricSourceType2 = BiometricSourceType.FACE;
            if (biometricSourceType2 != biometricSourceType || i == 0) {
                Trace.beginSection("BiometricUnlockController#onBiometricAcquired");
                releaseBiometricWakeLock();
                if (this.mStatusBarStateController.isDozing()) {
                    if (this.mLatencyTracker.isEnabled()) {
                        this.mLatencyTracker.onActionStart(biometricSourceType == biometricSourceType2 ? 7 : 2);
                    }
                    this.mWakeLock = this.mPowerManager.newWakeLock(1, "wake-and-unlock:wakelock");
                    Trace.beginSection("acquire wake-and-unlock");
                    this.mWakeLock.acquire();
                    Trace.endSection();
                    this.mLogger.i("biometric acquired, grabbing biometric wakelock");
                    this.mHandler.postDelayed(this.mReleaseBiometricWakeLockRunnable, 15000L);
                }
                Trace.endSection();
            }
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
        this.mMetricsLogger.write(new LogMaker(1697).setType(11).setSubtype(toSubtype(biometricSourceType)));
        Optional optionalOfNullable = Optional.ofNullable((BiometricUiEvent) BiometricUiEvent.FAILURE_EVENT_BY_SOURCE_TYPE.get(biometricSourceType));
        BiometricUnlockController$$ExternalSyntheticLambda0 biometricUnlockController$$ExternalSyntheticLambda0 = new BiometricUnlockController$$ExternalSyntheticLambda0(3);
        biometricUnlockController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        optionalOfNullable.ifPresent(biometricUnlockController$$ExternalSyntheticLambda0);
        if (this.mLatencyTracker.isEnabled()) {
            this.mLatencyTracker.onActionCancel(biometricSourceType == BiometricSourceType.FACE ? 7 : 2);
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mUpdateMonitor;
        boolean z = keyguardUpdateMonitor.mDeviceInteractive;
        boolean zHasVibrator = this.mVibratorHelper.hasVibrator();
        OplusBiometricUnlockControllerEx oplusBiometricUnlockControllerEx = this.mOplusBiometricUnlockController;
        BiometricUnlockLogger biometricUnlockLogger = this.mLogger;
        if (!zHasVibrator && !z) {
            biometricUnlockLogger.d("wakeup device on authentication failure (device doesn't have a vibrator)");
            startWakeAndUnlock(4, BiometricUnlockSource.Companion.fromBiometricSourceType(biometricSourceType));
        } else if (biometricSourceType == BiometricSourceType.FINGERPRINT && !oplusBiometricUnlockControllerEx.handleOnBiometricAuthFailed(this)) {
            AuthController authController = keyguardUpdateMonitor.mAuthController;
            if (authController.getUdfpsProps() != null && !authController.getUdfpsProps().isEmpty() && authController.getUdfpsProps().get(0).isOpticalUdfps()) {
                ((SystemClockImpl) this.mSystemClock).getClass();
                long jUptimeMillis = android.os.SystemClock.uptimeMillis();
                if (jUptimeMillis - this.mLastFpFailureUptimeMillis < this.mConsecutiveFpFailureThreshold) {
                    this.mNumConsecutiveFpFailures++;
                } else {
                    this.mNumConsecutiveFpFailures = 1;
                }
                this.mLastFpFailureUptimeMillis = jUptimeMillis;
                int i = this.mNumConsecutiveFpFailures;
                if (i >= 3) {
                    biometricUnlockLogger.logUdfpsAttemptThresholdMet(i);
                    startWakeAndUnlock(3, BiometricUnlockSource.Companion.fromBiometricSourceType(biometricSourceType));
                    UI_EVENT_LOGGER.log(BiometricUiEvent.BIOMETRIC_BOUNCER_SHOWN, getSessionId());
                    this.mNumConsecutiveFpFailures = 0;
                }
            }
        }
        if (keyguardUpdateMonitor.useOplusBiometricUnlock()) {
            oplusBiometricUnlockControllerEx.vibrateError(biometricSourceType == BiometricSourceType.FACE, true);
        }
        releaseBiometricWakeLock();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
        Trace.beginSection("BiometricUnlockController#onBiometricAuthenticated");
        try {
            int i2 = 1;
            if (this.mUpdateMonitor.mGoingToSleep) {
                this.mLogger.deferringAuthenticationDueToSleep(i, biometricSourceType, this.mPendingAuthenticated != null);
                PendingAuthenticated pendingAuthenticated = new PendingAuthenticated();
                pendingAuthenticated.userId = i;
                pendingAuthenticated.biometricSourceType = biometricSourceType;
                pendingAuthenticated.isStrongBiometric = z;
                VarHandle.storeStoreFence();
                this.mPendingAuthenticated = pendingAuthenticated;
                return;
            }
            this.mBiometricType = biometricSourceType;
            this.mMetricsLogger.write(new LogMaker(1697).setType(10).setSubtype(toSubtype(biometricSourceType)));
            Optional optionalOfNullable = Optional.ofNullable((BiometricUiEvent) BiometricUiEvent.SUCCESS_EVENT_BY_SOURCE_TYPE.get(biometricSourceType));
            BiometricUnlockController$$ExternalSyntheticLambda0 biometricUnlockController$$ExternalSyntheticLambda0 = new BiometricUnlockController$$ExternalSyntheticLambda0(i2);
            biometricUnlockController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            optionalOfNullable.ifPresent(biometricUnlockController$$ExternalSyntheticLambda0);
            boolean z2 = ((KeyguardStateControllerImpl) this.mKeyguardStateController).mOccluded || this.mKeyguardBypassController.onBiometricAuthenticated(biometricSourceType, z);
            if (((Boolean) ((SecureLockDeviceInteractor) this.mSecureLockDeviceInteractor.get()).isSecureLockDeviceEnabled().getValue()).booleanValue() && biometricSourceType == BiometricSourceType.FACE) {
                this.mLogger.d("Delaying face authenticated signal until user confirmation on the Secure Lock Device UI.");
                return;
            }
            if (z2) {
                this.mKeyguardViewMediator.userActivity();
                startWakeAndUnlock(biometricSourceType, z);
                this.mOplusBiometricUnlockController.onBiometricAuthenticated(i, biometricSourceType);
            } else {
                this.mLogger.d("onBiometricUnlocked aborted by bypass controller");
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricDetected(BiometricSourceType biometricSourceType) {
        Trace.beginSection("BiometricUnlockController#onBiometricDetected");
        if (this.mUpdateMonitor.useOplusBiometricUnlock() && biometricSourceType == BiometricSourceType.FINGERPRINT) {
            this.mOplusBiometricUnlockController.armFpTouchShowDelayIfNeeded();
        }
        if (!this.mUpdateMonitor.mGoingToSleep) {
            startWakeAndUnlock(3, BiometricUnlockSource.Companion.fromBiometricSourceType(biometricSourceType));
        }
        Trace.endSection();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricError(int i, String str, BiometricSourceType biometricSourceType) {
        this.mMetricsLogger.write(new LogMaker(1697).setType(15).setSubtype(toSubtype(biometricSourceType)).addTaggedData(1741, Integer.valueOf(i)));
        Optional optionalOfNullable = Optional.ofNullable((BiometricUiEvent) BiometricUiEvent.ERROR_EVENT_BY_SOURCE_TYPE.get(biometricSourceType));
        BiometricUnlockController$$ExternalSyntheticLambda0 biometricUnlockController$$ExternalSyntheticLambda0 = new BiometricUnlockController$$ExternalSyntheticLambda0(2);
        biometricUnlockController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        optionalOfNullable.ifPresent(biometricUnlockController$$ExternalSyntheticLambda0);
        BiometricSourceType biometricSourceType2 = BiometricSourceType.FINGERPRINT;
        boolean z = true;
        boolean z2 = biometricSourceType == biometricSourceType2 && (i == 7 || i == 9);
        if (z2) {
            this.mLogger.d("fingerprint locked out");
            startWakeAndUnlock(3, BiometricUnlockSource.Companion.fromBiometricSourceType(biometricSourceType));
            UI_EVENT_LOGGER.log(BiometricUiEvent.BIOMETRIC_BOUNCER_SHOWN, getSessionId());
        }
        BiometricSourceType biometricSourceType3 = BiometricSourceType.FACE;
        if (biometricSourceType != biometricSourceType3 || (i != 7 && i != 9)) {
            z = false;
        }
        if (this.mUpdateMonitor.useOplusBiometricUnlock()) {
            OplusBiometricUnlockControllerEx oplusBiometricUnlockControllerEx = this.mOplusBiometricUnlockController;
            if (z2 || z) {
                oplusBiometricUnlockControllerEx.vibrateError(z, false);
            }
            if (biometricSourceType == biometricSourceType3 && i == 3) {
                oplusBiometricUnlockControllerEx.vibrateShort();
            }
            if (biometricSourceType == biometricSourceType2 || z) {
                oplusBiometricUnlockControllerEx.handleOnBiometricError(biometricSourceType, this, i);
            }
        }
        releaseBiometricWakeLock();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardBouncerStateChanged(boolean z) {
        if (z) {
            return;
        }
        resetMode();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSideFpTouch(boolean z) {
        this.mOplusBiometricUnlockController.onSideFpTouch(z, this);
    }

    public final void releaseBiometricWakeLock() {
        if (this.mWakeLock != null) {
            Trace.beginSection("release wake-and-unlock");
            this.mHandler.removeCallbacks(this.mReleaseBiometricWakeLockRunnable);
            this.mLogger.i("releasing biometric wakelock");
            this.mWakeLock.release();
            this.mWakeLock = null;
            Trace.endSection();
        }
    }

    public final void resetMode() {
        this.mBiometricUnlockInteractor.setBiometricUnlockState(0, null);
        this.mMode = 0;
        this.mBiometricType = null;
        this.mNotificationShadeWindowController.setForceDozeBrightness(false);
        this.mOplusBiometricUnlockController.resetMode();
        Iterator it = ((HashSet) this.mBiometricUnlockEventsListeners).iterator();
        while (it.hasNext()) {
            ((CentralSurfacesImpl.AnonymousClass7) it.next()).onResetMode();
        }
        this.mNumConsecutiveFpFailures = 0;
        this.mLastFpFailureUptimeMillis = 0L;
    }

    public void setKeyguardViewController(KeyguardViewController keyguardViewController) {
        this.mKeyguardViewController = keyguardViewController;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startWakeAndUnlock(android.hardware.biometrics.BiometricSourceType r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.BiometricUnlockController.startWakeAndUnlock(android.hardware.biometrics.BiometricSourceType, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startWakeAndUnlock(int r14, com.android.systemui.keyguard.shared.model.BiometricUnlockSource r15) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.BiometricUnlockController.startWakeAndUnlock(int, com.android.systemui.keyguard.shared.model.BiometricUnlockSource):void");
    }
}
