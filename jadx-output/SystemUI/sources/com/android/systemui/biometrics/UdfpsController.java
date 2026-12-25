package com.android.systemui.biometrics;

import android.R;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Rect;
import android.hardware.biometrics.BiometricFingerprintConstants;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricSourceType;
import android.hardware.display.DisplayManager;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.hardware.fingerprint.IUdfpsOverlayController;
import android.hardware.fingerprint.IUdfpsOverlayControllerCallback;
import android.hardware.input.InputManager;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemProperties;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.util.LatencyTracker;
import com.android.internal.util.Preconditions;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.UserActivityNotifier;
import com.android.settingslib.media.InfoMediaManager$$ExternalSyntheticLambda4;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.biometrics.BiometricDisplayListener;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.biometrics.udfps.SinglePointerTouchProcessor;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.doze.DozeReceiver;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.phone.SystemUIDialogManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.Execution;
import com.android.systemui.util.concurrency.ExecutionImpl;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.SystemClock;
import com.google.android.msdl.domain.MSDLPlayer;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class UdfpsController implements DozeReceiver, Dumpable {
    public static final boolean AIDL_SUPPORT;

    @VisibleForTesting
    public static final VibrationAttributes LOCK_ICON_VIBRATION_ATTRIBUTES;

    @VisibleForTesting
    public static final VibrationAttributes UDFPS_VIBRATION_ATTRIBUTES;
    public final AccessibilityManager mAccessibilityManager;
    public UdfpsController$$ExternalSyntheticLambda2 mAodInterruptRunnable;
    public boolean mAttemptedToDismissKeyguard;
    public Runnable mAuthControllerUpdateUdfpsLocation;
    public final Executor mBiometricExecutor;
    public final AnonymousClass4 mBroadcastReceiver;
    public ExecutorImpl.ExecutionToken mCancelAodFingerUpAction;
    public final Context mContext;
    public final OplusBiometricAuthControllerEx mControl;
    public final Lazy mDefaultUdfpsTouchOverlayViewModel;
    public final DeviceEntryFaceAuthInteractor mDeviceEntryFaceAuthInteractor;
    public final Lazy mDeviceEntryUdfpsTouchOverlayViewModel;
    public final Execution mExecution;
    public final FalsingManager mFalsingManager;
    public final DelayableExecutor mFgExecutor;
    public final FingerprintManager mFingerprintManager;
    public final boolean mIgnoreRefreshRate;
    public final LayoutInflater mInflater;
    public final InputManager mInputManager;
    public boolean mIsAodInterruptActive;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardTransitionInteractor mKeyguardTransitionInteractor;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final StatusBarKeyguardViewManager mKeyguardViewManager;
    public long mLastTouchInteractionTime;
    public final LatencyTracker mLatencyTracker;
    public boolean mOnFingerDown;

    @VisibleForTesting
    final BiometricDisplayListener mOrientationListener;
    public UdfpsControllerOverlay mOverlay;
    public final AnonymousClass3 mOverlayAttachStateListener;
    public final PowerInteractor mPowerInteractor;
    public final Lazy mPromptUdfpsTouchOverlayViewModel;
    public final Lazy mSceneInteractorLazy;
    public final CoroutineScope mScope;
    public final AnonymousClass1 mScreenObserver;

    @VisibleForTesting
    FingerprintSensorPropertiesInternal mSensorProps;
    public final SessionTracker mSessionTracker;
    public final StatusBarStateController mStatusBarStateController;
    public final SystemClock mSystemClock;
    public final SinglePointerTouchProcessor mTouchProcessor;
    public UdfpsDisplayModeProvider mUdfpsDisplayMode;
    public final UdfpsOverlayInteractor mUdfpsOverlayInteractor;
    public final UserActivityNotifier mUserActivityNotifier;
    public final VibratorHelper mVibrator;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final AnonymousClass2 mWakefulnessLifecycleObserver;
    public final WindowManager mWindowManager;

    @VisibleForTesting
    UdfpsOverlayParams mOverlayParams = new UdfpsOverlayParams();
    public int mActivePointerId = -1;
    public boolean mPointerPilfered = false;
    public final Set mCallbacks = new HashSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.UdfpsController$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements ScreenLifecycle.Observer {
        public /* synthetic */ UdfpsController this$0;

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOff() {
        }

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOn() {
            UdfpsController$$ExternalSyntheticLambda2 udfpsController$$ExternalSyntheticLambda2 = this.this$0.mAodInterruptRunnable;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.UdfpsController$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ UdfpsController this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            UdfpsController udfpsController = this.this$0;
            udfpsController.mLatencyTracker.onActionCancel(35);
            udfpsController.mLatencyTracker.onActionStart(35);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.UdfpsController$3, reason: invalid class name */
    public final class AnonymousClass3 implements View.OnAttachStateChangeListener {
        public /* synthetic */ UdfpsController this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.this$0.mLatencyTracker.onActionEnd(35);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        void onFingerDown();

        void onFingerUp();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class UdfpsOverlayController extends IUdfpsOverlayController.Stub {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.UdfpsController$UdfpsOverlayController$1, reason: invalid class name */
        /* loaded from: classes6.dex */
        public final class AnonymousClass1 extends BiometricPrompt.AuthenticationCallback {
        }

        public UdfpsOverlayController() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$hideUdfpsOverlay$2() {
            if (UdfpsController.this.mKeyguardUpdateMonitor.isFingerprintDetectionRunning()) {
                Log.d("UdfpsController", "hiding udfps overlay when mKeyguardUpdateMonitor.isFingerprintDetectionRunning()=true");
            }
            UdfpsController.this.hideUdfpsOverlay();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAcquired$3() {
            Iterator it = ((HashSet) UdfpsController.this.mCallbacks).iterator();
            while (it.hasNext()) {
                ((Callback) it.next()).onFingerDown();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAcquired$4() {
            Iterator it = ((HashSet) UdfpsController.this.mCallbacks).iterator();
            while (it.hasNext()) {
                ((Callback) it.next()).onFingerUp();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onAcquired$5(int i, int i2) {
            UdfpsDisplayModeProvider udfpsDisplayModeProvider;
            UdfpsControllerOverlay udfpsControllerOverlay = UdfpsController.this.mOverlay;
            if (udfpsControllerOverlay == null) {
                Log.e("UdfpsController", "Null request when onAcquired for sensorId: " + i + " acquiredInfo=" + i2);
                return;
            }
            udfpsControllerOverlay.getTouchOverlay();
            UdfpsController udfpsController = UdfpsController.this;
            if (udfpsController.isOptical() && (udfpsDisplayModeProvider = udfpsController.mUdfpsDisplayMode) != null) {
                udfpsDisplayModeProvider.disable(null);
            }
            UdfpsController.this.tryAodSendFingerUp();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$setDebugMessage$6() {
            UdfpsControllerOverlay udfpsControllerOverlay = UdfpsController.this.mOverlay;
            if (udfpsControllerOverlay != null) {
                udfpsControllerOverlay.getTouchOverlay();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Boolean lambda$showUdfpsOverlay$0(long j, View view, MotionEvent motionEvent) {
            return Boolean.valueOf(UdfpsController.m5487$$Nest$monTouch(UdfpsController.this, j, motionEvent));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$showUdfpsOverlay$1(long j, int i, IUdfpsOverlayControllerCallback iUdfpsOverlayControllerCallback) {
            UdfpsController udfpsController = UdfpsController.this;
            LayoutInflater layoutInflater = udfpsController.mInflater;
            WindowManager windowManager = udfpsController.mWindowManager;
            AccessibilityManager accessibilityManager = udfpsController.mAccessibilityManager;
            KeyguardUpdateMonitor keyguardUpdateMonitor = udfpsController.mKeyguardUpdateMonitor;
            KeyguardStateController keyguardStateController = udfpsController.mKeyguardStateController;
            UdfpsDisplayModeProvider udfpsDisplayModeProvider = udfpsController.mUdfpsDisplayMode;
            UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda2 udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda2 = new UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda2();
            udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda2.f$0 = this;
            udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda2.f$1 = j;
            VarHandle.storeStoreFence();
            udfpsController.showUdfpsOverlay(new UdfpsControllerOverlay(layoutInflater, windowManager, accessibilityManager, keyguardUpdateMonitor, keyguardStateController, udfpsDisplayModeProvider, j, i, iUdfpsOverlayControllerCallback, udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda2, udfpsController.mKeyguardTransitionInteractor, udfpsController.mDeviceEntryUdfpsTouchOverlayViewModel, udfpsController.mDefaultUdfpsTouchOverlayViewModel, udfpsController.mPromptUdfpsTouchOverlayViewModel, udfpsController.mUdfpsOverlayInteractor, udfpsController.mPowerInteractor, udfpsController.mScope, udfpsController.mSceneInteractorLazy));
        }

        public void debugBiometricPrompt() {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            BiometricPrompt biometricPromptBuild = new BiometricPrompt.Builder(UdfpsController.this.mContext).setTitle("Test").setDeviceCredentialAllowed(true).setAllowBackgroundAuthentication(true).build();
            Handler handler = new Handler(Looper.getMainLooper());
            CancellationSignal cancellationSignal = new CancellationSignal();
            InfoMediaManager$$ExternalSyntheticLambda4 infoMediaManager$$ExternalSyntheticLambda4 = new InfoMediaManager$$ExternalSyntheticLambda4();
            infoMediaManager$$ExternalSyntheticLambda4.f$0 = handler;
            VarHandle.storeStoreFence();
            biometricPromptBuild.authenticate(cancellationSignal, infoMediaManager$$ExternalSyntheticLambda4, anonymousClass1);
        }

        public void debugOnTouch(MotionEvent motionEvent) throws Resources.NotFoundException {
            UdfpsControllerOverlay udfpsControllerOverlay = UdfpsController.this.mOverlay;
            UdfpsController.m5487$$Nest$monTouch(UdfpsController.this, udfpsControllerOverlay != null ? udfpsControllerOverlay.getRequestId() : 0L, motionEvent);
        }

        public void debugOnUiReady(int i) {
            UdfpsControllerOverlay udfpsControllerOverlay = UdfpsController.this.mOverlay;
            UdfpsController.this.mFingerprintManager.onUdfpsUiEvent(2, udfpsControllerOverlay != null ? udfpsControllerOverlay.getRequestId() : 0L, i);
        }

        public void debugSetIgnoreDisplayTouches(boolean z) {
            UdfpsControllerOverlay udfpsControllerOverlay = UdfpsController.this.mOverlay;
            long requestId = udfpsControllerOverlay != null ? udfpsControllerOverlay.getRequestId() : 0L;
            UdfpsController udfpsController = UdfpsController.this;
            udfpsController.mFingerprintManager.setIgnoreDisplayTouches(requestId, udfpsController.mSensorProps.sensorId, z);
        }

        public Rect getSensorBounds() {
            return UdfpsController.this.mOverlayParams.getSensorBounds();
        }

        public void hideUdfpsOverlay(int i) {
            UdfpsController udfpsController = UdfpsController.this;
            if (udfpsController.mControl != null) {
                Log.d("UdfpsController", "hideUdfpsOverlay");
                UdfpsController.this.mControl.hideUdfpsOverlay();
                return;
            }
            DelayableExecutor delayableExecutor = udfpsController.mFgExecutor;
            UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0 udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0 = new UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0(0);
            udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0);
        }

        public void onAcquired(int i, int i2) {
            UdfpsController udfpsController = UdfpsController.this;
            int i3 = 2;
            if (udfpsController.mSensorProps.sensorType == 2) {
                if (i2 == 7) {
                    DelayableExecutor delayableExecutor = udfpsController.mFgExecutor;
                    UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0 udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0 = new UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0(1);
                    udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor).execute(udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0);
                } else {
                    DelayableExecutor delayableExecutor2 = udfpsController.mFgExecutor;
                    UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0 udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda02 = new UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0(i3);
                    udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda02.f$0 = this;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor2).execute(udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda02);
                }
            }
            if (BiometricFingerprintConstants.shouldDisableUdfpsDisplayMode(i2)) {
                DelayableExecutor delayableExecutor3 = UdfpsController.this.mFgExecutor;
                UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda5 udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda5 = new UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda5();
                udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda5.f$0 = this;
                udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda5.f$1 = i;
                udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda5.f$2 = i2;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor3).execute(udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda5);
            }
        }

        public void onEnrollmentHelp(int i) {
        }

        public void onEnrollmentProgress(int i, int i2) {
        }

        public void setDebugMessage(int i, String str) {
            DelayableExecutor delayableExecutor = UdfpsController.this.mFgExecutor;
            UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0 udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0 = new UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0(3);
            udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0);
        }

        public void showUdfpsOverlay(long j, int i, int i2, IUdfpsOverlayControllerCallback iUdfpsOverlayControllerCallback) {
            UdfpsController udfpsController = UdfpsController.this;
            if (udfpsController.mControl != null) {
                if (!UdfpsController.AIDL_SUPPORT) {
                    KeyguardUpdateMonitor keyguardUpdateMonitor = udfpsController.mKeyguardUpdateMonitor;
                    keyguardUpdateMonitor.getClass();
                    if (!keyguardUpdateMonitor.isUnlockingWithBiometricAllowed(BiometricSourceType.FINGERPRINT) && (i2 == 8 || i2 == 9)) {
                        return;
                    }
                }
                Log.d("UdfpsController", "showUdfpsOverlay");
                UdfpsController.this.mControl.showUdfpsOverlay(i2);
                return;
            }
            udfpsController.mUdfpsOverlayInteractor.setRequestId(j);
            DelayableExecutor delayableExecutor = UdfpsController.this.mFgExecutor;
            UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1 udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1 = new UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1();
            udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1.f$0 = this;
            udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1.f$1 = j;
            udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1.f$2 = i2;
            udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1.f$3 = iUdfpsOverlayControllerCallback;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x024d  */
    /* renamed from: -$$Nest$monTouch, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m5487$$Nest$monTouch(com.android.systemui.biometrics.UdfpsController r25, long r26, android.view.MotionEvent r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.UdfpsController.m5487$$Nest$monTouch(com.android.systemui.biometrics.UdfpsController, long, android.view.MotionEvent):boolean");
    }

    static {
        AIDL_SUPPORT = "1".equals(SystemProperties.get("vendor.fingerprint.aidl.support", "0")) || "vsoc_arm64".equals(SystemProperties.get("ro.soc.model"));
        UDFPS_VIBRATION_ATTRIBUTES = new VibrationAttributes.Builder().setUsage(65).build();
        LOCK_ICON_VIBRATION_ATTRIBUTES = new VibrationAttributes.Builder().setUsage(18).build();
        VibrationEffect.get(0);
    }

    public UdfpsController(Context context, Execution execution, LayoutInflater layoutInflater, FingerprintManager fingerprintManager, WindowManager windowManager, StatusBarStateController statusBarStateController, DelayableExecutor delayableExecutor, StatusBarKeyguardViewManager statusBarKeyguardViewManager, DumpManager dumpManager, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingManager falsingManager, PowerManager powerManager, AccessibilityManager accessibilityManager, ScreenLifecycle screenLifecycle, VibratorHelper vibratorHelper, UdfpsHapticsSimulator udfpsHapticsSimulator, UdfpsShell udfpsShell, KeyguardStateController keyguardStateController, DisplayManager displayManager, Handler handler, ConfigurationController configurationController, SystemClock systemClock, SystemUIDialogManager systemUIDialogManager, LatencyTracker latencyTracker, ActivityTransitionAnimator activityTransitionAnimator, Executor executor, PrimaryBouncerInteractor primaryBouncerInteractor, ShadeInteractor shadeInteractor, SinglePointerTouchProcessor singlePointerTouchProcessor, SessionTracker sessionTracker, AlternateBouncerInteractor alternateBouncerInteractor, InputManager inputManager, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, SelectedUserInteractor selectedUserInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, Lazy lazy, Lazy lazy2, Lazy lazy3, UdfpsOverlayInteractor udfpsOverlayInteractor, PowerInteractor powerInteractor, CoroutineScope coroutineScope, UserActivityNotifier userActivityNotifier, Lazy lazy4, MSDLPlayer mSDLPlayer, Lazy lazy5) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOverlayAttachStateListener = anonymousClass3;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.biometrics.UdfpsController.4
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                UdfpsControllerOverlay udfpsControllerOverlay = UdfpsController.this.mOverlay;
                if (udfpsControllerOverlay == null || udfpsControllerOverlay.getRequestReason() == 4 || UdfpsController.this.mKeyguardUpdateMonitor.isFingerprintDetectionRunning() || !"android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                    return;
                }
                String stringExtra = intent.getStringExtra("reason");
                if (stringExtra == null) {
                    stringExtra = "unknown";
                }
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("ACTION_CLOSE_SYSTEM_DIALOGS received, reason: ", stringExtra, ", mRequestReason: ");
                sbM.append(UdfpsController.this.mOverlay.getRequestReason());
                Log.d("UdfpsController", sbM.toString());
                UdfpsController.this.mOverlay.cancel();
                UdfpsController.this.hideUdfpsOverlay();
            }
        };
        this.mContext = context;
        this.mExecution = execution;
        this.mVibrator = vibratorHelper;
        this.mInflater = layoutInflater;
        this.mUserActivityNotifier = userActivityNotifier;
        this.mIgnoreRefreshRate = context.getResources().getBoolean(R.bool.config_predictShowStartingSurface);
        FingerprintManager fingerprintManager2 = (FingerprintManager) Preconditions.checkNotNull(fingerprintManager);
        this.mFingerprintManager = fingerprintManager2;
        this.mWindowManager = windowManager;
        this.mFgExecutor = delayableExecutor;
        this.mStatusBarStateController = statusBarStateController;
        this.mKeyguardStateController = keyguardStateController;
        this.mKeyguardViewManager = statusBarKeyguardViewManager;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mFalsingManager = falsingManager;
        this.mAccessibilityManager = accessibilityManager;
        screenLifecycle.mObservers.add(anonymousClass1);
        screenLifecycle.getScreenState();
        this.mSystemClock = systemClock;
        this.mLatencyTracker = latencyTracker;
        this.mControl = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController();
        this.mSensorProps = new FingerprintSensorPropertiesInternal(-1, 0, 0, new ArrayList(), 0, false);
        this.mBiometricExecutor = executor;
        this.mUdfpsOverlayInteractor = udfpsOverlayInteractor;
        this.mPowerInteractor = powerInteractor;
        this.mScope = coroutineScope;
        this.mInputManager = inputManager;
        this.mKeyguardTransitionInteractor = keyguardTransitionInteractor;
        this.mTouchProcessor = singlePointerTouchProcessor;
        this.mSessionTracker = sessionTracker;
        this.mDeviceEntryUdfpsTouchOverlayViewModel = lazy;
        this.mDefaultUdfpsTouchOverlayViewModel = lazy2;
        this.mPromptUdfpsTouchOverlayViewModel = lazy3;
        this.mSceneInteractorLazy = lazy5;
        dumpManager.registerDumpable("UdfpsController", this);
        BiometricDisplayListener.SensorType.UnderDisplayFingerprint underDisplayFingerprint = BiometricDisplayListener.SensorType.UnderDisplayFingerprint.INSTANCE;
        UdfpsController$$ExternalSyntheticLambda0 udfpsController$$ExternalSyntheticLambda0 = new UdfpsController$$ExternalSyntheticLambda0();
        udfpsController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOrientationListener = new BiometricDisplayListener(context, displayManager, handler, underDisplayFingerprint, udfpsController$$ExternalSyntheticLambda0);
        this.mDeviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        UdfpsOverlayController udfpsOverlayController = new UdfpsOverlayController();
        fingerprintManager2.setUdfpsOverlayController(udfpsOverlayController);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        ((BroadcastDispatcher) DependencyEx.sDependency.getDependency(BroadcastDispatcher.class)).registerReceiver(broadcastReceiver, intentFilter, null, null, 2);
        udfpsHapticsSimulator.setUdfpsController(this);
        udfpsShell.setUdfpsOverlayController(udfpsOverlayController);
        WakefulnessLifecycle wakefulnessLifecycle = (WakefulnessLifecycle) lazy4.get();
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        if (wakefulnessLifecycle != null) {
            wakefulnessLifecycle.mObservers.add(anonymousClass2);
        }
    }

    private int getBiometricSessionType() {
        UdfpsControllerOverlay udfpsControllerOverlay = this.mOverlay;
        if (udfpsControllerOverlay == null) {
            return -1;
        }
        int requestReason = udfpsControllerOverlay.getRequestReason();
        if (requestReason == 1 || requestReason == 2) {
            return 4;
        }
        if (requestReason != 3) {
            return requestReason != 4 ? -1 : 1;
        }
        return 2;
    }

    @VisibleForTesting
    public void cancelAodSendFingerUpAction() {
        this.mIsAodInterruptActive = false;
        ExecutorImpl.ExecutionToken executionToken = this.mCancelAodFingerUpAction;
        if (executionToken != null) {
            executionToken.run();
            this.mCancelAodFingerUpAction = null;
        }
    }

    @Override // com.android.systemui.doze.DozeReceiver
    public final void dozeTimeTick() {
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) throws Resources.NotFoundException {
        int integer = this.mContext.getResources().getInteger(R.integer.device_idle_light_idle_to_ms);
        printWriter.println("mSensorProps=(" + this.mSensorProps + ")");
        OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("touchConfigId: "), integer, printWriter);
    }

    public final void hideUdfpsOverlay() {
        UdfpsController udfpsController;
        ((ExecutionImpl) this.mExecution).assertIsMainThread();
        UdfpsControllerOverlay udfpsControllerOverlay = this.mOverlay;
        if (udfpsControllerOverlay != null) {
            if (udfpsControllerOverlay.getTouchOverlay() != null) {
                udfpsController = this;
                udfpsController.onFingerUp(this.mOverlay.getRequestId(), -1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, false);
            } else {
                udfpsController = this;
            }
            udfpsController.mOverlay.hide();
            udfpsController.mKeyguardViewManager.hideAlternateBouncer(true);
        } else {
            udfpsController = this;
        }
        udfpsController.mOverlay = null;
        udfpsController.mOrientationListener.disable();
    }

    public final boolean isOptical() {
        return this.mSensorProps.sensorType == 3;
    }

    public final void onFingerUp(long j, int i, float f, float f2, float f3, float f4, float f5, long j2, long j3, boolean z) {
        UdfpsDisplayModeProvider udfpsDisplayModeProvider;
        ((ExecutionImpl) this.mExecution).assertIsMainThread();
        this.mActivePointerId = -1;
        if (this.mOnFingerDown) {
            this.mFingerprintManager.onPointerUp(j, this.mSensorProps.sensorId, i, f, f2, f3, f4, f5, j2, j3, z);
            if (isOptical()) {
                Iterator it = ((HashSet) this.mCallbacks).iterator();
                while (it.hasNext()) {
                    ((Callback) it.next()).onFingerUp();
                }
            }
        }
        this.mOnFingerDown = false;
        if (isOptical() && (udfpsDisplayModeProvider = this.mUdfpsDisplayMode) != null) {
            udfpsDisplayModeProvider.disable(null);
        }
        cancelAodSendFingerUpAction();
    }

    @VisibleForTesting
    public void playStartHaptic() {
        if (this.mAccessibilityManager.isTouchExplorationEnabled()) {
            UdfpsControllerOverlay udfpsControllerOverlay = this.mOverlay;
            if (udfpsControllerOverlay == null || udfpsControllerOverlay.getTouchOverlay() == null) {
                Log.e("UdfpsController", "No haptics played. Could not obtain overlay view to performvibration. Either the controller overlay is null or has no view");
                return;
            }
            View touchOverlay = this.mOverlay.getTouchOverlay();
            this.mVibrator.getClass();
            touchOverlay.performHapticFeedback(6);
        }
    }

    public void setAuthControllerUpdateUdfpsLocation(Runnable runnable) {
        this.mAuthControllerUpdateUdfpsLocation = runnable;
    }

    public void setUdfpsDisplayMode(UdfpsDisplayModeProvider udfpsDisplayModeProvider) {
        this.mUdfpsDisplayMode = udfpsDisplayModeProvider;
    }

    public final void showUdfpsOverlay(UdfpsControllerOverlay udfpsControllerOverlay) {
        ((ExecutionImpl) this.mExecution).assertIsMainThread();
        if (this.mOverlay != null) {
            Log.d("UdfpsController", "showUdfpsOverlay | the overlay is already showing");
            return;
        }
        this.mOverlay = udfpsControllerOverlay;
        int requestReason = udfpsControllerOverlay.getRequestReason();
        if (requestReason == 4 && !this.mKeyguardUpdateMonitor.isFingerprintDetectionRunning()) {
            Log.d("UdfpsController", "Attempting to showUdfpsOverlay when fingerprint detection isn't running on keyguard. Skip show.");
            return;
        }
        if (!udfpsControllerOverlay.show(this.mOverlayParams, this.mWakefulnessLifecycle == null ? null : this.mOverlayAttachStateListener)) {
            Log.d("UdfpsController", "showUdfpsOverlay | the overlay is already showing");
            return;
        }
        ExifInterface$$ExternalSyntheticOutline1.m(requestReason, "showUdfpsOverlay | adding window reason=", "UdfpsController");
        this.mOnFingerDown = false;
        this.mAttemptedToDismissKeyguard = false;
        this.mOrientationListener.enable();
        FingerprintManager fingerprintManager = this.mFingerprintManager;
        if (fingerprintManager != null) {
            fingerprintManager.onUdfpsUiEvent(1, udfpsControllerOverlay.getRequestId(), this.mSensorProps.sensorId);
        }
    }

    @VisibleForTesting
    public void tryAodSendFingerUp() {
        if (this.mIsAodInterruptActive) {
            cancelAodSendFingerUpAction();
            UdfpsControllerOverlay udfpsControllerOverlay = this.mOverlay;
            if (udfpsControllerOverlay == null || udfpsControllerOverlay.getTouchOverlay() == null) {
                return;
            }
            long requestId = this.mOverlay.getRequestId();
            this.mOverlay.getTouchOverlay();
            onFingerUp(requestId, -1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, false);
        }
    }
}
