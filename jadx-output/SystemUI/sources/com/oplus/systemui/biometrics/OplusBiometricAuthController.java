package com.oplus.systemui.biometrics;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.hardware.SensorPrivacyManager;
import android.hardware.biometrics.BiometricSourceType;
import android.hardware.face.FaceManager;
import android.hardware.face.OplusFaceManager;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.android.internal.app.AssistUtils;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.OplusKeyguardViewMediatorEx;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx;
import com.android.systemui.keyguard.tips.IOplusKeyguardTipsShowCallback;
import com.android.systemui.keyguard.tips.OplusKeyguardTipsController;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.ShadeExpansionStateManager;
import com.android.systemui.statusbar.OlockStateUtil;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.theme.ThemeOverlayControllerEx;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import com.oplus.keyguard.utils.OplusSwitchUserUtil;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplus.systemui.aod.common.IDreamPolicy;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.biometrics.face.FaceSwitchHelper;
import com.oplus.systemui.biometrics.face.FaceThreadUtil;
import com.oplus.systemui.biometrics.face.KeyguardFaceUnlockHelper;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.FingerprintStateHelper;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.biometrics.finger.KeyguardFpUnlockHelper;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerOverlayUtils;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper;
import com.oplus.systemui.biometrics.finger.udfps.OplusBlindUnlockController;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.OplusQuickLaunchHelper;
import com.oplus.systemui.common.flavor.OplusFlavorManager;
import com.oplus.systemui.keyguard.OplusKeyguardStudySpace;
import com.oplus.systemui.keyguard.lockdead.LockDeadUtil;
import com.oplus.systemui.keyguard.telephony.SimStateHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager;
import com.oplus.systemui.utils.OplusThemeController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.utils.Util;
import com.oplusos.systemui.util.OpUtils;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusBiometricAuthController extends OplusBiometricAuthControllerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusBiometricAuthContr";
    private SparseBooleanArray allAuthenticatorsRegistered;
    private final AssistUtils assistUtils;
    private final Lazy authController;
    private OplusBlindUnlockController blindUnlockController;
    private final BroadcastDispatcher broadcastDispatcher;
    private final ConfigurationController configurationController;
    private final Context context;
    private final CoroutineScope coroutineScope;
    private final DevicePolicyManager devicePolicyManager;
    private final DumpManager dumpManager;
    private final FaceManager faceManager;
    public boolean fingerprintAuthenticated;
    private final FingerprintManager fingerprintManager;
    private final kotlin.Lazy fpUnlockHelper$delegate;
    public volatile boolean isImmersed;
    public volatile boolean isPendingFpShow;
    private final Lazy keyguardStateControllerLazy;
    private final Lazy keyguardUpdateMonitorLazy;
    private final Lazy keyguardViewMediatorLazy;
    private final Lazy lockIconTipsController;
    private final LockPatternUtils lockPatternUtils;
    private final Lazy lockScreenExtStateControllerLazy;
    private final Lazy lockScreenNotificationExtStateManagerLazy;
    private final kotlin.Lazy mFaceUnlockHelper$delegate;
    private final Lazy notificationStackScrollLayoutControllerLazy;
    private volatile OnScreenFingerprintUiMech onScreenFingerprintUiMech;
    private final Lazy oplusFlavorManagerLazy;
    private final Lazy oplusKeyguardBottomAreaControllerLazy;
    private final Lazy oplusKeyguardStyleBaseUIControllerLazy;
    private final Lazy oplusKeyguardVibratorHelperLazy;
    private final Lazy oplusSwitchUserUtilLazy;
    private final Lazy oplusThemeController;
    private final CopyOnWriteArrayList<OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener> pendingVisibilityListeners;
    private final Lazy pictorialMediator;
    private final ScreenLifecycle screenLifecycle;
    private final SensorManager sensorManager;
    private final ShadeExpansionStateManager shadeExpansionStateManager;
    private volatile CountDownLatch showUdfpsOverlayLatch;
    private final Lazy statusBarKeyguardViewManager;
    private final Lazy statusBarKeyguardViewManagerLazy;
    private final Lazy statusBarStateControllerLazy;
    private final ThemeOverlayControllerEx themeOverlayController;
    private final OplusBiometricAuthController$unoccludeAnimRunningStateCallback$1 unoccludeAnimRunningStateCallback;
    private final WakefulnessLifecycle wakefulnessLifecycle;
    private final WindowManager windowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.OplusBiometricAuthController$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.biometrics.OplusBiometricAuthController$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public final class C06781 implements FlowCollector {
            public /* synthetic */ OplusBiometricAuthController this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Handler opticalUiUpdateHandler;
                ILockScreenExtStateController.ExtStateEvent extStateEvent = (ILockScreenExtStateController.ExtStateEvent) obj;
                OplusBiometricAuthController oplusBiometricAuthController = this.this$0;
                if (extStateEvent.getNewState() == 2 && extStateEvent.getOldState() != 2 && ((KeyguardUpdateMonitor) oplusBiometricAuthController.keyguardUpdateMonitorLazy.get()).mIsDreaming && AODDisplayUtil.getInstance(oplusBiometricAuthController.context).isPanoramicProcessWithBackLightAnimation() && (opticalUiUpdateHandler = KeyguardFingerprintUtils.INSTANCE.getOpticalUiUpdateHandler()) != null) {
                    RunnableC20151 runnableC20151 = new RunnableC20151(1);
                    runnableC20151.this$0 = oplusBiometricAuthController;
                    VarHandle.storeStoreFence();
                    opticalUiUpdateHandler.post(runnableC20151);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusBiometricAuthController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow extStateEvent = ((LockScreenNotificationExtStateManager) OplusBiometricAuthController.this.lockScreenNotificationExtStateManagerLazy.get()).getExtStateEvent();
                OplusBiometricAuthController oplusBiometricAuthController = OplusBiometricAuthController.this;
                C06781 c06781 = new C06781();
                c06781.this$0 = oplusBiometricAuthController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (extStateEvent.collect(c06781, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.OplusBiometricAuthController$hideUdfpsOverlay$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20151 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusBiometricAuthController this$0;

        public /* synthetic */ RunnableC20151(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0.onScreenFingerprintUiMech;
                    if (onScreenFingerprintUiMech != null) {
                        onScreenFingerprintUiMech.hideUdfpsOverlay$1();
                        return;
                    }
                    return;
                case 1:
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech2 = this.this$0.onScreenFingerprintUiMech;
                    if (onScreenFingerprintUiMech2 != null) {
                        onScreenFingerprintUiMech2.notifyHideAodIcon();
                        return;
                    }
                    return;
                case 2:
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech3 = this.this$0.onScreenFingerprintUiMech;
                    if (onScreenFingerprintUiMech3 != null) {
                        onScreenFingerprintUiMech3.notifyShowAodIcon();
                        return;
                    }
                    return;
                case 3:
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech4 = this.this$0.onScreenFingerprintUiMech;
                    if (onScreenFingerprintUiMech4 != null) {
                        synchronized (onScreenFingerprintUiMech4) {
                            onScreenFingerprintUiMech4.showInAOD = -1;
                        }
                        return;
                    }
                    return;
                default:
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech5 = this.this$0.onScreenFingerprintUiMech;
                    if (onScreenFingerprintUiMech5 != null) {
                        onScreenFingerprintUiMech5.startToAnimInDream();
                        return;
                    }
                    return;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.OplusBiometricAuthController$showOrHideFingerprintIconTemporarily$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20161 implements Runnable {
        public /* synthetic */ boolean $isShow;
        public /* synthetic */ String $reason;
        public /* synthetic */ OplusBiometricAuthController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            boolean z = this.$isShow;
            OplusBiometricAuthController oplusBiometricAuthController = this.this$0;
            if (z) {
                OnScreenFingerprintUiMech onScreenFingerprintUiMech = oplusBiometricAuthController.onScreenFingerprintUiMech;
                if (onScreenFingerprintUiMech != null) {
                    onScreenFingerprintUiMech.showFingerprintIconTemporarily(this.$reason);
                    return;
                }
                return;
            }
            OnScreenFingerprintUiMech onScreenFingerprintUiMech2 = oplusBiometricAuthController.onScreenFingerprintUiMech;
            if (onScreenFingerprintUiMech2 != null) {
                onScreenFingerprintUiMech2.hideFingerprintIconTemporarily(this.$reason);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.OplusBiometricAuthController$showUdfpsOverlay$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20171 implements Runnable {
        public /* synthetic */ int $reason;
        public /* synthetic */ OplusBiometricAuthController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$reason == 4) {
                ((KeyguardStateController) this.this$0.keyguardStateControllerLazy.get()).getEx().getClass();
            }
            if (this.$reason == 4 && this.this$0.isFpClientStop()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusBiometricAuthContr-->[showUdfpsOverlay] client stopped");
                }
                return;
            }
            OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0.onScreenFingerprintUiMech;
            if (onScreenFingerprintUiMech != null) {
                int i = this.$reason;
                OplusLockIconView$$ExternalSyntheticOutline0.m(i, "showUdfpsOverlay reason=", "OnScreenFingerprintUiMech");
                boolean z = true;
                switch (i) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        onScreenFingerprintUiMech.fpShowReason = i;
                        if (i != 0 && i != 1 && i != 2) {
                            z = false;
                        }
                        onScreenFingerprintUiMech.fpIconShow(i, z);
                        break;
                    case 7:
                    default:
                        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "showUdfpsOverlay unsupported reason = ", "OnScreenFingerprintUiMech");
                        break;
                    case 8:
                        onScreenFingerprintUiMech.onFpTouch(true);
                        IDreamPolicy iDreamPolicy = DreamHelper.getInstance().mDreamPolicy;
                        if (iDreamPolicy != null) {
                            iDreamPolicy.onFpTouchDown();
                        }
                        OnScreenFingerprintUiMech.AnonymousClass1 anonymousClass1 = new OnScreenFingerprintUiMech.AnonymousClass1(21);
                        anonymousClass1.this$0 = onScreenFingerprintUiMech;
                        VarHandle.storeStoreFence();
                        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
                        break;
                    case 9:
                    case 10:
                        onScreenFingerprintUiMech.onFpTouch(false);
                        IDreamPolicy iDreamPolicy2 = DreamHelper.getInstance().mDreamPolicy;
                        if (iDreamPolicy2 != null) {
                            iDreamPolicy2.onFpTouchUp();
                            break;
                        }
                        break;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.OplusBiometricAuthController$showUdfpsOverlayReset$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20181 implements Runnable {
        public /* synthetic */ OnScreenFpSwitchHelper $onScreenFpSwitchHelper;
        public /* synthetic */ OplusBiometricAuthController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OnScreenFingerprintUiMech onScreenFingerprintUiMech;
            OnScreenFingerprintUiMech onScreenFingerprintUiMech2 = this.this$0.onScreenFingerprintUiMech;
            if (onScreenFingerprintUiMech2 != null) {
                OnScreenFpSwitchHelper onScreenFpSwitchHelper = this.$onScreenFpSwitchHelper;
                boolean z = true;
                if ((onScreenFpSwitchHelper == null || !onScreenFpSwitchHelper.isCustomFpIcon) && ((onScreenFingerprintUiMech = this.this$0.onScreenFingerprintUiMech) == null || !onScreenFingerprintUiMech.getFadeInAnimState())) {
                    z = false;
                }
                onScreenFingerprintUiMech2.setNeedDoFadeInAnimation(z);
            }
        }
    }

    public static KeyguardFaceUnlockHelper $r8$lambda$ez3WOKzIDr_G34qxPFgoGsSXglc(OplusBiometricAuthController oplusBiometricAuthController) {
        Context context = oplusBiometricAuthController.context;
        KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) oplusBiometricAuthController.keyguardUpdateMonitorLazy.get();
        ConfigurationController configurationController = oplusBiometricAuthController.configurationController;
        SensorManager sensorManager = oplusBiometricAuthController.sensorManager;
        WindowManager windowManager = oplusBiometricAuthController.windowManager;
        WakefulnessLifecycle wakefulnessLifecycle = oplusBiometricAuthController.wakefulnessLifecycle;
        ScreenLifecycle screenLifecycle = oplusBiometricAuthController.screenLifecycle;
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = (StatusBarKeyguardViewManager) oplusBiometricAuthController.statusBarKeyguardViewManagerLazy.get();
        BroadcastDispatcher broadcastDispatcher = oplusBiometricAuthController.broadcastDispatcher;
        KeyguardStateController keyguardStateController = (KeyguardStateController) oplusBiometricAuthController.keyguardStateControllerLazy.get();
        Lazy lazy = oplusBiometricAuthController.oplusKeyguardVibratorHelperLazy;
        Lazy lazy2 = oplusBiometricAuthController.oplusSwitchUserUtilLazy;
        Lazy lazy3 = oplusBiometricAuthController.keyguardViewMediatorLazy;
        Lazy lazy4 = oplusBiometricAuthController.oplusFlavorManagerLazy;
        KeyguardFaceUnlockHelper keyguardFaceUnlockHelper = new KeyguardFaceUnlockHelper();
        keyguardFaceUnlockHelper.mNeedRetryFaceAuth = new AtomicBoolean(false);
        keyguardFaceUnlockHelper.mExternallyEnabled = true;
        keyguardFaceUnlockHelper.mHasInit = false;
        keyguardFaceUnlockHelper.mIsDebugLog = SystemProperties.getBoolean("debug.systemui.faceunlock", false);
        keyguardFaceUnlockHelper.mIsRegisterSensor = false;
        keyguardFaceUnlockHelper.mAlarmExitOnKeyguard = false;
        keyguardFaceUnlockHelper.mLastFoldState = -1;
        keyguardFaceUnlockHelper.mCancelByTimeout = false;
        KeyguardFaceUnlockHelper.AnonymousClass1 anonymousClass1 = new KeyguardFaceUnlockHelper.AnonymousClass1(0);
        anonymousClass1.this$0 = keyguardFaceUnlockHelper;
        VarHandle.storeStoreFence();
        keyguardFaceUnlockHelper.mFaceTimeoutDetectRunnable = anonymousClass1;
        KeyguardFaceUnlockHelper.AnonymousClass2 anonymousClass2 = new KeyguardFaceUnlockHelper.AnonymousClass2();
        anonymousClass2.this$0 = keyguardFaceUnlockHelper;
        VarHandle.storeStoreFence();
        keyguardFaceUnlockHelper.mStateChangedListener = anonymousClass2;
        KeyguardFaceUnlockHelper.AnonymousClass3 anonymousClass3 = new KeyguardFaceUnlockHelper.AnonymousClass3();
        anonymousClass3.this$0 = keyguardFaceUnlockHelper;
        VarHandle.storeStoreFence();
        keyguardFaceUnlockHelper.mUpdateMonitorCallback = anonymousClass3;
        KeyguardFaceUnlockHelper.AnonymousClass4 anonymousClass4 = new KeyguardFaceUnlockHelper.AnonymousClass4();
        anonymousClass4.this$0 = keyguardFaceUnlockHelper;
        VarHandle.storeStoreFence();
        keyguardFaceUnlockHelper.mKeyguardStateCallback = anonymousClass4;
        KeyguardFaceUnlockHelper.AnonymousClass5 anonymousClass5 = new KeyguardFaceUnlockHelper.AnonymousClass5();
        anonymousClass5.this$0 = keyguardFaceUnlockHelper;
        VarHandle.storeStoreFence();
        keyguardFaceUnlockHelper.mWakefulnessLifeObserver = anonymousClass5;
        KeyguardFaceUnlockHelper.AnonymousClass6 anonymousClass6 = new KeyguardFaceUnlockHelper.AnonymousClass6();
        anonymousClass6.this$0 = keyguardFaceUnlockHelper;
        VarHandle.storeStoreFence();
        keyguardFaceUnlockHelper.mScreenLifeObserver = anonymousClass6;
        KeyguardFaceUnlockHelper.AnonymousClass7 anonymousClass7 = new KeyguardFaceUnlockHelper.AnonymousClass7();
        anonymousClass7.this$0 = keyguardFaceUnlockHelper;
        VarHandle.storeStoreFence();
        keyguardFaceUnlockHelper.mSensorListener = anonymousClass7;
        KeyguardFaceUnlockHelper.AnonymousClass1 anonymousClass12 = new KeyguardFaceUnlockHelper.AnonymousClass1(1);
        anonymousClass12.this$0 = keyguardFaceUnlockHelper;
        VarHandle.storeStoreFence();
        keyguardFaceUnlockHelper.mStopFillLightControlDelayRunnable = anonymousClass12;
        keyguardFaceUnlockHelper.mContext = context;
        keyguardFaceUnlockHelper.mUpdateMonitor = keyguardUpdateMonitor;
        keyguardFaceUnlockHelper.mKeyguardStateController = keyguardStateController;
        keyguardFaceUnlockHelper.mOplusKeyguardVibratorHelperLazy = lazy;
        keyguardFaceUnlockHelper.mHandler = new Handler(Looper.getMainLooper());
        keyguardFaceUnlockHelper.mConfigurationController = configurationController;
        keyguardFaceUnlockHelper.mSensorManager = sensorManager;
        keyguardFaceUnlockHelper.mWindowManager = windowManager;
        keyguardFaceUnlockHelper.mWakefulnessLifecycle = wakefulnessLifecycle;
        keyguardFaceUnlockHelper.mScreenLifecycle = screenLifecycle;
        keyguardFaceUnlockHelper.mOplusBiometricAuthController = oplusBiometricAuthController;
        keyguardFaceUnlockHelper.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
        keyguardFaceUnlockHelper.mBroadcastDispatcher = broadcastDispatcher;
        keyguardFaceUnlockHelper.mOplusFaceManager = new OplusFaceManager(context);
        keyguardFaceUnlockHelper.mFaceSwitchHelper = FaceSwitchHelper.getInstance(context);
        keyguardFaceUnlockHelper.mOplusSwitchUserUtilLazy = lazy2;
        keyguardFaceUnlockHelper.mKeyguardViewMediatorLazy = lazy3;
        keyguardFaceUnlockHelper.mOplusFlavorManagerLazy = lazy4;
        keyguardFaceUnlockHelper.mSensorPrivacyManager = (SensorPrivacyManager) context.getSystemService(SensorPrivacyManager.class);
        VarHandle.storeStoreFence();
        return keyguardFaceUnlockHelper;
    }

    /* renamed from: $r8$lambda$fkeOY1hJRDn66rAEKUAHqe-H69w, reason: not valid java name */
    public static KeyguardFpUnlockHelper m10162$r8$lambda$fkeOY1hJRDn66rAEKUAHqeH69w(OplusBiometricAuthController oplusBiometricAuthController) {
        return new KeyguardFpUnlockHelper(oplusBiometricAuthController.context, oplusBiometricAuthController.screenLifecycle, oplusBiometricAuthController.wakefulnessLifecycle, oplusBiometricAuthController.keyguardUpdateMonitorLazy, oplusBiometricAuthController.statusBarKeyguardViewManagerLazy, oplusBiometricAuthController.fingerprintManager, oplusBiometricAuthController.keyguardStateControllerLazy, (StatusBarStateController) oplusBiometricAuthController.statusBarStateControllerLazy.get(), oplusBiometricAuthController, oplusBiometricAuthController.oplusKeyguardBottomAreaControllerLazy, oplusBiometricAuthController.assistUtils);
    }

    public OplusBiometricAuthController(Context context, ScreenLifecycle screenLifecycle, WakefulnessLifecycle wakefulnessLifecycle, Lazy lazy, ShadeExpansionStateManager shadeExpansionStateManager, FingerprintManager fingerprintManager, Lazy lazy2, ConfigurationController configurationController, BroadcastDispatcher broadcastDispatcher, LockPatternUtils lockPatternUtils, SensorManager sensorManager, WindowManager windowManager, FaceManager faceManager, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9, Lazy lazy10, Lazy lazy11, Lazy lazy12, Lazy lazy13, DumpManager dumpManager, DevicePolicyManager devicePolicyManager, AssistUtils assistUtils, ThemeOverlayControllerEx themeOverlayControllerEx, Lazy lazy14, Lazy lazy15, Lazy lazy16, Lazy lazy17, Lazy lazy18, CoroutineScope coroutineScope) {
        this.context = context;
        this.screenLifecycle = screenLifecycle;
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        this.keyguardUpdateMonitorLazy = lazy;
        this.shadeExpansionStateManager = shadeExpansionStateManager;
        this.fingerprintManager = fingerprintManager;
        this.statusBarKeyguardViewManagerLazy = lazy2;
        this.configurationController = configurationController;
        this.broadcastDispatcher = broadcastDispatcher;
        this.lockPatternUtils = lockPatternUtils;
        this.sensorManager = sensorManager;
        this.windowManager = windowManager;
        this.faceManager = faceManager;
        this.lockIconTipsController = lazy3;
        this.keyguardStateControllerLazy = lazy4;
        this.statusBarStateControllerLazy = lazy5;
        this.oplusKeyguardVibratorHelperLazy = lazy6;
        this.oplusKeyguardBottomAreaControllerLazy = lazy7;
        this.oplusKeyguardStyleBaseUIControllerLazy = lazy8;
        this.lockScreenNotificationExtStateManagerLazy = lazy9;
        this.lockScreenExtStateControllerLazy = lazy10;
        this.oplusSwitchUserUtilLazy = lazy11;
        this.authController = lazy12;
        this.pictorialMediator = lazy13;
        this.dumpManager = dumpManager;
        this.devicePolicyManager = devicePolicyManager;
        this.assistUtils = assistUtils;
        this.themeOverlayController = themeOverlayControllerEx;
        this.keyguardViewMediatorLazy = lazy14;
        this.oplusFlavorManagerLazy = lazy15;
        this.statusBarKeyguardViewManager = lazy16;
        this.notificationStackScrollLayoutControllerLazy = lazy17;
        this.oplusThemeController = lazy18;
        this.coroutineScope = coroutineScope;
        OplusBiometricAuthController$$ExternalSyntheticLambda0 oplusBiometricAuthController$$ExternalSyntheticLambda0 = new OplusBiometricAuthController$$ExternalSyntheticLambda0(0);
        oplusBiometricAuthController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.fpUnlockHelper$delegate = LazyKt__LazyJVMKt.lazy(oplusBiometricAuthController$$ExternalSyntheticLambda0);
        OplusBiometricAuthController$$ExternalSyntheticLambda0 oplusBiometricAuthController$$ExternalSyntheticLambda02 = new OplusBiometricAuthController$$ExternalSyntheticLambda0(1);
        oplusBiometricAuthController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mFaceUnlockHelper$delegate = LazyKt__LazyJVMKt.lazy(oplusBiometricAuthController$$ExternalSyntheticLambda02);
        this.pendingVisibilityListeners = new CopyOnWriteArrayList<>();
        this.allAuthenticatorsRegistered = new SparseBooleanArray();
        this.unoccludeAnimRunningStateCallback = new OplusBiometricAuthController$unoccludeAnimRunningStateCallback$1();
        BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(null), 2);
    }

    private final KeyguardFpUnlockHelper getFpUnlockHelper() {
        return (KeyguardFpUnlockHelper) this.fpUnlockHelper$delegate.getValue();
    }

    private final KeyguardFaceUnlockHelper getMFaceUnlockHelper() {
        return (KeyguardFaceUnlockHelper) this.mFaceUnlockHelper$delegate.getValue();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void addFpSizeCallback(OplusBiometricAuthControllerEx.IFpSizeCallback iFpSizeCallback) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            onScreenFingerprintUiMech.addFpSizeCallback(iFpSizeCallback);
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void addVisibilityListener(OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener onFingerprintVisibilityListener) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            onScreenFingerprintUiMech.addVisibilityListener(onFingerprintVisibilityListener);
            return;
        }
        if (this.pendingVisibilityListeners.addIfAbsent(onFingerprintVisibilityListener) && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusBiometricAuthContr-->".concat("addVisibilityListener listener added to pending list, " + onFingerprintVisibilityListener));
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final void aodConfigChanged() {
        getFpUnlockHelper().aodConfigChanged();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean areAllAuthenticatorsRegistered(int i) {
        if (i == 8 && OpUtils.isUseOpFacelock()) {
            return true;
        }
        return this.allAuthenticatorsRegistered.get(i, false);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void cancelBiometric(String str, int i) {
        if (i == 2) {
            getFpUnlockHelper().cancelFingerprint(str);
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final void checkFeatureAndInit(int i) {
        if (i == 2) {
            getFpUnlockHelper().checkFeatureAndInit();
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportUdfps()) {
                this.onScreenFingerprintUiMech = new OnScreenFingerprintUiMech(this.context, (KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get(), this.wakefulnessLifecycle, this.screenLifecycle, this.configurationController, (KeyguardStateController) this.keyguardStateControllerLazy.get(), this, this.shadeExpansionStateManager, this.dumpManager, this.themeOverlayController, (PictorialMediator) this.pictorialMediator.get(), this.notificationStackScrollLayoutControllerLazy, this.oplusKeyguardBottomAreaControllerLazy, this.oplusKeyguardStyleBaseUIControllerLazy, this.lockScreenNotificationExtStateManagerLazy, this.lockScreenExtStateControllerLazy);
                for (OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener onFingerprintVisibilityListener : this.pendingVisibilityListeners) {
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
                    if (onScreenFingerprintUiMech != null) {
                        onFingerprintVisibilityListener.getClass();
                        onScreenFingerprintUiMech.addVisibilityListener(onFingerprintVisibilityListener);
                    }
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "OplusBiometricAuthContr-->".concat("checkFeatureAndInit register pending listener: " + onFingerprintVisibilityListener));
                    }
                }
                this.pendingVisibilityListeners.clear();
                OplusQuickLaunchHelper.Companion.getInstance(this.context).initialize((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get());
                OplusBlindUnlockController oplusBlindUnlockController = new OplusBlindUnlockController(this.context, this.onScreenFingerprintUiMech, this.keyguardUpdateMonitorLazy);
                this.blindUnlockController = oplusBlindUnlockController;
                oplusBlindUnlockController.init();
            }
        } else if (i == 8) {
            getMFaceUnlockHelper().checkFeatureAndInit();
        }
        this.allAuthenticatorsRegistered.put(i, true);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final void faceAuthCancel() {
        ((OplusFlavorManager) this.oplusFlavorManagerLazy.get()).getPalmUnlockController().faceAuthCancel();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public Object faceAuthStart(FaceAuthUiEvent faceAuthUiEvent, Continuation continuation) {
        Object objFaceAuthStart = ((OplusFlavorManager) this.oplusFlavorManagerLazy.get()).getPalmUnlockController().faceAuthStart(faceAuthUiEvent, continuation);
        return objFaceAuthStart == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFaceAuthStart : Unit.INSTANCE;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void faceAuthWhenRunning(FaceAuthUiEvent faceAuthUiEvent, boolean z, boolean z2) {
        ((OplusFlavorManager) this.oplusFlavorManagerLazy.get()).getPalmUnlockController().requestStartListenFaceWhenRunning(faceAuthUiEvent, z, z2);
    }

    public final OplusBlindUnlockController getBlindUnlockController() {
        return this.blindUnlockController;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public int getFaceFailedAttempts() {
        return getMFaceUnlockHelper().getFaceFailedAttempts();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public long getFaceLockoutAttemptDeadline() {
        return getMFaceUnlockHelper().getFaceLockoutAttemptDeadline();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public View getFingerprintIcon() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            return onScreenFingerprintUiMech.getFingerprintIcon();
        }
        return null;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public View getFingerprintPressedIcon() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            return onScreenFingerprintUiMech.getFingerprintPressedIcon();
        }
        return null;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public int getFpFailedAttempts() {
        return getFpUnlockHelper().getFpFailedAttempts();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public long getFpLockoutAttemptDeadline() {
        return getFpUnlockHelper().getFpLockoutAttemptDeadline();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final int getFpType(boolean z) {
        float udfpsIconBottomPadding;
        try {
            if (z) {
                KeyguardFingerprintUtils.initFingerSizeProp();
                KeyguardFingerprintUtils.calculateFpIconSizeParams(this.context);
                udfpsIconBottomPadding = getUdfpsIconBottomPaddingStatic();
            } else {
                udfpsIconBottomPadding = getUdfpsIconBottomPadding();
            }
            KgdLogUtil.i(TAG, "getFpType udfpsBottomPadding " + udfpsIconBottomPadding + ", isStatic = " + z);
            if (udfpsIconBottomPadding <= 0.0f) {
                return 1;
            }
            if (this.context.getResources().getConfiguration().windowConfiguration.getBounds().height() <= 0) {
                return 0;
            }
            return udfpsIconBottomPadding > ((float) this.context.getResources().getDimensionPixelSize(R.dimen.udfps_high_thresholds)) ? 2 : 3;
        } catch (Throwable th) {
            Object objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("getFpType onFailure ", thM10818exceptionOrNullimpl.getMessage(), TAG);
            }
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = 0;
            }
            return ((Number) objM10817constructorimpl).intValue();
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public boolean getNeedRetryFaceAuth() {
        return getMFaceUnlockHelper().getNeedRetryFaceAuth();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public boolean getPendingFpState() {
        return this.isPendingFpShow;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public boolean getPrimaryBouncerShowing() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        return onScreenFingerprintUiMech != null ? onScreenFingerprintUiMech.getPrimaryBouncerShowing() : super.getPrimaryBouncerShowing();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public boolean getShouldBiometricLockoutAttemptDeadline() {
        return !this.lockPatternUtils.getLockoutEndTime(KeyguardUpdateMonitor.getCurrentUser()).isZero() || getFpLockoutAttemptDeadline() > 0 || getFaceLockoutAttemptDeadline() > 0;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public boolean getShouldStrongBiometricLockoutAttemptDeadline() {
        if (!this.lockPatternUtils.getLockoutEndTime(KeyguardUpdateMonitor.getCurrentUser()).isZero() || getFpLockoutAttemptDeadline() > 0) {
            return true;
        }
        return getFaceLockoutAttemptDeadline() > 0 && ((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).isFaceClass3();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public Boolean getSupportDarkDesResult() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            return onScreenFingerprintUiMech.getSupportDarkDesResult();
        }
        return null;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public float getUdfpsIconBottomPadding() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        return onScreenFingerprintUiMech != null ? onScreenFingerprintUiMech.getUdfpsIconBottomPadding() : super.getUdfpsIconBottomPadding();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public float getUdfpsIconBottomPaddingStatic() {
        KeyguardFingerprintUtils keyguardFingerprintUtils = KeyguardFingerprintUtils.INSTANCE;
        return keyguardFingerprintUtils.getIconMarginBottom() - (keyguardFingerprintUtils.getPressedIconSize() * 0.5f);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public float getUdfpsIconPadding() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        return onScreenFingerprintUiMech != null ? onScreenFingerprintUiMech.getUdfpsIconPadding() : super.getUdfpsIconPadding();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public float getUdfpsIconPaddingStatic() {
        KeyguardFingerprintUtils keyguardFingerprintUtils = KeyguardFingerprintUtils.INSTANCE;
        return (keyguardFingerprintUtils.getPressedIconSize() * 0.5f) + keyguardFingerprintUtils.getIconMarginBottom();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final void handleFingerprintSideFpError() {
        getFpUnlockHelper().restartFingerprint("FINGERPRINT_SIDE_FP_SCREEN_OFF_CANCEL");
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final void hideUdfpsOverlay() {
        Handler opticalUiUpdateHandler = KeyguardFingerprintUtils.INSTANCE.getOpticalUiUpdateHandler();
        if (opticalUiUpdateHandler != null) {
            RunnableC20151 runnableC20151 = new RunnableC20151(0);
            runnableC20151.this$0 = this;
            VarHandle.storeStoreFence();
            opticalUiUpdateHandler.post(runnableC20151);
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void highlightControl(Context context, boolean z, String str) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            onScreenFingerprintUiMech.highlightControl(context, z, str);
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean isBiometricPromptShowing() {
        return ((AuthController) this.authController.get()).isShowing();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public boolean isBypass(BiometricSourceType biometricSourceType, KeyguardBypassController keyguardBypassController, AuthController authController) {
        return (biometricSourceType == BiometricSourceType.FACE || biometricSourceType == BiometricSourceType.IRIS) ? ((OplusFlavorManager) this.oplusFlavorManagerLazy.get()).getPalmUnlockController().isPalmUnlocked() ? !((OplusFlavorManager) this.oplusFlavorManagerLazy.get()).getPalmUnlockController().isPalmUnlockStayOnValid() : !FaceSwitchHelper.getInstance(this.context).mFaceUnlockStayOn : FingerSwitchHelper.Companion.getInstance(this.context).isFingerprintUnlockEnterDesktop();
    }

    public final boolean isCancelFaceByTimeout() {
        return getMFaceUnlockHelper().mCancelByTimeout;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean isFaceAuthStayOnKeyguard(boolean z) {
        return getMFaceUnlockHelper().isFaceAuthStayOnKeyguard(z);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean isFaceGoingToSleep() {
        return ((KeyguardViewMediator) getMFaceUnlockHelper().mKeyguardViewMediatorLazy.get()).mGoingToSleep;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean isFingerprintAuthenticated() {
        return this.fingerprintAuthenticated;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean isFingerprintIconReallyVisible() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            return onScreenFingerprintUiMech.isFingerprintIconReallyVisible();
        }
        return false;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean isFpClientStop() {
        return getFpUnlockHelper().isFpClientStop();
    }

    public final boolean isFpIconVisible() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            return onScreenFingerprintUiMech.isFingerprintIconReallyVisible();
        }
        return false;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean isHandleFingerprintSideFpError(int i) {
        return getFpUnlockHelper().isHandleFingerprintSideFpError(i);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean isHiddenOrganizationMsg() {
        return CustomizeFeatureOption.sHideOrganizationMsg;
    }

    public final boolean isHighlightEnable() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        return onScreenFingerprintUiMech != null && onScreenFingerprintUiMech.isHighlightEnable();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean isImmersedState() {
        return this.isImmersed;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public boolean isInFingerViewArea(Context context, MotionEvent motionEvent, Boolean bool, SysuiStatusBarStateController sysuiStatusBarStateController) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech;
        if (context == null || motionEvent == null || (((Intrinsics.areEqual(bool, Boolean.TRUE) || (sysuiStatusBarStateController != null && sysuiStatusBarStateController.getState() == 2)) && !((StatusBarKeyguardViewManager) this.statusBarKeyguardViewManager.get()).isBouncerShowing()) || (onScreenFingerprintUiMech = this.onScreenFingerprintUiMech) == null)) {
            return false;
        }
        return onScreenFingerprintUiMech.isInFingerViewArea((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    public final boolean isNeedNotificationOverlayFingerPrint() {
        OnScreenFpSwitchHelper companion = OnScreenFpSwitchHelper.Companion.getInstance(this.context);
        return companion != null && companion.fpOverlayNotification;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean isNoFaceDetected() {
        return getMFaceUnlockHelper().mIsNoFace;
    }

    public final boolean isOnScreenFingerprintUiMachInitialized() {
        return this.onScreenFingerprintUiMech != null;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean isScreenOff() {
        return this.screenLifecycle.getScreenState() == 0;
    }

    public final boolean isScreenOn() {
        return this.screenLifecycle.getScreenState() == 2;
    }

    public final boolean isShowFpWhenBouncer() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            return onScreenFingerprintUiMech.isShowFpWhenBouncer;
        }
        return false;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean isShowInScreenOff() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            return onScreenFingerprintUiMech.isShowInScreenOff();
        }
        return false;
    }

    public final boolean isStopListenFingerprint(int i) {
        return (this.devicePolicyManager.getKeyguardDisabledFeatures(null, i) & 32) != 0;
    }

    public final boolean isThirdTheme() {
        return ((OplusThemeController) this.oplusThemeController.get()).isThirdTheme;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean isTouchDownNow() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            return onScreenFingerprintUiMech.isTouchDownNow;
        }
        return false;
    }

    public final boolean isWindowFocusListenerRegistered() {
        OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = ((KeyguardViewMediator) this.keyguardViewMediatorLazy.get()).mOplusKeyguardViewMediator;
        if (oplusKeyguardViewMediatorEx != null) {
            return oplusKeyguardViewMediatorEx.getWindowFocusListenerRegistered();
        }
        return false;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final void loadAnimDrawables() throws Resources.NotFoundException {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            onScreenFingerprintUiMech.loadAnimDrawables();
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean needRetryFaceAuth() {
        return !((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).getIsFaceAuthenticated() && getNeedRetryFaceAuth();
    }

    public final void notifyKeyguardAuthenticatedByFaceWithDismissAction() {
        KgdLogUtil.i(TAG, "notifyKeyguardAuthenticatedByFaceWithDismissAction, primary bouncer will dismiss with action");
        ((StatusBarKeyguardViewManager) this.statusBarKeyguardViewManagerLazy.get()).notifyKeyguardAuthenticated(false);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final void notifyMagazineShowing(boolean z) {
        boolean z2;
        KeyguardFpUnlockHelper fpUnlockHelper = getFpUnlockHelper();
        if (fpUnlockHelper.isShowMagazine != z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FpUnlockHelper-->".concat("sendMagazineShowing(" + z + ")"));
            }
            fpUnlockHelper.isShowMagazine = z;
            fpUnlockHelper.updateFingerprintListeningState();
            z2 = fpUnlockHelper.isShowMagazine;
        } else {
            z2 = false;
        }
        if (z2) {
            ((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).cancelFaceAuth();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void obtainFpIconForView(android.content.Context r5, android.content.res.Resources r6, android.widget.ImageView r7) throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            com.oplus.keyguard.utils.KeyguardUtils$Companion r0 = com.oplus.keyguard.utils.KeyguardUtils.Companion
            com.oplus.keyguard.utils.KeyguardUtils r0 = r0.getKeyguardUtils(r5)
            boolean r0 = r0.isFpGlobalThemeEnable
            if (r0 == 0) goto L14
            boolean r0 = com.oplus.util.OplusDarkModeUtil.isNightMode(r5)
            if (r0 != 0) goto L14
            r0 = 2131235119(0x7f08112f, float:1.8086423E38)
            goto L17
        L14:
            r0 = 2131235187(0x7f081173, float:1.808656E38)
        L17:
            com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper$Companion r1 = com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper.Companion
            com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper r2 = r1.getInstance(r5)
            r3 = 1
            if (r2 == 0) goto L37
            boolean r2 = r2.isCustomFpIcon
            if (r2 != r3) goto L37
            com.oplus.systemui.biometrics.finger.udfps.CustomFingerprintStyleUtils$Companion r2 = com.oplus.systemui.biometrics.finger.udfps.CustomFingerprintStyleUtils.Companion
            android.graphics.Bitmap r2 = r2.getBitmapFromFPDirectory()
            if (r2 == 0) goto L32
            android.graphics.drawable.BitmapDrawable r0 = new android.graphics.drawable.BitmapDrawable
            r0.<init>(r6, r2)
            goto L3b
        L32:
            android.graphics.drawable.Drawable r0 = r6.getDrawable(r0)
            goto L3b
        L37:
            android.graphics.drawable.Drawable r0 = r6.getDrawable(r0)
        L3b:
            com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper r2 = r1.getInstance(r5)
            if (r2 == 0) goto L5a
            boolean r2 = r2.isCustomFpIcon
            if (r2 != r3) goto L5a
            com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper r5 = r1.getInstance(r5)
            if (r5 == 0) goto L56
            java.lang.Boolean r5 = r5.isCustomCharFpIcon()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            goto L57
        L56:
            r5 = 0
        L57:
            if (r5 == 0) goto L5a
            goto L66
        L5a:
            java.lang.Boolean r4 = r4.getSupportDarkDesResult()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L72
        L66:
            if (r7 == 0) goto L6c
            r4 = 0
            r7.setImageTintList(r4)
        L6c:
            if (r7 == 0) goto Laa
            r7.setImageDrawable(r0)
            return
        L72:
            if (r7 == 0) goto L82
            r4 = 2131101624(0x7f0607b8, float:1.7815663E38)
            int r4 = r6.getColor(r4)
            android.content.res.ColorStateList r4 = android.content.res.ColorStateList.valueOf(r4)
            r7.setImageTintList(r4)
        L82:
            com.android.systemui.common.settings.others.ThemeBundleUtils$Companion r4 = com.android.systemui.common.settings.others.ThemeBundleUtils.Companion
            r4.getClass()
            boolean r5 = com.android.systemui.common.settings.others.ThemeBundleUtils.sDarkMode
            if (r5 == 0) goto L91
            if (r7 == 0) goto Laa
            r7.setImageDrawable(r0)
            return
        L91:
            r4.getClass()
            boolean r4 = com.android.systemui.common.settings.others.ThemeBundleUtils.sStatusBarWhite
            if (r4 == 0) goto La5
            if (r7 == 0) goto Laa
            r0.getClass()
            r4 = -1
            r0.setTint(r4)
            r7.setImageDrawable(r0)
            return
        La5:
            if (r7 == 0) goto Laa
            r7.setImageDrawable(r0)
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.OplusBiometricAuthController.obtainFpIconForView(android.content.Context, android.content.res.Resources, android.widget.ImageView):void");
    }

    public final void onKeyguardExitFinished() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            onScreenFingerprintUiMech.onKeyguardExitFinished(this.context);
        }
    }

    public final boolean primaryBouncerWillDismissWithAction() {
        return ((StatusBarKeyguardViewManager) this.statusBarKeyguardViewManagerLazy.get()).mPrimaryBouncerInteractor.willDismissWithAction();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void registerKeyguardTipsCallback(IOplusKeyguardTipsShowCallback iOplusKeyguardTipsShowCallback) {
        OplusKeyguardTipsController oplusKeyguardTipsController = (OplusKeyguardTipsController) this.lockIconTipsController.get();
        if (oplusKeyguardTipsController != null) {
            oplusKeyguardTipsController.registerKeyguardTipsCallback(iOplusKeyguardTipsShowCallback);
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void removeFpSizeCallback(OplusBiometricAuthControllerEx.IFpSizeCallback iFpSizeCallback) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            onScreenFingerprintUiMech.removeFpSizeCallback(iFpSizeCallback);
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void removeKeyguardTipsCallback(IOplusKeyguardTipsShowCallback iOplusKeyguardTipsShowCallback) {
        OplusKeyguardTipsController oplusKeyguardTipsController = (OplusKeyguardTipsController) this.lockIconTipsController.get();
        if (oplusKeyguardTipsController != null) {
            oplusKeyguardTipsController.removeCallback(iOplusKeyguardTipsShowCallback);
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void removeVisibilityListener(OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener onFingerprintVisibilityListener) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            onScreenFingerprintUiMech.removeVisibilityListener(onFingerprintVisibilityListener);
        }
        this.pendingVisibilityListeners.remove(onFingerprintVisibilityListener);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final void resetShowStateInAod() {
        Handler opticalUiUpdateHandler = KeyguardFingerprintUtils.INSTANCE.getOpticalUiUpdateHandler();
        if (opticalUiUpdateHandler != null) {
            RunnableC20151 runnableC20151 = new RunnableC20151(3);
            runnableC20151.this$0 = this;
            VarHandle.storeStoreFence();
            opticalUiUpdateHandler.post(runnableC20151);
        }
    }

    public final void sendFingerprintCmd(int i, int i2, byte[] bArr) {
        getFpUnlockHelper().sendFingerprintCmd(i, i2, bArr);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void setAlarmExitOnKeyguard(boolean z) {
        getMFaceUnlockHelper().setAlarmExitOnKeyguard(z);
    }

    public final void setBlindUnlockController(OplusBlindUnlockController oplusBlindUnlockController) {
        this.blindUnlockController = oplusBlindUnlockController;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void setFaceStartType(FaceAuthUiEvent faceAuthUiEvent) {
        getMFaceUnlockHelper().setFaceStartType(faceAuthUiEvent);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void setFingerprintAuthenticated(boolean z) {
        this.fingerprintAuthenticated = z;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void setFpIconVisibilityInAOD(int i) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            onScreenFingerprintUiMech.setVisibilityInAOD(i);
        }
    }

    public final void setImmersed(boolean z) {
        this.isImmersed = z;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void setIsOverlayReplacingValue(int i) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            onScreenFingerprintUiMech.setIsOverlayReplacingValue(i);
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void setIsSupportDarkResValue(boolean z) {
        OnScreenFingerOverlayUtils overlayUtils;
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech == null || (overlayUtils = onScreenFingerprintUiMech.getOverlayUtils()) == null) {
            return;
        }
        overlayUtils.setSupportDarkResValue(z);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void setKeyguardEnabled(boolean z) {
        getMFaceUnlockHelper().setKeyguardEnabled(z);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void setNeedRetryFaceAuth(boolean z) {
        getMFaceUnlockHelper().setNeedRetryFaceAuth(z);
    }

    public final void setPendingFpShow(boolean z) {
        this.isPendingFpShow = z;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void setPendingFpState(boolean z) {
        if (AODDisplayUtil.getInstance(this.context).isPanoramicProcessWithBackLightAnimation()) {
            this.isPendingFpShow = z;
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void setPendingLock(boolean z) {
        FingerprintStateHelper.Companion.getInstance(this.context).setPendingLock(z);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void setPowerOffForFaceUnlock(boolean z) {
        getMFaceUnlockHelper().setPowerOff(z);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void setPowerOnForFaceUnlock(boolean z) {
        getMFaceUnlockHelper().setPowerOn(z);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public boolean shouldListenForFace(int i, FaceAuthUiEvent faceAuthUiEvent) {
        KeyguardFaceUnlockHelper mFaceUnlockHelper = getMFaceUnlockHelper();
        mFaceUnlockHelper.getClass();
        if (i == 0 || i == 2) {
            if (((OplusSwitchUserUtil) mFaceUnlockHelper.mOplusSwitchUserUtilLazy.get()).mMultiUserBeginSwitch) {
                FaceSwitchHelper faceSwitchHelper = mFaceUnlockHelper.mFaceSwitchHelper;
                faceSwitchHelper.handleFaceUnlockSwitchChange();
                faceSwitchHelper.handleFaceUnlockStayOnSwitchChange();
                faceSwitchHelper.handleFaceUnlockCustomizeDisableSwitchChange();
            }
            SensorPrivacyManager sensorPrivacyManager = mFaceUnlockHelper.mSensorPrivacyManager;
            boolean zIsSensorPrivacyEnabled = sensorPrivacyManager != null ? sensorPrivacyManager.isSensorPrivacyEnabled(1, 2) : false;
            if (!zIsSensorPrivacyEnabled || mFaceUnlockHelper.mUpdateMonitor.mPrimaryBouncerFullyShown) {
                if (OlockStateUtil.INSTANCE.getSafeModeEnable()) {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock,current is safe mode, not support face unlock!");
                        return false;
                    }
                } else if (mFaceUnlockHelper.checkFeatureAndInit()) {
                    LockDeadUtil.INSTANCE.getClass();
                    if (!LockDeadUtil.isLockDeadState) {
                        OplusKeyguardVerifyManagerEx oplusKeyguardVerifyManager = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardVerifyManager();
                        if (!oplusKeyguardVerifyManager.isSystemReboot() || !oplusKeyguardVerifyManager.needVerify()) {
                            OplusKeyguardStudySpace companion = OplusKeyguardStudySpace.Companion.getInstance();
                            FeatureOption.INSTANCE.getClass();
                            if (!FeatureOption.isStudyCenterFaceSupport() || !companion.isClickStudySpace) {
                                boolean z = (mFaceUnlockHelper.mFaceSwitchHelper.mFaceUnlockEnable && mFaceUnlockHelper.mUpdateMonitor.isFaceEnrolled()) || mFaceUnlockHelper.mFaceSwitchHelper.isStudyCenterFaceUnlockEnable();
                                boolean zIsPalmUnlockValid = ((OplusFlavorManager) mFaceUnlockHelper.mOplusFlavorManagerLazy.get()).getPalmUnlockController().isPalmUnlockValid();
                                if (z || zIsPalmUnlockValid) {
                                    if (mFaceUnlockHelper.mUpdateMonitor.isSimPinSecure() || SimStateHelper.getInstance(mFaceUnlockHelper.mContext).isSimPinSecure()) {
                                        if (LogUtil.getNormalDebug()) {
                                            KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, sim pin secure");
                                        }
                                    } else if (mFaceUnlockHelper.mOplusBiometricAuthController.getShouldBiometricLockoutAttemptDeadline()) {
                                        boolean zIsUseOpFacelock = OpUtils.isUseOpFacelock();
                                        if (LogUtil.getNormalDebug()) {
                                            KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, lock out isOpFace = " + zIsUseOpFacelock);
                                            return false;
                                        }
                                    } else if (mFaceUnlockHelper.mUpdateMonitor.isFaceLockedOut()) {
                                        if (LogUtil.getNormalDebug()) {
                                            KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, isOplusFaceLockedOut");
                                            return false;
                                        }
                                    } else if (mFaceUnlockHelper.mUpdateMonitor.isUnlockingWithBiometricAllowed(BiometricSourceType.FACE) || (oplusKeyguardVerifyManager.isSystemReboot() && !oplusKeyguardVerifyManager.needVerifyPwdWhenSysRebooted())) {
                                        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
                                        if (mFaceUnlockHelper.mUpdateMonitor.getUserCanSkipBouncer(currentUser)) {
                                            if (LogUtil.getNormalDebug()) {
                                                KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, user can skip bouncer");
                                                return false;
                                            }
                                        } else if (mFaceUnlockHelper.mUpdateMonitor.getUserHasTrust(currentUser)) {
                                            if (LogUtil.getNormalDebug()) {
                                                KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, current user has trust");
                                                return false;
                                            }
                                        } else if (Util.isChildrenOrStudyCenterMode()) {
                                            if (LogUtil.getNormalDebug()) {
                                                KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, in children/StudyCenter mode");
                                                return false;
                                            }
                                        } else if (((KeyguardStateControllerImpl) mFaceUnlockHelper.mKeyguardStateController).mOccluded && !((OplusFlavorManager) mFaceUnlockHelper.mOplusFlavorManagerLazy.get()).getPalmUnlockController().needSkipOccluded(faceAuthUiEvent) && !((KeyguardStateControllerImpl) mFaceUnlockHelper.mKeyguardStateController).mPrimaryBouncerShowing) {
                                            if (LogUtil.getNormalDebug()) {
                                                KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, in occluded but not in bouncer");
                                            }
                                            KeyguardFeatureOption.INSTANCE.getClass();
                                            if (KeyguardFeatureOption.isSupportSidefps() && mFaceUnlockHelper.mWakefulnessLifecycle.getWakefulness() == 1) {
                                                ((PowerManager) mFaceUnlockHelper.mContext.getSystemService("power")).wakeUp(SystemClock.uptimeMillis(), "SideFingerprint while kgd occluded");
                                                return false;
                                            }
                                        } else if (mFaceUnlockHelper.mOplusBiometricAuthController.isScreenOn() || !FeatureOption.isSupportMotorHardware() || (faceAuthUiEvent != FaceAuthUiEvent.FACE_AUTH_TRIGGERED_ENTER_INTO_SECURITY_CONTAINER && faceAuthUiEvent != FaceAuthUiEvent.FACE_AUTH_TRIGGERED_SLIDE_UP_INTO_BIOMETRIC_BOUNCER)) {
                                            FaceAuthUiEvent faceAuthUiEvent2 = FaceAuthUiEvent.FACE_AUTH_UPDATED_PRIMARY_BOUNCER_SHOWN;
                                            if ((faceAuthUiEvent == faceAuthUiEvent2 || faceAuthUiEvent == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_NOTIFICATION_PANEL_CLICKED || faceAuthUiEvent == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_OCCLUDED_CHANGE_TO_FALSE || faceAuthUiEvent == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_TRUST_DISABLED) && (mFaceUnlockHelper.getWakefulness() == 0 || mFaceUnlockHelper.getWakefulness() == 3 || ((KeyguardViewMediator) mFaceUnlockHelper.mKeyguardViewMediatorLazy.get()).mGoingToSleep)) {
                                                if (LogUtil.getNormalDebug()) {
                                                    KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, isGoingToSleepOrAsleep");
                                                    return false;
                                                }
                                            } else if (mFaceUnlockHelper.mExternallyEnabled || ((KeyguardStateControllerImpl) mFaceUnlockHelper.mKeyguardStateController).mShowing) {
                                                if (faceAuthUiEvent != FaceAuthUiEvent.FACE_AUTH_TRIGGERED_ENTER_INTO_SECURITY_CONTAINER || ((KeyguardStateControllerImpl) mFaceUnlockHelper.mKeyguardStateController).mShowing) {
                                                    if (faceAuthUiEvent == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_SCREEN_ON || ((KeyguardStateControllerImpl) mFaceUnlockHelper.mKeyguardStateController).mShowing) {
                                                        if (CommonSettingsValueProxy.getSuperPowerSaveState(mFaceUnlockHelper.mContext) == 1) {
                                                            if (LogUtil.getNormalDebug()) {
                                                                KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, super powersave on");
                                                                return false;
                                                            }
                                                        } else if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusSwitchUserUtil().onUserSwitchingByFp()) {
                                                            if (LogUtil.getNormalDebug()) {
                                                                KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, onUserSwitchingByFp");
                                                                return false;
                                                            }
                                                        } else if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusCoverWindowManager().getState() == 1) {
                                                            if (LogUtil.getNormalDebug()) {
                                                                KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, not start because cover is on");
                                                                return false;
                                                            }
                                                        } else if (KeyguardPasswordUtils.getPasswordVerifying()) {
                                                            if (LogUtil.getNormalDebug()) {
                                                                KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, Password Verifying...");
                                                                return false;
                                                            }
                                                        } else {
                                                            if (faceAuthUiEvent != faceAuthUiEvent2 || !((OplusSwitchUserUtil) mFaceUnlockHelper.mOplusSwitchUserUtilLazy.get()).mMultiUserBeginSwitch) {
                                                                if (LogUtil.getNormalDebug()) {
                                                                    KgdLogUtil.d("KeyguardFaceUnlockHelper", "startfaceauth:" + faceAuthUiEvent.getReason());
                                                                }
                                                                return true;
                                                            }
                                                            if (LogUtil.getNormalDebug()) {
                                                                KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, bouncer show when user switching");
                                                                return false;
                                                            }
                                                        }
                                                    } else if (LogUtil.getNormalDebug()) {
                                                        KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, keyguard not showing");
                                                        return false;
                                                    }
                                                } else if (LogUtil.getNormalDebug()) {
                                                    KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, not start because keyguard is not showing");
                                                    return false;
                                                }
                                            } else if (LogUtil.getNormalDebug()) {
                                                KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, not start because externally disabled");
                                                return false;
                                            }
                                        } else if (LogUtil.getNormalDebug()) {
                                            KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, screen off in bouncer");
                                            return false;
                                        }
                                    } else if (LogUtil.getNormalDebug()) {
                                        KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, unlocking with biometric not allowed");
                                        return false;
                                    }
                                } else if (LogUtil.getNormalDebug()) {
                                    KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, not enable");
                                    return false;
                                }
                            } else if (LogUtil.getNormalDebug()) {
                                KgdLogUtil.d("KeyguardFaceUnlockHelper", "isClickStudySpace, don't start face unlock");
                                return false;
                            }
                        } else if (LogUtil.getNormalDebug()) {
                            KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, need verify password");
                            return false;
                        }
                    } else if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, isLockDeadState return");
                        return false;
                    }
                } else if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, not support face unlock!");
                    return false;
                }
            } else if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("KeyguardFaceUnlockHelper", "canExecuteFaceUnlock, cameraPrivacyEnabled = " + zIsSensorPrivacyEnabled);
                return false;
            }
        }
        return false;
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean shouldListenForFingerprint(int i) {
        return getFpUnlockHelper().shouldListenForFingerprint(i);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void showOrHideFingerprintIconTemporarily(boolean z, String str) {
        Handler opticalUiUpdateHandler;
        if (((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).mAuthController.isUdfpsSupported() && (opticalUiUpdateHandler = KeyguardFingerprintUtils.INSTANCE.getOpticalUiUpdateHandler()) != null) {
            RunnableC20161 runnableC20161 = new RunnableC20161();
            runnableC20161.$isShow = z;
            runnableC20161.this$0 = this;
            runnableC20161.$reason = str;
            VarHandle.storeStoreFence();
            opticalUiUpdateHandler.post(runnableC20161);
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final void showUdfpsOverlay(int i) {
        Handler opticalUiUpdateHandler = KeyguardFingerprintUtils.INSTANCE.getOpticalUiUpdateHandler();
        if (opticalUiUpdateHandler != null) {
            RunnableC20171 runnableC20171 = new RunnableC20171();
            runnableC20171.$reason = i;
            runnableC20171.this$0 = this;
            VarHandle.storeStoreFence();
            opticalUiUpdateHandler.post(runnableC20171);
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final void showUdfpsOverlayReset() {
        if (!this.isPendingFpShow || ((ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) this.lockScreenExtStateControllerLazy.get()).getExtStateEvent().getValue()).getNewState() == 2) {
            return;
        }
        KgdLogUtil.i(TAG, "[showUdfpsOverlayReset]");
        OnScreenFpSwitchHelper companion = OnScreenFpSwitchHelper.Companion.getInstance(this.context);
        boolean z = (!((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).isFingerprintDetectionRunning() || this.fingerprintAuthenticated || isFpClientStop()) ? false : true;
        if (companion == null || !companion.showInScreenOff || !z || isFingerprintIconReallyVisible()) {
            return;
        }
        this.isPendingFpShow = false;
        Handler opticalUiUpdateHandler = KeyguardFingerprintUtils.INSTANCE.getOpticalUiUpdateHandler();
        if (opticalUiUpdateHandler != null) {
            RunnableC20181 runnableC20181 = new RunnableC20181();
            runnableC20181.this$0 = this;
            runnableC20181.$onScreenFpSwitchHelper = companion;
            VarHandle.storeStoreFence();
            opticalUiUpdateHandler.post(runnableC20181);
        }
        showUdfpsOverlay(4);
    }

    public final void startFaceAuth() {
        getMFaceUnlockHelper().startFaceAuth();
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final void startFaceAuthUnoccludedChangeToFalse() {
        getMFaceUnlockHelper().startFaceAuthUnoccludedChangeToFalse();
    }

    public final void startScreenOffFaceListener() {
        KeyguardFaceUnlockHelper mFaceUnlockHelper = getMFaceUnlockHelper();
        mFaceUnlockHelper.mOplusBiometricAuthController.setScreenOffFaceUnlock(true);
        if (mFaceUnlockHelper.mIsRegisterSensor) {
            return;
        }
        mFaceUnlockHelper.mIsRegisterSensor = true;
        SensorManager sensorManager = mFaceUnlockHelper.mSensorManager;
        sensorManager.registerListener(mFaceUnlockHelper.mSensorListener, sensorManager.getDefaultSensor(5), 3, FaceThreadUtil.getWorkerHandler());
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final void startToAnimInDream() {
        Handler opticalUiUpdateHandler = KeyguardFingerprintUtils.INSTANCE.getOpticalUiUpdateHandler();
        if (opticalUiUpdateHandler != null) {
            RunnableC20151 runnableC20151 = new RunnableC20151(4);
            runnableC20151.this$0 = this;
            VarHandle.storeStoreFence();
            opticalUiUpdateHandler.post(runnableC20151);
        }
    }

    public final void stopFillLightControl() {
        getMFaceUnlockHelper().stopFillLightControl(true);
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void updateDisplayIRISAndColorMode(Context context, boolean z, String str) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            onScreenFingerprintUiMech.updateDisplayIRISAndColorMode(context, z, str);
        }
    }

    public final void updateFpColor(int i) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            onScreenFingerprintUiMech.suggestColor = i;
            onScreenFingerprintUiMech.updateFpIconColor();
        }
    }

    public final void updateFpIconAlphaOnAnimEnd() {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech;
        if (((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).isKeyguardVisible$1()) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportUdfps() && FingerSwitchHelper.Companion.getInstance(this.context).isFingerprintUnlockEnable() && isNeedNotificationOverlayFingerPrint() && (onScreenFingerprintUiMech = this.onScreenFingerprintUiMech) != null) {
                onScreenFingerprintUiMech.updateFpIconAlphaRunnable();
            }
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public void updateHighlightState(Context context, String str) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            onScreenFingerprintUiMech.updateHighlightState(context, str);
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final void updateIsShowFpWhenBouncer(boolean z) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            onScreenFingerprintUiMech.updateIsShowFpWhenBouncer(z);
        }
    }

    @Override // com.android.systemui.biometrics.OplusBiometricAuthControllerEx
    public final boolean isInFingerViewArea(int i, int i2) {
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.onScreenFingerprintUiMech;
        if (onScreenFingerprintUiMech != null) {
            return onScreenFingerprintUiMech.isInFingerViewArea(i, i2);
        }
        return false;
    }
}
