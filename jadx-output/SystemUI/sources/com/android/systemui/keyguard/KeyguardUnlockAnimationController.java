package com.android.systemui.keyguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import android.view.KeyEvent;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardViewController;
import com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shared.recents.utilities.Utilities;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController;
import com.android.systemui.shared.system.smartspace.ISysuiUnlockAnimationController;
import com.android.systemui.shared.system.smartspace.SmartspaceState;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.phone.BiometricUnlockController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class KeyguardUnlockAnimationController extends ISysuiUnlockAnimationController.Stub implements KeyguardStateController.Callback {
    public static final int $stable = 8;
    private final Lazy biometricUnlockControllerLazy;
    private AnimatedSurface[] closingWallpapers;
    private final Context context;
    private boolean dismissAmountThresholdsReached;
    private final FeatureFlags featureFlags;
    private final Handler handler;
    private final KeyguardStateController keyguardStateController;
    private final Lazy keyguardUpdateMonitor;
    private final KeyguardViewController keyguardViewController;
    private final Lazy keyguardViewMediator;
    private String launcherActivityClass;
    private boolean launcherPreparedForUnlock;
    private SmartspaceState launcherSmartspaceState;
    private ILauncherUnlockAnimationController launcherUnlockController;
    private View lockscreenSmartspace;
    private final NotificationShadeWindowController notificationShadeWindowController;
    private AnimatedSurface[] openingWallpapers;
    private final Lazy oplusKeyguardUnlockAnimationController;
    private boolean playingCannedUnlockAnimation;
    private final PowerManager powerManager;
    private final Resources resources;
    private float roundedCornerRadius;
    private final SysuiStatusBarStateController statusBarStateController;
    private final ValueAnimator surfaceBehindEntryAnimator;
    private long surfaceBehindRemoteAnimationStartTime;
    private SyncRtSurfaceTransactionApplier surfaceTransactionApplier;
    private AnimatedSurface[] surfacesBehind;
    private final float[] tmpFloat;
    private boolean willUnlockWithInWindowLauncherAnimations;
    private boolean willUnlockWithSmartspaceTransition;
    private final WindowManager windowManager;
    private final ArrayList<KeyguardUnlockAnimationListener> listeners = new ArrayList<>();
    private float surfaceBehindAlpha = 1.0f;
    private ValueAnimator surfaceBehindAlphaAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
    private ValueAnimator wallpaperCannedUnlockAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
    private ValueAnimator wallpaperFadeOutUnlockAnimator = ValueAnimator.ofFloat(1.0f, 0.0f);
    private final Matrix surfaceBehindMatrix = new Matrix();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface KeyguardUnlockAnimationListener {
        default void onUnlockAnimationFinished() {
        }

        void onUnlockAnimationStarted(boolean z, boolean z2);
    }

    public KeyguardUnlockAnimationController(Context context, WindowManager windowManager, Resources resources, KeyguardStateController keyguardStateController, Lazy lazy, KeyguardViewController keyguardViewController, FeatureFlags featureFlags, Lazy lazy2, SysuiStatusBarStateController sysuiStatusBarStateController, NotificationShadeWindowController notificationShadeWindowController, PowerManager powerManager, Lazy lazy3, Lazy lazy4) {
        this.context = context;
        this.windowManager = windowManager;
        this.resources = resources;
        this.keyguardStateController = keyguardStateController;
        this.keyguardViewMediator = lazy;
        this.keyguardViewController = keyguardViewController;
        this.featureFlags = featureFlags;
        this.biometricUnlockControllerLazy = lazy2;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.notificationShadeWindowController = notificationShadeWindowController;
        this.powerManager = powerManager;
        this.keyguardUpdateMonitor = lazy3;
        this.oplusKeyguardUnlockAnimationController = lazy4;
        final int i = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.surfaceBehindEntryAnimator = valueAnimatorOfFloat;
        this.handler = new Handler();
        this.tmpFloat = new float[9];
        ValueAnimator valueAnimator = this.surfaceBehindAlphaAnimator;
        valueAnimator.setDuration(175L);
        Interpolator interpolator = Interpolators.LINEAR;
        valueAnimator.setInterpolator(interpolator);
        final int i2 = 0;
        KeyguardUnlockAnimationController$1$1 keyguardUnlockAnimationController$1$1 = new KeyguardUnlockAnimationController$1$1(i2);
        keyguardUnlockAnimationController$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(keyguardUnlockAnimationController$1$1);
        valueAnimator.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.systemui.keyguard.KeyguardUnlockAnimationController$1$2
            public final /* synthetic */ KeyguardUnlockAnimationController this$0;

            {
                this.this$0 = this;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                int i3 = 0;
                switch (i2) {
                    case 0:
                        if (this.this$0.surfaceBehindAlpha != 0.0f) {
                            Log.d("KeyguardUnlock", "skip finishSurfaceBehindRemoteAnimation surfaceBehindAlpha=" + this.this$0.surfaceBehindAlpha);
                            break;
                        } else {
                            Log.d("KeyguardUnlock", "surfaceBehindAlphaAnimator#onAnimationEnd");
                            this.this$0.setSurfacesBehind(null);
                            this.this$0.openingWallpapers = null;
                            this.this$0.closingWallpapers = null;
                            ((KeyguardViewMediator) this.this$0.keyguardViewMediator.get()).finishSurfaceBehindRemoteAnimation(false);
                            break;
                        }
                    case 1:
                        Log.d("KeyguardUnlock", "wallpaperCannedUnlockAnimator#onAnimationEnd");
                        ((KeyguardViewMediator) this.this$0.keyguardViewMediator.get()).exitKeyguardAndFinishSurfaceBehindRemoteAnimation();
                        Trace.asyncTraceEnd(4096L, "WallpaperAlphaAnimation", 0);
                        break;
                    default:
                        Log.d("KeyguardUnlock", "surfaceBehindEntryAnimator#onAnimationEnd");
                        this.this$0.setPlayingCannedUnlockAnimation(false);
                        ((OplusKeyguardUnlockAnimationControllerEx) this.this$0.oplusKeyguardUnlockAnimationController.get()).onSurfaceBehindEntryAnimationEnd();
                        Handler mainThreadHandler = this.this$0.context.getMainThreadHandler();
                        KeyguardUnlockAnimationController keyguardUnlockAnimationController = this.this$0;
                        KeyguardUnlockAnimationController$4$2$onAnimationEnd$1 keyguardUnlockAnimationController$4$2$onAnimationEnd$1 = new KeyguardUnlockAnimationController$4$2$onAnimationEnd$1(i3);
                        keyguardUnlockAnimationController$4$2$onAnimationEnd$1.this$0 = keyguardUnlockAnimationController;
                        VarHandle.storeStoreFence();
                        mainThreadHandler.post(keyguardUnlockAnimationController$4$2$onAnimationEnd$1);
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                switch (i2) {
                    case 1:
                        super.onAnimationStart(animator);
                        Trace.asyncTraceBegin(4096L, "WallpaperAlphaAnimation", 0);
                        break;
                    case 2:
                        ((OplusKeyguardUnlockAnimationControllerEx) this.this$0.oplusKeyguardUnlockAnimationController.get()).onSurfaceBehindEntryAnimationStart(this.this$0);
                        break;
                    default:
                        super.onAnimationStart(animator);
                        break;
                }
            }
        });
        ValueAnimator valueAnimator2 = this.wallpaperCannedUnlockAnimator;
        valueAnimator2.setDuration(300L);
        valueAnimator2.setInterpolator(interpolator);
        final int i3 = 1;
        KeyguardUnlockAnimationController$1$1 keyguardUnlockAnimationController$1$12 = new KeyguardUnlockAnimationController$1$1(i3);
        keyguardUnlockAnimationController$1$12.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator2.addUpdateListener(keyguardUnlockAnimationController$1$12);
        valueAnimator2.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.systemui.keyguard.KeyguardUnlockAnimationController$1$2
            public final /* synthetic */ KeyguardUnlockAnimationController this$0;

            {
                this.this$0 = this;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                int i32 = 0;
                switch (i3) {
                    case 0:
                        if (this.this$0.surfaceBehindAlpha != 0.0f) {
                            Log.d("KeyguardUnlock", "skip finishSurfaceBehindRemoteAnimation surfaceBehindAlpha=" + this.this$0.surfaceBehindAlpha);
                            break;
                        } else {
                            Log.d("KeyguardUnlock", "surfaceBehindAlphaAnimator#onAnimationEnd");
                            this.this$0.setSurfacesBehind(null);
                            this.this$0.openingWallpapers = null;
                            this.this$0.closingWallpapers = null;
                            ((KeyguardViewMediator) this.this$0.keyguardViewMediator.get()).finishSurfaceBehindRemoteAnimation(false);
                            break;
                        }
                    case 1:
                        Log.d("KeyguardUnlock", "wallpaperCannedUnlockAnimator#onAnimationEnd");
                        ((KeyguardViewMediator) this.this$0.keyguardViewMediator.get()).exitKeyguardAndFinishSurfaceBehindRemoteAnimation();
                        Trace.asyncTraceEnd(4096L, "WallpaperAlphaAnimation", 0);
                        break;
                    default:
                        Log.d("KeyguardUnlock", "surfaceBehindEntryAnimator#onAnimationEnd");
                        this.this$0.setPlayingCannedUnlockAnimation(false);
                        ((OplusKeyguardUnlockAnimationControllerEx) this.this$0.oplusKeyguardUnlockAnimationController.get()).onSurfaceBehindEntryAnimationEnd();
                        Handler mainThreadHandler = this.this$0.context.getMainThreadHandler();
                        KeyguardUnlockAnimationController keyguardUnlockAnimationController = this.this$0;
                        KeyguardUnlockAnimationController$4$2$onAnimationEnd$1 keyguardUnlockAnimationController$4$2$onAnimationEnd$1 = new KeyguardUnlockAnimationController$4$2$onAnimationEnd$1(i32);
                        keyguardUnlockAnimationController$4$2$onAnimationEnd$1.this$0 = keyguardUnlockAnimationController;
                        VarHandle.storeStoreFence();
                        mainThreadHandler.post(keyguardUnlockAnimationController$4$2$onAnimationEnd$1);
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                switch (i3) {
                    case 1:
                        super.onAnimationStart(animator);
                        Trace.asyncTraceBegin(4096L, "WallpaperAlphaAnimation", 0);
                        break;
                    case 2:
                        ((OplusKeyguardUnlockAnimationControllerEx) this.this$0.oplusKeyguardUnlockAnimationController.get()).onSurfaceBehindEntryAnimationStart(this.this$0);
                        break;
                    default:
                        super.onAnimationStart(animator);
                        break;
                }
            }
        });
        ValueAnimator valueAnimator3 = this.wallpaperFadeOutUnlockAnimator;
        valueAnimator3.setDuration(150L);
        valueAnimator3.setStartDelay(150L);
        valueAnimator3.setInterpolator(interpolator);
        KeyguardUnlockAnimationController$1$1 keyguardUnlockAnimationController$1$13 = new KeyguardUnlockAnimationController$1$1(i);
        keyguardUnlockAnimationController$1$13.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator3.addUpdateListener(keyguardUnlockAnimationController$1$13);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setStartDelay(67L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.TOUCH_RESPONSE);
        KeyguardUnlockAnimationController$1$1 keyguardUnlockAnimationController$1$14 = new KeyguardUnlockAnimationController$1$1(3);
        keyguardUnlockAnimationController$1$14.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(keyguardUnlockAnimationController$1$14);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.systemui.keyguard.KeyguardUnlockAnimationController$1$2
            public final /* synthetic */ KeyguardUnlockAnimationController this$0;

            {
                this.this$0 = this;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                int i32 = 0;
                switch (i) {
                    case 0:
                        if (this.this$0.surfaceBehindAlpha != 0.0f) {
                            Log.d("KeyguardUnlock", "skip finishSurfaceBehindRemoteAnimation surfaceBehindAlpha=" + this.this$0.surfaceBehindAlpha);
                            break;
                        } else {
                            Log.d("KeyguardUnlock", "surfaceBehindAlphaAnimator#onAnimationEnd");
                            this.this$0.setSurfacesBehind(null);
                            this.this$0.openingWallpapers = null;
                            this.this$0.closingWallpapers = null;
                            ((KeyguardViewMediator) this.this$0.keyguardViewMediator.get()).finishSurfaceBehindRemoteAnimation(false);
                            break;
                        }
                    case 1:
                        Log.d("KeyguardUnlock", "wallpaperCannedUnlockAnimator#onAnimationEnd");
                        ((KeyguardViewMediator) this.this$0.keyguardViewMediator.get()).exitKeyguardAndFinishSurfaceBehindRemoteAnimation();
                        Trace.asyncTraceEnd(4096L, "WallpaperAlphaAnimation", 0);
                        break;
                    default:
                        Log.d("KeyguardUnlock", "surfaceBehindEntryAnimator#onAnimationEnd");
                        this.this$0.setPlayingCannedUnlockAnimation(false);
                        ((OplusKeyguardUnlockAnimationControllerEx) this.this$0.oplusKeyguardUnlockAnimationController.get()).onSurfaceBehindEntryAnimationEnd();
                        Handler mainThreadHandler = this.this$0.context.getMainThreadHandler();
                        KeyguardUnlockAnimationController keyguardUnlockAnimationController = this.this$0;
                        KeyguardUnlockAnimationController$4$2$onAnimationEnd$1 keyguardUnlockAnimationController$4$2$onAnimationEnd$1 = new KeyguardUnlockAnimationController$4$2$onAnimationEnd$1(i32);
                        keyguardUnlockAnimationController$4$2$onAnimationEnd$1.this$0 = keyguardUnlockAnimationController;
                        VarHandle.storeStoreFence();
                        mainThreadHandler.post(keyguardUnlockAnimationController$4$2$onAnimationEnd$1);
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                switch (i) {
                    case 1:
                        super.onAnimationStart(animator);
                        Trace.asyncTraceBegin(4096L, "WallpaperAlphaAnimation", 0);
                        break;
                    case 2:
                        ((OplusKeyguardUnlockAnimationControllerEx) this.this$0.oplusKeyguardUnlockAnimationController.get()).onSurfaceBehindEntryAnimationStart(this.this$0);
                        break;
                    default:
                        super.onAnimationStart(animator);
                        break;
                }
            }
        });
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) this);
        this.roundedCornerRadius = resources.getDimensionPixelSize(17105756);
    }

    private final void fadeInSurfaceBehind() {
        Log.d("KeyguardUnlock", "fadeInSurfaceBehind");
        this.surfaceBehindAlphaAnimator.cancel();
        this.surfaceBehindAlphaAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fadeInWallpaper() {
        Log.d("KeyguardUnlock", "fadeInWallpaper");
        this.wallpaperCannedUnlockAnimator.cancel();
        this.wallpaperCannedUnlockAnimator.start();
    }

    private final void fadeOutSurfaceBehind() {
        Log.d("KeyguardUnlock", "fadeOutSurfaceBehind");
        this.surfaceBehindAlphaAnimator.cancel();
        this.surfaceBehindAlphaAnimator.reverse();
    }

    private final void fadeOutWallpaper() {
        Log.d("KeyguardUnlock", "fadeOutWallpaper");
        this.wallpaperFadeOutUnlockAnimator.cancel();
        this.wallpaperFadeOutUnlockAnimator.start();
    }

    private final void finishKeyguardExitRemoteAnimationIfReachThreshold() {
        if (((KeyguardStateControllerImpl) this.keyguardStateController).mShowing && !this.dismissAmountThresholdsReached && ((KeyguardViewMediator) this.keyguardViewMediator.get()).mSurfaceBehindRemoteAnimationRequested && ((KeyguardViewMediator) this.keyguardViewMediator.get()).isAnimatingBetweenKeyguardAndSurfaceBehindOrWillBe()) {
            float dismissAmount = this.keyguardStateController.getDismissAmount();
            if (dismissAmount < 1.0f) {
                KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguardStateController;
                if (!keyguardStateControllerImpl.mDismissingFromTouch || keyguardStateControllerImpl.mFlingingToDismissKeyguardDuringSwipeGesture || dismissAmount < 0.3f) {
                    return;
                }
            }
            setSurfaceBehindAppearAmount$default(this, 1.0f, false, 2, null);
            this.dismissAmountThresholdsReached = true;
            ((KeyguardViewMediator) this.keyguardViewMediator.get()).exitKeyguardAndFinishSurfaceBehindRemoteAnimation();
        }
    }

    public static /* synthetic */ void getSurfaceBehindAlphaAnimator$annotations() {
    }

    public static /* synthetic */ void getSurfaceBehindEntryAnimator$annotations() {
    }

    public static /* synthetic */ void getSurfaceTransactionApplier$annotations() {
    }

    public static /* synthetic */ void getWillUnlockWithInWindowLauncherAnimations$annotations() {
    }

    private final void logInWindowAnimationConditions() {
        Log.wtf("KeyguardUnlock", "canPerformInWindowLauncherAnimations expected all of these to be true: ");
        Log.wtf("KeyguardUnlock", "  isNexusLauncherUnderneath: " + isSupportedLauncherUnderneath());
        Log.wtf("KeyguardUnlock", "  !notificationShadeWindowController.isLaunchingActivity: " + (((NotificationShadeWindowControllerImpl) this.notificationShadeWindowController).mCurrentState.launchingActivityFromNotification ^ true));
        Log.wtf("KeyguardUnlock", "  launcherUnlockController != null: " + (this.launcherUnlockController != null));
    }

    private final void playCannedUnlockAnimation() {
        Log.d("KeyguardUnlock", "playCannedUnlockAnimation");
        this.playingCannedUnlockAnimation = true;
        if (this.willUnlockWithInWindowLauncherAnimations) {
            Log.d("KeyguardUnlock", "playCannedUnlockAnimation, unlockToLauncherWithInWindowAnimations");
            unlockToLauncherWithInWindowAnimations();
        } else if (((OplusKeyguardUnlockAnimationControllerEx) this.oplusKeyguardUnlockAnimationController.get()).skipUnlockAnimation(this.context, (BiometricUnlockController) this.biometricUnlockControllerLazy.get())) {
            Log.d("KeyguardUnlock", "playCannedUnlockAnimation, isWakeAndUnlock");
            ((OplusKeyguardUnlockAnimationControllerEx) this.oplusKeyguardUnlockAnimationController.get()).initAnimRuleWhenskipUnlockAnimation(this);
            setSurfaceBehindAppearAmount$default(this, 1.0f, false, 2, null);
            ((OplusKeyguardUnlockAnimationControllerEx) this.oplusKeyguardUnlockAnimationController.get()).afterSkipUnlockAnimation(this);
            ((KeyguardViewMediator) this.keyguardViewMediator.get()).exitKeyguardAndFinishSurfaceBehindRemoteAnimation();
        } else {
            Log.d("KeyguardUnlock", "playCannedUnlockAnimation, surfaceBehindEntryAnimator#start");
            ((OplusKeyguardUnlockAnimationControllerEx) this.oplusKeyguardUnlockAnimationController.get()).surfaceBehindEntryAnimatorStartInit(this);
        }
        if (!this.launcherPreparedForUnlock || this.willUnlockWithInWindowLauncherAnimations) {
            return;
        }
        Log.wtf("KeyguardUnlock", "Launcher is prepared for unlock, so we should have started the in-window animation, however we apparently did not.");
        logInWindowAnimationConditions();
    }

    public static /* synthetic */ void setSurfaceBehindAppearAmount$default(KeyguardUnlockAnimationController keyguardUnlockAnimationController, float f, boolean z, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: setSurfaceBehindAppearAmount");
            return;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        keyguardUnlockAnimationController.setSurfaceBehindAppearAmount(f, z);
    }

    private final void showOrHideSurfaceIfDismissAmountThresholdsReached() {
        if (!this.featureFlags.isEnabled(Flags.INSTANCE.getNEW_UNLOCK_SWIPE_ANIMATION()) || ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).useOplusBiometricUnlock() || this.playingCannedUnlockAnimation || this.dismissAmountThresholdsReached) {
            return;
        }
        KeyguardStateController keyguardStateController = this.keyguardStateController;
        if (((KeyguardStateControllerImpl) keyguardStateController).mShowing) {
            float dismissAmount = keyguardStateController.getDismissAmount();
            int i = 0;
            if (dismissAmount >= 0.15f && !((KeyguardViewMediator) this.keyguardViewMediator.get()).mSurfaceBehindRemoteAnimationRequested) {
                KeyguardViewMediator keyguardViewMediator = (KeyguardViewMediator) this.keyguardViewMediator.get();
                keyguardViewMediator.mSurfaceBehindRemoteAnimationRequested = true;
                int i2 = ((KeyguardUnlockAnimationController) keyguardViewMediator.mKeyguardUnlockAnimationControllerLazy.get()).isSupportedLauncherUnderneath() ? 22 : 6;
                keyguardViewMediator.mLastHideRequest = keyguardViewMediator.mLastShowRequest;
                keyguardViewMediator.mIsKeyguardExitAnimationCanceled = false;
                ((KeyguardStateControllerImpl) keyguardViewMediator.mKeyguardStateController).notifyKeyguardGoingAway(true);
                keyguardViewMediator.mUpdateMonitor.setKeyguardGoingAway(true);
                keyguardViewMediator.mGoingAwayRequestedForUserId = keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId();
                Executor executor = keyguardViewMediator.mUiBgExecutor;
                KeyguardViewMediator$$ExternalSyntheticLambda2 keyguardViewMediator$$ExternalSyntheticLambda2 = new KeyguardViewMediator$$ExternalSyntheticLambda2(i);
                keyguardViewMediator$$ExternalSyntheticLambda2.f$0 = keyguardViewMediator;
                keyguardViewMediator$$ExternalSyntheticLambda2.f$1 = i2;
                VarHandle.storeStoreFence();
                executor.execute(keyguardViewMediator$$ExternalSyntheticLambda2);
            } else if (dismissAmount < 0.15f && ((KeyguardViewMediator) this.keyguardViewMediator.get()).mSurfaceBehindRemoteAnimationRequested) {
                KeyguardViewMediator keyguardViewMediator2 = (KeyguardViewMediator) this.keyguardViewMediator.get();
                keyguardViewMediator2.mSurfaceBehindRemoteAnimationRequested = false;
                ((KeyguardStateControllerImpl) keyguardViewMediator2.mKeyguardStateController).notifyKeyguardGoingAway(false);
                keyguardViewMediator2.mUpdateMonitor.setKeyguardGoingAway(false);
                if (keyguardViewMediator2.mShowing) {
                    keyguardViewMediator2.setShowingLocked("hideSurfaceBehindKeyguard", true, true);
                }
                fadeOutSurfaceBehind();
            }
            finishKeyguardExitRemoteAnimationIfReachThreshold();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSurfaceBehindAppearAmount() {
        if (this.surfacesBehind == null || this.playingCannedUnlockAnimation) {
            return;
        }
        KeyguardStateController keyguardStateController = this.keyguardStateController;
        if (((KeyguardStateControllerImpl) keyguardStateController).mFlingingToDismissKeyguard) {
            setSurfaceBehindAppearAmount$default(this, keyguardStateController.getDismissAmount(), false, 2, null);
        } else if (((KeyguardStateControllerImpl) keyguardStateController).mDismissingFromTouch || ((KeyguardStateControllerImpl) keyguardStateController).mSnappingKeyguardBackAfterSwipe) {
            setSurfaceBehindAppearAmount$default(this, (keyguardStateController.getDismissAmount() - 0.15f) / 0.15f, false, 2, null);
        }
    }

    public final void addKeyguardUnlockAnimationListener(KeyguardUnlockAnimationListener keyguardUnlockAnimationListener) {
        this.listeners.add(keyguardUnlockAnimationListener);
    }

    public final void applyParamsToSurface(SyncRtSurfaceTransactionApplier.SurfaceParams surfaceParams) {
        try {
            SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier = this.surfaceTransactionApplier;
            syncRtSurfaceTransactionApplier.getClass();
            syncRtSurfaceTransactionApplier.scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{surfaceParams});
        } catch (IllegalStateException e) {
            Log.e("KeyguardUnlock", "applyParamsToSurface exception:" + e);
        }
    }

    public final boolean canPerformInWindowLauncherAnimations() {
        return (!isSupportedLauncherUnderneath() || ((NotificationShadeWindowControllerImpl) this.notificationShadeWindowController).mCurrentState.launchingActivityFromNotification || this.launcherUnlockController == null) ? false : true;
    }

    public final boolean getDismissAmountThresholdsReached() {
        return this.dismissAmountThresholdsReached;
    }

    public final SmartspaceState getLauncherSmartspaceState() {
        return this.launcherSmartspaceState;
    }

    public final View getLockscreenSmartspace() {
        return this.lockscreenSmartspace;
    }

    public final boolean getPlayingCannedUnlockAnimation() {
        return this.playingCannedUnlockAnimation;
    }

    public final ValueAnimator getSurfaceBehindAlphaAnimator() {
        return this.surfaceBehindAlphaAnimator;
    }

    public final ValueAnimator getSurfaceBehindEntryAnimator() {
        return this.surfaceBehindEntryAnimator;
    }

    public final Matrix getSurfaceBehindMatrix() {
        return this.surfaceBehindMatrix;
    }

    public final SyncRtSurfaceTransactionApplier getSurfaceTransactionApplier() {
        return this.surfaceTransactionApplier;
    }

    public final AnimatedSurface[] getSurfacesBehind() {
        return this.surfacesBehind;
    }

    public final float[] getTmpFloat() {
        return this.tmpFloat;
    }

    public final ValueAnimator getWallpaperCannedUnlockAnimator() {
        return this.wallpaperCannedUnlockAnimator;
    }

    public final ValueAnimator getWallpaperFadeOutUnlockAnimator() {
        return this.wallpaperFadeOutUnlockAnimator;
    }

    public final boolean getWillUnlockWithInWindowLauncherAnimations() {
        return this.willUnlockWithInWindowLauncherAnimations;
    }

    public final void hideKeyguardViewAfterRemoteAnimation() {
        if (!((KeyguardStateControllerImpl) this.keyguardStateController).mShowing) {
            Log.i("KeyguardUnlock", "#hideKeyguardViewAfterRemoteAnimation called when keyguard view is not showing. Ignoring...");
            return;
        }
        ((StatusBarKeyguardViewManager) this.keyguardViewController).hide(this.surfaceBehindRemoteAnimationStartTime, 0L);
        if (((OplusKeyguardUnlockAnimationControllerEx) this.oplusKeyguardUnlockAnimationController.get()).isSimPinLocked(this.context)) {
            ((OplusKeyguardUnlockAnimationControllerEx) this.oplusKeyguardUnlockAnimationController.get()).reloadSimPinLockedDelay();
        }
    }

    public final boolean isAnimatingBetweenKeyguardAndSurfaceBehind() {
        return ((KeyguardViewMediator) this.keyguardViewMediator.get()).mSurfaceBehindRemoteAnimationRunning;
    }

    public final boolean isPlayingCannedUnlockAnimation() {
        return this.playingCannedUnlockAnimation;
    }

    public final boolean isSupportedLauncherUnderneath() {
        ComponentName componentName;
        String className;
        String str = this.launcherActivityClass;
        if (str == null) {
            return false;
        }
        ActivityManager.RunningTaskInfo runningTask = ActivityManagerWrapper.getInstance().getRunningTask();
        Boolean boolValueOf = (runningTask == null || (componentName = runningTask.topActivity) == null || (className = componentName.getClassName()) == null) ? null : Boolean.valueOf(className.equals(str));
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final boolean isUnlockingWithSmartSpaceTransition() {
        return this.willUnlockWithSmartspaceTransition;
    }

    public final void notifyFinishedKeyguardExitAnimation(boolean z) {
        View view;
        this.handler.removeCallbacksAndMessages(null);
        View view2 = this.lockscreenSmartspace;
        if (view2 != null && view2.getVisibility() == 4 && (view = this.lockscreenSmartspace) != null) {
            view.setVisibility(0);
        }
        if (!z) {
            this.surfaceBehindAlpha = 1.0f;
            setSurfaceBehindAppearAmount$default(this, 1.0f, false, 2, null);
            try {
                ILauncherUnlockAnimationController iLauncherUnlockAnimationController = this.launcherUnlockController;
                if (iLauncherUnlockAnimationController != null) {
                    iLauncherUnlockAnimationController.setUnlockAmount(1.0f, false);
                }
            } catch (RemoteException e) {
                Log.e("KeyguardUnlock", "Remote exception in notifyFinishedKeyguardExitAnimation", e);
            }
        }
        ArrayList<KeyguardUnlockAnimationListener> arrayList = this.listeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            KeyguardUnlockAnimationListener keyguardUnlockAnimationListener = arrayList.get(i);
            i++;
            keyguardUnlockAnimationListener.onUnlockAnimationFinished();
        }
        this.surfaceBehindAlphaAnimator.cancel();
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        KeyguardUnlockAnimationController$4$2$onAnimationEnd$1 keyguardUnlockAnimationController$4$2$onAnimationEnd$1 = new KeyguardUnlockAnimationController$4$2$onAnimationEnd$1(1);
        keyguardUnlockAnimationController$4$2$onAnimationEnd$1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.runOnAnimThread(keyguardUnlockAnimationController$4$2$onAnimationEnd$1);
        this.wallpaperCannedUnlockAnimator.cancel();
        this.wallpaperFadeOutUnlockAnimator.cancel();
        this.surfacesBehind = null;
        this.openingWallpapers = null;
        this.closingWallpapers = null;
        this.playingCannedUnlockAnimation = false;
        this.dismissAmountThresholdsReached = false;
        this.willUnlockWithInWindowLauncherAnimations = false;
        this.willUnlockWithSmartspaceTransition = false;
    }

    public final void notifyStartSurfaceBehindRemoteAnimation(AnimatedSurface[] animatedSurfaceArr, AnimatedSurface[] animatedSurfaceArr2, AnimatedSurface[] animatedSurfaceArr3, long j, AnimatedSurface[] animatedSurfaceArr4, boolean z) {
        if (this.surfaceTransactionApplier == null) {
            this.surfaceTransactionApplier = new SyncRtSurfaceTransactionApplier(this.keyguardViewController.getViewRootImpl().getView());
        }
        this.surfacesBehind = animatedSurfaceArr;
        this.openingWallpapers = animatedSurfaceArr2;
        this.closingWallpapers = animatedSurfaceArr3;
        this.surfaceBehindRemoteAnimationStartTime = j;
        playCannedUnlockAnimation();
        int i = 0;
        boolean z2 = ((BiometricUnlockController) this.biometricUnlockControllerLazy.get()).isWakeAndUnlock() && !((OplusKeyguardUnlockAnimationControllerEx) this.oplusKeyguardUnlockAnimationController.get()).isPanoramicAodInShowWhenFpUnlock();
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("playingCannedUnlockAnimation= ", ", requestedShowSurfaceBehindKeyguard= ", ",isWakeAndUnlock= ", this.playingCannedUnlockAnimation, z);
        sbM.append(z2);
        Log.i("KeyguardUnlock", sbM.toString());
        ArrayList<KeyguardUnlockAnimationListener> arrayList = this.listeners;
        int size = arrayList.size();
        while (i < size) {
            KeyguardUnlockAnimationListener keyguardUnlockAnimationListener = arrayList.get(i);
            i++;
            keyguardUnlockAnimationListener.onUnlockAnimationStarted(this.playingCannedUnlockAnimation, z2);
        }
        SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier = this.surfaceTransactionApplier;
        if (syncRtSurfaceTransactionApplier != null) {
            ((OplusKeyguardUnlockAnimationControllerEx) this.oplusKeyguardUnlockAnimationController.get()).handleAnimForNonApps(animatedSurfaceArr4, syncRtSurfaceTransactionApplier);
        }
        if (this.playingCannedUnlockAnimation) {
            return;
        }
        finishKeyguardExitRemoteAnimationIfReachThreshold();
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public /* bridge */ /* synthetic */ void onFaceEnrolledChanged() {
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public void onKeyguardDismissAmountChanged() {
        if (!((KeyguardStateControllerImpl) this.keyguardStateController).mShowing || this.playingCannedUnlockAnimation) {
            return;
        }
        showOrHideSurfaceIfDismissAmountThresholdsReached();
        if ((!((KeyguardViewMediator) this.keyguardViewMediator.get()).mSurfaceBehindRemoteAnimationRequested && !((KeyguardViewMediator) this.keyguardViewMediator.get()).isAnimatingBetweenKeyguardAndSurfaceBehindOrWillBe()) || this.playingCannedUnlockAnimation || ((KeyguardViewMediator) this.keyguardViewMediator.get()).mOplusKeyguardViewMediator.getBetweenExitKeyguardAndFinishSurfaceBehind()) {
            return;
        }
        updateSurfaceBehindAppearAmount();
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public /* bridge */ /* synthetic */ void onKeyguardFadingAwayChanged() {
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public void onKeyguardGoingAwayChanged() {
        if (((KeyguardStateControllerImpl) this.keyguardStateController).mKeyguardGoingAway && !((StatusBarStateControllerImpl) this.statusBarStateController).leaveOpenOnKeyguardHide()) {
            prepareForInWindowLauncherAnimations();
        }
        if (((KeyguardStateControllerImpl) this.keyguardStateController).mKeyguardGoingAway || !this.willUnlockWithInWindowLauncherAnimations) {
            return;
        }
        try {
            ILauncherUnlockAnimationController iLauncherUnlockAnimationController = this.launcherUnlockController;
            if (iLauncherUnlockAnimationController != null) {
                iLauncherUnlockAnimationController.setUnlockAmount(1.0f, ((BiometricUnlockController) this.biometricUnlockControllerLazy.get()).isWakeAndUnlock());
            }
        } catch (DeadObjectException unused) {
            Log.e("KeyguardUnlock", "launcherUnlockAnimationController was dead, but non-null in onKeyguardGoingAwayChanged(). Catching exception as this should mean Launcher is in the process of being destroyed, but the IPC to System UI telling us hasn't arrived yet.");
        }
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public /* bridge */ /* synthetic */ void onKeyguardShowingChanged() {
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public /* bridge */ /* synthetic */ void onLaunchTransitionFadingAwayChanged() {
    }

    @Override // com.android.systemui.shared.system.smartspace.ISysuiUnlockAnimationController
    public void onLauncherSmartspaceStateUpdated(SmartspaceState smartspaceState) {
        this.launcherSmartspaceState = smartspaceState;
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public /* bridge */ /* synthetic */ void onPrimaryBouncerShowingChanged() {
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public /* bridge */ /* synthetic */ void onUnlockedChanged() {
    }

    public final void prepareForInWindowLauncherAnimations() {
        boolean zCanPerformInWindowLauncherAnimations = canPerformInWindowLauncherAnimations();
        this.willUnlockWithInWindowLauncherAnimations = zCanPerformInWindowLauncherAnimations;
        if (zCanPerformInWindowLauncherAnimations) {
            this.willUnlockWithSmartspaceTransition = shouldPerformSmartspaceTransition();
            Rect rect = new Rect();
            if (this.willUnlockWithSmartspaceTransition) {
                rect = new Rect();
                View view = this.lockscreenSmartspace;
                view.getClass();
                view.getBoundsOnScreen(rect);
                View view2 = this.lockscreenSmartspace;
                view2.getClass();
                int paddingLeft = view2.getPaddingLeft();
                View view3 = this.lockscreenSmartspace;
                view3.getClass();
                rect.offset(paddingLeft, view3.getPaddingTop());
                KeyEvent.Callback callback = this.lockscreenSmartspace;
                BcSmartspaceDataPlugin.SmartspaceView smartspaceView = callback instanceof BcSmartspaceDataPlugin.SmartspaceView ? (BcSmartspaceDataPlugin.SmartspaceView) callback : null;
                rect.offset(0, smartspaceView != null ? smartspaceView.getCurrentCardTopPadding() : 0);
            }
            BcSmartspaceDataPlugin.SmartspaceView smartspaceView2 = (BcSmartspaceDataPlugin.SmartspaceView) this.lockscreenSmartspace;
            int selectedPage = smartspaceView2 != null ? smartspaceView2.getSelectedPage() : -1;
            try {
                ILauncherUnlockAnimationController iLauncherUnlockAnimationController = this.launcherUnlockController;
                if (iLauncherUnlockAnimationController != null) {
                    iLauncherUnlockAnimationController.prepareForUnlock(this.willUnlockWithSmartspaceTransition, rect, selectedPage);
                }
                this.launcherPreparedForUnlock = true;
            } catch (RemoteException e) {
                Log.e("KeyguardUnlock", "Remote exception in prepareForInWindowUnlockAnimations.", e);
            }
        }
    }

    public final void removeKeyguardUnlockAnimationListener(KeyguardUnlockAnimationListener keyguardUnlockAnimationListener) {
        this.listeners.remove(keyguardUnlockAnimationListener);
    }

    public final void setDismissAmountThresholdsReached(boolean z) {
        this.dismissAmountThresholdsReached = z;
    }

    public final void setLauncherSmartspaceState(SmartspaceState smartspaceState) {
        this.launcherSmartspaceState = smartspaceState;
    }

    @Override // com.android.systemui.shared.system.smartspace.ISysuiUnlockAnimationController
    public void setLauncherUnlockController(String str, ILauncherUnlockAnimationController iLauncherUnlockAnimationController) {
        this.launcherActivityClass = str;
        this.launcherUnlockController = iLauncherUnlockAnimationController;
    }

    public final void setLockscreenSmartspace(View view) {
        this.lockscreenSmartspace = view;
    }

    public final void setPlayingCannedUnlockAnimation(boolean z) {
        this.playingCannedUnlockAnimation = z;
    }

    public final void setSurfaceBehindAlphaAnimator(ValueAnimator valueAnimator) {
        this.surfaceBehindAlphaAnimator = valueAnimator;
    }

    public final void setSurfaceBehindAppearAmount(float f, boolean z) {
        float f2;
        if (((KeyguardStateControllerImpl) this.keyguardStateController).mSnappingKeyguardBackAfterSwipe) {
            f2 = f;
        } else {
            f2 = ((!ScrimUtil.isMiddleOrHighAnimLevel(this.context, false) || this.powerManager.isInteractive()) && !((OplusKeyguardUnlockAnimationControllerEx) this.oplusKeyguardUnlockAnimationController.get()).unLockToScreenOffAndMaskShow()) ? this.surfaceBehindAlpha : 0.0f;
        }
        ((OplusKeyguardUnlockAnimationControllerEx) this.oplusKeyguardUnlockAnimationController.get()).setOplusSurfaceBehindAppearAmount(f, f2, z, this, this.openingWallpapers, this.closingWallpapers);
    }

    public final void setSurfaceBehindEntryAnimationEndRunnable(Runnable runnable) {
        ((OplusKeyguardUnlockAnimationControllerEx) this.oplusKeyguardUnlockAnimationController.get()).setSurfaceBehindEntryAnimationEndRunnable(runnable);
    }

    public final void setSurfaceTransactionApplier(SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier) {
        this.surfaceTransactionApplier = syncRtSurfaceTransactionApplier;
    }

    public final void setSurfacesBehind(AnimatedSurface[] animatedSurfaceArr) {
        this.surfacesBehind = animatedSurfaceArr;
    }

    public final void setWallpaperAppearAmount(float f, AnimatedSurface[] animatedSurfaceArr) {
        if (animatedSurfaceArr != null) {
            for (AnimatedSurface animatedSurface : animatedSurfaceArr) {
                SurfaceControl surfaceControl = animatedSurface.leash;
                if (surfaceControl.isValid()) {
                    View view = this.keyguardViewController.getViewRootImpl().getView();
                    if ((view == null || view.getVisibility() != 0) && surfaceControl.isValid()) {
                        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                        transaction.setAlpha(surfaceControl, f);
                        transaction.apply();
                    } else {
                        applyParamsToSurface(new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(surfaceControl).withAlpha(f).build());
                    }
                }
            }
        }
    }

    public final void setWallpaperCannedUnlockAnimator(ValueAnimator valueAnimator) {
        this.wallpaperCannedUnlockAnimator = valueAnimator;
    }

    public final void setWallpaperFadeOutUnlockAnimator(ValueAnimator valueAnimator) {
        this.wallpaperFadeOutUnlockAnimator = valueAnimator;
    }

    public final void setWillUnlockWithInWindowLauncherAnimations(boolean z) {
        this.willUnlockWithInWindowLauncherAnimations = z;
    }

    public boolean shouldPerformSmartspaceTransition() {
        SmartspaceState smartspaceState;
        OplusKeyguardUnlockAnimationControllerEx oplusKeyguardUnlockAnimationControllerEx = (OplusKeyguardUnlockAnimationControllerEx) this.oplusKeyguardUnlockAnimationController.get();
        oplusKeyguardUnlockAnimationControllerEx.getClass();
        if (!(oplusKeyguardUnlockAnimationControllerEx instanceof OplusKeyguardUnlockAnimationControllerExImpl) && this.featureFlags.isEnabled(Flags.INSTANCE.getSMARTSPACE_SHARED_ELEMENT_TRANSITION_ENABLED()) && this.launcherUnlockController != null && this.lockscreenSmartspace != null && (smartspaceState = this.launcherSmartspaceState) != null && smartspaceState.getVisibleOnScreen() && isSupportedLauncherUnderneath() && !((BiometricUnlockController) this.biometricUnlockControllerLazy.get()).isWakeAndUnlock()) {
            if (!((KeyguardStateControllerImpl) this.keyguardStateController).mCanDismissLockScreen) {
                BiometricUnlockController biometricUnlockController = (BiometricUnlockController) this.biometricUnlockControllerLazy.get();
                if (!biometricUnlockController.isWakeAndUnlock() && biometricUnlockController.mMode != 5) {
                    return false;
                }
            }
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguardStateController;
            if (!keyguardStateControllerImpl.mPrimaryBouncerShowing && !keyguardStateControllerImpl.mFlingingToDismissKeyguardDuringSwipeGesture && !keyguardStateControllerImpl.mDismissingFromTouch && !Utilities.isLargeScreen(this.windowManager, this.resources)) {
                return true;
            }
        }
        return false;
    }

    public final void unlockToLauncherWithInWindowAnimations() {
        View view;
        View view2;
        this.surfaceBehindAlpha = 1.0f;
        setSurfaceBehindAppearAmount(1.0f, false);
        try {
            ILauncherUnlockAnimationController iLauncherUnlockAnimationController = this.launcherUnlockController;
            if (iLauncherUnlockAnimationController != null) {
                iLauncherUnlockAnimationController.playUnlockAnimation(true, 633L, 25L);
            }
        } catch (DeadObjectException unused) {
            Log.e("KeyguardUnlock", "launcherUnlockAnimationController was dead, but non-null. Catching exception as this should mean Launcher is in the process of being destroyed, but the IPC to System UI telling us hasn't arrived yet.");
        }
        this.launcherPreparedForUnlock = false;
        if (shouldPerformSmartspaceTransition() && (view = this.lockscreenSmartspace) != null && view.getVisibility() == 0 && (view2 = this.lockscreenSmartspace) != null) {
            view2.setVisibility(4);
        }
        AnimatedSurface[] animatedSurfaceArr = this.openingWallpapers;
        if (animatedSurfaceArr != null) {
            if (!(animatedSurfaceArr.length == 0)) {
                fadeOutWallpaper();
            }
        }
        Handler handler = this.handler;
        KeyguardUnlockAnimationController$4$2$onAnimationEnd$1 keyguardUnlockAnimationController$4$2$onAnimationEnd$1 = new KeyguardUnlockAnimationController$4$2$onAnimationEnd$1(2);
        keyguardUnlockAnimationController$4$2$onAnimationEnd$1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.postDelayed(keyguardUnlockAnimationController$4$2$onAnimationEnd$1, 25L);
    }
}
