package com.android.systemui.biometrics;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.biometrics.IBiometricSysuiReceiver;
import android.hardware.biometrics.PromptInfo;
import android.hardware.face.FaceSensorPropertiesInternal;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.UserManager;
import android.util.Log;
import android.view.IRotationWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.view.WindowMetrics;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.window.OnBackInvokedDispatcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.FaceSensorInfo;
import com.android.systemui.biometrics.shared.model.FaceSensorInfoKt;
import com.android.systemui.biometrics.shared.model.FingerprintSensorInfo;
import com.android.systemui.biometrics.shared.model.FingerprintSensorInfoKt;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.binder.BiometricViewBinder;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import com.android.systemui.compose.ComposeInitializer;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.subdisplay.OplusSubAuthContainerViewEx;
import com.android.systemui.util.JankUtils;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import com.android.wm.shell.pip.PipTransitionState$$ExternalSyntheticBUOutline0;
import com.coui.appcompat.statement.COUIMaxHeightScrollView;
import com.google.android.msdl.domain.MSDLPlayer;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.inject.Provider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AuthContainerView extends LinearLayout implements WakefulnessLifecycle.Observer, CredentialView.Host {
    public static final /* synthetic */ int $r8$clinit = 0;
    public AnimatorSet mAnimatorSet;
    public final CoroutineScope mApplicationCoroutineScope;
    public AuthController mAuthController;
    public final AuthContainerView$$ExternalSyntheticLambda3 mBackCallback;
    public final float mBackgroundDimAcount;
    public final ImageView mBackgroundView;

    @VisibleForTesting
    final BiometricCallback mBiometricCallback;
    public Spaghetti mBiometricView;
    public final Config mConfig;

    @VisibleForTesting
    int mContainerState;
    public byte[] mCredentialAttestation;
    public View mCredentialView;
    public final CredentialViewModel.Factory mCredentialViewModelFactory;
    public final int mEffectiveUserId;
    public final List mFaceProps;
    public final Set mFailedModalities;
    public final PromptFallbackViewModel.Factory mFallbackViewModelFactory;
    public int mFoldingIndicatorLength;
    public final List mFpProps;
    public final Handler mHandler;
    public final InteractionJankMonitor mInteractionJankMonitor;
    public final ViewGroup mLayout;
    public final Interpolator mLinearOutSlowIn;
    public boolean mListenersRegistered;
    public final LockPatternUtils mLockPatternUtils;
    public final MSDLPlayer mMSDLPlayer;
    public final OplusBiometricViewCreateFactoryEx mOplusBiometricViewCreateFactory;
    public OplusSubAuthContainerViewEx mOplusSubAuthContainerView;
    public final AuthPanelController mPanelController;
    public final AuthDialogPanelInteractionDetector mPanelInteractionDetector;
    public final View mPanelView;
    public Integer mPendingCallbackReason;
    public boolean mPendingDismissSendReason;
    public final Provider mPromptSelectorInteractorProvider;
    public final PromptViewModel mPromptViewModel;
    public int mRotation;
    public final IRotationWatcher.Stub mRotationWatcher;
    public final LinearLayout mSideFpTip;
    public SpringAnimation mSpringAnim;
    public final WindowManager mSystemWindowManager;
    public final float mTranslationY;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final WindowManager mWindowManager;
    public final IBinder mWindowToken;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.AuthContainerView$2, reason: invalid class name */
    public final class AnonymousClass2 implements DynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ AuthContainerView this$0;
        public /* synthetic */ String val$finalAnimProperty;
        public /* synthetic */ int val$finalMoveDist;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.AuthContainerView$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements Animator.AnimatorListener {
            public /* synthetic */ AnonymousClass2 this$1;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                AuthContainerView authContainerView = this.this$1.this$0;
                if (authContainerView.mAnimatorSet != null) {
                    authContainerView.mAnimatorSet = null;
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                LinearLayout linearLayout;
                AuthContainerView authContainerView = this.this$1.this$0;
                if (authContainerView.mAnimatorSet == null || (linearLayout = authContainerView.mSideFpTip) == null || linearLayout.getVisibility() != 0) {
                    return;
                }
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("AuthContainerView", "onAnimationEnd and restart");
                }
                this.this$1.this$0.mAnimatorSet.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        }

        @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
        public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            int i = this.val$finalMoveDist;
            String str = this.val$finalAnimProperty;
            AuthContainerView authContainerView = this.this$0;
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("AuthContainerView", "AnimatorSet start");
            }
            AnimatorSet animatorSet = authContainerView.mAnimatorSet;
            if (animatorSet != null) {
                animatorSet.cancel();
                authContainerView.mAnimatorSet = null;
            }
            authContainerView.mAnimatorSet = new AnimatorSet();
            float f3 = i;
            authContainerView.mAnimatorSet.playSequentially(ObjectAnimator.ofFloat(authContainerView.mSideFpTip, str, 0.0f, 0.0f).setDuration(200L), ObjectAnimator.ofFloat(authContainerView.mSideFpTip, str, 0.0f, f3).setDuration(183L), ObjectAnimator.ofFloat(authContainerView.mSideFpTip, str, f3, 0.0f).setDuration(142L), ObjectAnimator.ofFloat(authContainerView.mSideFpTip, str, 0.0f, f3).setDuration(142L), ObjectAnimator.ofFloat(authContainerView.mSideFpTip, str, f3, 0.0f).setDuration(183L), ObjectAnimator.ofFloat(authContainerView.mSideFpTip, str, 0.0f, 0.0f).setDuration(383L));
            authContainerView.mAnimatorSet.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
            AnimatorSet animatorSet2 = authContainerView.mAnimatorSet;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$1 = this;
            VarHandle.storeStoreFence();
            animatorSet2.addListener(anonymousClass1);
            AnimatorSet animatorSet3 = authContainerView.mAnimatorSet;
            if (animatorSet3 != null) {
                animatorSet3.start();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.AuthContainerView$4, reason: invalid class name */
    public final class AnonymousClass4 implements Animator.AnimatorListener {
        public /* synthetic */ AuthContainerView this$0;
        public /* synthetic */ long val$timeout;
        public /* synthetic */ String val$type;
        public /* synthetic */ View val$v;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            OplusSysUiSchedMgr.getInstance().releaseSysResource(OplusSysUiSchedMgr.UafSceneEvent.SYSTEMUI_SHOW_BIOMETRIC_PROMPT);
            if (this.val$v.isAttachedToWindow()) {
                this.this$0.mInteractionJankMonitor.cancel(56);
            } else {
                Log.w("AuthContainerView", "Un-attached view should not cancel Jank trace.");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            OplusSysUiSchedMgr.getInstance().releaseSysResource(OplusSysUiSchedMgr.UafSceneEvent.SYSTEMUI_SHOW_BIOMETRIC_PROMPT);
            if (this.val$v.isAttachedToWindow()) {
                this.this$0.mInteractionJankMonitor.end(56);
            } else {
                Log.w("AuthContainerView", "Un-attached view should not end Jank trace.");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            if (this.val$v.isAttachedToWindow()) {
                this.this$0.mInteractionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withView(56, this.val$v).setTag(this.val$type).setTimeout(this.val$timeout));
            } else {
                Log.w("AuthContainerView", "Un-attached view should not begin Jank trace.");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    final class BiometricCallback implements Spaghetti.Callback {
        public /* synthetic */ AuthContainerView this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.biometrics.AuthContainerView$BiometricCallback$1, reason: invalid class name */
        public final class AnonymousClass1 implements Function0 {
            public /* synthetic */ BiometricCallback this$1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Resources.NotFoundException {
                AuthContainerView authContainerView = this.this$1.this$0;
                authContainerView.hideSideFpTipView();
                authContainerView.addCredentialView();
                return Unit.INSTANCE;
            }
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onAuthenticated() {
            this.this$0.animateAway(4, true);
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onAuthenticatedAndConfirmed() {
            this.this$0.animateAway(1, true);
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onButtonNegative() {
            this.this$0.animateAway(2, true);
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onButtonTryAgain() {
            AuthContainerView authContainerView = this.this$0;
            authContainerView.mFailedModalities.clear();
            IBiometricSysuiReceiver currentReceiver = authContainerView.mConfig.mCallback.getCurrentReceiver(authContainerView.getRequestId());
            if (currentReceiver == null) {
                Log.w("AuthController", "Skip onTryAgainPressed");
                return;
            }
            try {
                currentReceiver.onTryAgainPressed();
            } catch (RemoteException e) {
                Log.e("AuthController", "RemoteException when handling try again", e);
            }
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onContentViewMoreOptionsButtonPressed() {
            this.this$0.animateAway(8, true);
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onError() {
            this.this$0.animateAway(5, true);
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onFallbackOptionPressed(int i) {
            this.this$0.animateAway(i + 20, true);
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onPauseAuthentication() {
            AuthContainerView authContainerView = this.this$0;
            IBiometricSysuiReceiver currentReceiver = authContainerView.mConfig.mCallback.getCurrentReceiver(authContainerView.getRequestId());
            if (currentReceiver == null) {
                Log.e("AuthController", "onPauseAuthentication: Receiver is null");
            } else {
                try {
                    currentReceiver.onPauseAuthentication();
                } catch (RemoteException e) {
                    Log.e("AuthController", "RemoteException when sending onPauseAuthentication", e);
                }
            }
            authContainerView.hideSideFpTipView();
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onResumeAuthentication() throws NumberFormatException {
            AuthContainerView authContainerView = this.this$0;
            IBiometricSysuiReceiver currentReceiver = authContainerView.mConfig.mCallback.getCurrentReceiver(authContainerView.getRequestId());
            if (currentReceiver == null) {
                Log.e("AuthController", "onResumeAuthentication: Receiver is null");
            } else {
                try {
                    currentReceiver.onResumeAuthentication();
                } catch (RemoteException e) {
                    Log.e("AuthController", "RemoteException when sending onResumeAuthentication", e);
                }
            }
            authContainerView.startSideTipAnim(authContainerView.mRotation);
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onStartDelayedFingerprintSensor() {
            AuthContainerView authContainerView = this.this$0;
            IBiometricSysuiReceiver currentReceiver = authContainerView.mConfig.mCallback.getCurrentReceiver(authContainerView.getRequestId());
            if (currentReceiver == null) {
                Log.e("AuthController", "onStartUdfpsNow: Receiver is null");
                return;
            }
            try {
                currentReceiver.onStartFingerprintNow();
            } catch (RemoteException e) {
                Log.e("AuthController", "RemoteException when sending onStartFingerprintNow", e);
            }
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onUseDeviceCredential() {
            AuthContainerView authContainerView = this.this$0;
            IBiometricSysuiReceiver currentReceiver = authContainerView.mConfig.mCallback.getCurrentReceiver(authContainerView.getRequestId());
            if (currentReceiver == null) {
                Log.w("AuthController", "Skip onDeviceCredentialPressed");
            } else {
                try {
                    currentReceiver.onDeviceCredentialPressed();
                } catch (RemoteException e) {
                    Log.e("AuthController", "RemoteException when handling credential button", e);
                }
            }
            authContainerView.setViewVisible(authContainerView.mPanelView);
            OplusSubAuthContainerViewEx oplusSubAuthContainerView = authContainerView.getOplusSubAuthContainerView();
            View view = authContainerView.mCredentialView;
            LockPatternUtils lockPatternUtils = authContainerView.mLockPatternUtils;
            int i = authContainerView.mEffectiveUserId;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$1 = this;
            VarHandle.storeStoreFence();
            if (oplusSubAuthContainerView.actionUseDeviceCredential(null, view, lockPatternUtils, i, anonymousClass1)) {
                return;
            }
            Handler handler = authContainerView.mHandler;
            AuthContainerView$$ExternalSyntheticLambda0 authContainerView$$ExternalSyntheticLambda0 = new AuthContainerView$$ExternalSyntheticLambda0(6);
            authContainerView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            authContainerView.mConfig.getClass();
            handler.postDelayed(authContainerView$$ExternalSyntheticLambda0, 300L);
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onUserCanceled() {
            AuthContainerView authContainerView = this.this$0;
            authContainerView.sendEarlyUserCanceled();
            authContainerView.animateAway(3, true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Config {
        public AuthController mCallback;
        public Context mContext;
        public String mOpPackageName;
        public long mOperationId;
        public PromptInfo mPromptInfo;
        public long mRequestId;
        public boolean mRequireConfirmation;
        public int[] mSensorIds;
        public boolean mSkipIntro;
        public int mUserId;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LayoutParams {
        public int mMediumHeight;
        public int mMediumWidth;
    }

    public AuthContainerView(Config config, CoroutineScope coroutineScope, List list, List list2, WakefulnessLifecycle wakefulnessLifecycle, UserManager userManager, LockPatternUtils lockPatternUtils, InteractionJankMonitor interactionJankMonitor, Provider provider, PromptViewModel promptViewModel, CredentialViewModel.Factory factory, VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, AuthDialogPanelInteractionDetector authDialogPanelInteractionDetector, PromptFallbackViewModel.Factory factory2) throws Resources.NotFoundException, NumberFormatException {
        int i;
        super(config.mContext);
        this.mBackgroundDimAcount = 0.2f;
        this.mWindowToken = new Binder();
        this.mContainerState = 0;
        this.mFailedModalities = new HashSet();
        AuthContainerView$$ExternalSyntheticLambda3 authContainerView$$ExternalSyntheticLambda3 = new AuthContainerView$$ExternalSyntheticLambda3();
        authContainerView$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBackCallback = authContainerView$$ExternalSyntheticLambda3;
        this.mSpringAnim = null;
        this.mRotation = -1;
        this.mListenersRegistered = false;
        this.mFoldingIndicatorLength = 0;
        this.mRotationWatcher = new IRotationWatcher.Stub() { // from class: com.android.systemui.biometrics.AuthContainerView.1

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.biometrics.AuthContainerView$1$1, reason: invalid class name and collision with other inner class name */
            public final class RunnableC00821 implements Runnable {
                public /* synthetic */ AnonymousClass1 this$1;
                public /* synthetic */ int val$rotation;

                @Override // java.lang.Runnable
                public final void run() throws NumberFormatException {
                    AuthContainerView authContainerView = AuthContainerView.this;
                    int i = this.val$rotation;
                    int i2 = AuthContainerView.$r8$clinit;
                    authContainerView.startSideTipAnim(i);
                }
            }

            public void onRotationChanged(int i2) {
                if (AuthContainerView.this.mRotation != i2) {
                    Log.i("AuthContainerView", "onRotationChanged " + i2);
                    AuthContainerView.this.mRotation = i2;
                    Handler mainHandler = SystemUIThreadUtil.getMainHandler();
                    RunnableC00821 runnableC00821 = new RunnableC00821();
                    runnableC00821.this$1 = this;
                    runnableC00821.val$rotation = i2;
                    VarHandle.storeStoreFence();
                    mainHandler.post(runnableC00821);
                }
            }
        };
        JankUtils.gfxSceneEnd(((LinearLayout) this).mContext, 30, 31, 32);
        this.mConfig = config;
        this.mLockPatternUtils = lockPatternUtils;
        int credentialOwnerProfile = userManager.getCredentialOwnerProfile(config.mUserId);
        this.mEffectiveUserId = credentialOwnerProfile;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mSystemWindowManager = (WindowManager) getContext().getSystemService(WindowManager.class);
        this.mWindowManager = WindowManagerUtils.getWindowManager(getContext());
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mPanelInteractionDetector = authDialogPanelInteractionDetector;
        this.mApplicationCoroutineScope = coroutineScope;
        this.mPromptViewModel = promptViewModel;
        this.mFallbackViewModelFactory = factory2;
        this.mTranslationY = getResources().getDimension(R.dimen.biometric_dialog_animation_translation_offset);
        this.mLinearOutSlowIn = Interpolators.LINEAR_OUT_SLOW_IN;
        BiometricCallback biometricCallback = new BiometricCallback();
        biometricCallback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBiometricCallback = biometricCallback;
        this.mMSDLPlayer = mSDLPlayer;
        FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternalFindFirstSensorProperties = Utils.findFirstSensorProperties(list, config.mSensorIds);
        FingerprintSensorInfo fingerprintSensorInfo = fingerprintSensorPropertiesInternalFindFirstSensorProperties != null ? FingerprintSensorInfoKt.toFingerprintSensorInfo(fingerprintSensorPropertiesInternalFindFirstSensorProperties) : null;
        FaceSensorPropertiesInternal faceSensorPropertiesInternalFindFirstSensorProperties = Utils.findFirstSensorProperties(list2, config.mSensorIds);
        FaceSensorInfo faceSensorInfo = faceSensorPropertiesInternalFindFirstSensorProperties != null ? FaceSensorInfoKt.toFaceSensorInfo(faceSensorPropertiesInternalFindFirstSensorProperties) : null;
        this.mFpProps = list;
        this.mFaceProps = list2;
        BiometricModalities biometricModalities = new BiometricModalities(fingerprintSensorInfo, faceSensorInfo);
        boolean z = ((LinearLayout) this).mContext.getResources().getConfiguration().orientation == 2;
        this.mPromptSelectorInteractorProvider = provider;
        ((PromptSelectorInteractor) provider.get()).setPrompt(config.mPromptInfo, config.mUserId, getRequestId(), biometricModalities, config.mOperationId, config.mOpPackageName, false, z, !config.mSkipIntro);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(((LinearLayout) this).mContext);
        this.mBackgroundDimAcount = 0.6f;
        OplusBiometricViewCreateFactoryEx oplusBiometricViewCreateFactory = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricViewCreateFactory();
        this.mOplusBiometricViewCreateFactory = oplusBiometricViewCreateFactory;
        ConstraintLayout constraintLayoutCreateAuthContainerView = oplusBiometricViewCreateFactory.createAuthContainerView(layoutInflaterFrom, this);
        this.mLayout = constraintLayoutCreateAuthContainerView;
        if (Utils.isBiometricAllowed(config.mPromptInfo) || ((PromptKind) promptViewModel.getPromptKind().getValue()).isBiometric()) {
            this.mSideFpTip = (LinearLayout) constraintLayoutCreateAuthContainerView.findViewById(R.id.side_fp_tip);
            Log.i("AuthContainerView", "AuthContainerView isBiometricAllowed ");
            int rotation = ((WindowManager) ((LinearLayout) this).mContext.getSystemService("window")).getDefaultDisplay().getRotation();
            this.mRotation = rotation;
            FeatureOption.INSTANCE.getClass();
            startSideTipAnim(FeatureOption.isLargeScreenFolding() ? rotation : 0);
        }
        if (!getOplusSubAuthContainerView().isShowInSub()) {
            constraintLayoutCreateAuthContainerView.findViewById(R.id.auth_screen).setVisibility(8);
        } else if (((PromptKind) promptViewModel.getPromptKind().getValue()).isBiometric() || ((PromptKind) promptViewModel.getPromptKind().getValue()).isCredential()) {
            this.mLayout = oplusBiometricViewCreateFactory.createSubBiometricAuthContainerView(layoutInflaterFrom, this);
        } else {
            this.mLayout = oplusBiometricViewCreateFactory.createSubAuthContainerView(layoutInflaterFrom, this);
        }
        addView(this.mLayout);
        ImageView imageView = (ImageView) this.mLayout.findViewById(R.id.background);
        this.mBackgroundView = imageView;
        View viewFindViewById = this.mLayout.findViewById(R.id.panel);
        this.mPanelView = viewFindViewById;
        Context context = ((LinearLayout) this).mContext;
        AuthPanelController authPanelController = new AuthPanelController();
        authPanelController.mPosition = 1;
        authPanelController.mContext = context;
        authPanelController.mPanelView = viewFindViewById;
        authPanelController.mCornerRadius = context.getResources().getDimension(R.dimen.biometric_dialog_corner_size);
        authPanelController.mMargin = (int) context.getResources().getDimension(R.dimen.biometric_dialog_border_padding);
        viewFindViewById.setOutlineProvider(authPanelController);
        viewFindViewById.setClipToOutline(true);
        VarHandle.storeStoreFence();
        this.mPanelController = authPanelController;
        if (getOplusSubAuthContainerView().isShowInSub()) {
            getOplusSubAuthContainerView().onCreate(viewFindViewById, imageView, this.mLayout, lockPatternUtils, credentialOwnerProfile);
            i = credentialOwnerProfile;
        } else {
            i = credentialOwnerProfile;
        }
        this.mInteractionJankMonitor = interactionJankMonitor;
        this.mCredentialViewModelFactory = factory;
        OplusDarkModeUtil.isNightMode(((LinearLayout) this).mContext);
        if (((PromptKind) promptViewModel.getPromptKind().getValue()).isBiometric()) {
            addBiometricView(promptViewModel, vibratorHelper, Utils.getCredentialType(lockPatternUtils, i) instanceof PromptKind.Pattern, Utils.getCredentialType(lockPatternUtils, i) instanceof PromptKind.Password);
        } else if (((PromptKind) promptViewModel.getPromptKind().getValue()).isCredential()) {
            addBiometricView(promptViewModel, vibratorHelper, Utils.getCredentialType(lockPatternUtils, i) instanceof PromptKind.Pattern, Utils.getCredentialType(lockPatternUtils, i) instanceof PromptKind.Password);
            addCredentialView();
        } else {
            ((PromptSelectorInteractorImpl) ((PromptSelectorInteractor) provider.get())).resetPrompt(getRequestId());
        }
        AuthContainerView$$ExternalSyntheticLambda4 authContainerView$$ExternalSyntheticLambda4 = new AuthContainerView$$ExternalSyntheticLambda4();
        authContainerView$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        setOnKeyListener(authContainerView$$ExternalSyntheticLambda4);
        setImportantForAccessibility(2);
        requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public OplusSubAuthContainerViewEx getOplusSubAuthContainerView() {
        if (this.mOplusSubAuthContainerView == null) {
            this.mOplusSubAuthContainerView = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).creatOplusSubAuthContainerView();
        }
        return this.mOplusSubAuthContainerView;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int getPosition() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.AuthContainerView.getPosition():int");
    }

    public static int mmToPx(int i, String str, String str2) throws NumberFormatException {
        try {
            float f = Float.parseFloat(str);
            float f2 = Float.parseFloat(str2);
            if (f2 != 0.0f && i > 0) {
                return Math.round((f * i) / f2);
            }
            Log.w("AuthContainerView", "Invalid parameters: total=" + f2 + ", totalPx=" + i);
            return 0;
        } catch (Exception e) {
            Log.w("AuthContainerView", "Invalid number format in mmToPx: " + e.getMessage());
            return 0;
        }
    }

    private void setScrollViewHeight(COUIMaxHeightScrollView cOUIMaxHeightScrollView) throws Resources.NotFoundException {
        if (cOUIMaxHeightScrollView == null) {
            return;
        }
        int i = (int) (this.mSystemWindowManager.getMaximumWindowMetrics().getBounds().bottom / (((LinearLayout) this).mContext.getResources().getDisplayMetrics().densityDpi / 160.0f));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cOUIMaxHeightScrollView.getLayoutParams();
        int dimensionPixelSize = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.pattern_biometric_dialog_title_marginTop_large);
        int dimensionPixelSize2 = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.pattern_biometric_dialog_scrollView_maxHeight_large);
        if (i < 720) {
            dimensionPixelSize = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.pattern_biometric_dialog_title_marginTop_small);
            dimensionPixelSize2 = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.pattern_biometric_dialog_scrollView_MaxHeight_SMALL);
        } else if (720 < i && i < 900) {
            dimensionPixelSize = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.pattern_biometric_dialog_title_marginTop_medium);
        }
        cOUIMaxHeightScrollView.setMaxHeight(dimensionPixelSize2);
        marginLayoutParams.setMargins(0, dimensionPixelSize, 0, 0);
        cOUIMaxHeightScrollView.setLayoutParams(marginLayoutParams);
    }

    public final void addBiometricView(PromptViewModel promptViewModel, VibratorHelper vibratorHelper, boolean z, boolean z2) {
        ViewGroup viewGroup = this.mLayout;
        this.mBiometricView = BiometricViewBinder.bind(viewGroup, promptViewModel, getJankListener(viewGroup, "transit", 450L), this.mBackgroundView, this.mBiometricCallback, this.mApplicationCoroutineScope, vibratorHelper, this.mMSDLPlayer, getOplusSubAuthContainerView().isShowInSub(), z, z2, this.mOplusBiometricViewCreateFactory, this.mFallbackViewModelFactory);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addCredentialView() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.AuthContainerView.addCredentialView():void");
    }

    public final void animateAway(int i, boolean z) {
        int i2;
        boolean z2;
        hideSideFpTipView();
        if (i == 1000) {
            Log.d("AuthContainerView", "animateAway dismiss isGoTosleep true");
            i2 = 3;
            z2 = true;
        } else {
            i2 = i;
            z2 = false;
        }
        int i3 = this.mContainerState;
        if (i3 == 1) {
            Log.w("AuthContainerView", "startDismiss(): waiting for onDialogAnimatedIn");
            this.mContainerState = 2;
            this.mPendingDismissSendReason = z;
            return;
        }
        if (i3 == 4) {
            Log.w("AuthContainerView", "Already dismissing, sendReason: " + z + " reason: " + i2);
            return;
        }
        this.mContainerState = 4;
        if (isAttachedToWindow() && getRootWindowInsets().isVisible(WindowInsets.Type.ime())) {
            getWindowInsetsController().hide(WindowInsets.Type.ime());
        }
        if (z) {
            this.mPendingCallbackReason = Integer.valueOf(i2);
        } else {
            this.mPendingCallbackReason = null;
        }
        AuthContainerView$$ExternalSyntheticLambda0 authContainerView$$ExternalSyntheticLambda0 = new AuthContainerView$$ExternalSyntheticLambda0(i);
        authContainerView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (!getOplusSubAuthContainerView().subAnimateAway(null, this.mCredentialView, i2, this.mLockPatternUtils, this.mEffectiveUserId, this, authContainerView$$ExternalSyntheticLambda0) || ((PromptKind) this.mPromptViewModel.getPromptKind().getValue()).isBiometric()) {
            this.mConfig.getClass();
            i = z2 ? 50 : 0;
            AuthContainerView$$ExternalSyntheticLambda1 authContainerView$$ExternalSyntheticLambda1 = new AuthContainerView$$ExternalSyntheticLambda1();
            authContainerView$$ExternalSyntheticLambda1.f$0 = this;
            authContainerView$$ExternalSyntheticLambda1.f$1 = i + 150;
            authContainerView$$ExternalSyntheticLambda1.f$2 = z2;
            authContainerView$$ExternalSyntheticLambda1.f$3 = authContainerView$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            postOnAnimation(authContainerView$$ExternalSyntheticLambda1);
        }
    }

    public final void animateToCredentialUI() {
        if (this.mBiometricView == null) {
            Log.e("AuthContainerView", "animateToCredentialUI(): mBiometricView is null");
            return;
        }
        Handler handler = this.mHandler;
        AuthContainerView$$ExternalSyntheticLambda0 authContainerView$$ExternalSyntheticLambda0 = new AuthContainerView$$ExternalSyntheticLambda0(3);
        authContainerView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(authContainerView$$ExternalSyntheticLambda0);
        this.mBiometricView.startTransitionToCredentialUI();
    }

    public final void dismissWithoutCallback() {
        if (this.mContainerState == 1) {
            View view = this.mCredentialView;
            if (view != null && view.isAttachedToWindow()) {
                this.mCredentialView.animate().cancel();
            }
            this.mPanelView.animate().cancel();
            Spaghetti spaghetti = this.mBiometricView;
            if (spaghetti != null) {
                spaghetti.cancelAnimation();
            }
            animate().cancel();
            onDialogAnimatedIn();
        }
        removeWindowIfAttached();
    }

    public String getClassNameIfItIsConfirmDeviceCredentialActivity() {
        return this.mConfig.mPromptInfo.getClassNameIfItIsConfirmDeviceCredentialActivity();
    }

    public final AnonymousClass4 getJankListener(View view, String str, long j) {
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        anonymousClass4.val$v = view;
        anonymousClass4.val$type = str;
        anonymousClass4.val$timeout = j;
        VarHandle.storeStoreFence();
        return anonymousClass4;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006f  */
    @com.android.internal.annotations.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.WindowManager.LayoutParams getLayoutParams(android.os.IBinder r7, java.lang.CharSequence r8, boolean r9) {
        /*
            r6 = this;
            android.view.WindowManager$LayoutParams r0 = new android.view.WindowManager$LayoutParams
            com.android.systemui.subdisplay.OplusSubAuthContainerViewEx r1 = r6.getOplusSubAuthContainerView()
            java.lang.String r2 = r6.getOpPackageName()
            int r3 = r1.getWindowType(r2)
            r4 = 17309698(0x1082002, float:2.500222E-38)
            r5 = -3
            r1 = -1
            r2 = -1
            r0.<init>(r1, r2, r3, r4, r5)
            int r1 = r0.privateFlags
            r2 = 16
            r1 = r1 | r2
            r0.privateFlags = r1
            int r1 = r0.getFitInsetsTypes()
            int r3 = android.view.WindowInsets.Type.ime()
            int r3 = ~r3
            r1 = r1 & r3
            int r3 = android.view.WindowInsets.Type.systemBars()
            int r3 = ~r3
            r1 = r1 & r3
            r0.setFitInsetsTypes(r1)
            r1 = 3
            r0.layoutInDisplayCutoutMode = r1
            r0.softInputMode = r2
            java.lang.String r1 = "BiometricPrompt"
            r0.setTitle(r1)
            if (r9 == 0) goto L3f
            java.lang.String r8 = " "
        L3f:
            r0.accessibilityTitle = r8
            r8 = 5
            r0.softInputMode = r8
            java.lang.String r8 = "ro.build.characteristics"
            java.lang.String r8 = android.os.SystemProperties.get(r8)
            boolean r9 = android.text.TextUtils.isEmpty(r8)
            if (r9 != 0) goto L59
            java.lang.String r9 = "tablet"
            boolean r8 = r8.contains(r9)
            if (r8 != 0) goto L6f
        L59:
            com.oplusos.systemui.common.feature.FeatureOption r8 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r8.getClass()
            boolean r8 = com.oplusos.systemui.common.feature.FeatureOption.isLargeScreenFolding()
            if (r8 == 0) goto L74
            com.oplusos.systemui.navigationbar.devicestate.DeviceStateController r8 = com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.getInstance()
            boolean r8 = r8.isOpenOrHalfOpen()
            if (r8 != 0) goto L6f
            goto L74
        L6f:
            r8 = 14
            r0.screenOrientation = r8
            goto L77
        L74:
            r8 = 1
            r0.screenOrientation = r8
        L77:
            float r6 = r6.mBackgroundDimAcount
            r0.dimAmount = r6
            r0.token = r7
            r6 = 2
            android.view.OplusBaseLayoutParamsAddon.setBackGestureRestriction(r0, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.AuthContainerView.getLayoutParams(android.os.IBinder, java.lang.CharSequence, boolean):android.view.WindowManager$LayoutParams");
    }

    public String getOpPackageName() {
        return this.mConfig.mOpPackageName;
    }

    public long getRequestId() {
        return this.mConfig.mRequestId;
    }

    public PromptViewModel getViewModel() {
        return this.mPromptViewModel;
    }

    public final void hideSideFpTipView() {
        SpringAnimation springAnimation = this.mSpringAnim;
        if (springAnimation != null) {
            springAnimation.cancel();
            this.mSpringAnim = null;
        }
        AnimatorSet animatorSet = this.mAnimatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        LinearLayout linearLayout = this.mSideFpTip;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException {
        ComposeInitializer.INSTANCE.onAttachedToWindow(this);
        super.onAttachedToWindow();
        Log.i("AuthContainerView", "onAttachedToWindow mContainerState: " + this.mContainerState);
        int i = 5;
        if (this.mContainerState == 5) {
            this.mWindowManager.removeView(this);
            return;
        }
        WindowInsetsController windowInsetsController = getWindowInsetsController();
        if (windowInsetsController != null && (getResources().getConfiguration().uiMode & 48) != 32) {
            windowInsetsController.setSystemBarsAppearance(16, 16);
        }
        int i2 = 4;
        if (this.mContainerState == 4) {
            return;
        }
        int i3 = 1;
        this.mOplusBiometricViewCreateFactory.adjustUxFlag(((LinearLayout) this).mContext, true);
        this.mWakefulnessLifecycle.mObservers.add(this);
        AuthDialogPanelInteractionDetector authDialogPanelInteractionDetector = this.mPanelInteractionDetector;
        AuthContainerView$$ExternalSyntheticLambda0 authContainerView$$ExternalSyntheticLambda0 = new AuthContainerView$$ExternalSyntheticLambda0(2);
        authContainerView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        authDialogPanelInteractionDetector.enable(authContainerView$$ExternalSyntheticLambda0);
        if (Utils.isBiometricAllowed(this.mConfig.mPromptInfo)) {
            Log.d("AuthContainerView", "Biometric allowed but no credential view added");
        } else if (!((PromptKind) this.mPromptViewModel.getPromptKind().getValue()).isBiometric()) {
            if (!((PromptKind) this.mPromptViewModel.getPromptKind().getValue()).isCredential()) {
                PipTransitionState$$ExternalSyntheticBUOutline0.m(this.mConfig.mPromptInfo.getAuthenticators(), "Unknown configuration: ");
                return;
            }
            addCredentialView();
        }
        if (this.mConfig.mSkipIntro) {
            this.mContainerState = 3;
        } else {
            this.mContainerState = 1;
            if (getOplusSubAuthContainerView().isShowInSub()) {
                OplusSubAuthContainerViewEx oplusSubAuthContainerView = getOplusSubAuthContainerView();
                View view = this.mCredentialView;
                LockPatternUtils lockPatternUtils = this.mLockPatternUtils;
                int i4 = this.mEffectiveUserId;
                AuthContainerView$$ExternalSyntheticLambda0 authContainerView$$ExternalSyntheticLambda02 = new AuthContainerView$$ExternalSyntheticLambda0(i2);
                authContainerView$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                if (!oplusSubAuthContainerView.startSubEnterAnimation(null, view, lockPatternUtils, i4, authContainerView$$ExternalSyntheticLambda02) || ((PromptKind) this.mPromptViewModel.getPromptKind().getValue()).isBiometric()) {
                    setAlpha(0.0f);
                    this.mConfig.getClass();
                    AuthContainerView$$ExternalSyntheticLambda0 authContainerView$$ExternalSyntheticLambda03 = new AuthContainerView$$ExternalSyntheticLambda0(i);
                    authContainerView$$ExternalSyntheticLambda03.f$0 = this;
                    VarHandle.storeStoreFence();
                    postOnAnimation(authContainerView$$ExternalSyntheticLambda03);
                }
            } else {
                setY(this.mTranslationY);
                setAlpha(0.0f);
                this.mConfig.getClass();
                AuthContainerView$$ExternalSyntheticLambda0 authContainerView$$ExternalSyntheticLambda04 = new AuthContainerView$$ExternalSyntheticLambda0(i3);
                authContainerView$$ExternalSyntheticLambda04.f$0 = this;
                VarHandle.storeStoreFence();
                postOnAnimation(authContainerView$$ExternalSyntheticLambda04);
            }
        }
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = findOnBackInvokedDispatcher();
        if (onBackInvokedDispatcherFindOnBackInvokedDispatcher != null) {
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, this.mBackCallback);
        }
        getOplusSubAuthContainerView().onAttachedToWindow(this);
    }

    public final void onAuthenticationFailed(int i, String str) {
        if (this.mBiometricView == null) {
            Log.e("AuthContainerView", "onAuthenticationFailed(): mBiometricView is null");
        } else {
            this.mFailedModalities.add(Integer.valueOf(i));
            this.mBiometricView.onAuthenticationFailed(i, str);
        }
    }

    @VisibleForTesting
    public void onBackInvoked() {
        sendEarlyUserCanceled();
        animateAway(3, true);
    }

    public final void onCredentialAborted() {
        sendEarlyUserCanceled();
        animateAway(3, true);
    }

    @Override // com.android.systemui.biometrics.ui.CredentialView.Host
    public final void onCredentialAttemptsRemaining(int i, String str) {
        if (i == 1) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(((LinearLayout) this).mContext).setTitle(R.string.biometric_dialog_last_attempt_before_wipe_dialog_title).setMessage(str).setPositiveButton(android.R.string.ok, (DialogInterface.OnClickListener) null).create();
            alertDialogCreate.getWindow().setType(2009);
            alertDialogCreate.show();
        } else if (i <= 0) {
            AlertDialog.Builder positiveButton = new AlertDialog.Builder(((LinearLayout) this).mContext).setMessage(str).setPositiveButton(R.string.failed_attempts_now_wiping_dialog_dismiss, (DialogInterface.OnClickListener) null);
            AuthContainerView$$ExternalSyntheticLambda5 authContainerView$$ExternalSyntheticLambda5 = new AuthContainerView$$ExternalSyntheticLambda5();
            authContainerView$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            AlertDialog alertDialogCreate2 = positiveButton.setOnDismissListener(authContainerView$$ExternalSyntheticLambda5).create();
            alertDialogCreate2.getWindow().setType(2009);
            alertDialogCreate2.show();
        }
    }

    @Override // com.android.systemui.biometrics.ui.CredentialView.Host
    public final void onCredentialMatched(byte[] bArr, boolean z) {
        this.mCredentialAttestation = bArr;
        if (z) {
            animateAway(7, true);
            return;
        }
        ((PromptSelectorInteractorImpl) ((PromptSelectorInteractor) this.mPromptSelectorInteractorProvider.get())).onSwitchToAuth();
        IBiometricSysuiReceiver currentReceiver = this.mConfig.mCallback.getCurrentReceiver(getRequestId());
        if (currentReceiver == null) {
            Log.e("AuthController", "onResumeAuthentication: Receiver is null");
            return;
        }
        try {
            currentReceiver.onResumeAuthentication();
        } catch (RemoteException e) {
            Log.e("AuthController", "RemoteException when sending onResumeAuthentication", e);
        }
    }

    public final void onCredentialViewOrientationChanged(Configuration configuration) {
        PromptViewModel promptViewModel;
        if (configuration == null || this.mPanelController == null || (promptViewModel = this.mPromptViewModel) == null || !((PromptKind) promptViewModel.getPromptKind().getValue()).isCredential()) {
            return;
        }
        AuthPanelController authPanelController = this.mPanelController;
        int iWidth = configuration.windowConfiguration.getBounds().width();
        int iHeight = configuration.windowConfiguration.getBounds().height();
        authPanelController.mContainerWidth = iWidth;
        authPanelController.mContainerHeight = iHeight;
        this.mPanelController.setUseFullScreen(true);
        AuthPanelController authPanelController2 = this.mPanelController;
        authPanelController2.updateForContentDimensions(authPanelController2.getContainerWidth(), this.mPanelController.getContainerHeight(), 0);
        WindowMetrics maximumWindowMetrics = this.mWindowManager.getMaximumWindowMetrics();
        this.mCredentialView.setLayoutParams(maximumWindowMetrics != null ? new FrameLayout.LayoutParams(maximumWindowMetrics.getBounds().right, maximumWindowMetrics.getBounds().bottom) : new FrameLayout.LayoutParams(-1, -1));
        if (getOplusSubAuthContainerView().isShowInSub()) {
            return;
        }
        setScrollViewHeight((COUIMaxHeightScrollView) this.mCredentialView.findViewById(R.id.scrollView));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.mPanelInteractionDetector.disable();
        if (findOnBackInvokedDispatcher() != null) {
            findOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.mBackCallback);
        }
        if (this.mListenersRegistered) {
            this.mListenersRegistered = false;
            try {
                WindowManagerGlobal.getWindowManagerService().removeRotationWatcher(this.mRotationWatcher);
            } catch (RemoteException unused) {
                KgdLogUtil.w("AuthContainerView", "unregisterListeners RemoteException");
            }
        }
        super.onDetachedFromWindow();
        ComposeInitializer.INSTANCE.onDetachedFromWindow(this);
        this.mWakefulnessLifecycle.removeObserver(this);
        this.mOplusBiometricViewCreateFactory.adjustUxFlag(((LinearLayout) this).mContext, false);
    }

    public final void onDialogAnimatedIn() {
        int i = this.mContainerState;
        if (i == 2) {
            Log.d("AuthContainerView", "onDialogAnimatedIn(): mPendingDismissDialog=true, dismissing now");
            animateAway(3, this.mPendingDismissSendReason);
            return;
        }
        if (i == 4 || i == 5) {
            Fragment$5$$ExternalSyntheticOutline0.m(this.mContainerState, "AuthContainerView", new StringBuilder("onDialogAnimatedIn(): ignore, already animating out or gone - state: "));
            return;
        }
        this.mContainerState = 3;
        Spaghetti spaghetti = this.mBiometricView;
        if (spaghetti != null) {
            boolean z = !(spaghetti.isCoex() && !this.mConfig.mRequireConfirmation && this.mBiometricView.isFingerprintPending());
            IBiometricSysuiReceiver currentReceiver = this.mConfig.mCallback.getCurrentReceiver(getRequestId());
            if (currentReceiver == null) {
                Log.w("AuthController", "Skip onDialogAnimatedIn");
            } else {
                try {
                    currentReceiver.onDialogAnimatedIn(z);
                } catch (RemoteException e) {
                    Log.e("AuthController", "RemoteException when sending onDialogAnimatedIn", e);
                }
            }
            this.mBiometricView.onDialogAnimatedIn(z);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        AuthPanelController authPanelController = this.mPanelController;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        authPanelController.mContainerWidth = measuredWidth;
        authPanelController.mContainerHeight = measuredHeight;
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        animateAway(1000, true);
    }

    public final void removeWindowIfAttached() {
        Log.d("AuthContainerView", "pendingCallback: " + this.mPendingCallbackReason);
        Integer num = this.mPendingCallbackReason;
        if (num != null) {
            this.mConfig.mCallback.onDismissed(getRequestId(), num.intValue(), this.mCredentialAttestation);
            this.mPendingCallbackReason = null;
        }
        if (this.mContainerState == 5) {
            return;
        }
        this.mContainerState = 5;
        if (isAttachedToWindow()) {
            this.mWindowManager.removeViewImmediate(this);
        }
    }

    public final void sendEarlyUserCanceled() {
        IBiometricSysuiReceiver currentReceiver = this.mConfig.mCallback.getCurrentReceiver(getRequestId());
        if (currentReceiver == null) {
            Log.w("AuthController", "Skip onSystemEvent");
            return;
        }
        try {
            currentReceiver.onSystemEvent(1);
        } catch (RemoteException e) {
            Log.e("AuthController", "RemoteException when sending system event", e);
        }
    }

    public final void setViewVisible(View view) {
        if (!getOplusSubAuthContainerView().isShowInSub() || view == null) {
            return;
        }
        view.setVisibility(8);
    }

    public final void show(WindowManager windowManager) {
        getOplusSubAuthContainerView().createSubWindowManager(windowManager, getOpPackageName()).addView(this, getLayoutParams(this.mWindowToken, this.mConfig.mPromptInfo.getTitle(), ((PromptKind) this.mPromptViewModel.getPromptKind().getValue()).isCredential()));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0212  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startSideTipAnim(int r21) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.AuthContainerView.startSideTipAnim(int):void");
    }
}
