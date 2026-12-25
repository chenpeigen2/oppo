package com.android.systemui.statusbar.phone;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.util.Log;
import android.util.MathUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.colorextraction.ColorExtractor;
import com.android.internal.graphics.ColorUtils;
import com.android.internal.util.ContrastColorUtil;
import com.android.keyguard.BouncerPanelExpansionCalculator;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.ShadeInterpolation;
import com.android.systemui.bouncer.ui.BouncerColors;
import com.android.systemui.dock.DockManager;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerToGoneTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToGoneTransitionViewModel;
import com.android.systemui.scrim.ScrimView;
import com.android.systemui.shade.transition.LargeScreenShadeInterpolator;
import com.android.systemui.shade.ui.ShadeColors;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.wakelock.DelayedWakeLock;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.oplus.systemui.statusbar.phone.ScrimControllerExImp;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.function.Consumer;
import kotlinx.coroutines.CoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ScrimController implements ViewTreeObserver.OnPreDrawListener, Dumpable {
    public final AlternateBouncerToGoneTransitionViewModel mAlternateBouncerToGoneTransitionViewModel;
    public boolean mAnimateChange;
    public boolean mAnimatingPanelExpansionOnUnlock;
    public long mAnimationDelay;
    public Animator.AnimatorListener mAnimatorListener;
    public int mBehindTint;
    public boolean mBlankScreen;
    public ScrimController$$ExternalSyntheticLambda1 mBlankingTransitionRunnable;
    public final BlurConfig mBlurConfig;
    public final ScrimController$$ExternalSyntheticLambda3 mBouncerToDreamTransition;
    public final ScrimController$$ExternalSyntheticLambda3 mBouncerToGoneScrimAlphaConsumer;

    @VisibleForTesting
    Consumer<TransitionStep> mBouncerToGoneTransition;
    public Callback mCallback;
    public final ColorExtractor.GradientColors mColors;
    public final Context mContext;
    public boolean mDarkenWhileDragging;
    public final DockManager mDockManager;
    public final DozeParameters mDozeParameters;
    public final ScrimController$$ExternalSyntheticLambda3 mDreamBehindScrimAlphaConsumer;
    public final ScrimControllerEx mExt;
    public final ScrimController$$ExternalSyntheticLambda3 mGlanceableHubConsumer;
    public final Handler mHandler;
    public int mInFrontTint;
    public final KeyguardInteractor mKeyguardInteractor;
    public boolean mKeyguardOccluded;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardTransitionInteractor mKeyguardTransitionInteractor;
    public final KeyguardUnlockAnimationController mKeyguardUnlockAnimationController;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final KeyguardVisibilityCallback mKeyguardVisibilityCallback;
    public final LargeScreenShadeInterpolator mLargeScreenShadeInterpolator;
    public final LockscreenToDreamingTransitionViewModel mLockscreenToDreamingTransitionViewModel;
    public final CoroutineDispatcher mMainDispatcher;
    public boolean mNeedsDrawableColorUpdate;
    public ScrimView mNotificationsScrim;
    public int mNotificationsTint;
    public float mPanelScrimMinFraction;
    public ScrimController$$ExternalSyntheticLambda1 mPendingFrameCallback;
    public final PrimaryBouncerToDreamingTransitionViewModel mPrimaryBouncerToDreamingTransitionViewModel;
    public boolean mQsBottomVisible;
    public float mQsExpansion;
    public float mRawPanelExpansionFraction;
    public boolean mScreenBlankingCallbackCalled;
    public final ScreenOffAnimationController mScreenOffAnimationController;
    public boolean mScreenOn;
    public ScrimView mScrimBehind;
    public final Lazy mScrimBlurStateUtilEx;
    public ScrimView mScrimInFront;
    public final ScrimController$$ExternalSyntheticLambda7 mScrimStateListener;
    public Consumer mScrimVisibleListener;
    public int mScrimsVisibility;
    public final StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public float mTransitionToFullShadeProgress;
    public float mTransitionToLockScreenFullShadeNotificationsProgress;
    public boolean mTransitioningToFullShade;
    public boolean mTransparentScrimBackground;
    public boolean mUpdatePending;
    public final DelayedWakeLock mWakeLock;
    public boolean mWakeLockHeld;
    public final Lazy mWindowRootViewBlurInteractor;
    public static final boolean DEBUG = Log.isLoggable("ScrimController", 3);
    public static final int TAG_KEY_ANIM = R.id.scrim;
    public static final int TAG_START_ALPHA = R.id.scrim_alpha_start;
    public static final int TAG_END_ALPHA = R.id.scrim_alpha_end;
    public boolean mOccludeAnimationPlaying = false;
    public float mBouncerHiddenFraction = 1.0f;
    public ScrimState mState = ScrimState.UNINITIALIZED;
    public float mAdditionalScrimBehindAlphaKeyguard = 0.0f;
    public float mScrimBehindAlphaKeyguard = 0.0f;
    public float mPanelExpansionFraction = 1.0f;
    public boolean mExpansionAffectsAlpha = true;
    public long mAnimationDuration = -1;
    public final Interpolator mInterpolator = new DecelerateInterpolator();
    public float mInFrontAlpha = -1.0f;
    public float mBehindAlpha = -1.0f;
    public float mNotificationsAlpha = -1.0f;
    public boolean mIsBouncerToGoneTransitionRunning = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ScrimController$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ ScrimController this$0;
        public /* synthetic */ KeyguardStateController val$keyguardStateController;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardFadingAwayChanged() {
            KeyguardStateController keyguardStateController = this.val$keyguardStateController;
            boolean z = ((KeyguardStateControllerImpl) keyguardStateController).mKeyguardFadingAway;
            long keyguardFadingAwayDuration = keyguardStateController.getKeyguardFadingAwayDuration();
            boolean z2 = ScrimController.DEBUG;
            for (ScrimState scrimState : ScrimState.values()) {
                scrimState.mKeyguardFadingAway = z;
                scrimState.mKeyguardFadingAwayDuration = keyguardFadingAwayDuration;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ScrimController$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ ScrimController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            ScrimController scrimController = this.this$0;
            boolean z = ScrimController.DEBUG;
            scrimController.updateThemeColors();
            scrimController.scheduleUpdate$1();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onUiModeChanged() {
            ScrimController scrimController = this.this$0;
            boolean z = ScrimController.DEBUG;
            scrimController.updateThemeColors();
            scrimController.scheduleUpdate$1();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        default void onCancelled() {
        }

        default void onDisplayBlanked() {
        }

        void onFinished();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class KeyguardVisibilityCallback extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ ScrimController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            ScrimController scrimController = this.this$0;
            scrimController.mNeedsDrawableColorUpdate = true;
            scrimController.scheduleUpdate$1();
        }
    }

    /* renamed from: $r8$lambda$R_DzCudPbbEZHgWW-3h5Gnh6rgA, reason: not valid java name */
    public static void m6778$r8$lambda$R_DzCudPbbEZHgWW3h5Gnh6rgA(ScrimController scrimController, boolean z) {
        scrimController.getClass();
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("blur support changed to ", " for current scrim state: ", z);
        sbM.append(scrimController.mState.name());
        debugLog$1(sbM.toString());
        scrimController.updateThemeColors();
        for (ScrimState scrimState : ScrimState.values()) {
            scrimState.setDefaultScrimAlpha(scrimController.isBlurCurrentlySupported() ? Color.alpha(BouncerColors.surfaceColor(scrimController.mContext, true)) / 255.0f : 1.0f);
        }
        ScrimState scrimState2 = ScrimState.BOUNCER_SCRIMMED;
        if (z) {
            scrimState2.setNotifBlurRadius(scrimController.mBlurConfig.getMaxBlurRadiusPx());
        } else {
            scrimState2.setNotifBlurRadius(0.0f);
        }
        for (ScrimState scrimState3 : ScrimState.values()) {
            scrimState3.setNotificationScrimColor(scrimController.getNotificationsScrimColor());
            scrimState3.setShadePanelColor(scrimController.getShadePanelColor());
        }
        scrimController.applyAndDispatchState();
    }

    public ScrimController(LightBarController lightBarController, DozeParameters dozeParameters, KeyguardStateController keyguardStateController, DelayedWakeLock.Factory factory, Handler handler, KeyguardUpdateMonitor keyguardUpdateMonitor, DockManager dockManager, ConfigurationController configurationController, ScreenOffAnimationController screenOffAnimationController, KeyguardUnlockAnimationController keyguardUnlockAnimationController, StatusBarKeyguardViewManager statusBarKeyguardViewManager, PrimaryBouncerToDreamingTransitionViewModel primaryBouncerToDreamingTransitionViewModel, PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel, AlternateBouncerToGoneTransitionViewModel alternateBouncerToGoneTransitionViewModel, LockscreenToDreamingTransitionViewModel lockscreenToDreamingTransitionViewModel, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardInteractor keyguardInteractor, CoroutineDispatcher coroutineDispatcher, ScrimControllerEx scrimControllerEx, Lazy lazy, Lazy lazy2, LargeScreenShadeInterpolator largeScreenShadeInterpolator, BlurConfig blurConfig, Context context, Lazy lazy3) {
        ScrimController$$ExternalSyntheticLambda3 scrimController$$ExternalSyntheticLambda3 = new ScrimController$$ExternalSyntheticLambda3(0);
        scrimController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBouncerToGoneScrimAlphaConsumer = scrimController$$ExternalSyntheticLambda3;
        ScrimController$$ExternalSyntheticLambda3 scrimController$$ExternalSyntheticLambda32 = new ScrimController$$ExternalSyntheticLambda3(2);
        scrimController$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        this.mGlanceableHubConsumer = scrimController$$ExternalSyntheticLambda32;
        ScrimController$$ExternalSyntheticLambda3 scrimController$$ExternalSyntheticLambda33 = new ScrimController$$ExternalSyntheticLambda3(3);
        scrimController$$ExternalSyntheticLambda33.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBouncerToDreamTransition = scrimController$$ExternalSyntheticLambda33;
        ScrimController$$ExternalSyntheticLambda3 scrimController$$ExternalSyntheticLambda34 = new ScrimController$$ExternalSyntheticLambda3(4);
        scrimController$$ExternalSyntheticLambda34.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDreamBehindScrimAlphaConsumer = scrimController$$ExternalSyntheticLambda34;
        this.mContext = context;
        this.mExt = scrimControllerEx;
        scrimControllerEx.bindController(this);
        Objects.requireNonNull(lightBarController);
        ScrimController$$ExternalSyntheticLambda7 scrimController$$ExternalSyntheticLambda7 = new ScrimController$$ExternalSyntheticLambda7();
        scrimController$$ExternalSyntheticLambda7.f$0 = lightBarController;
        VarHandle.storeStoreFence();
        this.mScrimStateListener = scrimController$$ExternalSyntheticLambda7;
        this.mLargeScreenShadeInterpolator = largeScreenShadeInterpolator;
        this.mBlurConfig = blurConfig;
        this.mWindowRootViewBlurInteractor = lazy3;
        this.mKeyguardStateController = keyguardStateController;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        this.mDarkenWhileDragging = !keyguardStateControllerImpl.mCanDismissLockScreen;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        KeyguardVisibilityCallback keyguardVisibilityCallback = new KeyguardVisibilityCallback();
        keyguardVisibilityCallback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardVisibilityCallback = keyguardVisibilityCallback;
        this.mHandler = handler;
        this.mScreenOffAnimationController = screenOffAnimationController;
        this.mWakeLock = factory.create("Scrims");
        this.mDozeParameters = dozeParameters;
        this.mDockManager = dockManager;
        this.mKeyguardUnlockAnimationController = keyguardUnlockAnimationController;
        this.mScrimBlurStateUtilEx = lazy2;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$keyguardStateController = keyguardStateController;
        VarHandle.storeStoreFence();
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) anonymousClass1);
        this.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass2);
        this.mColors = scrimControllerEx.initColors();
        this.mPrimaryBouncerToDreamingTransitionViewModel = primaryBouncerToDreamingTransitionViewModel;
        this.mAlternateBouncerToGoneTransitionViewModel = alternateBouncerToGoneTransitionViewModel;
        this.mLockscreenToDreamingTransitionViewModel = lockscreenToDreamingTransitionViewModel;
        this.mKeyguardTransitionInteractor = keyguardTransitionInteractor;
        this.mKeyguardInteractor = keyguardInteractor;
        this.mMainDispatcher = coroutineDispatcher;
    }

    public static void debugLog$1(String str) {
        if (DEBUG) {
            Log.d("ScrimController", str);
        }
    }

    private int getNotificationsScrimColor() {
        return ShadeColors.notificationScrim(this.mContext, isBlurCurrentlySupported());
    }

    private int getShadePanelColor() {
        return ShadeColors.shadePanel(this.mContext, isBlurCurrentlySupported(), true);
    }

    public static boolean isAnimating$1(View view) {
        return (view == null || view.getTag(TAG_KEY_ANIM) == null) ? false : true;
    }

    private void setOrAdaptCurrentAnimation(ScrimView scrimView) {
        if (scrimView == null) {
            return;
        }
        float currentScrimAlpha = getCurrentScrimAlpha(scrimView);
        boolean z = scrimView == this.mScrimBehind && this.mQsBottomVisible;
        if (!isAnimating$1(scrimView) || z) {
            if (z) {
                float scrimAlpha = this.mState.getExt().getScrimAlpha();
                if (Float.compare(currentScrimAlpha, scrimAlpha) > 0 && scrimAlpha > 0.0f) {
                    currentScrimAlpha = scrimAlpha;
                }
            }
            if (this.mState != ScrimState.BRIGHTNESS_MIRROR) {
                updateScrimColor(scrimView, getCurrentScrimTint(scrimView), currentScrimAlpha);
            }
        } else {
            ValueAnimator valueAnimator = (ValueAnimator) scrimView.getTag(TAG_KEY_ANIM);
            int i = TAG_END_ALPHA;
            float fFloatValue = ((Float) scrimView.getTag(i)).floatValue();
            int i2 = TAG_START_ALPHA;
            float fFloatValue2 = (currentScrimAlpha - fFloatValue) + ((Float) scrimView.getTag(i2)).floatValue();
            debugLog$1("Adapting alpha anim for " + getScrimName(scrimView) + " newStartValue " + fFloatValue2 + " end alpha = " + currentScrimAlpha);
            scrimView.setTag(i2, Float.valueOf(fFloatValue2));
            scrimView.setTag(i, Float.valueOf(currentScrimAlpha));
            valueAnimator.setCurrentPlayTime(valueAnimator.getCurrentPlayTime());
        }
        if (LogUtil.getSInternal()) {
            String str = "setOrAdaptCurrentAnimation: " + scrimView + " , alpha = " + currentScrimAlpha + " , tint = " + Integer.toHexString(getCurrentScrimTint(scrimView)) + " , isAnimating = " + isAnimating$1(scrimView) + " , qsScrimPullingDown = " + z;
            Handler handler = OplusNotificationLogger.LOG_HANDLER;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "ScrimController", "STATIC_LOG_TAG-->".concat(str));
            }
        }
    }

    private void setScrimBehindValues(float f) {
        this.mScrimBehindAlphaKeyguard = f;
        for (ScrimState scrimState : ScrimState.values()) {
            scrimState.setScrimBehindAlphaKeyguard(f);
        }
        scheduleUpdate$1();
    }

    private void setTransitionToFullShade(boolean z) {
        if (z != this.mTransitioningToFullShade) {
            this.mTransitioningToFullShade = z;
        }
    }

    public final void applyAndDispatchState() {
        applyState$1();
        this.mExt.setExtraScrimState();
        if (this.mUpdatePending) {
            debugLog$1("Skipping update because update is already pending");
            return;
        }
        setOrAdaptCurrentAnimation(this.mScrimBehind);
        setOrAdaptCurrentAnimation(this.mNotificationsScrim);
        dispatchBackScrimState(this.mScrimBehind.getViewAlpha());
    }

    public final void applyCompositeAlphaOnScrimBehindKeyguard() {
        setScrimBehindValues(ColorUtils.compositeAlpha((int) (this.mAdditionalScrimBehindAlphaKeyguard * 255.0f), 0) / 255.0f);
    }

    public final void applyState$1() {
        if (this.mExt.applyStateOverride()) {
            return;
        }
        debugLog$1("Applying state: " + this.mState.name());
        this.mInFrontTint = this.mState.getFrontTint();
        this.mBehindTint = this.mState.getBehindTint();
        this.mNotificationsTint = this.mState.getNotifTint();
        this.mInFrontAlpha = this.mState.getFrontAlpha();
        this.mBehindAlpha = this.mState.getBehindAlpha();
        this.mNotificationsAlpha = this.mState.getNotifAlpha();
        assertAlphasValid();
        boolean z = this.mExpansionAffectsAlpha;
        ScrimState scrimState = ScrimState.UNLOCKED;
        if (!z) {
            debugLog$1("Early return in applyState");
            if (this.mState == scrimState) {
                this.mBehindAlpha = 0.0f;
                this.mNotificationsAlpha = 0.0f;
                return;
            }
            return;
        }
        ScrimState scrimState2 = this.mState;
        ScrimState scrimState3 = ScrimState.GLANCEABLE_HUB_OVER_DREAM;
        ScrimState scrimState4 = ScrimState.DREAMING;
        if (scrimState2 == scrimState || scrimState2 == scrimState4 || scrimState2 == scrimState3) {
            boolean z2 = this.mOccludeAnimationPlaying;
            if (!this.mScreenOffAnimationController.shouldExpandNotifications() && !this.mAnimatingPanelExpansionOnUnlock && !z2) {
                if (this.mTransparentScrimBackground) {
                    this.mBehindAlpha = 0.0f;
                    this.mNotificationsAlpha = 0.0f;
                } else if (isBlurCurrentlySupported()) {
                    this.mBehindAlpha = this.mState.getBehindAlpha() * this.mPanelExpansionFraction;
                    this.mBehindTint = this.mState.getBehindTint();
                    this.mNotificationsAlpha = this.mState.getNotifAlpha() * this.mPanelExpansionFraction;
                    this.mNotificationsTint = this.mState.getNotifTint();
                } else {
                    this.mBehindAlpha = this.mLargeScreenShadeInterpolator.getBehindScrimAlpha(getDefaultScrimAlpha() * this.mPanelExpansionFraction);
                    this.mNotificationsAlpha = this.mLargeScreenShadeInterpolator.getNotificationScrimAlpha(this.mPanelExpansionFraction);
                }
                this.mBehindTint = this.mState.getBehindTint();
                this.mInFrontAlpha = 0.0f;
            }
            ScrimState scrimState5 = this.mState;
            if (scrimState5 == scrimState4 || scrimState5 == scrimState3) {
                float f = this.mBouncerHiddenFraction;
                if (f != 1.0f) {
                    float fAboutToShowBouncerProgress = BouncerPanelExpansionCalculator.aboutToShowBouncerProgress(f);
                    this.mBehindAlpha = MathUtils.lerp(getDefaultScrimAlpha(), this.mBehindAlpha, fAboutToShowBouncerProgress);
                    this.mBehindTint = ColorUtils.blendARGB(ScrimState.BOUNCER.getBehindTint(), this.mBehindTint, fAboutToShowBouncerProgress);
                }
            }
        } else {
            ScrimState scrimState6 = ScrimState.GLANCEABLE_HUB;
            ScrimState scrimState7 = ScrimState.SHADE_LOCKED;
            ScrimState scrimState8 = ScrimState.KEYGUARD;
            if (scrimState2 == scrimState8 || scrimState2 == scrimState7 || scrimState2 == ScrimState.PULSING || scrimState2 == scrimState6) {
                Pair pairCalculateBackStateForState$1 = calculateBackStateForState$1(scrimState2);
                int iIntValue = ((Integer) pairCalculateBackStateForState$1.first).intValue();
                float fFloatValue = ((Float) pairCalculateBackStateForState$1.second).floatValue();
                float f2 = this.mTransitionToFullShadeProgress;
                if (f2 > 0.0f) {
                    Pair pairCalculateBackStateForState$12 = calculateBackStateForState$1(scrimState7);
                    fFloatValue = MathUtils.lerp(fFloatValue, ((Float) pairCalculateBackStateForState$12.second).floatValue(), this.mTransitionToFullShadeProgress);
                    iIntValue = ColorUtils.blendARGB(iIntValue, ((Integer) pairCalculateBackStateForState$12.first).intValue(), this.mTransitionToFullShadeProgress);
                } else if (this.mState == scrimState6 && f2 == 0.0f && this.mBouncerHiddenFraction == 1.0f) {
                    fFloatValue = 0.0f;
                }
                this.mInFrontAlpha = this.mState.getFrontAlpha();
                this.mBehindAlpha = fFloatValue;
                ScrimState scrimState9 = this.mState;
                if (scrimState9 == scrimState8 && this.mTransitionToFullShadeProgress > 0.0f) {
                    this.mNotificationsAlpha = MathUtils.saturate(this.mTransitionToLockScreenFullShadeNotificationsProgress);
                } else if (scrimState9 == scrimState7) {
                    this.mNotificationsAlpha = getInterpolatedFraction() * scrimState9.getNotifAlpha();
                } else if (scrimState9 == scrimState6 && this.mTransitionToFullShadeProgress == 0.0f) {
                    this.mNotificationsAlpha = 0.0f;
                } else {
                    this.mNotificationsAlpha = Math.max(1.0f - getInterpolatedFraction(), this.mQsExpansion);
                }
                this.mNotificationsTint = this.mState.getNotifTint();
                this.mBehindTint = iIntValue;
                boolean z3 = this.mState == scrimState8 && this.mTransitionToFullShadeProgress == 0.0f && this.mQsExpansion == 0.0f;
                if (this.mKeyguardOccluded || z3) {
                    this.mNotificationsAlpha = 0.0f;
                }
            }
        }
        if (this.mState != scrimState) {
            this.mAnimatingPanelExpansionOnUnlock = false;
        }
        assertAlphasValid();
    }

    public final void assertAlphasValid() {
        if (Float.isNaN(this.mBehindAlpha) || Float.isNaN(this.mInFrontAlpha) || Float.isNaN(this.mNotificationsAlpha)) {
            StringBuilder sb = new StringBuilder("Scrim opacity is NaN for state: ");
            sb.append(this.mState);
            float f = this.mInFrontAlpha;
            float f2 = this.mBehindAlpha;
            float f3 = this.mNotificationsAlpha;
            sb.append(", front: ");
            sb.append(f);
            sb.append(", back: ");
            sb.append(f2);
            sb.append(", notif: ");
            sb.append(f3);
            throw new IllegalStateException(sb.toString());
        }
    }

    public final void calculateAndUpdatePanelExpansion() {
        float fMax = this.mRawPanelExpansionFraction;
        float f = this.mPanelScrimMinFraction;
        if (f < 1.0f) {
            fMax = Math.max((fMax - f) / (1.0f - f), 0.0f);
        }
        if (this.mPanelExpansionFraction != fMax) {
            ScrimState scrimState = ScrimState.UNLOCKED;
            if (fMax != 0.0f && this.mKeyguardUnlockAnimationController.isPlayingCannedUnlockAnimation() && this.mState != scrimState) {
                this.mAnimatingPanelExpansionOnUnlock = true;
            } else if (fMax == 0.0f) {
                this.mAnimatingPanelExpansionOnUnlock = false;
            }
            this.mPanelExpansionFraction = fMax;
            ScrimState scrimState2 = this.mState;
            if ((scrimState2 == scrimState || scrimState2 == ScrimState.KEYGUARD || scrimState2 == ScrimState.DREAMING || scrimState2 == ScrimState.GLANCEABLE_HUB_OVER_DREAM || scrimState2 == ScrimState.SHADE_LOCKED || scrimState2 == ScrimState.PULSING) && this.mExpansionAffectsAlpha && !this.mAnimatingPanelExpansionOnUnlock) {
                applyAndDispatchState();
            }
        }
    }

    public final Pair calculateBackStateForState$1(ScrimState scrimState) {
        float interpolatedFraction = getInterpolatedFraction();
        float behindAlpha = scrimState.getBehindAlpha();
        int behindTint = scrimState.getBehindTint();
        float fLerp = this.mDarkenWhileDragging ? MathUtils.lerp(getDefaultScrimAlpha(), behindAlpha, interpolatedFraction) : MathUtils.lerp(0.0f, behindAlpha, interpolatedFraction);
        if (this.mStatusBarKeyguardViewManager.mPrimaryBouncerInteractor.isInTransit()) {
            behindTint = ColorUtils.blendARGB(ScrimState.BOUNCER.getBehindTint(), scrimState.getBehindTint(), interpolatedFraction);
        }
        if (this.mQsExpansion > 0.0f) {
            fLerp = MathUtils.lerp(fLerp, getDefaultScrimAlpha(), this.mQsExpansion);
            float f = this.mQsExpansion;
            if (this.mStatusBarKeyguardViewManager.mPrimaryBouncerInteractor.isInTransit()) {
                float f2 = this.mPanelExpansionFraction;
                f = f2 >= 0.9f ? 1.0f : ((double) f2) < 0.6d ? 0.0f : (f2 - 0.6f) / 0.3f;
            }
            behindTint = ColorUtils.blendARGB(behindTint, ScrimState.SHADE_LOCKED.getBehindTint(), f);
        }
        return new Pair(Integer.valueOf(behindTint), Float.valueOf(((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway ? 0.0f : fLerp));
    }

    public final void dispatchBackScrimState(float f) {
        this.mScrimStateListener.accept(this.mState, Float.valueOf(f), this.mColors);
    }

    public final void dispatchScrimsVisible() {
        ScrimView scrimView = this.mScrimBehind;
        int i = 1;
        boolean z = this.mScrimInFront.getViewAlpha() == 1.0f;
        if (!this.mExt.getOplusLogic()) {
            z = z || scrimView.getViewAlpha() == 1.0f;
        }
        if (z) {
            i = 2;
        } else if (this.mScrimInFront.getViewAlpha() == 0.0f && scrimView.getViewAlpha() == 0.0f) {
            i = 0;
        } else if (LogUtil.panicEnabled) {
            this.mExt.logBufferAlpha(this.mScrimInFront.getViewAlpha(), scrimView.getViewAlpha());
        }
        if (this.mScrimsVisibility != i) {
            this.mScrimsVisibility = i;
            this.mScrimVisibleListener.accept(Integer.valueOf(i));
        }
    }

    @VisibleForTesting
    public void doOnTheNextFrame(Runnable runnable) {
        this.mScrimBehind.postOnAnimationDelayed(runnable, 32L);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(" ScrimController: ");
        printWriter.print("  state: ");
        printWriter.println(this.mState);
        printWriter.println("    mClipQsScrim = " + this.mState.mClipQsScrim);
        printWriter.print("  frontScrim:");
        printWriter.print(" viewAlpha=");
        printWriter.print(this.mScrimInFront.getViewAlpha());
        printWriter.print(" alpha=");
        printWriter.print(this.mInFrontAlpha);
        printWriter.print(" tint=0x");
        printWriter.println(Integer.toHexString(this.mScrimInFront.getTint()));
        printWriter.print("  behindScrim:");
        printWriter.print(" viewAlpha=");
        printWriter.print(this.mScrimBehind.getViewAlpha());
        printWriter.print(" alpha=");
        printWriter.print(this.mBehindAlpha);
        printWriter.print(" tint=0x");
        printWriter.println(Integer.toHexString(this.mScrimBehind.getTint()));
        printWriter.print("  notificationsScrim:");
        printWriter.print(" viewAlpha=");
        printWriter.print(this.mNotificationsScrim.getViewAlpha());
        printWriter.print(" alpha=");
        printWriter.print(this.mNotificationsAlpha);
        printWriter.print(" tint=0x");
        printWriter.println(Integer.toHexString(this.mNotificationsScrim.getTint()));
        printWriter.print(" expansionProgress=");
        printWriter.println(this.mTransitionToLockScreenFullShadeNotificationsProgress);
        printWriter.print("  mDefaultScrimAlpha=");
        printWriter.println(getDefaultScrimAlpha());
        printWriter.print("  mPanelExpansionFraction=");
        printWriter.println(this.mPanelExpansionFraction);
        printWriter.print("  mExpansionAffectsAlpha=");
        printWriter.println(this.mExpansionAffectsAlpha);
        ScrimControllerEx scrimControllerEx = this.mExt;
        if (scrimControllerEx != null) {
            scrimControllerEx.dump(printWriter, strArr);
        }
    }

    public float getBackScaling() {
        return this.mNotificationsScrim.getScaleY();
    }

    @VisibleForTesting
    public boolean getClipQsScrim() {
        return false;
    }

    public final float getCurrentScrimAlpha(ScrimView scrimView) {
        if (scrimView == this.mScrimInFront) {
            return this.mInFrontAlpha;
        }
        if (scrimView == this.mScrimBehind) {
            return this.mBehindAlpha;
        }
        if (scrimView == this.mNotificationsScrim) {
            return this.mNotificationsAlpha;
        }
        Path$$ExternalSyntheticBUOutline0.m("Unknown scrim view");
        return 0.0f;
    }

    public final int getCurrentScrimTint(ScrimView scrimView) {
        if (scrimView == this.mScrimInFront) {
            return this.mInFrontTint;
        }
        if (scrimView == this.mScrimBehind) {
            return this.mBehindTint;
        }
        if (scrimView == this.mNotificationsScrim) {
            return this.mNotificationsTint;
        }
        Path$$ExternalSyntheticBUOutline0.m("Unknown scrim view");
        return 0;
    }

    public float getDefaultScrimAlpha() {
        if (isBlurCurrentlySupported()) {
            return Color.alpha(BouncerColors.surfaceColor(this.mContext, true)) / 255.0f;
        }
        return 1.0f;
    }

    public ScrimControllerEx getExt() {
        return this.mExt;
    }

    public float getInterpolatedFraction() {
        ScrimControllerEx scrimControllerEx = this.mExt;
        scrimControllerEx.getClass();
        return ((scrimControllerEx instanceof ScrimControllerExImp) || !this.mStatusBarKeyguardViewManager.mPrimaryBouncerInteractor.isInTransit()) ? ShadeInterpolation.getNotificationScrimAlpha(this.mPanelExpansionFraction) : BouncerPanelExpansionCalculator.aboutToShowBouncerProgress(this.mPanelExpansionFraction);
    }

    public KeyguardUpdateMonitor getKeyguardUpdateMonitor() {
        return this.mKeyguardUpdateMonitor;
    }

    public ScrimView getNotificationsScrim() {
        return this.mNotificationsScrim;
    }

    public float getPanelExpansionFraction() {
        return this.mPanelExpansionFraction;
    }

    public float getPanelScrimMinFraction() {
        return this.mPanelScrimMinFraction;
    }

    public boolean getQsBottomVisible() {
        return this.mQsBottomVisible;
    }

    public float getQsExpansion() {
        return this.mQsExpansion;
    }

    public float getRawPanelExpansionFraction() {
        return this.mRawPanelExpansionFraction;
    }

    public ScrimView getScrimBehind() {
        return this.mScrimBehind;
    }

    public ScrimView getScrimInFront() {
        return this.mScrimInFront;
    }

    public final String getScrimName(ScrimView scrimView) {
        return scrimView == this.mScrimInFront ? "front_scrim" : scrimView == this.mScrimBehind ? "behind_scrim" : scrimView == this.mNotificationsScrim ? "notifications_scrim" : "unknown_scrim";
    }

    public ScrimState getState() {
        return this.mState;
    }

    public final void internalTransitionTo(Callback callback, ScrimState scrimState) {
        debugLog$1("internalTransitionTo to state " + scrimState.name());
        if (this.mIsBouncerToGoneTransitionRunning) {
            Log.i("ScrimController", "Skipping transition to: " + scrimState + " while mIsBouncerToGoneTransitionRunning");
            return;
        }
        boolean zShouldForceUpdate = this.mExt.shouldForceUpdate(((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway);
        boolean zShouldForceFinish = this.mExt.shouldForceFinish(scrimState, this.mState, ((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway);
        if (scrimState != this.mState) {
            StringBuilder sb = new StringBuilder("oldState = ");
            sb.append(this.mState);
            sb.append(" , new State = ");
            sb.append(scrimState);
            sb.append(" , shouldForceUpdate = ");
            sb.append(zShouldForceUpdate);
            sb.append(" , mCallback = ");
            sb.append(this.mCallback);
            sb.append(" , callback = ");
            sb.append(callback);
            sb.append(" forceFinished ");
            ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_NOTIFICATION, "ScrimController", sb, zShouldForceFinish);
        } else if (LogUtil.getNormalDebug()) {
            StringBuilder sb2 = new StringBuilder("oldState = ");
            sb2.append(this.mState);
            sb2.append(" , new State = ");
            sb2.append(scrimState);
            sb2.append(" , shouldForceUpdate = ");
            sb2.append(zShouldForceUpdate);
            sb2.append(" , mCallback = ");
            sb2.append(this.mCallback);
            sb2.append(" , callback = ");
            sb2.append(callback);
            sb2.append(" forceFinished ");
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_NOTIFICATION, "ScrimController", sb2, zShouldForceFinish);
        }
        if ((scrimState == this.mState || zShouldForceFinish) && !zShouldForceUpdate) {
            if (callback != null) {
                if (zShouldForceFinish || this.mCallback != callback) {
                    callback.onFinished();
                    return;
                }
                return;
            }
            return;
        }
        if (DEBUG) {
            Log.d("ScrimController", "State changed to: " + scrimState);
        }
        if (scrimState == ScrimState.UNINITIALIZED) {
            Path$$ExternalSyntheticBUOutline0.m("Cannot change to UNINITIALIZED.");
            return;
        }
        ScrimState scrimState2 = this.mState;
        this.mState = scrimState;
        TrackTracer.instantForGroup("scrim", "state", scrimState.ordinal());
        this.mExt.onStateChanged(scrimState2, this.mState);
        Callback callback2 = this.mCallback;
        if (callback2 != null) {
            callback2.onCancelled();
        }
        this.mCallback = callback;
        scrimState.prepare(scrimState2);
        this.mScreenBlankingCallbackCalled = false;
        this.mAnimationDelay = 0L;
        this.mBlankScreen = scrimState.getBlanksScreen();
        this.mAnimationDuration = this.mExt.getAnimationDuration(scrimState);
        this.mAnimateChange = this.mExt.getAnimateChange(scrimState);
        if (this.mState == ScrimState.GLANCEABLE_HUB_OVER_DREAM) {
            this.mPanelExpansionFraction = 0.0f;
        }
        applyState$1();
        if (this.mExt.shouldStartBrightnessFadeAnimation(scrimState)) {
            return;
        }
        this.mScrimInFront.getExt().setScrimState(scrimState);
        this.mScrimBehind.getExt().setScrimState(scrimState);
        this.mNotificationsScrim.getExt().setScrimState(scrimState);
        this.mScrimInFront.setBlendWithMainColor(scrimState.shouldBlendWithMainColor());
        ScrimController$$ExternalSyntheticLambda1 scrimController$$ExternalSyntheticLambda1 = this.mPendingFrameCallback;
        if (scrimController$$ExternalSyntheticLambda1 != null) {
            this.mScrimBehind.removeCallbacks(scrimController$$ExternalSyntheticLambda1);
            this.mPendingFrameCallback = null;
        }
        if (this.mHandler.hasCallbacks(this.mBlankingTransitionRunnable)) {
            this.mHandler.removeCallbacks(this.mBlankingTransitionRunnable);
            this.mBlankingTransitionRunnable = null;
        }
        this.mNeedsDrawableColorUpdate = scrimState != ScrimState.BRIGHTNESS_MIRROR;
        if (this.mState.isLowPowerState() && !this.mWakeLockHeld) {
            DelayedWakeLock delayedWakeLock = this.mWakeLock;
            if (delayedWakeLock != null) {
                this.mWakeLockHeld = true;
                delayedWakeLock.acquire("ScrimController");
            } else {
                Log.w("ScrimController", "Cannot hold wake lock, it has not been set yet");
            }
        }
        boolean z = this.mKeyguardUpdateMonitor.mNeedsSlowUnlockTransition;
        ScrimState scrimState3 = ScrimState.UNLOCKED;
        if (z && this.mState == scrimState3) {
            this.mAnimationDelay = 100L;
            scheduleUpdate$1();
        } else {
            ScrimState scrimState4 = ScrimState.AOD;
            if (((scrimState2 == scrimState4 || scrimState2 == ScrimState.PULSING) && (!this.mDozeParameters.getAlwaysOn() || this.mState == scrimState3)) || (this.mState == scrimState4 && !this.mDozeParameters.getDisplayNeedsBlanking())) {
                onPreDraw();
            } else if (this.mExt.getOldState() != ScrimState.BOUNCER || this.mState != ScrimState.SHADE_LOCKED) {
                scheduleUpdate$1();
            }
        }
        dispatchBackScrimState(this.mScrimBehind.getViewAlpha());
    }

    public final boolean isBlurCurrentlySupported() {
        return ((Boolean) ((WindowRootViewBlurInteractor) this.mWindowRootViewBlurInteractor.get()).isBlurCurrentlySupported().getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFinished(com.android.systemui.statusbar.phone.ScrimController.Callback r5, com.android.systemui.statusbar.phone.ScrimState r6) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.ScrimController.onFinished(com.android.systemui.statusbar.phone.ScrimController$Callback, com.android.systemui.statusbar.phone.ScrimState):void");
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.mScrimBehind.getViewTreeObserver().removeOnPreDrawListener(this);
        this.mUpdatePending = false;
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.getClass();
        }
        updateScrims();
        return true;
    }

    public final void scheduleUpdate$1() {
        ScrimView scrimView;
        if (this.mUpdatePending || (scrimView = this.mScrimBehind) == null) {
            return;
        }
        scrimView.invalidate();
        this.mScrimBehind.getViewTreeObserver().addOnPreDrawListener(this);
        this.mUpdatePending = true;
    }

    public void setAdditionalScrimBehindAlphaKeyguard(float f) {
        this.mAdditionalScrimBehindAlphaKeyguard = f;
    }

    @VisibleForTesting
    public void setAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.mAnimatorListener = animatorListener;
    }

    public void setAodFrontScrimAlpha(float f) {
        float f2 = this.mInFrontAlpha;
        ScrimState scrimState = ScrimState.PULSING;
        ScrimState scrimState2 = ScrimState.AOD;
        if (f2 != f) {
            if (this.mState == scrimState2) {
                if (!this.mDozeParameters.getAlwaysOn()) {
                    this.mDockManager.getClass();
                    if (this.mState == scrimState) {
                    }
                }
                this.mInFrontAlpha = f;
                updateScrims();
            } else if (this.mState == scrimState) {
                this.mInFrontAlpha = f;
                updateScrims();
            }
        }
        scrimState2.setAodFrontScrimAlpha(f);
        scrimState.setAodFrontScrimAlpha(f);
    }

    public void setBouncerHiddenFraction(float f) {
        if (this.mBouncerHiddenFraction == f) {
            return;
        }
        this.mBouncerHiddenFraction = f;
        ScrimState scrimState = this.mState;
        if (scrimState == ScrimState.DREAMING || scrimState == ScrimState.GLANCEABLE_HUB || scrimState == ScrimState.GLANCEABLE_HUB_OVER_DREAM) {
            applyAndDispatchState();
        }
    }

    public void setClipsQsScrim(boolean z) {
    }

    public void setExpansionAffectsAlpha(boolean z) {
        this.mExpansionAffectsAlpha = z;
    }

    public void setKeyguardOccluded(boolean z) {
        if (this.mKeyguardOccluded == z) {
            return;
        }
        this.mKeyguardOccluded = z;
        updateScrims();
    }

    public void setNotificationBottomRadius(float f) {
        ScrimView scrimView = this.mNotificationsScrim;
        if (scrimView == null) {
            return;
        }
        scrimView.setBottomEdgeRadius(f);
    }

    public void setNotificationsOverScrollAmount(int i) {
        ScrimView scrimView = this.mNotificationsScrim;
        if (scrimView != null) {
            scrimView.setTranslationY(i);
        }
    }

    public void setOccludeAnimationPlaying(boolean z) {
        this.mOccludeAnimationPlaying = z;
        for (ScrimState scrimState : ScrimState.values()) {
            scrimState.setOccludeAnimationPlaying(z);
        }
        this.mExt.onOccludeAnimationPlayingChanged(z);
        applyAndDispatchState();
    }

    public void setPanelScrimMinFraction(float f) {
        if (Float.isNaN(f)) {
            Path$$ExternalSyntheticBUOutline0.m("minFraction should not be NaN");
        } else {
            this.mPanelScrimMinFraction = f;
            calculateAndUpdatePanelExpansion();
        }
    }

    public final void setQsPosition(float f, int i) {
        ScrimState scrimState;
        if (Float.isNaN(f)) {
            return;
        }
        boolean z = i > 0;
        if (this.mQsExpansion == f && this.mQsBottomVisible == z) {
            return;
        }
        boolean z2 = this.mQsBottomVisible;
        this.mQsExpansion = f;
        this.mQsBottomVisible = z;
        if (this.mExt.getOplusLogic()) {
            this.mExt.setQsVisible(this.mQsExpansion > 0.0f || this.mQsBottomVisible);
            if (this.mQsBottomVisible != z2) {
                this.mExt.onQsBottomVisibleChanged(z);
            }
        }
        boolean oplusLogic = this.mExt.getOplusLogic();
        ScrimState scrimState2 = ScrimState.KEYGUARD;
        if (oplusLogic || (((scrimState = this.mState) == ScrimState.SHADE_LOCKED || scrimState == scrimState2 || scrimState == ScrimState.PULSING) && this.mExpansionAffectsAlpha)) {
            if (this.mExpansionAffectsAlpha || this.mState != scrimState2) {
                applyAndDispatchState();
            }
        }
    }

    public void setRawPanelExpansionFraction(float f) {
        if (Float.isNaN(f)) {
            Path$$ExternalSyntheticBUOutline0.m("rawPanelExpansionFraction should not be NaN");
        } else {
            this.mRawPanelExpansionFraction = f;
            calculateAndUpdatePanelExpansion();
        }
    }

    public final void setScrimAlpha(final ScrimView scrimView, float f) {
        Callback callback;
        int i = 0;
        if (f == 0.0f) {
            scrimView.setClickable(false);
        } else {
            scrimView.setClickable(this.mState != ScrimState.AOD);
        }
        float viewAlpha = scrimView.getViewAlpha();
        int i2 = TAG_KEY_ANIM;
        ViewState.AnonymousClass1 anonymousClass1 = ViewState.NO_NEW_ANIMATIONS;
        ValueAnimator valueAnimator = (ValueAnimator) scrimView.getTag(i2);
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.mPendingFrameCallback != null) {
            return;
        }
        if (this.mBlankScreen) {
            updateScrimColor(this.mScrimInFront, -16777216, 1.0f);
            ScrimController$$ExternalSyntheticLambda1 scrimController$$ExternalSyntheticLambda1 = new ScrimController$$ExternalSyntheticLambda1(i);
            scrimController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            this.mPendingFrameCallback = scrimController$$ExternalSyntheticLambda1;
            doOnTheNextFrame(scrimController$$ExternalSyntheticLambda1);
            return;
        }
        if (!this.mScreenBlankingCallbackCalled && (callback = this.mCallback) != null) {
            callback.onDisplayBlanked();
            this.mScreenBlankingCallbackCalled = true;
        }
        if (scrimView == this.mScrimBehind) {
            dispatchBackScrimState(f);
        }
        boolean z = f != viewAlpha;
        boolean z2 = scrimView.getTint() != getCurrentScrimTint(scrimView);
        if (z || z2) {
            boolean z3 = this.mAnimateChange;
            ScrimView scrimView2 = this.mScrimInFront;
            if (!z3) {
                if (scrimView != scrimView2 || (scrimView2.getExt().getBlurType() instanceof ViewBlurProxy.BlurType.BlurTypeWindowBg)) {
                    ScrimView scrimView3 = this.mScrimInFront;
                    if (scrimView == scrimView3) {
                        ViewBlurProxy viewBlurProxy = scrimView3.getExt().getViewBlurProxy();
                        Objects.requireNonNull(viewBlurProxy);
                        viewBlurProxy.applyBlurConfig();
                    }
                    updateScrimColor(scrimView, getCurrentScrimTint(scrimView), f);
                    return;
                }
                return;
            }
            if (scrimView == scrimView2 && ((ScrimBlurStateUtilEx) this.mScrimBlurStateUtilEx.get()).couldFrontScrimBlurAnim() && this.mExt.getScrimFrontBlurAmount() != 1.0f) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                Animator.AnimatorListener animatorListener = this.mAnimatorListener;
                if (animatorListener != null) {
                    valueAnimatorOfFloat.addListener(animatorListener);
                }
                int tint = scrimView.getTint();
                ScrimController$$ExternalSyntheticLambda2 scrimController$$ExternalSyntheticLambda2 = new ScrimController$$ExternalSyntheticLambda2();
                scrimController$$ExternalSyntheticLambda2.f$0 = this;
                scrimController$$ExternalSyntheticLambda2.f$1 = scrimView;
                scrimController$$ExternalSyntheticLambda2.f$2 = tint;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat.addUpdateListener(scrimController$$ExternalSyntheticLambda2);
                valueAnimatorOfFloat.setInterpolator(this.mInterpolator);
                valueAnimatorOfFloat.setStartDelay(this.mAnimationDelay);
                valueAnimatorOfFloat.setDuration(this.mAnimationDuration);
                valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.phone.ScrimController.3
                    public final Callback mLastCallback;
                    public final ScrimState mLastState;

                    {
                        this.mLastState = ScrimController.this.mState;
                        this.mLastCallback = ScrimController.this.mCallback;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        ScrimController scrimController;
                        ScrimState scrimState;
                        scrimView.setTag(ScrimController.TAG_KEY_ANIM, null);
                        ScrimController.this.onFinished(this.mLastCallback, this.mLastState);
                        Log.i("ScrimController", "onScrimAnimationEnd");
                        if (ScrimController.this.mExt.getOplusLogic() && ((scrimState = (scrimController = ScrimController.this).mState) == ScrimState.SHADE_LOCKED || scrimState == ScrimState.BOUNCER_SCRIMMED)) {
                            scrimController.mExt.handleGaussBlur(scrimState, true, 1.0f);
                        }
                        ScrimController.this.dispatchScrimsVisible();
                    }
                });
                scrimView.setTag(TAG_START_ALPHA, Float.valueOf(viewAlpha));
                scrimView.setTag(TAG_END_ALPHA, Float.valueOf(getCurrentScrimAlpha(scrimView)));
                scrimView.setTag(i2, valueAnimatorOfFloat);
                valueAnimatorOfFloat.start();
                Log.i("ScrimController", "onScrimAnimationStart-in");
            }
        }
    }

    public void setScrimCornerRadius(int i) {
        ScrimView scrimView = this.mScrimBehind;
        if (scrimView == null || this.mNotificationsScrim == null) {
            return;
        }
        scrimView.setCornerRadius(i);
        this.mNotificationsScrim.setCornerRadius(i);
    }

    public void setScrimVisibleListener(Consumer<Integer> consumer) {
        this.mScrimVisibleListener = consumer;
    }

    public final void setTransitionToFullShadeProgress(float f, float f2) {
        if (f == this.mTransitionToFullShadeProgress && f2 == this.mTransitionToLockScreenFullShadeNotificationsProgress) {
            return;
        }
        this.mTransitionToFullShadeProgress = f;
        this.mTransitionToLockScreenFullShadeNotificationsProgress = f2;
        setTransitionToFullShade(f > 0.0f || f2 > 0.0f);
        applyAndDispatchState();
    }

    public void setWakeLockScreenSensorActive(boolean z) {
        for (ScrimState scrimState : ScrimState.values()) {
            scrimState.setWakeLockScreenSensorActive(z);
        }
        ScrimState scrimState2 = this.mState;
        if (scrimState2 == ScrimState.PULSING) {
            float behindAlpha = scrimState2.getBehindAlpha();
            if (this.mBehindAlpha != behindAlpha) {
                this.mBehindAlpha = behindAlpha;
                if (!Float.isNaN(behindAlpha)) {
                    updateScrims();
                    return;
                }
                StringBuilder sb = new StringBuilder("Scrim opacity is NaN for state: ");
                sb.append(this.mState);
                float f = this.mBehindAlpha;
                sb.append(", back: ");
                sb.append(f);
                throw new IllegalStateException(sb.toString());
            }
        }
    }

    public final void updateScrimColor(View view, int i, float f) {
        float fMax = Math.max(0.0f, Math.min(1.0f, f));
        if (view instanceof ScrimView) {
            ScrimView scrimView = (ScrimView) view;
            TrackTracer.instantForGroup("scrim", getScrimName(scrimView).concat("_alpha"), (int) (255.0f * fMax));
            TrackTracer.instantForGroup("scrim", getScrimName(scrimView).concat("_tint"), Color.alpha(i));
            debugLog$1("updating scrim " + getScrimName(scrimView) + " color: " + i);
            scrimView.setTint(i);
            if (!this.mIsBouncerToGoneTransitionRunning && !this.mExt.isNotNeedClearAlpha()) {
                debugLog$1("updating scrim " + getScrimName(scrimView) + " alpha: " + fMax);
                scrimView.setViewAlpha(fMax);
            }
        } else {
            debugLog$1("updating non scrimView " + view + " view alpha to " + fMax);
            view.setAlpha(fMax);
        }
        dispatchScrimsVisible();
    }

    public final void updateScrims() {
        ScrimState scrimState;
        if (this.mNeedsDrawableColorUpdate) {
            this.mNeedsDrawableColorUpdate = false;
            if (this.mScrimInFront.getViewAlpha() != 0.0f) {
                boolean z = this.mBlankScreen;
            }
            boolean z2 = (this.mScrimBehind.getViewAlpha() == 0.0f || this.mBlankScreen) ? false : true;
            boolean z3 = (this.mNotificationsScrim.getViewAlpha() == 0.0f || this.mBlankScreen) ? false : true;
            this.mScrimBehind.setColors(this.mColors, z2);
            this.mNotificationsScrim.setColors(this.mColors, z3);
            dispatchBackScrimState(this.mScrimBehind.getViewAlpha());
        }
        this.mNotificationsScrim.setBlurRadius(this.mState.getNotifBlurRadius());
        boolean z4 = ((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway;
        ScrimState scrimState2 = ScrimState.BOUNCER_SCRIMMED;
        ScrimState scrimState3 = ScrimState.SHADE_LOCKED;
        if (z4) {
            this.mNotificationsAlpha = 0.0f;
            boolean z5 = this.mState == scrimState3 && this.mExt.getOldState() == scrimState2;
            if (this.mExt.getOplusLogic() && (!this.mExt.isDisableBouncerBlur() || this.mPanelExpansionFraction != 1.0f || !z5)) {
                this.mBehindAlpha = 0.0f;
            }
        }
        if (this.mKeyguardOccluded && ((scrimState = this.mState) == ScrimState.KEYGUARD || scrimState == scrimState3)) {
            this.mBehindAlpha = 0.0f;
            this.mNotificationsAlpha = 0.0f;
        }
        if (this.mState == scrimState2 && this.mQsExpansion == 1.0f && this.mExt.isUseWallpaperBlurWhenLeaveOpen()) {
            this.mBehindAlpha = 1.0f;
            LogUtil.i(LogUtil.TAG_STATUSBAR, "ScrimController", "updateScrims:mBehindAlpha = 1, wallpaperBLur in bouncer_scrimmed");
        }
        LogUtil.i(LogUtil.TAG_STATUSBAR, "ScrimController", "state=" + this.mState + ",updateScrims, mInFrontAlpha= " + this.mInFrontAlpha + ", mBehindAlpha=" + this.mBehindAlpha + ", mNotificationsAlpha=" + this.mNotificationsAlpha);
        setScrimAlpha(this.mScrimInFront, this.mInFrontAlpha);
        setScrimAlpha(this.mScrimBehind, this.mBehindAlpha);
        setScrimAlpha(this.mNotificationsScrim, this.mNotificationsAlpha);
        onFinished(this.mCallback, this.mState);
        dispatchScrimsVisible();
    }

    public final void updateThemeColors() {
        if (this.mExt.getOplusLogic() || this.mScrimBehind == null) {
            return;
        }
        int color = this.mContext.getColor(android.R.color.search_url_text_material_light);
        int color2 = this.mContext.getColor(android.R.color.profile_badge_2);
        this.mColors.setMainColor(color);
        this.mColors.setSecondaryColor(color2);
        this.mColors.setSupportsDarkText(!ContrastColorUtil.isColorDark(color));
        int iSurfaceColor = BouncerColors.surfaceColor(this.mContext, isBlurCurrentlySupported());
        for (ScrimState scrimState : ScrimState.values()) {
            scrimState.setBouncerSurfaceColor(iSurfaceColor);
            scrimState.setShadePanelColor(getShadePanelColor());
            scrimState.setNotificationScrimColor(getNotificationsScrimColor());
        }
        this.mNeedsDrawableColorUpdate = true;
    }
}
