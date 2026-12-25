package com.oplus.systemui.keyguard;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.ActivityManager;
import android.app.IActivityTaskManager;
import android.app.TaskInfo;
import android.app.TaskInfoAddon;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.Trace;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.Choreographer;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.window.TransitionInfo;
import androidx.car.app.connection.CarConnection;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.lifecycle.LiveData;
import com.android.internal.policy.IKeyguardDismissCallback;
import com.android.internal.policy.IKeyguardDrawnCallback;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardViewController;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusKeyguardUpdateMonitorEx;
import com.android.keyguard.OplusLegacyLockIconViewController;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.ViewMediatorCallback;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.application.impl.OplusSystemUIApplicationUtils;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.face.FaceConstants;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.OplusKeyguardViewMediatorEx;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController;
import com.android.systemui.lifecycle.UnlockViewLifecycleOwner$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.OplusNotificationShadeWindowControllerEx;
import com.android.systemui.shutdown.ShutDownDependencyEx;
import com.android.systemui.statusbar.OlockStateUtil;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.helper.NotificationCommHelper;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.ScrimState;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.Assert;
import com.android.systemui.util.JankUtils;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.android.wm.shell.shared.compat.SurfaceTransition;
import com.android.wm.shell.transition.Transitions;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl;
import com.oplus.keyguard.OplusKeyguardVibratorHelper;
import com.oplus.keyguard.OplusLockIconViewControllerExImpl;
import com.oplus.keyguard.OplusPowerBlockController;
import com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.keyguard.utils.OplusSwitchUserUtil;
import com.oplus.os.WaveformEffect;
import com.oplus.systemui.KeyguardRotationTransitionController;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.controller.WorkshopAodUnlockController;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.AODDisplayUtil$$ExternalSyntheticLambda0;
import com.oplus.systemui.aod.display.AODDisplayUtil$$ExternalSyntheticLambda1;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.face.FaceSwitchHelper;
import com.oplus.systemui.biometrics.face.FaceThreadUtil;
import com.oplus.systemui.biometrics.finger.FingerPrintTimeStat;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.FingerprintStateHelper;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.OplusQuickLaunchHelper;
import com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl;
import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
import com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl;
import com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager;
import com.oplus.systemui.keyguard.frontcamera.receiver.FrontCameraAnimReceiver;
import com.oplus.systemui.keyguard.gaia.OplusKeyguardGaiaManagerExImpl;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.keyguard.launcher.flag.OplusLauncherFlag;
import com.oplus.systemui.keyguard.lockdead.LockDeadUtil;
import com.oplus.systemui.keyguard.observer.LauncherOverlaySceneObserver;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimController;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimState;
import com.oplus.systemui.keyguard.oneshot.data.OneShotState;
import com.oplus.systemui.keyguard.smartlock.OplusSmartlockController;
import com.oplus.systemui.keyguard.telephony.SimStateHelper;
import com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.navigationbar.observer.SystemFoldModeObserver;
import com.oplus.systemui.notification.avater.SystemAvaterNotificationHelper;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplus.systemui.shade.NotificationPanelViewControllerExImp;
import com.oplus.systemui.statusbar.phone.ScrimBlurStateUtilsExImpl;
import com.oplus.systemui.statusbar.phone.ScrimControllerExImp;
import com.oplus.systemui.statusbar.widget.SysuiLifecycle;
import com.oplus.systemui.subdisplay.FakeSubDisplayUiController;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.keyguard.statistic.UnlockTimeStat;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.observer.HapticSettingObserver;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.AppSwitchManager;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.utils.Util;
import com.oplusos.wallpaperserver.WallpaperSignalController;
import dagger.Lazy;
import java.lang.Thread;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import oplus.util.IOplusGcSupressionExt;
import system.ext.loader.core.ExtLoader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardViewMediatorExImpl extends OplusKeyguardViewMediatorEx {
    public static final Companion Companion = new Companion();
    private static final String KEY_NAME_FLEXIBLE_ALPHA = "androidx.flexible.Alpha";
    private static final String OPLUS_COMPONENT_SAFE_PERMISSION = "oplus.permission.OPLUS_COMPONENT_SAFE";
    public static final String REASON_KEYGUARD_EXIT_FINISHED = "onKeyguardExitFinished";
    private static final String REQUEST_CAST_SCREEN_DO_KEYGUARD_LOCK = "cast_screen_do_keyguard_lock";
    private static final String REQUEST_COLLAPSE_SECOND_HOME_PANEL = "secondaryhome:collapse_panels";
    private static final String REQUEST_COMMAND_ACTION_BUTTON = "ActionButton";
    private static final String REQUEST_COMMAND_ALARM_EXIT_ON_KGD = "alarm_exit_on_keyguard";
    private static final String REQUEST_COMMAND_CANCEL_WHILE_SCREEN_OFF = "cancelRecognitionByScreenOff";
    public static final String REQUEST_COMMAND_DOUBLE_TAP_SCREEN = "oplus.wakeup.gesture:DOUBLE_TAP_SCREEN";
    private static final String REQUEST_COMMAND_LINGXI_KEY = "lingxikey";
    public static final String REQUEST_COMMAND_SINGLE_TAP_ON_PANORAMIC = "oplus.wakeup.gesture:SINGLE_TAP_ON_PANORAMIC";
    private static final String REQUEST_COMMAND_SKIP_PINHOLE_ANIM = "skipPinholeAnim";
    public static final String REQUEST_COMMAND_SPECIAL_ACTION_BLACK_GESTURE_WAKE = "OplusBlackScreenGestureDoubleTapController:blackGestureWake";
    private static final String REQUEST_COMMAND_SPRUCE_KEY = "sprucekey";
    public static final String REQUEST_COMMAND_SWIPE_UP_ON_PANORAMIC = "oplus.wakeup.gesture:SWIPE_UP_ON_PANORAMIC";
    public static final String REQUEST_COMMAND_SYSTEM_POWER_ON = "android.policy:POWER";
    private static final String REQUEST_COMMAND_UNLOCK_BY_MDM = "DeviceSecurityManager:setDeviceUnLocked";
    private static final String REQUEST_COMMAND_UNLOCK_OR_SHOW_SECURITY = "unlockOrShowSecurity";
    public static final String REQUEST_COMMAND_WAKE_UP_BY_FINGERPRINT = "android.service.fingerprint:WAKEUP";
    public static final String REQUEST_COMMAND_WAKE_UP_BY_KEY = "android.policy:KEY";
    public static final String REQUEST_COMMAND_WAKE_UP_BY_LEATHER_CASE = "OplusLeatherCaseMode";
    public static final String REQUEST_COMMAND_WAKE_UP_DUE_TO_HAND_UP = "oplus.wakeup.gesture:HAND_UP";
    public static final String REQUEST_COMMAND_WAKE_UP_DUE_TO_LIFT_HAND = "oplus.wakeup.gesture:LIFT_HAND";
    private static final String REQUEST_FROM_BLACK_GESTURE_WAKE = "ScreenOffGestureService:blackGestureWake";
    private static final String REQUEST_HIDE_SECOND_HOME_BOUNCER = "secondaryhome_hide_bouncer";
    private static final String REQUEST_SECOND_HOME_DO_KEYGUARD_LOCK = "secondaryhome_do_keyguard_lock";
    private static final String REQUEST_SECOND_HOME_PULL_DOWN_TO_LOCK = "secondaryhome_pulldowntolock";
    private static final String REQUEST_SHOW_SECOND_HOME_BOUNCER = "secondaryhome_show_bouncer";
    private static final String SECURE_KEY_KEYGUARD_GOING_AWAY = "sys.for.camera.keyguardGoingAway";
    private static final String STILL_IMAGE_CAMERA_SECURE = "android.media.action.STILL_IMAGE_CAMERA_SECURE";
    private static final String TAG = "OplusKeyguardViewMediator";
    private final IActivityTaskManager activityTaskManagerService;
    private final Lazy bottomAreaController;
    private OneShotAnimController cachedOneShotAnimController;
    private final Lazy centralSurfacesImpl;
    private final Handler clockRestoreHandler;
    public int clockRestoreRetryCount;
    private final OplusKeyguardViewMediatorExImpl$clockRestoreRunnable$1 clockRestoreRunnable;
    private final Context context;
    private SurfaceTransition curUnlockTransition;
    private final Runnable detectBlackScreenRunnable;
    private ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    public boolean hasKeyguardGoneOneTime;
    public boolean hasScreenTurnedOff;
    public boolean isLockAfterUserSwitch;
    public volatile boolean isStartKeyguardExitAnimHandling;
    private final Lazy keyguardStyleClockController;
    private final Lazy keyguardTransitionInteractorLazy;
    private final Lazy keyguardVerifyManagerLazy;
    private final Lazy keyguardViewMediator;
    public boolean leaveOpenOnKeyguardSceneAnimRunning;
    private final Lazy lockIconViewControllerLazy;
    private final Lazy lockScreenNotificationExtStateManager;
    private Handler mHandler;
    private KeyguardStateController mKeyguardStateController;
    private KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public boolean mLaterLockedForFullScreenAOD;
    private LockPatternUtils mLockPatternUtils;
    public boolean mNeedInterceptWhenAnimStart;
    private KeyguardRapidUnlockUtils mRapidUnlockUtils;
    private final ScreenLifecycle.Observer mScreenObserver;
    private volatile Boolean mSendLauncherKeyguardExit;
    private final Lazy notificationPanelViewControllerExImp;
    private final Lazy notificationShadeWindowController;
    public volatile boolean notifyLauncherUnlockAtGoingAway;
    private final Lazy oneShotAnimController;
    public boolean oneShotAnimControllerLookupDone;
    private final Lazy oneShotAnimState;
    private final OplusKeyguardViewMediatorExImpl$oneShotBouncerExpansionCallback$1 oneShotBouncerExpansionCallback;
    public boolean oneShotBouncerExpansionCallbackRegistered;
    private final Lazy oplusBiometricAuthControllerLazy;
    private final IOplusGcSupressionExt oplusGcSupressionExt = (IOplusGcSupressionExt) ExtLoader.create(IOplusGcSupressionExt.class);
    private final Lazy oplusKeyguardGaiaManagerLazy;
    private final Lazy oplusKeyguardUnlockAnimationController;
    private final Lazy oplusKeyguardVibratorHelperLazy;
    private final Lazy oplusKgdMaskInteractor;
    private final Lazy oplusKgdTransitionAnimationControllerImpl;
    private final Lazy oplusLockIconViewControllerExImpl;
    private final Lazy oplusLockScreenWallpaperController;
    private final Lazy oplusNotificationShadeWindowControllerEx;
    private final Lazy oplusPanelKeyguardAnimControllerImpl;
    private final Lazy oplusPowerBlockController;
    private final Lazy oplusSubDisplayUiController;
    private final Lazy oplusWallpaperAnimControllerImpl;
    private final Lazy pictorialMediator;
    private final Lazy primaryBouncerCallbackInteractor;
    private final Runnable resetKeyguardDoneDelayForUserSwitchRunnable;
    private final Runnable resetKeyguardGoingAwayFallbackRunnable;
    private final Lazy screenLifecycleLazy;
    private final Lazy scrimBlurStateUtils;
    private final Lazy scrimControllerExImp;
    private final SelectedUserInteractor selectedUserInteractor;
    private final Lazy statusBarKeyguardViewManager;
    private final Lazy statusBarStateController;
    private final Lazy switchUserUtilLazy;
    private Runnable updateKgdStateTask;
    private UserManager userManager;
    private final ViewTreeObserver.OnWindowFocusChangeListener windowFocusListener;
    public volatile boolean windowFocusListenerRegistered;
    private final Lazy workshopAodUnlockController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes2.dex */
        public final class OplusExceptionKillHandlerWrapper implements Thread.UncaughtExceptionHandler {
            private final Thread.UncaughtExceptionHandler defaultKillHandler;
            private final Thread.UncaughtExceptionHandler originHandler;

            public OplusExceptionKillHandlerWrapper(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread.UncaughtExceptionHandler uncaughtExceptionHandler2) {
                this.originHandler = uncaughtExceptionHandler;
                this.defaultKillHandler = uncaughtExceptionHandler2;
            }

            public final Thread.UncaughtExceptionHandler getDefaultKillHandler() {
                return this.defaultKillHandler;
            }

            public final Thread.UncaughtExceptionHandler getOriginHandler() {
                return this.originHandler;
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                StackTraceElement[] stackTrace = th != null ? th.getStackTrace() : null;
                boolean z = false;
                if (stackTrace != null && stackTrace.length != 0) {
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        String className = stackTraceElement.getClassName();
                        if (className != null && (StringsKt__StringsJVMKt.startsWith(className, "com.nearme.instant", false) || StringsKt__StringsJVMKt.startsWith(className, "a.a.a.", false) || StringsKt__StringsJVMKt.startsWith(className, "org.hapjs.", false))) {
                            z = true;
                            break;
                        }
                    }
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("uncaughtException, isInternalCrash = ", "OplusKeyguardViewMediator-->", "SystemUi--Keyguard", z);
                }
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.originHandler;
                if (z) {
                    try {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                        Result.m10817constructorimpl(Unit.INSTANCE);
                        return;
                    } catch (Throwable th2) {
                        Result.m10817constructorimpl(ResultKt.createFailure(th2));
                        return;
                    }
                }
                try {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                    Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.m10817constructorimpl(ResultKt.createFailure(th3));
                }
                try {
                    this.defaultKillHandler.uncaughtException(thread, th);
                    Result.m10817constructorimpl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    Result.m10817constructorimpl(ResultKt.createFailure(th4));
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class OneShotGoingAwayDecision {
        private final String detail;
        public final boolean isOneShot;
        private final String reason;

        public OneShotGoingAwayDecision(boolean z, String str, String str2) {
            this.isOneShot = z;
            this.reason = str;
            this.detail = str2;
        }

        public final String component2() {
            return this.reason;
        }

        public final String component3() {
            return this.detail;
        }

        public final OneShotGoingAwayDecision copy(boolean z, String str, String str2) {
            return new OneShotGoingAwayDecision(z, str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OneShotGoingAwayDecision)) {
                return false;
            }
            OneShotGoingAwayDecision oneShotGoingAwayDecision = (OneShotGoingAwayDecision) obj;
            return this.isOneShot == oneShotGoingAwayDecision.isOneShot && Intrinsics.areEqual(this.reason, oneShotGoingAwayDecision.reason) && Intrinsics.areEqual(this.detail, oneShotGoingAwayDecision.detail);
        }

        public final String getDetail() {
            return this.detail;
        }

        public final String getReason() {
            return this.reason;
        }

        public final int hashCode() {
            return this.detail.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isOneShot) * 31, 31, this.reason);
        }

        public String toString() {
            String str = this.reason;
            return DebugInfo$$ExternalSyntheticOutline0.m(AuthenticationResultModel$$ExternalSyntheticOutline0.m("OneShotGoingAwayDecision(isOneShot=", ", reason=", str, this.isOneShot, ", detail="), this.detail, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class OplusAnimJankListener extends AnimatorListenerAdapter {
        private final String animDesc;
        private final String animTag;
        public boolean cancelled;
        private final Context context;
        public boolean jankStarted;
        public int remainingDelayFrames;
        public final int scene;
        private final OplusKeyguardViewMediatorExImpl$OplusAnimJankListener$startJankFrameCallback$1 startJankFrameCallback;

        public OplusAnimJankListener(OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl, Context context, int i, String str, String str2) {
            this.context = context;
            this.scene = i;
            this.animDesc = str2;
            this.animTag = TextUtils.isEmpty(str2) ? str : CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str, UserA11yQsShortcutsRepository.SETTING_SEPARATOR, str2);
            OplusKeyguardViewMediatorExImpl$OplusAnimJankListener$startJankFrameCallback$1 oplusKeyguardViewMediatorExImpl$OplusAnimJankListener$startJankFrameCallback$1 = new OplusKeyguardViewMediatorExImpl$OplusAnimJankListener$startJankFrameCallback$1();
            oplusKeyguardViewMediatorExImpl$OplusAnimJankListener$startJankFrameCallback$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.startJankFrameCallback = oplusKeyguardViewMediatorExImpl$OplusAnimJankListener$startJankFrameCallback$1;
        }

        public static final void access$startJankTracking(OplusAnimJankListener oplusAnimJankListener) {
            if (oplusAnimJankListener.cancelled || oplusAnimJankListener.jankStarted || !OplusKgdTransitionAnimationControllerImpl.Companion.isQuickAffordanceOccludeUnoccludeAnimTag(oplusAnimJankListener.animDesc)) {
                return;
            }
            if (!OplusKgdTransitionAnimationControllerImpl.Companion.shouldSkipFirstOccludeUnoccludeJankReport(oplusAnimJankListener.scene)) {
                oplusAnimJankListener.jankStarted = true;
                JankUtils.gfxSceneBegin(oplusAnimJankListener.context, oplusAnimJankListener.scene, oplusAnimJankListener.animTag, 0L, 0L, false);
                return;
            }
            KgdLogUtil.i(OplusKeyguardViewMediatorExImpl.TAG, "skip first jank report after boot: " + oplusAnimJankListener.scene + " " + oplusAnimJankListener.animTag);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.cancelled = true;
            KgdLogUtil.i(OplusKeyguardViewMediatorExImpl.TAG, "onAnimationCancel : " + this.scene + " " + this.animTag);
            stopJankTracking();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            KgdLogUtil.i(OplusKeyguardViewMediatorExImpl.TAG, "onAnimationEnd : " + this.scene + " " + this.animTag);
            stopJankTracking();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            KgdLogUtil.i(OplusKeyguardViewMediatorExImpl.TAG, "onAnimationStart : " + this.scene + " " + this.animTag);
            this.cancelled = false;
            this.remainingDelayFrames = 4;
            Choreographer.getInstance().postFrameCallback(this.startJankFrameCallback);
        }

        public final void stopJankTracking() {
            Choreographer.getInstance().removeFrameCallback(this.startJankFrameCallback);
            OplusKgdTransitionAnimationControllerImpl.Companion companion = OplusKgdTransitionAnimationControllerImpl.Companion;
            int i = this.scene;
            companion.getClass();
            if (!OplusKgdTransitionAnimationControllerImpl.Companion.consumeSkippedOccludeUnoccludeJankEnd(i)) {
                if (this.jankStarted) {
                    JankUtils.gfxSceneEnd(this.context, this.scene);
                    this.jankStarted = false;
                    return;
                }
                return;
            }
            KgdLogUtil.i(OplusKeyguardViewMediatorExImpl.TAG, "skip paired jank end after boot: " + this.scene + " " + this.animTag);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$handleShow$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusKeyguardViewMediatorExImpl this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardStateController keyguardStateController;
            KeyguardStateController keyguardStateController2;
            KeyguardStateController keyguardStateController3;
            KeyguardUpdateMonitor keyguardUpdateMonitor;
            KeyguardUpdateMonitor keyguardUpdateMonitor2;
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.setKeyguardGoingAwayToSettings(false);
                    break;
                case 1:
                    OplusKeyguardViewMediatorExImpl.access$checkOrFixIfNeeded(this.this$0);
                    break;
                case 2:
                    int iCallSafeCenterGetSafeMode = OlockStateUtil.callSafeCenterGetSafeMode(this.this$0.context);
                    if (iCallSafeCenterGetSafeMode == 0) {
                        KgdLogUtil.i(OplusKeyguardViewMediatorExImpl.TAG, "olock_systemui get safemode success:0");
                        break;
                    } else if (iCallSafeCenterGetSafeMode == 1) {
                        OlockStateUtil.olockStateToStart(1);
                        this.this$0.olockPullUpKeyguard();
                        break;
                    } else if (iCallSafeCenterGetSafeMode == 2) {
                        OlockStateUtil.olockStateToStart(2);
                        this.this$0.olockPullUpKeyguard();
                        break;
                    } else {
                        KgdLogUtil.i(OplusKeyguardViewMediatorExImpl.TAG, "olock_systemui get safemode fail");
                        break;
                    }
                case 3:
                    ContentResolver contentResolver = this.this$0.context.getContentResolver();
                    Uri uri = Uri.parse(OlockStateUtil.OLOCK_SAFECENTER_AUTHORITY_CONTENT);
                    final Handler handler = new Handler(Looper.getMainLooper());
                    final OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl = this.this$0;
                    contentResolver.registerContentObserver(uri, true, new ContentObserver(handler) { // from class: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$handleOlock$2$1
                        @Override // android.database.ContentObserver
                        public final void onChange(boolean z, Uri uri2) {
                            String lastPathSegment;
                            super.onChange(z, uri2);
                            if (KeyguardUpdateMonitor.getCurrentUser() != 0) {
                                KgdLogUtil.i("OplusKeyguardViewMediator", "olock_systemui---currentUser!=0");
                                return;
                            }
                            if (!OlockStateUtil.isFingerprintSwitchOn(oplusKeyguardViewMediatorExImpl.context)) {
                                KgdLogUtil.i("OplusKeyguardViewMediator", "olock_systemui FingerprintSwitchOff");
                                return;
                            }
                            if (uri2 == null || (lastPathSegment = uri2.getLastPathSegment()) == null) {
                                lastPathSegment = "0";
                            }
                            if (lastPathSegment.equals("0")) {
                                OlockStateUtil.safeModeEnable = false;
                                OlockStateUtil.isInOlockHomePage = false;
                                OlockStateUtil.isNeedShowFingerprint = true;
                                OlockStateUtil.lockoutMode = 0;
                                OlockStateUtil.olockTriggerMode = 0;
                                OlockStateUtil.notifyOlockStateChanged();
                            } else {
                                OlockStateUtil.olockStateToStart(StringsKt__StringNumberConversionsKt.toIntOrNull(lastPathSegment));
                                oplusKeyguardViewMediatorExImpl.olockPullUpKeyguard();
                            }
                            KgdLogUtil.i("OplusKeyguardViewMediator", "olock_systemui get safemode callback success:".concat(lastPathSegment));
                        }
                    });
                    break;
                case 4:
                    KgdLogUtil.i(OplusKeyguardViewMediatorExImpl.TAG, "olock_systemui olockPullUpKeyguard");
                    Object obj = this.this$0.keyguardViewMediator.get();
                    OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl2 = this.this$0;
                    KeyguardViewMediator keyguardViewMediator = (KeyguardViewMediator) obj;
                    KeyguardUpdateMonitor keyguardUpdateMonitor3 = oplusKeyguardViewMediatorExImpl2.mKeyguardUpdateMonitor;
                    if (keyguardUpdateMonitor3 != null) {
                        keyguardUpdateMonitor3.clearFaceRecognized();
                    }
                    KeyguardUpdateMonitor keyguardUpdateMonitor4 = oplusKeyguardViewMediatorExImpl2.mKeyguardUpdateMonitor;
                    if (keyguardUpdateMonitor4 != null) {
                        keyguardUpdateMonitor4.clearFingerprintRecognized();
                    }
                    keyguardViewMediator.doKeyguardLocked(null, true);
                    LockPatternUtils lockPatternUtils = oplusKeyguardViewMediatorExImpl2.mLockPatternUtils;
                    if (lockPatternUtils != null) {
                        lockPatternUtils.requireStrongAuth(1, oplusKeyguardViewMediatorExImpl2.selectedUserInteractor.getSelectedUserId());
                    }
                    ((OplusLockIconViewControllerExImpl) this.this$0.oplusLockIconViewControllerExImpl.get()).checkUpdateStateAndVisibility(false);
                    break;
                case 5:
                    KeyguardUpdateMonitor keyguardUpdateMonitor5 = this.this$0.mKeyguardUpdateMonitor;
                    if (keyguardUpdateMonitor5 == null || !keyguardUpdateMonitor5.isFingerprintDetectionRunning()) {
                        KeyguardUpdateMonitor keyguardUpdateMonitor6 = this.this$0.mKeyguardUpdateMonitor;
                        Boolean boolValueOf = keyguardUpdateMonitor6 != null ? Boolean.valueOf(keyguardUpdateMonitor6.isKeyguardVisible$1()) : null;
                        KeyguardUpdateMonitor keyguardUpdateMonitor7 = this.this$0.mKeyguardUpdateMonitor;
                        Boolean boolValueOf2 = keyguardUpdateMonitor7 != null ? Boolean.valueOf(keyguardUpdateMonitor7.mKeyguardGoingAway) : null;
                        KeyguardUpdateMonitor keyguardUpdateMonitor8 = this.this$0.mKeyguardUpdateMonitor;
                        Boolean boolValueOf3 = keyguardUpdateMonitor8 != null ? Boolean.valueOf(keyguardUpdateMonitor8.mDeviceInteractive) : null;
                        boolean z = ((NotificationShadeWindowControllerImpl) this.this$0.notificationShadeWindowController.get()).mCurrentState.shadeFadingIn;
                        boolean z2 = ((KeyguardViewMediator) this.this$0.keyguardViewMediator.get()).mPendingLock;
                        StringBuilder sb = new StringBuilder("onFadeInEnd retry updateFingerprintListeningState isKeyguardVisible=");
                        sb.append(boolValueOf);
                        sb.append(" isKeyguardGoingAway=");
                        sb.append(boolValueOf2);
                        sb.append(" isDeviceInteractive=");
                        sb.append(boolValueOf3);
                        sb.append(" isShadeFadingIn=");
                        sb.append(z);
                        sb.append(" pendingLock=");
                        OplusChargeAnimController$$ExternalSyntheticOutline0.m(OplusKeyguardViewMediatorExImpl.TAG, sb, z2);
                        KeyguardUpdateMonitor keyguardUpdateMonitor9 = this.this$0.mKeyguardUpdateMonitor;
                        if (keyguardUpdateMonitor9 != null) {
                            keyguardUpdateMonitor9.updateFingerprintListeningState(2);
                            break;
                        }
                    }
                    break;
                case 6:
                    OplusSmartlockController.Companion.getInstance(this.this$0.context).keyguardStateChange(true);
                    break;
                case 7:
                    ((FakeSubDisplayUiController) this.this$0.oplusSubDisplayUiController.get()).processLockWhenTrustEnable();
                    break;
                case 8:
                    StatusBarKeyguardViewManager statusBarKeyguardViewManager = (StatusBarKeyguardViewManager) this.this$0.statusBarKeyguardViewManager.get();
                    if (Util.isChildrenOrStudyCenterMode() && KeyguardUtils.Companion.isSystemFbeMode(this.this$0.context) && (keyguardStateController = this.this$0.mKeyguardStateController) != null && ((KeyguardStateControllerImpl) keyguardStateController).mShowing && (keyguardStateController2 = this.this$0.mKeyguardStateController) != null && !((KeyguardStateControllerImpl) keyguardStateController2).mOccluded && (keyguardStateController3 = this.this$0.mKeyguardStateController) != null && !((KeyguardStateControllerImpl) keyguardStateController3).mKeyguardGoingAway && (keyguardUpdateMonitor = this.this$0.mKeyguardUpdateMonitor) != null && keyguardUpdateMonitor.mDeviceInteractive && (keyguardUpdateMonitor2 = this.this$0.mKeyguardUpdateMonitor) != null && !keyguardUpdateMonitor2.mGoingToSleep && !statusBarKeyguardViewManager.mStatusBarStateController.isDozing() && !((CentralSurfacesImpl) this.this$0.centralSurfacesImpl.get()).mIsLaunchingActivityOverLockscreen && !statusBarKeyguardViewManager.primaryBouncerIsOrWillBeShowing()) {
                        KgdLogUtil.i(OplusKeyguardViewMediatorExImpl.TAG, "reset FBE bouncer after system reboot initialized");
                        statusBarKeyguardViewManager.reset(false);
                        break;
                    }
                    break;
                case 9:
                    KeyguardUpdateMonitor keyguardUpdateMonitor10 = this.this$0.mKeyguardUpdateMonitor;
                    if (keyguardUpdateMonitor10 != null) {
                        keyguardUpdateMonitor10.cancelFaceAuth();
                        break;
                    }
                    break;
                case 10:
                    Log.d(OplusKeyguardViewMediatorExImpl.TAG, "Warning: force do keyguardDone before onBeforeUserSwitching()");
                    this.this$0.setKeyguardDoneDelayForMultiUserSwitch(false);
                    ((KeyguardViewMediator) this.this$0.keyguardViewMediator.get()).keyguardDone();
                    break;
                case 11:
                    KeyguardStateController keyguardStateController4 = this.this$0.mKeyguardStateController;
                    boolean z3 = keyguardStateController4 != null && ((KeyguardStateControllerImpl) keyguardStateController4).mShowing;
                    KeyguardStateController keyguardStateController5 = this.this$0.mKeyguardStateController;
                    boolean z4 = keyguardStateController5 != null && ((KeyguardStateControllerImpl) keyguardStateController5).mKeyguardGoingAway;
                    if (!z3 && z4) {
                        KgdLogUtil.w(OplusKeyguardViewMediatorExImpl.TAG, "resetKeyguardGoingAwayFallback: keyguard is not showing but mKeyguardGoingAway is still true, force reset it");
                        KeyguardStateController keyguardStateController6 = this.this$0.mKeyguardStateController;
                        if (keyguardStateController6 != null) {
                            ((KeyguardStateControllerImpl) keyguardStateController6).notifyKeyguardGoingAway(false);
                            break;
                        }
                    }
                    break;
                case 12:
                    KeyguardUpdateMonitor keyguardUpdateMonitor11 = this.this$0.mKeyguardUpdateMonitor;
                    if (keyguardUpdateMonitor11 != null) {
                        keyguardUpdateMonitor11.cancelFaceAuth();
                    }
                    KeyguardUpdateMonitor keyguardUpdateMonitor12 = this.this$0.mKeyguardUpdateMonitor;
                    if (keyguardUpdateMonitor12 != null) {
                        keyguardUpdateMonitor12.clearFaceRecognized();
                    }
                    KeyguardUpdateMonitor keyguardUpdateMonitor13 = this.this$0.mKeyguardUpdateMonitor;
                    if (keyguardUpdateMonitor13 != null) {
                        keyguardUpdateMonitor13.clearFingerprintRecognized();
                    }
                    ((OplusLockIconViewControllerExImpl) this.this$0.oplusLockIconViewControllerExImpl.get()).checkUpdateStateAndVisibility(false);
                    break;
                default:
                    KeyguardUpdateMonitor keyguardUpdateMonitor14 = this.this$0.mKeyguardUpdateMonitor;
                    if (keyguardUpdateMonitor14 != null) {
                        keyguardUpdateMonitor14.updateFingerprintListeningState(2);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$init$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class C20401 implements IObserverListener {
        @Override // com.oplusos.systemui.common.observer.IObserverListener
        public final void onChange(boolean z) {
            ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).updateNotificationPanelTouchState();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$packUpdateKgdStateTask$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC20411 implements Runnable {
        public /* synthetic */ boolean $aodShowing;
        public /* synthetic */ String $reason;
        public /* synthetic */ boolean $showing;
        public /* synthetic */ OplusKeyguardViewMediatorExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusSysUiSchedMgr.Companion.getInstance().requestSysResource(OplusSysUiSchedMgr.UafSceneEvent.LOCK_SCREEN_SHOW);
            boolean z = this.$showing;
            boolean z2 = this.$aodShowing;
            String str = this.$reason;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("updateActivityLockScreenState(", ", ", "),reason:", z, z2);
            sbM.append(str);
            Trace.traceBegin(8L, sbM.toString());
            OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl = this.this$0;
            oplusKeyguardViewMediatorExImpl.notifyUnlockCounter(null, oplusKeyguardViewMediatorExImpl.selectedUserInteractor.getSelectedUserId(), this.$showing);
            try {
                boolean zBooleanValue = KeyguardRotationTransitionController.getInstance(this.this$0.context).mKeyguardScreenRotationAllowed.booleanValue();
                OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl2 = this.this$0;
                if (zBooleanValue) {
                    KeyguardRotationTransitionController keyguardRotationTransitionController = KeyguardRotationTransitionController.getInstance(oplusKeyguardViewMediatorExImpl2.context);
                    boolean z3 = this.$showing;
                    boolean z4 = this.$aodShowing;
                    keyguardRotationTransitionController.mKgdShowing = z3;
                    KeyguardRotationTransitionController.AnonymousClass1 anonymousClass1 = keyguardRotationTransitionController.mUpdateLockScreenStateTask;
                    keyguardRotationTransitionController.mAodShowing = z4;
                    keyguardRotationTransitionController.mHandler.removeCallbacks(anonymousClass1);
                    if (keyguardRotationTransitionController.needDelayTask()) {
                        keyguardRotationTransitionController.mHasDelayState = true;
                        keyguardRotationTransitionController.mHasDelayLockScreenStateTask = true;
                    } else {
                        anonymousClass1.run();
                    }
                } else {
                    oplusKeyguardViewMediatorExImpl2.activityTaskManagerService.setLockScreenShown(this.$showing, this.$aodShowing);
                }
            } catch (RemoteException unused) {
            }
            Trace.traceEnd(8L);
            OplusSysUiSchedMgr.Companion.getInstance().releaseSysResource(OplusSysUiSchedMgr.UafSceneEvent.LOCK_SCREEN_SHOW);
            boolean z5 = this.$showing;
            boolean z6 = this.$aodShowing;
            KeyguardVFXController$$ExternalSyntheticOutline0.m(TextFieldImplKt$$ExternalSyntheticOutline0.m("updateActivityLockScreenState(", ", ", "),reason:", z5, z6), this.$reason, OplusKeyguardViewMediatorExImpl.TAG);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$requestKeyguard$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ OplusPowerBlockController $powerBlockController;
        public /* synthetic */ OplusKeyguardViewMediatorExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$powerBlockController.onPowerKeyWakeUpBeforeScreenOn()) {
                ((OplusNotificationShadeWindowControllerEx) this.this$0.oplusNotificationShadeWindowControllerEx.get()).showWallpaperBeforeScreenOn((NotificationShadeWindowControllerImpl) this.this$0.notificationShadeWindowController.get());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$requestKeyguard$5, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass5 implements Runnable {
        public /* synthetic */ int $startType;
        public /* synthetic */ OplusKeyguardViewMediatorExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor != null) {
                keyguardUpdateMonitor.requestFaceAuth((String) FaceConstants.FACEAUTHREQUEST.get(Integer.valueOf(this.$startType)));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$setShowingLocked$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC20421 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ boolean $showing;
        public /* synthetic */ OplusKeyguardViewMediatorExImpl this$0;

        public /* synthetic */ RunnableC20421(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl = this.this$0;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        KeyguardUpdateMonitor keyguardUpdateMonitor = oplusKeyguardViewMediatorExImpl.mKeyguardUpdateMonitor;
                        Log.d("SystemUi--Keyguard", "OplusKeyguardViewMediator-->".concat("setShowingLocked, getUserHasTrust=" + (keyguardUpdateMonitor != null ? Boolean.valueOf(keyguardUpdateMonitor.getUserHasTrust(KeyguardUpdateMonitor.getCurrentUser())) : null)));
                    }
                    boolean z = this.$showing;
                    OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl2 = this.this$0;
                    if (!z) {
                        OplusQuickLaunchHelper.Companion.getInstance(oplusKeyguardViewMediatorExImpl2.context).qlmUnregisterInputEventDelayed();
                        break;
                    } else {
                        oplusKeyguardViewMediatorExImpl2.oplusGcSupressionExt.callGcSupression(3, 1000);
                        OplusQuickLaunchHelper.Companion.getInstance(this.this$0.context).qlmRegisterInputEvent();
                        break;
                    }
                default:
                    Settings.Global.putInt(this.this$0.context.getContentResolver(), OplusKeyguardViewMediatorExImpl.SECURE_KEY_KEYGUARD_GOING_AWAY, this.$showing ? 1 : 0);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$setupLocked$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class C20431 implements KeyguardRapidUnlockUtils.IKeyguardExitCallback {
        public /* synthetic */ OplusKeyguardViewMediatorExImpl this$0;

        @Override // com.oplus.keyguard.utils.KeyguardRapidUnlockUtils.IKeyguardExitCallback
        public final void keyguardGoingAway(String str) {
            ((KeyguardViewMediator) this.this$0.keyguardViewMediator.get()).keyguardGoingAway(str);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$setupLocked$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements KeyguardCustomizeManager.OnChangeListener {
        public /* synthetic */ KeyguardCustomizeManager $manager;

        @Override // com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager.OnChangeListener
        public final void onChange() {
            KeyguardCustomizeManager keyguardCustomizeManager = this.$manager;
            KeyguardFeatureOption.INSTANCE.getClass();
            keyguardCustomizeManager.checkPasswordChangePolicy(KeyguardFeatureOption.isSupportFpUnlock());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$userActivity$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC20441 implements Runnable {
        public /* synthetic */ Object $pm;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ RunnableC20441(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((PowerManager) this.$pm).userActivity(SystemClock.uptimeMillis(), false);
                    break;
                default:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "OplusKeyguardViewMediator-->cancelFaceAuth by REQUEST_COMMAND_CANCEL_WHILE_SCREEN_OFF");
                    }
                    ((KeyguardUpdateMonitor) this.$pm).cancelFaceAuth();
                    break;
            }
        }
    }

    public OplusKeyguardViewMediatorExImpl(Context context, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9, Lazy lazy10, IActivityTaskManager iActivityTaskManager, SelectedUserInteractor selectedUserInteractor, Lazy lazy11, Lazy lazy12, Lazy lazy13, Lazy lazy14, Lazy lazy15, Lazy lazy16, Lazy lazy17, Lazy lazy18, Lazy lazy19, Lazy lazy20, Lazy lazy21, Lazy lazy22, Lazy lazy23, Lazy lazy24, Lazy lazy25, Lazy lazy26, Lazy lazy27, Lazy lazy28, Lazy lazy29, Lazy lazy30, Lazy lazy31, Lazy lazy32, Lazy lazy33, Lazy lazy34) {
        this.context = context;
        this.keyguardVerifyManagerLazy = lazy;
        this.oplusKeyguardVibratorHelperLazy = lazy2;
        this.oplusBiometricAuthControllerLazy = lazy3;
        this.oplusSubDisplayUiController = lazy4;
        this.switchUserUtilLazy = lazy5;
        this.screenLifecycleLazy = lazy6;
        this.oplusPowerBlockController = lazy7;
        this.workshopAodUnlockController = lazy8;
        this.notificationShadeWindowController = lazy9;
        this.oplusKeyguardGaiaManagerLazy = lazy10;
        this.activityTaskManagerService = iActivityTaskManager;
        this.selectedUserInteractor = selectedUserInteractor;
        this.centralSurfacesImpl = lazy11;
        this.statusBarStateController = lazy12;
        this.lockIconViewControllerLazy = lazy13;
        this.notificationPanelViewControllerExImp = lazy14;
        this.pictorialMediator = lazy15;
        this.oplusWallpaperAnimControllerImpl = lazy16;
        this.scrimControllerExImp = lazy17;
        this.oplusLockScreenWallpaperController = lazy18;
        this.oplusKgdTransitionAnimationControllerImpl = lazy19;
        this.oplusPanelKeyguardAnimControllerImpl = lazy20;
        this.oplusLockIconViewControllerExImpl = lazy21;
        this.statusBarKeyguardViewManager = lazy22;
        this.oplusKeyguardUnlockAnimationController = lazy23;
        this.oplusKgdMaskInteractor = lazy24;
        this.keyguardViewMediator = lazy25;
        this.lockScreenNotificationExtStateManager = lazy26;
        this.scrimBlurStateUtils = lazy27;
        this.bottomAreaController = lazy28;
        this.oneShotAnimState = lazy29;
        this.oneShotAnimController = lazy30;
        this.keyguardStyleClockController = lazy31;
        this.primaryBouncerCallbackInteractor = lazy32;
        this.keyguardTransitionInteractorLazy = lazy33;
        this.oplusNotificationShadeWindowControllerEx = lazy34;
        OplusKeyguardViewMediatorExImpl$oneShotBouncerExpansionCallback$1 oplusKeyguardViewMediatorExImpl$oneShotBouncerExpansionCallback$1 = new OplusKeyguardViewMediatorExImpl$oneShotBouncerExpansionCallback$1();
        oplusKeyguardViewMediatorExImpl$oneShotBouncerExpansionCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.oneShotBouncerExpansionCallback = oplusKeyguardViewMediatorExImpl$oneShotBouncerExpansionCallback$1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(10);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.resetKeyguardDoneDelayForUserSwitchRunnable = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(11);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.resetKeyguardGoingAwayFallbackRunnable = anonymousClass12;
        OplusKeyguardViewMediatorExImpl$windowFocusListener$1 oplusKeyguardViewMediatorExImpl$windowFocusListener$1 = new OplusKeyguardViewMediatorExImpl$windowFocusListener$1();
        oplusKeyguardViewMediatorExImpl$windowFocusListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.windowFocusListener = oplusKeyguardViewMediatorExImpl$windowFocusListener$1;
        OplusKeyguardViewMediatorExImpl$mScreenObserver$1 oplusKeyguardViewMediatorExImpl$mScreenObserver$1 = new OplusKeyguardViewMediatorExImpl$mScreenObserver$1();
        oplusKeyguardViewMediatorExImpl$mScreenObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScreenObserver = oplusKeyguardViewMediatorExImpl$mScreenObserver$1;
        AnonymousClass1 anonymousClass13 = new AnonymousClass1(1);
        anonymousClass13.this$0 = this;
        VarHandle.storeStoreFence();
        this.detectBlackScreenRunnable = anonymousClass13;
        this.clockRestoreHandler = new Handler(Looper.getMainLooper());
        OplusKeyguardViewMediatorExImpl$clockRestoreRunnable$1 oplusKeyguardViewMediatorExImpl$clockRestoreRunnable$1 = new OplusKeyguardViewMediatorExImpl$clockRestoreRunnable$1();
        oplusKeyguardViewMediatorExImpl$clockRestoreRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.clockRestoreRunnable = oplusKeyguardViewMediatorExImpl$clockRestoreRunnable$1;
    }

    public static final void access$checkOrFixIfNeeded(OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl) {
        int visibility;
        boolean z;
        KeyguardUpdateMonitor keyguardUpdateMonitor = oplusKeyguardViewMediatorExImpl.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor != null) {
            boolean zIsKeyguardVisible$1 = keyguardUpdateMonitor.isKeyguardVisible$1();
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("checkOrFixIfNeeded(), isKeyguardVisible = ", TAG, zIsKeyguardVisible$1);
            if (zIsKeyguardVisible$1) {
                ViewGroup windowRootView = ((NotificationShadeWindowControllerImpl) oplusKeyguardViewMediatorExImpl.notificationShadeWindowController.get()).getWindowRootView();
                if (windowRootView != null) {
                    z = windowRootView.getVisibility() == 0;
                    visibility = windowRootView.getVisibility();
                } else {
                    visibility = -1;
                    z = true;
                }
                KgdLogUtil.i(TAG, "checkOrFixIfNeeded(), visible = " + z + ", visibility = " + visibility);
                if (!z) {
                    KgdLogUtil.e(TAG, "warning, window is invisible");
                    if (((OplusKeyguardGaiaManagerExImpl) oplusKeyguardViewMediatorExImpl.oplusKeyguardGaiaManagerLazy.get()) != null) {
                        OplusKeyguardGaiaManagerExImpl.onEvent(101312, visibility);
                        return;
                    }
                    return;
                }
                if (!KeyguardRapidUnlockUtils.Companion.getKeyguardComposed()) {
                    KgdLogUtil.e(TAG, "warning, surface is invisible");
                    if (((OplusKeyguardGaiaManagerExImpl) oplusKeyguardViewMediatorExImpl.oplusKeyguardGaiaManagerLazy.get()) != null) {
                        OplusKeyguardGaiaManagerExImpl.onEvent(101313, 0);
                        return;
                    }
                    return;
                }
                if (CommonUtils.getAodMode() != 1) {
                    KgdLogUtil.i(TAG, "perfect, checkOrFixIfNeeded PASS");
                    return;
                }
                KgdLogUtil.e(TAG, "warning, aod mode is " + CommonUtils.getAodMode() + ")");
                if (((OplusKeyguardGaiaManagerExImpl) oplusKeyguardViewMediatorExImpl.oplusKeyguardGaiaManagerLazy.get()) != null) {
                    OplusKeyguardGaiaManagerExImpl.onEvent(101314, CommonUtils.getAodMode());
                }
            }
        }
    }

    public static SurfaceTransition.Params generateDefaultParams(long j, long j2) {
        ActivityTransitionAnimator.Companion.getClass();
        return SurfaceTransition.Params.create(j, j2, 0, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneShotAnimController getOneShotAnimControllerOrNull() {
        if (this.oneShotAnimControllerLookupDone) {
            return this.cachedOneShotAnimController;
        }
        this.oneShotAnimControllerLookupDone = true;
        if (UserHandle.myUserId() != 0) {
            this.cachedOneShotAnimController = null;
            return null;
        }
        OneShotAnimController oneShotAnimController = (OneShotAnimController) this.oneShotAnimController.get();
        this.cachedOneShotAnimController = oneShotAnimController;
        return oneShotAnimController;
    }

    public static void resetSystemUIDefaultUncaughtExceptionHandlerIfNeed() {
        try {
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.UncaughtExceptionHandler sDefaultUncaughtExceptionHandler = OplusSystemUIApplicationUtils.INSTANCE.getSDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != null && sDefaultUncaughtExceptionHandler != null && !(defaultUncaughtExceptionHandler instanceof Companion.OplusExceptionKillHandlerWrapper) && !defaultUncaughtExceptionHandler.equals(sDefaultUncaughtExceptionHandler)) {
                Companion.OplusExceptionKillHandlerWrapper oplusExceptionKillHandlerWrapper = new Companion.OplusExceptionKillHandlerWrapper(defaultUncaughtExceptionHandler, sDefaultUncaughtExceptionHandler);
                KgdLogUtil.i(TAG, "reset default uncaught exception handler, cur=" + defaultUncaughtExceptionHandler + " def=" + sDefaultUncaughtExceptionHandler + " new=" + oplusExceptionKillHandlerWrapper);
                Thread.setDefaultUncaughtExceptionHandler(oplusExceptionKillHandlerWrapper);
            }
            Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setKeyguardGoingAwayToSettings(boolean z) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        RunnableC20421 runnableC20421 = new RunnableC20421(1);
        runnableC20421.this$0 = this;
        runnableC20421.$showing = z;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(runnableC20421);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void addAnimJankListener(Animator animator, int i, String str, String str2) {
        animator.addListener(new OplusAnimJankListener(this, this.context, i, str, str2));
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0132  */
    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int appendKeyguardGoingAwayFlags(int r8) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl.appendKeyguardGoingAwayFlags(int):int");
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void beforeOccludeAnimationStart() {
        AODDisplayUtil aODDisplayUtil = AODDisplayUtil.getInstance(this.context);
        aODDisplayUtil.getClass();
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp() && aODDisplayUtil.mOplusAODMaskAnimController.isWakingUpAnimRunning) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", " before occlude animation start and waking up animation is running, need stopAodMaskAnim for isNoneLocalHBMPanoramicProcessType");
            }
            Handler handler = aODDisplayUtil.mMainHandler;
            AODDisplayUtil$$ExternalSyntheticLambda0 aODDisplayUtil$$ExternalSyntheticLambda0 = new AODDisplayUtil$$ExternalSyntheticLambda0(13);
            aODDisplayUtil$$ExternalSyntheticLambda0.f$0 = aODDisplayUtil;
            VarHandle.storeStoreFence();
            handler.post(aODDisplayUtil$$ExternalSyntheticLambda0);
        }
    }

    public final void cancelUpdateKgdStateTask() {
        ViewTreeObserver viewTreeObserver;
        ViewGroup windowRootView = ((NotificationShadeWindowControllerImpl) this.notificationShadeWindowController.get()).getWindowRootView();
        if (windowRootView != null && (viewTreeObserver = windowRootView.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnWindowFocusChangeListener(this.windowFocusListener);
        }
        this.windowFocusListenerRegistered = false;
        Runnable runnable = this.updateKgdStateTask;
        if (runnable != null) {
            Log.d(TAG, "updateActivityLockScreenState exec the waiting task");
            KeyguardThreadUtil.Companion.getWorkHandler().removeCallbacks(runnable);
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public SurfaceTransition changeUnlockTransitionIfNeed(SurfaceTransition surfaceTransition, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback, AnimatedSurface[] animatedSurfaceArr) {
        if (needRapidUnlock(animatedSurfaceArr)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardViewMediator-->changeUnlockTransitionIfNeed return null for rapid unlock");
            }
            return null;
        }
        if (surfaceTransition == null) {
            if (iRemoteAnimationFinishedCallback != null) {
                return ((OplusKgdTransitionAnimationControllerImpl) this.oplusKgdTransitionAnimationControllerImpl.get()).changeUnlockTransitionRunnerIfNeed(iRemoteAnimationFinishedCallback, animatedSurfaceArr);
            }
            return null;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardViewMediator-->".concat("already has transition=" + surfaceTransition));
        }
        return surfaceTransition;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean checkFullscreenAodDelay(int i, long j) {
        ExifInterface$$ExternalSyntheticOutline1.m(i, "setting alarm to turn off keyguard, seq = ", TAG);
        if (j >= 5000 || !isFullScreenAODMode(true)) {
            return false;
        }
        KeyguardViewMediator keyguardViewMediator = (KeyguardViewMediator) this.keyguardViewMediator.get();
        Handler handler = this.mHandler;
        if (handler != null) {
            OplusKeyguardViewMediatorExImpl$checkFullscreenAodDelay$1$1 oplusKeyguardViewMediatorExImpl$checkFullscreenAodDelay$1$1 = new OplusKeyguardViewMediatorExImpl$checkFullscreenAodDelay$1$1();
            oplusKeyguardViewMediatorExImpl$checkFullscreenAodDelay$1$1.$it = keyguardViewMediator;
            oplusKeyguardViewMediatorExImpl$checkFullscreenAodDelay$1$1.this$0 = this;
            oplusKeyguardViewMediatorExImpl$checkFullscreenAodDelay$1$1.$sequence = i;
            VarHandle.storeStoreFence();
            handler.postDelayed(oplusKeyguardViewMediatorExImpl$checkFullscreenAodDelay$1$1, j);
        }
        return true;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void clearBiometricRecognized() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor != null && keyguardUpdateMonitor.getIsFaceAuthenticated() && ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).isFaceAuthStayOnKeyguard(false)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardViewMediator-->onSimStateChanged, face auth stay on Keyguard, clearBiometricRecognized");
            }
            KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor2 != null) {
                keyguardUpdateMonitor2.clearFaceRecognized();
            }
            KeyguardUpdateMonitor keyguardUpdateMonitor3 = this.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor3 != null) {
                keyguardUpdateMonitor3.clearFingerprintRecognized();
            }
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void clearNotificationCount() {
        SystemAvaterNotificationHelper.getInstance(this.context).clearNotificationCount(false);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean clearSurfaceForLauncher() {
        return FingerSwitchHelper.Companion.getInstance(this.context).getSkipSpeedUnlock();
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void composeKeyguardForRelock(String str) {
        KeyguardViewMediator keyguardViewMediator = (KeyguardViewMediator) this.keyguardViewMediator.get();
        if (keyguardViewMediator == null || !keyguardViewMediator.mDeviceInteractive) {
            return;
        }
        KeyguardRapidUnlockUtils keyguardRapidUnlockUtils = this.mRapidUnlockUtils;
        if (keyguardRapidUnlockUtils != null) {
            keyguardRapidUnlockUtils.composeKeyguard(true, str);
        }
        setHasStartedGoingToSleepAfterKeyguardExitAnim(false);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void consumeKeyguardDoneDelay() {
        OplusSwitchUserUtil oplusSwitchUserUtil = (OplusSwitchUserUtil) this.switchUserUtilLazy.get();
        if (oplusSwitchUserUtil.mKeyguardDoneDelay) {
            oplusSwitchUserUtil.mKeyguardDoneDelay = false;
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void dismiss() {
        if (OplusSubDisplayUtils.Companion.getInstance(this.context).getSubDisplayShow()) {
            KeyguardStateController keyguardStateController = this.mKeyguardStateController;
            if (keyguardStateController == null || !keyguardStateController.isUnlocked()) {
                ((FakeSubDisplayUiController) this.oplusSubDisplayUiController.get()).showOrHideBouncer(true);
            }
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void doKeyguardLaterLockedForFullscreenAod() {
        this.mLaterLockedForFullScreenAOD = true;
        ((KeyguardViewMediator) this.keyguardViewMediator.get()).doKeyguardLaterLocked(500L);
        ((KeyguardViewMediator) this.keyguardViewMediator.get()).setLockedLater(true);
        setLockLater(true);
        KgdLogUtil.i(TAG, "Going to sleep delayed for fullscreen aod");
    }

    public final void enableDefaultFingerResApk(String str) {
        String onScreenFingerprintAnimStyle = KeyguardUtils.Companion.getOnScreenFingerprintAnimStyle(this.context, str);
        KgdLogUtil.i(TAG, "onBootCompleted, enableDefaultFingerResApk key=" + str + ", " + onScreenFingerprintAnimStyle);
        OplusKeyguardViewMediatorExImpl$enableDefaultFingerResApk$r$1 oplusKeyguardViewMediatorExImpl$enableDefaultFingerResApk$r$1 = new OplusKeyguardViewMediatorExImpl$enableDefaultFingerResApk$r$1();
        oplusKeyguardViewMediatorExImpl$enableDefaultFingerResApk$r$1.$key = str;
        oplusKeyguardViewMediatorExImpl$enableDefaultFingerResApk$r$1.$style = onScreenFingerprintAnimStyle;
        oplusKeyguardViewMediatorExImpl$enableDefaultFingerResApk$r$1.this$0 = this;
        VarHandle.storeStoreFence();
        if (TextUtils.isEmpty(onScreenFingerprintAnimStyle)) {
            return;
        }
        KeyguardThreadUtil.Companion.postOnBackgroundThread(oplusKeyguardViewMediatorExImpl$enableDefaultFingerResApk$r$1);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void exitKeyguardAndFinishSurfaceBehindRemoteAnimation() {
        ViewGroup windowRootView;
        NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) this.notificationShadeWindowController.get();
        if (notificationShadeWindowControllerImpl == null || (windowRootView = notificationShadeWindowControllerImpl.getWindowRootView()) == null) {
            return;
        }
        windowRootView.setAlpha(1.0f);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void finishSurfaceBehindRemoteAnimation(boolean z) {
        WorkshopAodUnlockController workshopAodUnlockController = (WorkshopAodUnlockController) this.workshopAodUnlockController.get();
        if (z) {
            workshopAodUnlockController.restore("KeyguardExitFinished");
        } else {
            workshopAodUnlockController.getClass();
        }
        setBetweenExitKeyguardAndFinishSurfaceBehind(false);
        if (z) {
            SmoothTransitionController.Companion companion = SmoothTransitionController.Companion;
            if (companion.isWorkShopAodEnable(this.context) || companion.isPanoramicAodEnable(this.context)) {
                ((CentralSurfacesImpl) this.centralSurfacesImpl.get()).updateScrimController();
            }
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public int getCurrentUserId() {
        if (isMultiUserBeginSwitch()) {
            return ((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).getTargetUserId();
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor != null) {
            return keyguardUpdateMonitor.getUserId();
        }
        return 0;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public boolean getInterruptPlayUnlockSound() {
        return ((FakeSubDisplayUiController) this.oplusSubDisplayUiController.get()).interruptPlayUnlockSound();
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public KeyguardViewMediator getKeyguardViewMediator() {
        return (KeyguardViewMediator) this.keyguardViewMediator.get();
    }

    public final boolean getLeaveOpenOnKeyguardSceneAnimRunning() {
        return this.leaveOpenOnKeyguardSceneAnimRunning;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public OplusKgdTransitionAnimationController getOplusKgdTransitionAnimationController() {
        return (OplusKgdTransitionAnimationController) this.oplusKgdTransitionAnimationControllerImpl.get();
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public boolean getUserSwitchShouldKeyguardDoneDelay() {
        return ((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).mKeyguardDoneDelay;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public boolean getUserSwitchShouldStopDoKeyguard() {
        OplusSwitchUserUtil oplusSwitchUserUtil = (OplusSwitchUserUtil) this.switchUserUtilLazy.get();
        if (!oplusSwitchUserUtil.mStopDoKeyguard) {
            return false;
        }
        oplusSwitchUserUtil.mStopDoKeyguard = false;
        return true;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public boolean getWindowFocusListenerRegistered() {
        return this.windowFocusListenerRegistered;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void handleAnimationFinished(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        try {
            Log.w(TAG, "Skipping remote animation - view root not ready finishedCallback.onAnimationFinished");
            iRemoteAnimationFinishedCallback.onAnimationFinished();
        } catch (RemoteException e) {
            Log.e(TAG, "Wasn't able to callback", e);
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void handleCancelKeyguardExitAnimation(boolean z) {
        ViewGroup windowRootView;
        this.curUnlockTransition = null;
        if (!z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardViewMediator-->handleCancelKeyguardExitAnimation isNeedHide setTrue");
            }
            KeyguardRapidUnlockUtils keyguardRapidUnlockUtils = this.mRapidUnlockUtils;
            if (keyguardRapidUnlockUtils != null) {
                keyguardRapidUnlockUtils.setNeedHide(true);
            }
        }
        OplusPowerBlockController oplusPowerBlockController = (OplusPowerBlockController) this.oplusPowerBlockController.get();
        oplusPowerBlockController.getClass();
        Assert.isMainThread();
        oplusPowerBlockController.resetBiometricPowerBlock("CancelKeyguardExit");
        NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) this.notificationShadeWindowController.get();
        if (notificationShadeWindowControllerImpl != null && (windowRootView = notificationShadeWindowControllerImpl.getWindowRootView()) != null) {
            windowRootView.setAlpha(1.0f);
        }
        KeyguardViewMediator keyguardViewMediator = (KeyguardViewMediator) this.keyguardViewMediator.get();
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        boolean z2 = keyguardStateController != null && ((KeyguardStateControllerImpl) keyguardStateController).mKeyguardGoingAway;
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        boolean z3 = (keyguardUpdateMonitor == null || keyguardUpdateMonitor.mDeviceInteractive) ? false : true;
        if (!z2 || z || z3) {
            updateActivityLockScreenState(keyguardViewMediator.mShowing, keyguardViewMediator.mAodShowing, "handleCancelKeyguardExitAnimation");
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public boolean handleDismiss(IKeyguardDismissCallback iKeyguardDismissCallback, KeyguardViewController keyguardViewController) {
        NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) this.notificationShadeWindowController.get();
        boolean z = false;
        if ((notificationShadeWindowControllerImpl != null ? notificationShadeWindowControllerImpl.getWindowRootView() : null) == null) {
            KgdLogUtil.e(TAG, "handleDismiss error: windowRootView null return");
            return false;
        }
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        if (keyguardStateController != null) {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
            if (keyguardStateControllerImpl.mCanDismissLockScreen && keyguardStateControllerImpl.mShowing && !QSFragmentHelper.getInstance().mIsExpanded && !((StatusBarKeyguardViewManager) keyguardViewController).needsFullscreenBouncer()) {
                z = true;
            }
        }
        if (z) {
            ((KeyguardViewMediator) this.keyguardViewMediator.get()).keyguardDone();
            if (iKeyguardDismissCallback != null) {
                try {
                    iKeyguardDismissCallback.onDismissSucceeded();
                    return z;
                } catch (RemoteException e) {
                    Log.i("DismissCallbackWrapper", "Failed to call callback", e);
                }
            }
        }
        return z;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public boolean handleHide(Runnable runnable, Animation animation, boolean z, boolean z2) {
        Message messageObtainMessage;
        Handler handler;
        Handler handler2;
        KeyguardRapidUnlockUtils keyguardRapidUnlockUtils;
        KeyguardUpdateMonitor keyguardUpdateMonitor;
        KeyguardUpdateMonitor keyguardUpdateMonitor2;
        Handler handler3;
        KeyguardUpdateMonitor keyguardUpdateMonitor3;
        boolean z3 = false;
        boolean z4 = ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).isFaceAuthStayOnKeyguard(false) && (keyguardUpdateMonitor3 = this.mKeyguardUpdateMonitor) != null && keyguardUpdateMonitor3.getIsFaceAuthenticated();
        if (((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).mMultiUserBeginSwitch) {
            KeyguardRapidUnlockUtils.Companion.getInstance().composeKeyguard(true, "handleHide_switchUser");
            if (this.isKeyguardDoneDelayForMultiUserSwitch) {
                Log.d(TAG, "handleHide, switchUser pending KeyguardDoneDelay, skip exit");
                return true;
            }
            Log.d(TAG, "handleHide, switchUser");
            KeyguardViewMediator keyguardViewMediator = (KeyguardViewMediator) this.keyguardViewMediator.get();
            keyguardViewMediator.mLastHideRequest = keyguardViewMediator.mLastShowRequest;
            ((KeyguardViewMediator) this.keyguardViewMediator.get()).handleStartKeyguardExitAnimation(new KeyguardViewMediator.OplusStartKeyguardExitAnimParams(generateDefaultParams(0L, 0L), 0, null, null, null, true, "switchUser"));
            return true;
        }
        if (z && !z2) {
            KeyguardUpdateMonitor keyguardUpdateMonitor4 = this.mKeyguardUpdateMonitor;
            if (((keyguardUpdateMonitor4 == null || !keyguardUpdateMonitor4.isFingerprintAuthenticated()) && ((keyguardUpdateMonitor = this.mKeyguardUpdateMonitor) == null || !keyguardUpdateMonitor.getIsFaceAuthenticated())) || ((((keyguardUpdateMonitor2 = this.mKeyguardUpdateMonitor) == null || !keyguardUpdateMonitor2.isFingerprintAuthenticated()) && z4) || shouldKeepFingerprintRecognizedOnKeyguardDone())) {
                Log.d(TAG, "handleHide, sliding or Secure unlock");
                KeyguardViewMediator keyguardViewMediator2 = (KeyguardViewMediator) this.keyguardViewMediator.get();
                keyguardViewMediator2.mLastHideRequest = keyguardViewMediator2.mLastShowRequest;
                ((KeyguardViewMediator) this.keyguardViewMediator.get()).keyguardGoingAway("Sliding or Secure Unlock");
                KeyguardStateController keyguardStateController = this.mKeyguardStateController;
                if ((keyguardStateController == null || !((KeyguardStateControllerImpl) keyguardStateController).mPrimaryBouncerShowing) && UnlockTimeStat.Companion.getInstance(this.context) != null) {
                    UnlockTimeStat.recordAuthenticatedTime(4);
                    return true;
                }
            } else {
                KeyguardRapidUnlockUtils keyguardRapidUnlockUtils2 = this.mRapidUnlockUtils;
                if (keyguardRapidUnlockUtils2 == null || !keyguardRapidUnlockUtils2.hasResume) {
                    Log.d(TAG, "handleHide, rapid unlock again");
                    KeyguardRapidUnlockUtils keyguardRapidUnlockUtils3 = this.mRapidUnlockUtils;
                    if (keyguardRapidUnlockUtils3 != null) {
                        Context context = this.context;
                        KeyguardUpdateMonitor keyguardUpdateMonitor5 = this.mKeyguardUpdateMonitor;
                        keyguardRapidUnlockUtils3.resumeActivityForBiometricsUnlock(context, true, (keyguardUpdateMonitor5 == null || !keyguardUpdateMonitor5.isFingerprintAuthenticated()) ? 2 : 1);
                        return true;
                    }
                } else {
                    Log.d(TAG, "handleHide, rapid unlock");
                    KeyguardViewMediator keyguardViewMediator3 = (KeyguardViewMediator) this.keyguardViewMediator.get();
                    keyguardViewMediator3.mLastHideRequest = keyguardViewMediator3.mLastShowRequest;
                    KeyguardUpdateMonitor keyguardUpdateMonitor6 = this.mKeyguardUpdateMonitor;
                    if (keyguardUpdateMonitor6 == null || !keyguardUpdateMonitor6.mKeyguardGoingAway) {
                        Log.d(TAG, "handleHide keyguardGoingAway run again");
                        runnable.run();
                    }
                    SurfaceTransition.Params paramsGenerateDefaultParams = generateDefaultParams(animation.getStartOffset() + SystemClock.uptimeMillis(), animation.getDuration());
                    Handler handler4 = this.mHandler;
                    messageObtainMessage = handler4 != null ? handler4.obtainMessage(12, new KeyguardViewMediator.OplusStartKeyguardExitAnimParams(paramsGenerateDefaultParams, 0, null, null, null, true, "rapid unlock timeout")) : null;
                    if (messageObtainMessage != null && !this.isStartKeyguardExitAnimHandling && (handler3 = this.mHandler) != null) {
                        handler3.sendMessageDelayed(messageObtainMessage, 1000L);
                        return true;
                    }
                }
            }
        } else if (z2) {
            Log.d(TAG, "handleHide, occluded");
            KeyguardUpdateMonitor keyguardUpdateMonitor7 = this.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor7 != null && keyguardUpdateMonitor7.mKeyguardGoingAway) {
                z3 = true;
            }
            boolean z5 = KeyguardRapidUnlockUtils.Companion.getInstance().isPanoramicAodFpUnlock;
            if ((z3 || ((keyguardRapidUnlockUtils = this.mRapidUnlockUtils) != null && keyguardRapidUnlockUtils.hasResume)) && z5) {
                Log.d(TAG, "handleHide, occluded in panoramic unlocking, return");
                return true;
            }
            KeyguardViewMediator keyguardViewMediator4 = (KeyguardViewMediator) this.keyguardViewMediator.get();
            keyguardViewMediator4.mLastHideRequest = keyguardViewMediator4.mLastShowRequest;
            KeyguardViewMediator.OplusStartKeyguardExitAnimParams oplusStartKeyguardExitAnimParams = new KeyguardViewMediator.OplusStartKeyguardExitAnimParams(generateDefaultParams(animation.getStartOffset() + SystemClock.uptimeMillis(), animation.getDuration()), 0, null, null, null, true, "handleHide");
            if (!((OplusKgdTransitionAnimationControllerImpl) this.oplusKgdTransitionAnimationControllerImpl.get()).isSpruceAnimRunning()) {
                ((KeyguardViewMediator) this.keyguardViewMediator.get()).handleStartKeyguardExitAnimation(oplusStartKeyguardExitAnimParams);
                return true;
            }
            if (this.isStartKeyguardExitAnimHandling) {
                Log.d(TAG, "handleHide, isStartKeyguardExitAnimHandling, return");
                return true;
            }
            Handler handler5 = this.mHandler;
            messageObtainMessage = handler5 != null ? handler5.obtainMessage(12, oplusStartKeyguardExitAnimParams) : null;
            if (messageObtainMessage != null && (handler2 = this.mHandler) != null) {
                handler2.sendMessageDelayed(messageObtainMessage, 1000L);
                return true;
            }
        } else {
            Log.d(TAG, "handleHide");
            KeyguardViewMediator keyguardViewMediator5 = (KeyguardViewMediator) this.keyguardViewMediator.get();
            keyguardViewMediator5.mLastHideRequest = keyguardViewMediator5.mLastShowRequest;
            SurfaceTransition.Params paramsGenerateDefaultParams2 = generateDefaultParams(animation.getStartOffset() + SystemClock.uptimeMillis(), animation.getDuration());
            Handler handler6 = this.mHandler;
            messageObtainMessage = handler6 != null ? handler6.obtainMessage(12, new KeyguardViewMediator.OplusStartKeyguardExitAnimParams(paramsGenerateDefaultParams2, 0, null, null, null, true, "timeout")) : null;
            if ((((ScreenLifecycle) this.screenLifecycleLazy.get()).getScreenState() != 0 || (z && !this.isStartKeyguardExitAnimHandling)) && messageObtainMessage != null && (handler = this.mHandler) != null) {
                handler.sendMessageDelayed(messageObtainMessage, 1000L);
            }
        }
        return true;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void handleKeyguardDone() {
        FingerPrintTimeStat.Companion.getInstance(this.context).getClass();
        FingerPrintTimeStat.onKeyguardDoneTime = SystemClock.elapsedRealtime();
        if (!((OplusKeyguardVerifyManagerExImpl) this.keyguardVerifyManagerLazy.get()).needVerifyPwdWhenSysRebooted()) {
            ((OplusKeyguardGaiaManagerExImpl) this.oplusKeyguardGaiaManagerLazy.get()).onEvent(101317, this.mHandler);
        }
        ((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).onKeyguardDone();
        ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).getEx().setResetButtonNotCheckFailAttemp(false);
    }

    public final void handleOlock(boolean z) {
        if (!OlockStateUtil.isSafeCenterProviderExist(this.context)) {
            KgdLogUtil.i(TAG, "olock_systemui---safecenter not support");
            return;
        }
        KgdLogUtil.i(TAG, "olock_systemui-handleOlock");
        if (OlockStateUtil.isFingerprintSwitchOn(this.context)) {
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            companion.runOnWorkThread(anonymousClass1);
        }
        if (!z) {
            KgdLogUtil.e(TAG, "olock_systemui no need registerContentObserver");
            return;
        }
        KgdLogUtil.i(TAG, "olock_systemui registerContentObserver");
        KeyguardThreadUtil.Companion companion2 = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(3);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        companion2.runOnWorkThread(anonymousClass12);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void handlePreventModeChanged() {
        ((KeyguardViewMediator) this.keyguardViewMediator.get()).adjustStatusBarLocked(false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleShow() {
        /*
            r3 = this;
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager$Companion r0 = com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager.Companion
            android.content.Context r1 = r3.context
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager r0 = r0.getInstance(r1)
            r0.removeAllMessages()
            com.oplus.keyguard.utils.KeyguardRapidUnlockUtils$Companion r0 = com.oplus.keyguard.utils.KeyguardRapidUnlockUtils.Companion
            com.oplus.keyguard.utils.KeyguardRapidUnlockUtils r0 = r0.getInstance()
            java.lang.String r1 = "handleShow"
            r2 = 1
            r0.composeKeyguard(r2, r1)
            dagger.Lazy r0 = r3.notificationShadeWindowController
            java.lang.Object r0 = r0.get()
            com.android.systemui.shade.NotificationShadeWindowControllerImpl r0 = (com.android.systemui.shade.NotificationShadeWindowControllerImpl) r0
            r1 = 0
            if (r0 == 0) goto L29
            com.android.systemui.shade.NotificationShadeWindowState r0 = r0.mCurrentState
            boolean r0 = r0.shadeFadingIn
            if (r0 != r2) goto L29
            goto L4e
        L29:
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isFoldDevice()
            if (r0 != 0) goto L35
            goto L49
        L35:
            dagger.Lazy r0 = r3.keyguardViewMediator
            java.lang.Object r0 = r0.get()
            com.android.systemui.keyguard.KeyguardViewMediator r0 = (com.android.systemui.keyguard.KeyguardViewMediator) r0
            boolean r2 = r0.mShowing
            if (r2 == 0) goto L4e
            boolean r0 = r0.mPendingLock
            if (r0 != 0) goto L4e
            boolean r0 = r3.hasScreenTurnedOff
            if (r0 == 0) goto L4e
        L49:
            java.lang.String r0 = "keyguardShow"
            r3.sendMsgToLauncher(r0, r1)
        L4e:
            android.os.Handler r0 = r3.mHandler
            if (r0 == 0) goto L57
            java.lang.Runnable r2 = r3.resetKeyguardGoingAwayFallbackRunnable
            r0.removeCallbacks(r2)
        L57:
            dagger.Lazy r0 = r3.lockScreenNotificationExtStateManager
            java.lang.Object r0 = r0.get()
            com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager r0 = (com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager) r0
            r0.onEnterKeyguard()
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isLightOs()
            if (r0 == 0) goto L7c
            com.oplusos.keyguard.utils.KeyguardThreadUtil$Companion r0 = com.oplusos.keyguard.utils.KeyguardThreadUtil.Companion
            com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$handleShow$1 r2 = new com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$handleShow$1
            r2.<init>(r1)
            r2.this$0 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.runOnWorkThread(r2)
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl.handleShow():void");
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void handleStartKeyguardExitAnimation() {
        this.isStartKeyguardExitAnimHandling = true;
        ((ScrimControllerExImp) this.scrimControllerExImp.get()).setRunnerUnlock(false);
        FingerPrintTimeStat.Companion.getInstance(this.context).getClass();
        FingerPrintTimeStat.onStartKeyguardExitAnimationTime = SystemClock.elapsedRealtime();
        if (UnlockTimeStat.Companion.getInstance(this.context) != null) {
            UnlockTimeStat.onStartKeyguardExitAnimationTime = SystemClock.elapsedRealtime();
        }
        setHasStartedGoingToSleepAfterKeyguardExitAnim(false);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void handleSystemReady(ViewMediatorCallback viewMediatorCallback) {
        KeyguardPasswordUtils.INSTANCE.doAutoPINCompat(this.mLockPatternUtils, KeyguardUpdateMonitor.getCurrentUser(), this.context);
        FakeSubDisplayUiController fakeSubDisplayUiController = (FakeSubDisplayUiController) this.oplusSubDisplayUiController.get();
        fakeSubDisplayUiController.setKeyguardViewMediator((KeyguardViewMediator) this.keyguardViewMediator.get());
        fakeSubDisplayUiController.setViewMediatorCallback(viewMediatorCallback);
        fakeSubDisplayUiController.keyguardStated();
        Object obj = this.lockIconViewControllerLazy.get();
        OplusLegacyLockIconViewController oplusLegacyLockIconViewController = obj instanceof OplusLegacyLockIconViewController ? (OplusLegacyLockIconViewController) obj : null;
        if (oplusLegacyLockIconViewController != null) {
            oplusLegacyLockIconViewController.setViewMediatorCallback(viewMediatorCallback);
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor != null && keyguardUpdateMonitor.mKeyguardShowing) {
            sendMsgToLauncher("handleSystemReady", false);
        }
        handleOlock(true);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean hasAnySimCardLocked() {
        KeyguardSecurityModel.SecurityMode securityMode = SimStateHelper.Companion.getInstance(this.context).getSecurityMode();
        return securityMode == KeyguardSecurityModel.SecurityMode.SimPin || securityMode == KeyguardSecurityModel.SecurityMode.SimPuk;
    }

    public final boolean hasSendLauncherKeyguardExit() {
        Boolean bool = this.mSendLauncherKeyguardExit;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public float hookRemoteChangeLeashAlphaInit(TaskInfo taskInfo) {
        Bundle oplusExtraBundle;
        if (taskInfo == null || (oplusExtraBundle = TaskInfoAddon.getOplusExtraBundle(taskInfo)) == null || !oplusExtraBundle.getBoolean(FlexibleUtils.KEY_LAUNCH_TASK_HAS_CAPTION, false)) {
            return 1.0f;
        }
        float f = oplusExtraBundle.getFloat("androidx.flexible.Alpha", 1.0f);
        if (f == 1.0f) {
            return f;
        }
        KgdLogUtil.i(TAG, "hookRemoteChangeLeashAlphaInit alpha=" + f);
        return f;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void init(KeyguardViewMediator keyguardViewMediator, KeyguardUpdateMonitor keyguardUpdateMonitor, LockPatternUtils lockPatternUtils, KeyguardStateController keyguardStateController, Handler handler) {
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mKeyguardStateController = keyguardStateController;
        this.mLockPatternUtils = lockPatternUtils;
        this.mHandler = handler;
        ((ScreenLifecycle) this.screenLifecycleLazy.get()).addObserver(this.mScreenObserver);
        this.userManager = (UserManager) this.context.getSystemService("user");
        SystemFoldModeObserver.Companion.getInstance().addListener(new C20401());
        LauncherOverlaySceneObserver.INSTANCE.registerForUserSwitch(this.context, false);
        FingerSwitchHelper.Companion.getInstance(this.context);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void initAutoCarConnection(View view) {
        Context context;
        AODDisplayUtil aODDisplayUtil = AODDisplayUtil.getInstance(this.context);
        aODDisplayUtil.getClass();
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isExpRegion() || (context = aODDisplayUtil.mContext) == null || view == null) {
            return;
        }
        LiveData type = new CarConnection(context).getType();
        SysuiLifecycle.ViewLifecycle viewLifecycleViewAttachLifecycle = SysuiLifecycle.viewAttachLifecycle(view);
        AODDisplayUtil$$ExternalSyntheticLambda1 aODDisplayUtil$$ExternalSyntheticLambda1 = new AODDisplayUtil$$ExternalSyntheticLambda1();
        aODDisplayUtil$$ExternalSyntheticLambda1.f$0 = aODDisplayUtil;
        VarHandle.storeStoreFence();
        type.observe(viewLifecycleViewAttachLifecycle, aODDisplayUtil$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean isEsimLockedBySlot(int i) {
        return SimStateHelper.Companion.getInstance(this.context).isEsimLockedBySlot(i);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean isFirstTimeInKeyguard() {
        return !this.hasKeyguardGoneOneTime;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean isFullScreenAODMode(boolean z) {
        boolean z2 = OplusSubDisplayUtils.Companion.getInstance(this.context).getSubDisplayShow() && ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getSubFullscreenController().isFullscreenEnabled();
        return z ? z2 && this.mLaterLockedForFullScreenAOD : z2;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean isLockAfterUserSwitch() {
        return this.isLockAfterUserSwitch;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean isMultiUserBeginSwitch() {
        return ((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).mMultiUserBeginSwitch;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean isMultiUserSwitching() {
        return ((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).mStopDoKeyguard;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean isNotificationPanelExpanded() {
        NotificationPanelViewController base = ((NotificationPanelViewControllerExImp) this.notificationPanelViewControllerExImp.get()).getBase();
        if (base != null) {
            return base.isExpanded();
        }
        return false;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean isOneShotUnlockAnimKeyguard() {
        return ((OneShotAnimState) this.oneShotAnimState.get()).getOneShotState() == OneShotState.UNLOCK_ANIM_KEYGUARD;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean isPanoramicAodInShowWhenFpUnlock() {
        return KeyguardRapidUnlockUtils.Companion.getInstance().isPanoramicAodFpUnlock;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public boolean isReceivedFindPhoneBroadcast(String str, boolean z) {
        if (!Intrinsics.areEqual(this.context.getString(R.string.findphone_lock_keyguard_action), str)) {
            return false;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onReceive: find my phone, isShowing ", "OplusKeyguardViewMediator-->", "SystemUi--Keyguard", z);
        }
        LockDeadUtil.updateLockDeadState(this.context);
        return true;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean isSimAlreadyUnlocked(int i) {
        boolean z = SimStateHelper.Companion.getInstance(this.context).getSimState(i) == 5;
        if (z && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(i, "onSimStateChanged(), subId=", ", already READY, don't to lock.", "OplusKeyguardViewMediator-->", "SystemUi--Keyguard");
        }
        return z;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean isWorkshopPerformType() {
        return AODDisplayUtil.getInstance(this.context).mPerformAodType == 2;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void keepWallpaperIfLeaveOpenOnKeyguardScene(boolean z) {
        this.leaveOpenOnKeyguardSceneAnimRunning = z && ((StatusBarStateControllerImpl) ((SysuiStatusBarStateController) this.statusBarStateController.get())).leaveOpenOnKeyguardHide();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("keepWallpaperIfLeaveOpenOnKeyguardScene=", "OplusKeyguardViewMediator-->", "SystemUi--Keyguard", this.leaveOpenOnKeyguardSceneAnimRunning);
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void keyguardExitNoRemoteAnim() {
        KeyguardRapidUnlockUtils keyguardRapidUnlockUtils = this.mRapidUnlockUtils;
        if (keyguardRapidUnlockUtils != null) {
            keyguardRapidUnlockUtils.resumeActivityForBiometricsUnlock(this.context, false, 0);
        }
        KeyguardRapidUnlockUtils keyguardRapidUnlockUtils2 = this.mRapidUnlockUtils;
        if (keyguardRapidUnlockUtils2 != null) {
            keyguardRapidUnlockUtils2.resetRapidUnlocking();
        }
        ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).setIsOverlayReplacingValue(0);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void keyguardExitNoRemoteAnimStart() {
        OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
        if (oneShotAnimControllerOrNull != null) {
            oneShotAnimControllerOrNull.clearPendingBiometricSyncDelay("keyguardExitNoRemoteAnimStart");
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if ((keyguardUpdateMonitor != null && keyguardUpdateMonitor.mGoingToSleep) || getHasStartedGoingToSleepAfterKeyguardExitAnim()) {
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("keyguardExitNoRemoteAnimStart skip unlockByNoAnim.hasStartedGoingToSleepAfterKeyguardExitAnim:", TAG, getHasStartedGoingToSleepAfterKeyguardExitAnim());
        } else {
            ((OplusWallpaperAnimControllerImpl) this.oplusWallpaperAnimControllerImpl.get()).triggerKeyguardUnlockByNoAnimEvent();
            ((OplusPanelKeyguardAnimControllerImpl) this.oplusPanelKeyguardAnimControllerImpl.get()).triggerKeyguardUnlockByNoAnimEvent();
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void keyguardGoingAway() {
        int i;
        KeyguardUpdateMonitor keyguardUpdateMonitor;
        KeyguardUpdateMonitor keyguardUpdateMonitor2;
        boolean z = false;
        ((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).setProcessStartWhenReboot(false);
        ((PictorialMediator) this.pictorialMediator.get()).mIsProcessStartWhenReboot = false;
        FingerPrintTimeStat.Companion.getInstance(this.context).getClass();
        FingerPrintTimeStat.onSystemUIKeyguardGoingAwayTime = SystemClock.elapsedRealtime();
        if (UnlockTimeStat.Companion.getInstance(this.context) != null) {
            UnlockTimeStat.onSystemUIKeyguardGoingAwayTime = SystemClock.elapsedRealtime();
        }
        setHasStartedGoingToSleepAfterKeyguardExitAnim(false);
        setOplusKeyguardGoingAway(true);
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(this.resetKeyguardGoingAwayFallbackRunnable);
        }
        cancelUpdateKgdStateTask();
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLightOs()) {
            setKeyguardGoingAwayToSettings(true);
        }
        OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
        OneShotAnimState oneShotAnimState = (OneShotAnimState) this.oneShotAnimState.get();
        oneShotAnimState.getClass();
        if (OplusLauncherFlag.isOneShotEnabled() && KeyguardUtils.Companion.getCLASSIC_ANIM_LEVEL() == -1 && ((i = oneShotAnimState.animLevelOverride) == -1 ? oneShotAnimState.platformGaussianLevel >= 2 : i <= 2) && ((((((keyguardUpdateMonitor = this.mKeyguardUpdateMonitor) != null && keyguardUpdateMonitor.isFingerprintAuthenticated()) || ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).fingerprintAuthenticated) && FingerSwitchHelper.Companion.getInstance(this.context).isFingerprintUnlockEnterDesktop()) || ((keyguardUpdateMonitor2 = this.mKeyguardUpdateMonitor) != null && keyguardUpdateMonitor2.getIsFaceAuthenticated() && !FaceSwitchHelper.getInstance(this.context).mFaceUnlockStayOn)) && oneShotAnimControllerOrNull != null)) {
            oneShotAnimControllerOrNull.markPendingBiometricSyncDelay("keyguardGoingAway biometric");
        }
        if (!oneShotAnimRunning() && !KeyguardRapidUnlockUtils.Companion.getInstance().hasResume) {
            z = true;
        }
        this.notifyLauncherUnlockAtGoingAway = z;
        if (this.notifyLauncherUnlockAtGoingAway) {
            tryStartOneShotUnlock(null);
        }
        ((OplusKeyguardUnlockAnimationControllerExImpl) this.oplusKeyguardUnlockAnimationController.get()).suppressGcForUnlockAnim();
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void keyguardGone() {
        this.hasKeyguardGoneOneTime = true;
        setOplusKeyguardGoingAway(false);
        setFlashReboot(false);
        OplusPowerBlockController oplusPowerBlockController = (OplusPowerBlockController) this.oplusPowerBlockController.get();
        oplusPowerBlockController.fpUnlockingInScreenOff = false;
        oplusPowerBlockController.mShowWallpaperBeforeScreenOn = false;
        oplusPowerBlockController.updatePowerBlock("keyguardGone");
        ((OplusWallpaperAnimControllerImpl) this.oplusWallpaperAnimControllerImpl.get()).setProcessStartWhenReboot(false);
        FingerPrintTimeStat.Companion.getInstance(this.context).getClass();
        FingerPrintTimeStat.onKeyguardGoneTime = SystemClock.elapsedRealtime();
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        if (keyguardStateController != null && ((KeyguardStateControllerImpl) keyguardStateController).mKeyguardFadingAway) {
            ((StatusBarKeyguardViewManager) this.statusBarKeyguardViewManager.get()).onKeyguardFadedAway();
        }
        ((OplusKeyguardUnlockAnimationControllerExImpl) this.oplusKeyguardUnlockAnimationController.get()).setNeedChangeStatusbarShowAnim(false);
        ((OplusKgdMaskInteractor) this.oplusKgdMaskInteractor.get()).keyguardGoneResetBackgroundMask();
        SmoothTransitionController companion = SmoothTransitionController.Companion.getInstance(this.context);
        companion.getClass();
        LogUtil.i$default(LogUtil.TAG_AOD, "SmoothTransitionController", "onkeyguardGone", null, 8);
        companion.fixOrphanAodShowStateIfNeed("onKeyguardGone");
        if (!SmoothTransitionController.isGoingToSleep && !SmoothTransitionController.isKeyGuardVisible) {
            companion.updateCurrentUistateWorkThread(SmoothTransitionController.SmoothTransitionUiState.UNLOCK, true);
        }
        companion.setPwmPulseState(SmoothTransitionController.SmoothTransitionUiState.UNLOCK, "onKeyguardGone");
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(this.resetKeyguardGoingAwayFallbackRunnable);
        }
        Handler handler2 = this.mHandler;
        if (handler2 != null) {
            handler2.postDelayed(this.resetKeyguardGoingAwayFallbackRunnable, 10000L);
        }
        ((OplusKeyguardBottomAreaController) this.bottomAreaController.get()).onKeyguardGone();
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public long lockAfterTimeout(ContentResolver contentResolver) {
        return 5000L;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void modifyRemoteChangeIfNeed(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo;
        if (transitionInfo.getType() == 6 || (transitionInfo.getFlags() & 2048) == 0 || change.getMode() != 4 || (taskInfo = change.getTaskInfo()) == null || taskInfo.getWindowingMode() != 2) {
            return;
        }
        KgdLogUtil.i(TAG, "hide pip window in appear, target=" + change + " leashValid=" + change.getLeash().isValid());
        SurfaceControl leash = change.getLeash();
        if (!leash.isValid()) {
            leash = null;
        }
        if (leash != null) {
            try {
                Result.m10817constructorimpl(transaction.hide(leash));
            } catch (Throwable th) {
                Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void modifyTransitionInfoIfNeed(TransitionInfo transitionInfo) {
        if (AODDisplayUtil.getInstance(this.context).isPanoramicProcessType() && transitionInfo.getType() == 6 && (transitionInfo.getFlags() & 2048) != 0) {
            transitionInfo.getChanges().clear();
            KgdLogUtil.i(TAG, "remove all changes when in change and appearing");
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean needLockWhenStrongAuthChanged() {
        if (((ShutDownDependencyEx) DependencyEx.sDependency.getDependency(ShutDownDependencyEx.class)).getOplusManuallyLockEx().isSupported()) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor != null) {
                return keyguardUpdateMonitor.isUserInLockdown(KeyguardUpdateMonitor.getCurrentUser());
            }
            return false;
        }
        LockPatternUtils lockPatternUtils = this.mLockPatternUtils;
        if (lockPatternUtils != null) {
            return lockPatternUtils.isUserInLockdown(KeyguardUpdateMonitor.getCurrentUser());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean needRapidUnlock(com.android.wm.shell.shared.compat.AnimatedSurface[] r6) {
        /*
            r5 = this;
            com.oplus.keyguard.utils.KeyguardRapidUnlockUtils$Companion r0 = com.oplus.keyguard.utils.KeyguardRapidUnlockUtils.Companion
            com.oplus.keyguard.utils.KeyguardRapidUnlockUtils r0 = r0.getInstance()
            boolean r0 = r0.isPanoramicAodFpUnlock
            r1 = 0
            if (r0 == 0) goto L1d
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isLocalHBM()
            if (r0 != 0) goto L54
            boolean r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isSupportOpticalFps()
            if (r0 != 0) goto L1d
            goto L54
        L1d:
            android.content.Context r0 = r5.context
            boolean r0 = com.oplusos.systemui.common.util.ScrimUtil.isMiddleOrHighAnimLevel(r0, r1)
            if (r0 == 0) goto L3c
            if (r6 == 0) goto L3c
            int r0 = r6.length
            r2 = r1
        L29:
            if (r2 >= r0) goto L54
            r3 = r6[r2]
            android.app.ActivityManager$RunningTaskInfo r3 = r3.taskInfo
            if (r3 == 0) goto L39
            r4 = 2
            int r3 = r3.getActivityType()
            if (r4 != r3) goto L39
            goto L3c
        L39:
            int r2 = r2 + 1
            goto L29
        L3c:
            dagger.Lazy r6 = r5.notificationShadeWindowController
            java.lang.Object r6 = r6.get()
            com.android.systemui.shade.NotificationShadeWindowControllerImpl r6 = (com.android.systemui.shade.NotificationShadeWindowControllerImpl) r6
            boolean r6 = r6.isPowerBlock()
            if (r6 == 0) goto L54
            com.oplus.keyguard.utils.KeyguardRapidUnlockUtils r5 = r5.mRapidUnlockUtils
            if (r5 == 0) goto L54
            boolean r5 = r5.hasResume
            r6 = 1
            if (r5 != r6) goto L54
            return r6
        L54:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl.needRapidUnlock(com.android.wm.shell.shared.compat.AnimatedSurface[]):boolean");
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public boolean notShowKeyguardForFactoryVersion(LockPatternUtils lockPatternUtils) {
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isFactoryVersion() && !lockPatternUtils.isSecure(KeyguardUpdateMonitor.getCurrentUser());
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void notifyLauncherForInteractiveKeyguard() {
        KgdLogUtil.i(TAG, "notifyLauncherForInteractiveKeyguard: send going-to-sleep message to launcher");
        LauncherMessenger.Companion.getInstance(this.context).sendMessage();
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void notifyLauncherSurfaceControlIfNeeded(TransitionInfo transitionInfo) {
        ActivityManager.RunningTaskInfo taskInfo;
        int flags = transitionInfo.getFlags();
        int type = transitionInfo.getType();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("info.flags = ", flags, type, ", info.type = ", "OplusKeyguardViewMediator-->"));
        }
        SurfaceControl leash = null;
        if ((flags & 256) != 0 && (type == 4 || type == 1)) {
            int size = transitionInfo.getChanges().size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                if (change != null && (taskInfo = change.getTaskInfo()) != null) {
                    ComponentName componentName = taskInfo.topActivity;
                    String packageName = componentName != null ? componentName.getPackageName() : null;
                    ComponentName componentName2 = taskInfo.topActivity;
                    String className = componentName2 != null ? componentName2.getClassName() : null;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("pkgName=", packageName, ",className=", className, ",change=");
                        sbM.append(change);
                        sbM.append(",taskInfo=");
                        sbM.append(taskInfo);
                        Log.d("SystemUi--Keyguard", "OplusKeyguardViewMediator-->".concat(sbM.toString()));
                    }
                    if ("com.android.launcher".equals(packageName) && "com.android.launcher.Launcher".equals(className)) {
                        leash = change.getLeash();
                        break;
                    }
                }
                i++;
            }
        }
        OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
        if (oneShotAnimControllerOrNull != null) {
            oneShotAnimControllerOrNull.notifyLauncherSurfaceControl(leash);
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void notifyStartSurfaceBehindRemoteAnimation(Runnable runnable) {
        if (this.notifyLauncherUnlockAtGoingAway) {
            runnable.run();
        } else {
            tryStartOneShotUnlock(runnable);
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void notifyUnlockCounter(LockPatternUtils lockPatternUtils, int i, boolean z) {
        if (lockPatternUtils == null) {
            OplusKeyguardUnlockCounter.getInstance(this.context).notifyUnlockCounter(z);
        } else if (lockPatternUtils.isLockScreenDisabled(i)) {
            OplusKeyguardUnlockCounter.getInstance(this.context).notifyUnlockCounter(z);
        }
    }

    public final void notifyWallpaperKeyguardShowCallbacks(boolean z) {
        Context context = this.context;
        if (z) {
            WallpaperSignalController.Companion.getInstance(context).onKeyguardEvent(3);
            return;
        }
        WallpaperSignalController.Companion companion = WallpaperSignalController.Companion;
        if (!companion.getInstance(context).isRapidUnlock) {
            companion.getInstance(this.context).onKeyguardEvent(1);
        }
        companion.getInstance(this.context).setRapidUnlock(false);
    }

    public final void olockPullUpKeyguard() {
        if (OlockStateUtil.INSTANCE.getSafeModeEnable() && OlockStateUtil.isFingerprintSwitchOn(this.context)) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(12);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThread(anonymousClass1);
        }
        OlockStateUtil.callSafeCenterGetSafeMode(this.context);
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(4);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass12);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void onBeforeUserSwitching() {
        OplusPowerBlockController oplusPowerBlockController = (OplusPowerBlockController) this.oplusPowerBlockController.get();
        oplusPowerBlockController.fpUnlockingInScreenOff = false;
        oplusPowerBlockController.mShowWallpaperBeforeScreenOn = false;
        oplusPowerBlockController.updatePowerBlock("onBeforeUserSwitching");
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void onBootCompleted() {
        ChargingAnimationImpl chargingAnimationImpl = ChargingAnimationImpl.getInstance(this.context);
        if (chargingAnimationImpl != null) {
            ChargingAnimationImpl.AnonymousClass4 anonymousClass4 = chargingAnimationImpl.mHandler;
            boolean zIsBootCompleted = chargingAnimationImpl.isBootCompleted();
            StringBuilder sb = new StringBuilder("onBootCompleted,mIsScreenOn=");
            sb.append(chargingAnimationImpl.mIsScreenOn);
            sb.append(",mPendingShowAnim=");
            sb.append(chargingAnimationImpl.mPendingShowAnim);
            sb.append(",mPendingShowTips=");
            UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(",isBootComplete=", "ChargingAnimationImpl", sb, chargingAnimationImpl.mPendingShowTips, zIsBootCompleted);
            if (chargingAnimationImpl.mIsScreenOn && chargingAnimationImpl.mPendingShowAnim && zIsBootCompleted) {
                anonymousClass4.removeMessages(0);
                anonymousClass4.sendEmptyMessageDelayed(0, 1000L);
                chargingAnimationImpl.mPendingShowAnim = false;
            }
            if (chargingAnimationImpl.mIsScreenOn && chargingAnimationImpl.mPendingShowTips && zIsBootCompleted) {
                anonymousClass4.removeMessages(1);
                anonymousClass4.sendEmptyMessageDelayed(1, 1000L);
            }
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportUdfps()) {
            OnScreenFpSwitchHelper companion = OnScreenFpSwitchHelper.Companion.getInstance(this.context);
            if (companion == null || !companion.isNewStyle) {
                enableDefaultFingerResApk(KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE);
            } else {
                enableDefaultFingerResApk(KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_ICON);
                enableDefaultFingerResApk(KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_PRESS);
            }
        }
        KgdLogUtil.i(TAG, "onBootCompleted, updateScreenWH");
        KeyguardUtils.Companion.updateScreenWH(this.context);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void onFadeInEnd() {
        Handler handler;
        if (!oneShotAnimRunning()) {
            sendMsgToLauncher("fadeInEnd", false);
        }
        ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).updateHighlightState(this.context, "fadeInEnd");
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLightOs()) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportOpticalFps() && ((KeyguardViewMediator) this.keyguardViewMediator.get()).mDeviceInteractive) {
                KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
                if ((keyguardUpdateMonitor == null || !keyguardUpdateMonitor.isFingerprintDetectionRunning()) && (handler = this.mHandler) != null) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(5);
                    anonymousClass1.this$0 = this;
                    VarHandle.storeStoreFence();
                    handler.post(anonymousClass1);
                }
            }
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void onFinishedGoingToSleep(int i) {
        if (i == 3 && ((KeyguardViewMediator) this.keyguardViewMediator.get()).mShowing && !oneShotAnimRunning()) {
            KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = (KeyguardStyleClockControllerImpl) this.keyguardStyleClockController.get();
            int oneShotAnimStateForWeather = keyguardStyleClockControllerImpl.getOneShotAnimStateForWeather();
            if (oneShotAnimStateForWeather == 0 || oneShotAnimStateForWeather == 1) {
                KgdLogUtil.i(TAG, "maybeResendWeatherClockShowOnTimeoutSleep: resend WEATHER_CLOCK_SHOW_IMMEDIATELY");
                keyguardStyleClockControllerImpl.setOneShotAnimStateForWeather(10);
            }
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void onKeyguardExitFinished() {
        if (OlockStateUtil.INSTANCE.getSafeModeEnable() && OlockStateUtil.isFingerprintSwitchOn(this.context)) {
            KgdLogUtil.i(TAG, "onKeyguardExitFinished but olock enable");
            olockPullUpKeyguard();
        }
        FingerPrintTimeStat.Companion.getInstance(this.context).getClass();
        FingerPrintTimeStat.onEndKeyguardExitAnimationTime = SystemClock.elapsedRealtime();
        KeyguardRapidUnlockUtils keyguardRapidUnlockUtils = this.mRapidUnlockUtils;
        if (keyguardRapidUnlockUtils != null && keyguardRapidUnlockUtils.isNeedHide) {
            keyguardRapidUnlockUtils.composeKeyguard(false, REASON_KEYGUARD_EXIT_FINISHED);
            KeyguardRapidUnlockUtils keyguardRapidUnlockUtils2 = this.mRapidUnlockUtils;
            if (keyguardRapidUnlockUtils2 != null) {
                keyguardRapidUnlockUtils2.setNeedHide(false);
            }
        }
        WallpaperSignalController.Companion.getInstance(this.context).setRapidUnlock(true);
        KeyguardRapidUnlockUtils keyguardRapidUnlockUtils3 = this.mRapidUnlockUtils;
        if (keyguardRapidUnlockUtils3 != null) {
            keyguardRapidUnlockUtils3.isPanoramicAodFpUnlock = false;
            keyguardRapidUnlockUtils3.lastKeyguardExitFinishedTime = SystemClock.uptimeMillis();
            keyguardRapidUnlockUtils3.isPanoramicAodGestureUnlock = false;
        }
        ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).onKeyguardExitFinished();
        ((OplusKeyguardVerifyManagerExImpl) this.keyguardVerifyManagerLazy.get()).handleKeyguardDone();
        this.curUnlockTransition = null;
        setLockAfterUserSwitch(false);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void onKeyguardExitRemoteAnimationFinished(boolean z) {
        KeyguardRapidUnlockUtils keyguardRapidUnlockUtils;
        boolean z2 = true;
        setBetweenExitKeyguardAndFinishSurfaceBehind(true);
        KeyguardRapidUnlockUtils keyguardRapidUnlockUtils2 = this.mRapidUnlockUtils;
        if (keyguardRapidUnlockUtils2 == null || !keyguardRapidUnlockUtils2.isNeedHide) {
            return;
        }
        KeyguardViewMediator keyguardViewMediator = (KeyguardViewMediator) this.keyguardViewMediator.get();
        boolean z3 = keyguardViewMediator != null && keyguardViewMediator.mDeviceInteractive;
        if (getHasStartedGoingToSleepAfterKeyguardExitAnim() || (z && z3)) {
            z2 = false;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(", mDeviceInteractive:", "OplusKeyguardViewMediator-->", TextFieldImplKt$$ExternalSyntheticOutline0.m("needCompose:", ", hasStartedGoingToSleep:", ", isExitAnimationCanceled:", z2, getHasStartedGoingToSleepAfterKeyguardExitAnim()), z, z3));
        }
        if (z2 && (keyguardRapidUnlockUtils = this.mRapidUnlockUtils) != null) {
            keyguardRapidUnlockUtils.composeKeyguard(false, "onKeyguardExitRemoteAnimationFinished");
        }
        KeyguardRapidUnlockUtils keyguardRapidUnlockUtils3 = this.mRapidUnlockUtils;
        if (keyguardRapidUnlockUtils3 != null) {
            keyguardRapidUnlockUtils3.setNeedHide(false);
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void onMergeAnimation(boolean z, boolean z2) {
        KeyguardUpdateMonitor keyguardUpdateMonitor;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("onMergeAnimation unlockToLock=", ", lockToUnlock=", "OplusKeyguardViewMediator-->", z, z2));
        }
        if (!z) {
            if (z2) {
                sendMsgToLauncher("onMergeAnimation", true);
                return;
            }
            return;
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor2 != null && keyguardUpdateMonitor2.isFingerprintAuthenticated() && (keyguardUpdateMonitor = this.mKeyguardUpdateMonitor) != null && keyguardUpdateMonitor.mKeyguardGoingAway && keyguardUpdateMonitor != null) {
            keyguardUpdateMonitor.setKeyguardGoingAway(false);
        }
        SmoothTransitionController.Companion.getInstance(this.context).setPowerOffUiStateFromRemoteTransition();
        tryStartOneShotLock();
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void onRunnerUnlockAnimationEnd() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor == null || !keyguardUpdateMonitor.mGoingToSleep) {
            this.curUnlockTransition = null;
            if (getHasStartedGoingToSleepAfterKeyguardExitAnim()) {
                return;
            }
            ((OplusWallpaperAnimControllerImpl) this.oplusWallpaperAnimControllerImpl.get()).triggerKeyguardUnlockByNoAnimEvent();
            ((OplusPanelKeyguardAnimControllerImpl) this.oplusPanelKeyguardAnimControllerImpl.get()).triggerKeyguardUnlockByNoAnimEvent();
            return;
        }
        if (((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).isHighlightEnable()) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isLocalHBM() || KeyguardFeatureOption.isSupportUltrasonicFps()) {
                ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).updateDisplayIRISAndColorMode(this.context, true, "onRunnerUnlockAnimationEndAndGoingToSleep");
            } else {
                ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).updateHighlightState(this.context, "onRunnerUnlockAnimationEndAndGoingToSleep");
            }
        }
        Log.d(TAG, "onRunnerUnlockAnimationEnd ignore state update for slide up to unlock with no password and off return");
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void onScreenTurningOn(IKeyguardDrawnCallback iKeyguardDrawnCallback) {
        if (((KeyguardViewMediator) this.keyguardViewMediator.get()).mSystemReady) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isFoldDevice() && this.isKeyguardDone) {
                KeyguardStateController keyguardStateController = this.mKeyguardStateController;
                if (keyguardStateController == null || !((KeyguardStateControllerImpl) keyguardStateController).mShowing) {
                    if (iKeyguardDrawnCallback == null) {
                        KgdLogUtil.i(TAG, "notifyDrawn return, callback is null");
                        return;
                    }
                    Trace.traceBegin(8L, "OplusKeyguardViewMediator notifyDrawn");
                    try {
                        KgdLogUtil.i(TAG, "notifyDrawn");
                        iKeyguardDrawnCallback.onDrawn();
                    } catch (RemoteException e) {
                        KgdLogUtil.e(TAG, "Exception calling onDrawn():", e);
                    } catch (Exception e2) {
                        KgdLogUtil.e(TAG, "Exception calling onDrawn():", e2);
                    }
                    Trace.traceEnd(8L);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x06a6  */
    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStartedGoingToSleep(int r19) {
        /*
            Method dump skipped, instructions count: 1906
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl.onStartedGoingToSleep(int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c4  */
    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStartedWakingUp(int r7) {
        /*
            r6 = this;
            android.content.Context r0 = r6.context
            com.oplus.systemui.aod.display.AODDisplayUtil r0 = com.oplus.systemui.aod.display.AODDisplayUtil.getInstance(r0)
            int r1 = r0.mPerformAodType
            r2 = 3
            r3 = 0
            if (r1 != r2) goto L1c
            boolean r1 = com.oplusos.systemui.common.util.ScrimUtil.isClassicAnimLevel()
            if (r1 == 0) goto L1c
            android.os.Handler r1 = r0.mMainHandler
            com.oplus.systemui.aod.display.AODDisplayUtil$$ExternalSyntheticLambda9 r2 = new com.oplus.systemui.aod.display.AODDisplayUtil$$ExternalSyntheticLambda9
            r2.<init>(r3)
            r1.postAtFrontOfQueue(r2)
        L1c:
            r0.mPmWakeReason = r7
            r1 = 98
            if (r7 == r1) goto L47
            boolean r2 = r0.isWorkshopProcessType()
            if (r2 == 0) goto L47
            com.oplus.systemui.aod.display.SmoothTransitionController r2 = r0.mSmoothTransitionController
            boolean r2 = r2.shouldWindowBeTransparent()
            if (r2 != 0) goto L47
            com.oplus.systemui.aod.display.SmoothTransitionController r2 = r0.mSmoothTransitionController
            r2.getClass()
            com.oplus.systemui.aod.display.SmoothTransitionController.isGoingToSleep = r3
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r2 == 0) goto L47
            java.lang.String r2 = "AODDisplayUtil"
            java.lang.String r4 = "onStartedWakingUp, pre set isGoingToSleep false！"
            java.lang.String r5 = "Aod"
            com.oplusos.systemui.common.util.LogUtil.d(r5, r2, r4)
        L47:
            if (r7 != r1) goto L4c
            java.lang.String r2 = "FINGERPRINT_WAKING_UP"
            goto L4f
        L4c:
            java.lang.String r2 = "wakingUp"
        L4f:
            java.lang.Class<com.android.keyguard.OplusKeyguardDependencyEx> r4 = com.android.keyguard.OplusKeyguardDependencyEx.class
            com.android.systemui.DependencyEx r5 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r4 = r5.getDependency(r4)
            com.android.keyguard.OplusKeyguardDependencyEx r4 = (com.android.keyguard.OplusKeyguardDependencyEx) r4
            com.android.systemui.keyguard.anim.IOplusKeyguardAppearAnimController r4 = r4.getOplusKeyguardAppearAnimController()
            r4.cancelAppearAnim(r2)
            r2 = 1
            r0.mHasBeenDreamingFolded = r2
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r4 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r4.getClass()
            boolean r4 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp()
            if (r4 != 0) goto L6f
            goto Lab
        L6f:
            android.content.Context r4 = r0.mContext
            com.oplus.systemui.aod.aodclock.constant.AodData r4 = com.oplus.systemui.aod.aodclock.constant.AodData.getInstance(r4)
            boolean r4 = r4.isPanoramicAodInShow()
            if (r4 == 0) goto L83
            boolean r4 = r0.isPanoramicProcessType()
            if (r4 == 0) goto L83
            r4 = r2
            goto L84
        L83:
            r4 = r3
        L84:
            if (r7 == r1) goto L93
            if (r4 != 0) goto L8c
            boolean r4 = r0.mPendingWakingUpAnimForNoneLocalHbmDevice
            if (r4 == 0) goto L93
        L8c:
            boolean r4 = com.oplus.systemui.aod.display.AODDisplayUtil.isNeedNonLocalHBMPanoramicAodAnim(r3)
            if (r4 == 0) goto L93
            r3 = r2
        L93:
            com.oplus.systemui.aod.anim.OplusAODMaskAnimController r4 = r0.mOplusAODMaskAnimController
            r4.updateWakingUpMaskAnim(r3)
            if (r3 == 0) goto Lab
            java.lang.Class<com.android.systemui.statusbar.notification.helper.OsenseHelper> r3 = com.android.systemui.statusbar.notification.helper.OsenseHelper.class
            com.android.systemui.DependencyEx r4 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r3 = r4.getDependency(r3)
            com.android.systemui.statusbar.notification.helper.OsenseHelper r3 = (com.android.systemui.statusbar.notification.helper.OsenseHelper) r3
            r4 = 750(0x2ee, float:1.051E-42)
            com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl r3 = (com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl) r3
            r3.requestNoneLocalHbmPanoramicAodBoost(r4)
        Lab:
            android.content.Context r0 = r0.mContext
            com.oplus.systemui.aod.display.AODDisplayUtil r0 = com.oplus.systemui.aod.display.AODDisplayUtil.getInstance(r0)
            boolean r0 = r0.isClassicProcessType()
            if (r0 != 0) goto Lc4
            if (r7 != r1) goto Lcb
            com.oplusos.systemui.common.feature.FeatureOption r7 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r7.getClass()
            boolean r7 = com.oplusos.systemui.common.feature.FeatureOption.isLargeScreenFolding()
            if (r7 == 0) goto Lcb
        Lc4:
            com.oplus.systemui.aod.common.DreamHelper r7 = com.oplus.systemui.aod.common.DreamHelper.getInstance()
            r7.shouldHideRootLayoutOrNot(r2)
        Lcb:
            com.oplus.keyguard.KeyguardVFXController$Companion r7 = com.oplus.keyguard.KeyguardVFXController.Companion
            android.content.Context r0 = r6.context
            com.oplus.keyguard.KeyguardVFXController r7 = r7.getInstance(r0)
            r7.onStartedWakingUp()
            dagger.Lazy r7 = r6.oplusPanelKeyguardAnimControllerImpl
            java.lang.Object r7 = r7.get()
            com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl r7 = (com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl) r7
            r7.onStartedWakingUp()
            boolean r7 = r6.windowFocusListenerRegistered
            if (r7 == 0) goto Lea
            android.view.ViewTreeObserver$OnWindowFocusChangeListener r6 = r6.windowFocusListener
            r6.onWindowFocusChanged(r2)
        Lea:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl.onStartedWakingUp(int):void");
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void onSystemReady() {
        ((OplusWallpaperAnimControllerImpl) this.oplusWallpaperAnimControllerImpl.get()).setProcessStartWhenReboot(true);
        ((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).setProcessStartWhenReboot(true);
        LockDeadUtil.updateLockDeadState(this.context);
        LauncherMessenger.Companion.getInstance(this.context).onSystemReady();
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void onTransitionUnlockAnimationStart(SurfaceTransition surfaceTransition) {
        ((ScrimControllerExImp) this.scrimControllerExImp.get()).setRunnerUnlock(true);
        this.curUnlockTransition = surfaceTransition;
        ((ScrimBlurStateUtilsExImpl) this.scrimBlurStateUtils.get()).setNeedClearScrimAlphaWhenUnlock(true);
        ((ScrimControllerExImp) this.scrimControllerExImp.get()).handleGaussBlur(ScrimState.UNLOCKED, false, 0.0f);
        if (((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).isHighlightEnable()) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isLocalHBM() || KeyguardFeatureOption.isSupportUltrasonicFps()) {
                ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).updateDisplayIRISAndColorMode(this.context, false, "onRunnerUnlockAnimationStart");
            } else {
                ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).updateHighlightState(this.context, "onRunnerUnlockAnimationStart");
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardViewMediator-->onTransitionUnlockAnimationStart isNeedHide setFalse");
        }
        KeyguardRapidUnlockUtils keyguardRapidUnlockUtils = this.mRapidUnlockUtils;
        if (keyguardRapidUnlockUtils != null) {
            keyguardRapidUnlockUtils.setNeedHide(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onUnOccludeAnimationStart(boolean r5, com.android.keyguard.KeyguardViewController r6) {
        /*
            r4 = this;
            boolean r0 = com.oplus.systemui.blur.GaussBlurUtils.isGaussBlurDisabled()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L11
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isDisableBouncerBlurScrim
            if (r0 == 0) goto L25
        L11:
            com.oplus.keyguard.utils.KeyguardUtils$Companion r0 = com.oplus.keyguard.utils.KeyguardUtils.Companion
            android.content.Context r3 = r4.context
            boolean r0 = r0.isSystemFbeMode(r3)
            if (r0 == 0) goto L25
            com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager r6 = (com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager) r6
            boolean r6 = r6.needsFullscreenBouncer()
            if (r6 == 0) goto L25
            r6 = r2
            goto L26
        L25:
            r6 = r1
        L26:
            if (r5 != 0) goto L35
            com.android.systemui.statusbar.policy.KeyguardStateController r0 = r4.mKeyguardStateController
            if (r0 == 0) goto L33
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r0 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r0
            boolean r0 = r0.mPrimaryBouncerShowing
            if (r0 != r2) goto L33
            goto L35
        L33:
            if (r6 == 0) goto L36
        L35:
            r1 = r2
        L36:
            r4.mNeedInterceptWhenAnimStart = r1
            if (r1 == 0) goto L53
            boolean r4 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r4 == 0) goto L65
            java.lang.String r4 = "Keyguard"
            boolean r4 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r4)
            if (r4 == 0) goto L65
            java.lang.String r4 = "onUnOccludeAnimationStart return, isNotificationPanelExpanded:"
            java.lang.String r6 = "OplusKeyguardViewMediator-->"
            java.lang.String r0 = "SystemUi--Keyguard"
            com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0.m(r4, r6, r0, r5)
            return
        L53:
            dagger.Lazy r4 = r4.notificationShadeWindowController
            java.lang.Object r4 = r4.get()
            com.android.systemui.shade.NotificationShadeWindowControllerImpl r4 = (com.android.systemui.shade.NotificationShadeWindowControllerImpl) r4
            android.view.ViewGroup r4 = r4.getWindowRootView()
            if (r4 == 0) goto L65
            r5 = 0
            r4.setAlpha(r5)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl.onUnOccludeAnimationStart(boolean, com.android.keyguard.KeyguardViewController):void");
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void onUnOccludeAnimationStartEnd() {
        ViewGroup windowRootView = ((NotificationShadeWindowControllerImpl) this.notificationShadeWindowController.get()).getWindowRootView();
        if (windowRootView != null) {
            windowRootView.setAlpha(1.0f);
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void onUnOccludeAnimationUpdate(float f) {
        ViewGroup windowRootView;
        if (this.mNeedInterceptWhenAnimStart || (windowRootView = ((NotificationShadeWindowControllerImpl) this.notificationShadeWindowController.get()).getWindowRootView()) == null) {
            return;
        }
        windowRootView.setAlpha(1.0f - f);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void onUserSwitchComplete(int i) {
        handleOlock(false);
        ((FakeSubDisplayUiController) this.oplusSubDisplayUiController.get()).onUserSwitchComplete(i);
        LauncherMessenger companion = LauncherMessenger.Companion.getInstance(this.context);
        companion.unBindLauncherService();
        companion.bindLauncherService();
        if (i != 0) {
            KeyguardPasswordUtils.INSTANCE.doAutoPINCompat(this.mLockPatternUtils, i, this.context);
        }
        setLockAfterUserSwitch(true);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean oneShotAnimRunning() {
        OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
        return (oneShotAnimControllerOrNull == null || !oneShotAnimControllerOrNull.isOneShotEnabled() || oneShotAnimControllerOrNull.getCurrentOneShotState() == OneShotState.IDLE) ? false : true;
    }

    public final RunnableC20411 packUpdateKgdStateTask(String str, boolean z, boolean z2) {
        RunnableC20411 runnableC20411 = new RunnableC20411();
        runnableC20411.$showing = z;
        runnableC20411.$aodShowing = z2;
        runnableC20411.$reason = str;
        runnableC20411.this$0 = this;
        VarHandle.storeStoreFence();
        return runnableC20411;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void requestKeyguard(String str) {
        KeyguardStateController keyguardStateController;
        OplusKeyguardUpdateMonitorEx ex;
        Handler handler;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (REQUEST_COMMAND_ACTION_BUTTON.equals(str)) {
            ((StatusBarKeyguardViewManager) this.statusBarKeyguardViewManager.get()).mPrimaryBouncerInteractor.armAutomaticShowDelay(500L, REQUEST_COMMAND_ACTION_BUTTON, "StatusBarKeyguardViewManager#dismissWithAction");
        }
        if (REQUEST_COMMAND_ACTION_BUTTON.equals(str) || REQUEST_COMMAND_SPRUCE_KEY.equals(str) || REQUEST_COMMAND_LINGXI_KEY.equals(str)) {
            ((OplusKgdTransitionAnimationControllerImpl) this.oplusKgdTransitionAnimationControllerImpl.get()).markShortcutWakePendingFirstSpruce("requestKeyguard:" + str);
        }
        if (REQUEST_SECOND_HOME_PULL_DOWN_TO_LOCK.equals(str)) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(7);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThread(anonymousClass1);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardViewMediator-->requestKeyguard for REQUEST_SECOND_HOME_PULL_DOWN_TO_LOCK ");
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str, REQUEST_COMMAND_UNLOCK_BY_MDM)) {
            ((KeyguardViewMediator) this.keyguardViewMediator.get()).dismiss(null, null);
            return;
        }
        int i = 1;
        if (REQUEST_COMMAND_ALARM_EXIT_ON_KGD.equals(str)) {
            ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).setAlarmExitOnKeyguard(true);
            return;
        }
        if (REQUEST_COMMAND_UNLOCK_OR_SHOW_SECURITY.equals(str) || FakeSubDisplayUiController.REQUEST_COMMAND_UNLOCK_IN_SLIDE.equals(str)) {
            ((FakeSubDisplayUiController) this.oplusSubDisplayUiController.get()).setDismissReason(str);
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
            String wakeupReason = (keyguardUpdateMonitor == null || (ex = keyguardUpdateMonitor.getEx()) == null) ? null : ex.getWakeupReason();
            if (wakeupReason == null) {
                wakeupReason = "";
            }
            if (REQUEST_COMMAND_SWIPE_UP_ON_PANORAMIC.equals(wakeupReason) && (keyguardStateController = this.mKeyguardStateController) != null && ((KeyguardStateControllerImpl) keyguardStateController).mCanDismissLockScreen) {
                ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockController.get()).hideForPanoramicSwipeUnlock();
                KeyguardRapidUnlockUtils.Companion.getInstance().setPanoramicAodGestureUnlock(true);
                KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.mKeyguardUpdateMonitor;
                if (keyguardUpdateMonitor2 != null) {
                    keyguardUpdateMonitor2.setWakeupReason("");
                }
            }
            ((KeyguardViewMediator) this.keyguardViewMediator.get()).dismiss(null, null);
            return;
        }
        int i2 = 0;
        if (REQUEST_COMMAND_SYSTEM_POWER_ON.equals(str) || REQUEST_COMMAND_WAKE_UP_DUE_TO_LIFT_HAND.equals(str) || REQUEST_COMMAND_DOUBLE_TAP_SCREEN.equals(str) || REQUEST_COMMAND_SINGLE_TAP_ON_PANORAMIC.equals(str) || REQUEST_COMMAND_WAKE_UP_DUE_TO_HAND_UP.equals(str) || REQUEST_COMMAND_SPECIAL_ACTION_BLACK_GESTURE_WAKE.equals(str) || REQUEST_COMMAND_WAKE_UP_BY_KEY.equals(str) || REQUEST_COMMAND_WAKE_UP_BY_LEATHER_CASE.equals(str) || FakeSubDisplayUiController.REQUEST_COMMAND_START_FACE_UNLOCK_FOR_SUB_DISPLAY.equals(str)) {
            KeyguardUpdateMonitor keyguardUpdateMonitor3 = this.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor3 != null) {
                keyguardUpdateMonitor3.setWakeupReason(str);
            }
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isSupportMotorHardware() && (REQUEST_COMMAND_DOUBLE_TAP_SCREEN.equals(str) || REQUEST_COMMAND_WAKE_UP_DUE_TO_LIFT_HAND.equals(str) || REQUEST_COMMAND_SINGLE_TAP_ON_PANORAMIC.equals(str) || REQUEST_COMMAND_WAKE_UP_DUE_TO_HAND_UP.equals(str))) {
                return;
            }
            if (Intrinsics.areEqual(str, REQUEST_COMMAND_SYSTEM_POWER_ON)) {
                ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).setPowerOnForFaceUnlock(true);
                OplusPowerBlockController oplusPowerBlockController = (OplusPowerBlockController) this.oplusPowerBlockController.get();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.$powerBlockController = oplusPowerBlockController;
                anonymousClass3.this$0 = this;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(anonymousClass3);
            }
            switch (str.hashCode()) {
                case -1915390338:
                    if (str.equals(REQUEST_COMMAND_SINGLE_TAP_ON_PANORAMIC)) {
                        i2 = 18;
                        break;
                    }
                    break;
                case -1193919736:
                    if (str.equals(REQUEST_COMMAND_WAKE_UP_DUE_TO_LIFT_HAND)) {
                        i2 = 6;
                        break;
                    }
                    break;
                case 754848857:
                    if (str.equals(FakeSubDisplayUiController.REQUEST_COMMAND_START_FACE_UNLOCK_FOR_SUB_DISPLAY)) {
                        i2 = 14;
                        break;
                    }
                    break;
                case 1008739216:
                    if (str.equals(REQUEST_COMMAND_WAKE_UP_DUE_TO_HAND_UP)) {
                        i2 = 17;
                        break;
                    }
                    break;
                case 1595841211:
                    if (str.equals(REQUEST_COMMAND_DOUBLE_TAP_SCREEN)) {
                        i2 = 5;
                        break;
                    }
                    break;
            }
            if (FaceSwitchHelper.getInstance(this.context).mFaceUnlockSlideToDetect || FingerprintStateHelper.Companion.getInstance(this.context).isLockLater) {
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardViewMediator-->requestKeyguard, startListeningForFace");
            }
            Handler handler2 = this.mHandler;
            if (handler2 != null) {
                AnonymousClass5 anonymousClass5 = new AnonymousClass5();
                anonymousClass5.this$0 = this;
                anonymousClass5.$startType = i2;
                VarHandle.storeStoreFence();
                handler2.postAtFrontOfQueue(anonymousClass5);
                return;
            }
            return;
        }
        if (REQUEST_COMMAND_CANCEL_WHILE_SCREEN_OFF.equals(str)) {
            ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).setPowerOffForFaceUnlock(true);
            KeyguardUpdateMonitor keyguardUpdateMonitor4 = this.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor4 == null || !keyguardUpdateMonitor4.isFaceAuthRunning() || (handler = this.mHandler) == null) {
                return;
            }
            RunnableC20441 runnableC20441 = new RunnableC20441(i);
            runnableC20441.$pm = keyguardUpdateMonitor4;
            VarHandle.storeStoreFence();
            handler.postAtFrontOfQueue(runnableC20441);
            return;
        }
        if (OplusKeyguardViewMediatorEx.REQUEST_COMMAND_ON_SYSTEM_REBOOTED.equals(str)) {
            KeyguardUpdateMonitor keyguardUpdateMonitor5 = this.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor5 != null) {
                keyguardUpdateMonitor5.mOplusKeyguardUpdateMonitor.onSystemRebooted();
            }
            Handler handler3 = this.mHandler;
            if (handler3 != null) {
                AnonymousClass1 anonymousClass12 = new AnonymousClass1(8);
                anonymousClass12.this$0 = this;
                VarHandle.storeStoreFence();
                handler3.post(anonymousClass12);
            }
            ((PictorialMediator) this.pictorialMediator.get()).mIsProcessStartWhenReboot = true;
            return;
        }
        if (REQUEST_COMMAND_SKIP_PINHOLE_ANIM.equals(str)) {
            FrontCameraAnimReceiver.getInstance().mSkipOnce = true;
            return;
        }
        if (REQUEST_FROM_BLACK_GESTURE_WAKE.equals(str)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardViewMediator-->requestKeyguard, request from black gesture Wake");
            }
            KeyguardUpdateMonitor keyguardUpdateMonitor6 = this.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor6 != null) {
                keyguardUpdateMonitor6.mOplusKeyguardUpdateMonitor.getClass();
                return;
            }
            return;
        }
        if (FakeSubDisplayUiController.REQUEST_COMMAND_STOP_FACE_UNLOCK_FOR_SUB_DISPLAY.equals(str)) {
            Handler handler4 = this.mHandler;
            if (handler4 != null) {
                AnonymousClass1 anonymousClass13 = new AnonymousClass1(9);
                anonymousClass13.this$0 = this;
                VarHandle.storeStoreFence();
                handler4.post(anonymousClass13);
                return;
            }
            return;
        }
        if (REQUEST_COLLAPSE_SECOND_HOME_PANEL.equals(str)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardViewMediator-->requestKeyguard collapse panels in sub display");
            }
            ((FakeSubDisplayUiController) this.oplusSubDisplayUiController.get()).collapsePanelsInSubDisplay();
            return;
        }
        if (REQUEST_SHOW_SECOND_HOME_BOUNCER.equals(str)) {
            ((FakeSubDisplayUiController) this.oplusSubDisplayUiController.get()).showOrHideBouncer(true);
            return;
        }
        if (REQUEST_HIDE_SECOND_HOME_BOUNCER.equals(str)) {
            ((FakeSubDisplayUiController) this.oplusSubDisplayUiController.get()).showOrHideBouncer(false);
            return;
        }
        if (REQUEST_SECOND_HOME_DO_KEYGUARD_LOCK.equals(str)) {
            ((KeyguardViewMediator) this.keyguardViewMediator.get()).doKeyguardLocked(null, true);
            return;
        }
        if (REQUEST_CAST_SCREEN_DO_KEYGUARD_LOCK.equals(str)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardViewMediator-->requestKeyguard, request from cast screen");
            }
            ((KeyguardViewMediator) this.keyguardViewMediator.get()).doKeyguardLocked(null, true);
            LauncherMessenger.Companion.getInstance(this.context).sendMessage();
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void resetKeyguardDoneDelayForMultiUserSwitchIfNeeded() {
        Log.d(TAG, "resetKeyguardDoneDelayForMultiUserSwitchIfNeeded()");
        Handler handler = this.mHandler;
        if (handler != null && handler.hasCallbacks(this.resetKeyguardDoneDelayForUserSwitchRunnable)) {
            handler.removeCallbacks(this.resetKeyguardDoneDelayForUserSwitchRunnable);
        }
        setKeyguardDoneDelayForMultiUserSwitch(false);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void resetStateForInterruptExitAnim(KeyguardViewController keyguardViewController) {
        KgdLogUtil.w(TAG, "handleStartKeyguardExitAnimation not hide resetRapidUnlocking");
        KeyguardRapidUnlockUtils keyguardRapidUnlockUtils = this.mRapidUnlockUtils;
        if (keyguardRapidUnlockUtils != null) {
            keyguardRapidUnlockUtils.resumeActivityForBiometricsUnlock(this.context, false, 0);
        }
        KeyguardRapidUnlockUtils keyguardRapidUnlockUtils2 = this.mRapidUnlockUtils;
        if (keyguardRapidUnlockUtils2 != null) {
            keyguardRapidUnlockUtils2.resetRapidUnlocking();
        }
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        if (keyguardStateController != null) {
            ((KeyguardStateControllerImpl) keyguardStateController).notifyKeyguardGoingAway(false);
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor != null) {
            keyguardUpdateMonitor.setKeyguardGoingAway(false);
        }
        keyguardViewController.setKeyguardGoingAwayState(false);
    }

    public final void resetStateLocked() {
        ((KeyguardViewMediator) this.keyguardViewMediator.get()).resetStateLocked();
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void sendKeyguardDoneDelayForMultiUserSwitch() {
        Log.d(TAG, "sendKeyguardDoneDelayForMultiUserSwitch()");
        OplusSwitchUserUtil oplusSwitchUserUtil = (OplusSwitchUserUtil) this.switchUserUtilLazy.get();
        if (oplusSwitchUserUtil.mKeyguardDoneDelay) {
            oplusSwitchUserUtil.mKeyguardDoneDelay = false;
        }
        setKeyguardDoneDelayForMultiUserSwitch(true);
        Handler handler = this.mHandler;
        if (handler != null) {
            if (handler.hasCallbacks(this.resetKeyguardDoneDelayForUserSwitchRunnable)) {
                Log.d(TAG, "Error: never happen, call sendKeyguardDoneDelayForMultiUserSwitch() dunplicate");
                handler.removeCallbacks(this.resetKeyguardDoneDelayForUserSwitchRunnable);
            }
            handler.postDelayed(this.resetKeyguardDoneDelayForUserSwitchRunnable, 5000L);
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public boolean sendMsgToLauncher(String str, boolean z, Bundle bundle) {
        OneShotAnimController oneShotAnimControllerOrNull;
        if (Intrinsics.areEqual(str, "rapidUnlock") && (oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull()) != null) {
            oneShotAnimControllerOrNull.clearPendingBiometricSyncDelay("sendMsgToLauncher rapidUnlock");
        }
        if (Intrinsics.areEqual(this.mSendLauncherKeyguardExit, Boolean.valueOf(z))) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0.m("sendMsgToLauncher in same=", " r=", str, z, "OplusKeyguardViewMediator-->"));
            }
            return false;
        }
        this.mSendLauncherKeyguardExit = Boolean.valueOf(z);
        Log.d(TAG, "sendMsgToLauncher keyguardExit=" + z + ", reason=" + str);
        if (z) {
            if (bundle == null) {
                bundle = new Bundle();
                if (((OneShotAnimState) this.oneShotAnimState.get()).getOneShotState().isAnimScene()) {
                    bundle.putInt(LauncherMessenger.KEY_EVENT_ID, 1);
                } else {
                    bundle.putInt(LauncherMessenger.KEY_EVENT_ID, 0);
                    ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockController.get()).setOneShotAnimStateForWeather(0);
                }
            }
            LauncherMessenger.sendOneShotMessage$default(LauncherMessenger.Companion.getInstance(this.context), 1000, bundle, 4);
            return true;
        }
        if (bundle == null) {
            bundle = new Bundle();
            if (((OneShotAnimState) this.oneShotAnimState.get()).getOneShotState().isAnimScene()) {
                bundle.putInt(LauncherMessenger.KEY_EVENT_ID, 1);
            } else {
                bundle.putInt(LauncherMessenger.KEY_EVENT_ID, 0);
                ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockController.get()).setOneShotAnimStateForWeather(10);
            }
        }
        LauncherMessenger.sendOneShotMessage$default(LauncherMessenger.Companion.getInstance(this.context), Transitions.TRANSIT_DESKTOP_MODE_TYPES, bundle, 4);
        return true;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void setBlockAlphaFlag(boolean z) {
        OplusKeyguardStateControllerEx ex;
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        if (keyguardStateController == null || (ex = keyguardStateController.getEx()) == null) {
            return;
        }
        ex.setBlockAlphaFlag(z);
    }

    public final void setCastScreenDoKeyguardLockCmd(boolean z) {
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void setLockAfterUserSwitch(boolean z) {
        this.isLockAfterUserSwitch = z;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void setLockLater(boolean z) {
        FingerprintStateHelper.Companion.getInstance(this.context).setLockLater(z);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void setLockLaterForFullscreenAod(boolean z) {
        this.mLaterLockedForFullScreenAOD = z;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void setMultiUserBeginSwitch(boolean z) {
        ((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).setMultiUserBeginSwitch(z);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void setShowingLocked(boolean z, boolean z2) {
        NotificationCommHelper.Companion.getInstance().setKeyguardShowing(z);
        if (!z && this.mKeyguardUpdateMonitor != null) {
            int i = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
            if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().areAllAuthenticatorsRegistered(8)) {
                KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
                if (keyguardUpdateMonitor != null) {
                    keyguardUpdateMonitor.cancelFaceAuth();
                }
                ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).stopFillLightControl();
            }
        }
        if (this.mKeyguardUpdateMonitor != null) {
            int i2 = KeyguardUpdateMonitor.BIOMETRIC_STATE_STOPPED;
            if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().areAllAuthenticatorsRegistered(2)) {
                Handler workHandler = SystemUIThreadUtil.getWorkHandler();
                RunnableC20421 runnableC20421 = new RunnableC20421(0);
                runnableC20421.$showing = z;
                runnableC20421.this$0 = this;
                VarHandle.storeStoreFence();
                workHandler.post(runnableC20421);
            }
        }
        if (z2) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportSmartLock && ((!z && ((KeyguardViewMediator) this.keyguardViewMediator.get()).mDeviceInteractive) || (z && ((ScreenLifecycle) this.screenLifecycleLazy.get()).getScreenState() == 2 && !isMultiUserBeginSwitch()))) {
                OplusSmartlockController.Companion.getInstance(this.context).keyguardStateChange(z);
            }
        }
        if (AodData.getInstance(this.context).isAodEnable()) {
            return;
        }
        notifyWallpaperKeyguardShowCallbacks(z);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void setStartKeyguardExitAnimHandleState(boolean z) {
        this.isStartKeyguardExitAnimHandling = z;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void setupLocked(BroadcastReceiver broadcastReceiver, BroadcastDispatcher broadcastDispatcher) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(this.context.getString(R.string.findphone_lock_keyguard_action));
        broadcastDispatcher.registerReceiver(broadcastReceiver, intentFilter, null, null, 2, "oplus.permission.OPLUS_COMPONENT_SAFE");
        KeyguardRapidUnlockUtils companion = KeyguardRapidUnlockUtils.Companion.getInstance();
        this.mRapidUnlockUtils = companion;
        if (companion != null) {
            companion.init(this.context);
        }
        KeyguardRapidUnlockUtils keyguardRapidUnlockUtils = this.mRapidUnlockUtils;
        if (keyguardRapidUnlockUtils != null) {
            C20431 c20431 = new C20431();
            c20431.this$0 = this;
            VarHandle.storeStoreFence();
            keyguardRapidUnlockUtils.addKeyguardExitCallback(c20431);
        }
        KeyguardRapidUnlockUtils keyguardRapidUnlockUtils2 = this.mRapidUnlockUtils;
        if (keyguardRapidUnlockUtils2 != null) {
            keyguardRapidUnlockUtils2.composeKeyguard(true, "setupLock");
        }
        OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
        if (oneShotAnimControllerOrNull != null) {
            oneShotAnimControllerOrNull.init(this.context);
        }
        if (UserHandle.myUserId() == 0 && !this.oneShotBouncerExpansionCallbackRegistered) {
            ((PrimaryBouncerCallbackInteractor) this.primaryBouncerCallbackInteractor.get()).addBouncerExpansionCallback(this.oneShotBouncerExpansionCallback);
            this.oneShotBouncerExpansionCallbackRegistered = true;
            KgdLogUtil.i(TAG, "registerOneShotBouncerExpansionCallbackIfNeeded: registered");
        }
        KeyguardCustomizeManager companion2 = KeyguardCustomizeManager.Companion.getInstance();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$manager = companion2;
        VarHandle.storeStoreFence();
        companion2.addOnPasswordChangeChangeListener(anonymousClass2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldKeepFingerprintRecognizedOnKeyguardDone() {
        /*
            r3 = this;
            com.android.keyguard.KeyguardUpdateMonitor r0 = r3.mKeyguardUpdateMonitor
            if (r0 == 0) goto L23
            boolean r0 = r0.isFingerprintAuthenticated()
            r1 = 1
            if (r0 != r1) goto L23
            com.oplus.systemui.biometrics.finger.FingerSwitchHelper$Companion r0 = com.oplus.systemui.biometrics.finger.FingerSwitchHelper.Companion
            android.content.Context r2 = r3.context
            com.oplus.systemui.biometrics.finger.FingerSwitchHelper r0 = r0.getInstance(r2)
            boolean r0 = r0.isFingerprintUnlockEnterDesktop()
            if (r0 != 0) goto L23
            com.android.systemui.statusbar.policy.KeyguardStateController r3 = r3.mKeyguardStateController
            if (r3 == 0) goto L24
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r3 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r3
            boolean r3 = r3.mPrimaryBouncerShowing
            if (r3 != r1) goto L24
        L23:
            r1 = 0
        L24:
            if (r1 == 0) goto L2d
            java.lang.String r3 = "OplusKeyguardViewMediator"
            java.lang.String r0 = "keep fingerprint recognized on keyguardDone, same as face stay"
            android.util.Log.d(r3, r0)
        L2d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl.shouldKeepFingerprintRecognizedOnKeyguardDone():boolean");
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean shouldRegisterFingerprintAtUnoccludeStart() {
        KeyguardFeatureOption.INSTANCE.getClass();
        return KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp() && FingerSwitchHelper.Companion.getInstance(this.context).isFingerprintUnlockEnable();
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void start() {
        KeyguardCustomizeManager.Companion.getInstance().init(this.context);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean startKeyguardExitAnimation(com.android.systemui.keyguard.KeyguardViewMediator.OplusStartKeyguardExitAnimParams r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl.startKeyguardExitAnimation(com.android.systemui.keyguard.KeyguardViewMediator$OplusStartKeyguardExitAnimParams, boolean):boolean");
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void swipeOneShotClockTransXForSliderLayout(float f) {
        OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
        if (oneShotAnimControllerOrNull != null) {
            oneShotAnimControllerOrNull.swipeOneShotClockTransXForSliderLayout(f);
        }
    }

    public final void syncOneShotClockAlphaForBouncer(float f) {
        OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
        if (oneShotAnimControllerOrNull != null) {
            oneShotAnimControllerOrNull.updateClockAlphaForBouncer(f);
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void syncOneShotClockAlphaForShade(float f) {
        OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
        if (oneShotAnimControllerOrNull != null) {
            oneShotAnimControllerOrNull.updateClockAlphaForShadeExpansion(f);
        }
    }

    public final void syncOpaqueBackgroundMaskIfWorkshopAod(String str) {
        ((OplusKgdMaskInteractor) this.oplusKgdMaskInteractor.get()).syncOpaqueBackgroundMaskIfWorkshopAod(str);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void tryCleanWillLauncherSupportRapidUnlockOneShot() {
        OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
        if (oneShotAnimControllerOrNull != null) {
            oneShotAnimControllerOrNull.tryCleanWillLauncherSupportRapidUnlockOneShot();
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public boolean tryDeferTrimMemoryForOneShot(Runnable runnable) {
        OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
        if (oneShotAnimControllerOrNull == null) {
            return false;
        }
        return oneShotAnimControllerOrNull.tryCacheTrimMemoryRunnable(runnable);
    }

    public final void tryStartOneShotLock() {
        OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
        if (oneShotAnimControllerOrNull != null && oneShotAnimControllerOrNull.isOneShotEnabled()) {
            KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = (KeyguardStyleClockControllerImpl) this.keyguardStyleClockController.get();
            if (keyguardStyleClockControllerImpl.pendingDensityReload) {
                keyguardStyleClockControllerImpl.pendingDensityReload = false;
                KgdLogUtil.i("KeyguardStyleClockController", "consumePendingDensityReload: true");
            }
            ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockController.get()).checkStyleClockVisibility("tryStartOneShotLock");
            oneShotAnimControllerOrNull.startLockAnim();
            return;
        }
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl2 = (KeyguardStyleClockControllerImpl) this.keyguardStyleClockController.get();
        if (keyguardStyleClockControllerImpl2.pendingDensityReload) {
            keyguardStyleClockControllerImpl2.pendingDensityReload = false;
            KgdLogUtil.i("KeyguardStyleClockController", "consumePendingDensityReload: true");
            keyguardStyleClockControllerImpl2.setKeyguardClockViewRootVisibility(4, "tryStartOneShotLock oneShot disabled");
            this.clockRestoreRetryCount = 0;
            this.clockRestoreHandler.removeCallbacks(this.clockRestoreRunnable);
            this.clockRestoreHandler.postDelayed(this.clockRestoreRunnable, 400L);
        }
        keyguardStyleClockControllerImpl2.setSuppressDepthSceneryShowing(false, "tryStartOneShotLock skipped", true);
        if (KeyguardStyleClockControllerImpl.isLiveClockEnabled()) {
            KgdLogUtil.i(TAG, "tryStartOneShotLock: oneShot disabled, set LiveClock SHOW_IMMEDIATELY for weather wallpaper");
            keyguardStyleClockControllerImpl2.setOneShotAnimStateForWeather(10);
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void tryStartOneShotUnlock(Runnable runnable) {
        OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
        if (oneShotAnimControllerOrNull != null && oneShotAnimControllerOrNull.isOneShotEnabled() && OplusKeyguardUnlockAnimationControllerExImpl.Companion.isUnlockToLauncher()) {
            float followHandProgress = ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockController.get()).getFollowHandProgress();
            oneShotAnimControllerOrNull.startUnlockAnim(runnable, followHandProgress > 0.0f ? ((OplusKeyguardUnlockAnimationControllerExImpl) this.oplusKeyguardUnlockAnimationController.get()).getRecordedUnlockSwipeVelocity$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic() : 0.0f, followHandProgress);
            return;
        }
        if (oneShotAnimControllerOrNull != null) {
            oneShotAnimControllerOrNull.clearPendingBiometricSyncDelay("tryStartOneShotUnlock skip oneshot");
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public boolean updateActivityLockScreenState(boolean z, boolean z2, String str) {
        KeyguardUpdateMonitor keyguardUpdateMonitor;
        if (((OneShotAnimState) this.oneShotAnimState.get()).isOneShotEnabled()) {
            AppSwitchManager.INSTANCE.getClass();
            if (AppSwitchManager.isInLauncher) {
                ViewGroup windowRootView = ((NotificationShadeWindowControllerImpl) this.notificationShadeWindowController.get()).getWindowRootView();
                if ((!z && !z2) || getOplusKeyguardGoingAway() || (keyguardUpdateMonitor = this.mKeyguardUpdateMonitor) == null || keyguardUpdateMonitor.mDeviceInteractive || windowRootView == null || windowRootView.hasWindowFocus()) {
                    cancelUpdateKgdStateTask();
                    KeyguardThreadUtil.Companion.getWorkHandler().post(packUpdateKgdStateTask(str, z, z2));
                    return true;
                }
                BluetoothUtils$$ExternalSyntheticOutline0.m("updateActivityLockScreenState wait for window focus regi=", TAG, this.windowFocusListenerRegistered);
                this.updateKgdStateTask = packUpdateKgdStateTask(str, z, z2);
                if (!this.windowFocusListenerRegistered) {
                    this.windowFocusListenerRegistered = true;
                    ViewTreeObserver viewTreeObserver = windowRootView.getViewTreeObserver();
                    if (viewTreeObserver != null) {
                        viewTreeObserver.addOnWindowFocusChangeListener(this.windowFocusListener);
                    }
                }
                return true;
            }
        }
        cancelUpdateKgdStateTask();
        KeyguardThreadUtil.Companion.getWorkHandler().post(packUpdateKgdStateTask(str, z, z2));
        return true;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public void userActivity(PowerManager powerManager) {
        Handler workerHandler = FaceThreadUtil.getWorkerHandler();
        RunnableC20441 runnableC20441 = new RunnableC20441(0);
        runnableC20441.$pm = powerManager;
        VarHandle.storeStoreFence();
        workerHandler.postAtFrontOfQueue(runnableC20441);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final void waveformKeyguardLockedVibrate() {
        OplusKeyguardVibratorHelper oplusKeyguardVibratorHelper = (OplusKeyguardVibratorHelper) this.oplusKeyguardVibratorHelperLazy.get();
        oplusKeyguardVibratorHelper.getClass();
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isLuxunVibratorSupport() || !HapticSettingObserver.getInstance().mSystemHapticEnabled) {
            KgdLogUtil.w("OplusKeyguardVibratorHelper", "waveformKeyguardLockedVibrate return, isLuxunVibratorSupport:" + FeatureOption.isLuxunVibratorSupport());
            return;
        }
        KgdLogUtil.i("OplusKeyguardVibratorHelper", "waveformKeyguardLockedVibrate");
        try {
            oplusKeyguardVibratorHelper.waveformVibrate(new WaveformEffect.Builder().setEffectType(406).setStrengthSettingEnabled(true).build());
        } catch (Exception e) {
            KgdLogUtil.w("OplusKeyguardVibratorHelper", "Exception = " + e.getMessage());
        }
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardViewMediatorEx
    public final boolean willSupportLockOneShotLater() {
        OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
        return oneShotAnimControllerOrNull != null && oneShotAnimControllerOrNull.willSupportRapidUnlockOneShot();
    }
}
