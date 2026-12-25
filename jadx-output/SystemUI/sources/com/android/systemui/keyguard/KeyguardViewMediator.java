package com.android.systemui.keyguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.AlarmManager;
import android.app.BroadcastOptions;
import android.app.IActivityTaskManager;
import android.app.StatusBarManager;
import android.app.trust.TrustManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.hardware.biometrics.BiometricSourceType;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.media.SoundPool;
import android.os.Binder;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Debug;
import android.os.Handler;
import android.os.IBinder;
import android.os.IRemoteCallback;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.os.Trace;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.DeviceConfig;
import android.provider.Settings;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.util.ArrayMap;
import android.util.EventLog;
import android.util.Log;
import android.util.Slog;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.window.IRemoteTransition;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.RemoteTransitionStub;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerTransaction;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.internal.annotations.GuardedBy;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.policy.IKeyguardDismissCallback;
import com.android.internal.policy.IKeyguardStateCallback;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardDisplayManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticLambda5;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.KeyguardViewController;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.ViewMediatorCallback;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.DejankUtils;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.ui.viewmodel.CommunalTransitionViewModel;
import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import com.android.systemui.display.flags.DisplayComponentRepositoryFlag;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.dreams.ui.viewmodel.DreamViewModel;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.SystemPropertiesHelper;
import com.android.systemui.keyguard.anim.IOplusKeyguardAppearAnimController;
import com.android.systemui.keyguard.anim.transition.OplusKgdRemoteAnimationRunner;
import com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController;
import com.android.systemui.keyguard.anim.transition.OplusRemoteAnimationFinishedCallbackWrapper;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionBootInteractor;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.helper.NotificationCommHelper;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.ScreenOffAnimationController;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.UserSwitcherController;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.Assert;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.util.JankUtils;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.settings.SystemSettings;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.systemui.wallpapers.data.repository.WallpaperRepository;
import com.android.wm.shell.keyguard.KeyguardTransitions;
import com.android.wm.shell.shared.CounterRotator;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.android.wm.shell.shared.compat.SurfaceTransition;
import com.oplus.dispatch.DispatchQueue;
import com.oplus.dispatch.OCDHandler;
import com.oplus.dispatch.QueueAttr;
import com.oplus.dispatch.QueueManager;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.systemui.keyguard.KeyguardAffordanceHelper;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardViewMediator implements CoreStartable, StatusBarStateController.StateListener {
    public static final Intent USER_PRESENT_INTENT = new Intent("android.intent.action.USER_PRESENT").addFlags(606076928);
    public static final Bundle USER_PRESENT_INTENT_OPTIONS = BroadcastOptions.makeBasic().setDeferralPolicy(2).setDeliveryGroupPolicy(1).toBundle();
    public static volatile boolean mPasswordVerifiedMatched = false;
    public final IActivityTaskManager mActivityTaskManagerService;
    public final Lazy mActivityTransitionAnimator;
    public AlarmManager mAlarmManager;
    public boolean mAnimatingScreenOff;
    public boolean mAodShowing;
    public final IRemoteAnimationRunner.Stub mAppearAnimationRunner;
    public final CoroutineScope mApplicationScope;
    public AudioManager mAudioManager;
    public boolean mBootCompleted;
    public boolean mBootSendUserPresent;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final AnonymousClass12 mBroadcastReceiver;
    public CentralSurfacesImpl mCentralSurfaces;
    public final Lazy mCommunalSceneInteractor;
    public final Lazy mCommunalSettingsInteractor;
    public final Lazy mCommunalTransitionViewModel;
    public final Context mContext;
    public CharSequence mCustomMessage;
    public final AnonymousClass12 mDelayedLockBroadcastReceiver;
    public int mDelayedProfileShowingSequence;
    public int mDelayedShowingSequence;
    public volatile boolean mDeviceInteractive;
    public final DismissCallbackRegistry mDismissCallbackRegistry;
    public final DozeParameters mDozeParameters;
    public boolean mDozing;
    public final int mDreamOpenAnimationDuration;
    public boolean mDreamOverlayShowing;
    public final DreamOverlayStateController.Callback mDreamOverlayStateCallback;
    public final DreamOverlayStateController mDreamOverlayStateController;
    public final Lazy mDreamViewModel;
    public final IRemoteAnimationRunner.Stub mExitAnimationRunner;
    public final IRemoteTransition mExitTransition;
    public final FalsingCollector mFalsingCollector;
    public volatile boolean mGoingToSleep;
    public final AnonymousClass14 mHandler;
    public boolean mHasPlayUnLockSound;
    public Animation mHideAnimation;
    public boolean mHiding;
    public boolean mInGestureNavigationMode;
    public boolean mInputRestricted;
    public final InteractionJankMonitor mInteractionJankMonitor;
    public boolean mIsKeyguardStateRelevantToDream;
    public boolean mIsOccludingWithTranslucentTask;
    public final JavaAdapter mJavaAdapter;
    public final KeyguardDisplayManager mKeyguardDisplayManager;
    public SurfaceTransition mKeyguardExitTransition;
    public final AnonymousClass15 mKeyguardGoingAwayRunnable;
    public final KeyguardInteractor mKeyguardInteractor;
    public final KeyguardStateController mKeyguardStateController;
    public final AnonymousClass11 mKeyguardStateControllerCallback;
    public final KeyguardTransitions mKeyguardTransitions;
    public final Lazy mKeyguardUnlockAnimationControllerLazy;
    public final Lazy mKeyguardViewControllerLazy;
    public IRemoteAnimationFinishedCallback mLastFinishedCallback;
    public boolean mLockLater;
    public final LockPatternUtils mLockPatternUtils;
    public int mLockSoundId;
    public int mLockSoundStreamId;
    public float mLockSoundVolume;
    public SoundPool mLockSounds;
    public boolean mNeeedSendUserPresentInChildrenOrStudyCenterMode;
    public final Lazy mNotificationShadeDepthController;
    public final Lazy mNotificationShadeWindowControllerLazy;
    final ActivityTransitionAnimator.Controller mOccludeAnimationController;
    public final IRemoteAnimationRunner mOccludeAnimationRunner;
    public final IRemoteAnimationRunner mOccludeByDreamAnimationRunner;
    public OplusKeyguardBottomAreaController.C20372 mOccludeOneTimeFinishedCallback;
    public final IRemoteTransition mOccludeTransition;
    public RemoteAnimationTarget mOccludingRemoteAnimationTarget;
    public final AnonymousClass1 mOnPropertiesChangedListener;
    public final IOplusKeyguardAppearAnimController mOplusKeyguardAppearAnimController;
    public final OplusKeyguardViewMediatorEx mOplusKeyguardViewMediator;
    public final boolean mOrderUnlockAndWake;
    public final PowerManager mPM;
    public boolean mPendingLock;
    public boolean mPendingReset;
    public final float mPowerButtonY;
    public final ProcessWrapper mProcessWrapper;
    public RemoteAnimationTarget mRemoteAnimationTarget;
    public final ScreenOffAnimationController mScreenOffAnimationController;
    public final Lazy mScrimControllerLazy;
    public final SelectedUserInteractor mSelectedUserInteractor;
    public final SessionTracker mSessionTracker;
    public KeyguardViewMediator$$ExternalSyntheticLambda24 mSetDelayedKeyguardAlarmRunnable;
    public KeyguardViewMediator$$ExternalSyntheticLambda14 mSetDelayedProfileLockAlarmsRunnable;
    public final Lazy mShadeController;
    public boolean mShowCommunalWhenUnoccluding;
    public boolean mShowHomeOverLockscreen;
    public final PowerManager.WakeLock mShowKeyguardWakeLock;
    public boolean mShowing;
    public boolean mShuttingDown;
    public OCDHandler mSoundPlaybackHandler;
    public ExecutorService mStatusBarDisableExecutor;
    public StatusBarManager mStatusBarManager;
    public final IStatusBarService mStatusBarService;
    public final SysuiStatusBarStateController mStatusBarStateController;
    public boolean mSurfaceBehindRemoteAnimationRunning;
    public SurfaceTransition.Params mSurfaceBehindRemoteParams;
    public final SystemClock mSystemClock;
    public final SystemPropertiesHelper mSystemPropertiesHelper;
    public boolean mSystemReady;
    public final SystemSettings mSystemSettings;
    public final KeyguardTransitionBootInteractor mTransitionBootInteractor;
    public final TrustManager mTrustManager;
    public int mTrustedSoundId;
    public final Executor mUiBgExecutor;
    public final UiEventLogger mUiEventLogger;
    public final Optional mUiLatencyStatsManager;
    public int mUiSoundsStreamType;
    public int mUnlockSoundId;
    public final IRemoteAnimationRunner mUnoccludeAnimationRunner;
    public IRemoteAnimationFinishedCallback mUnoccludeFinishedCallback;
    public KeyguardUpdateMonitorCallback mUpdateCallback;
    public final KeyguardUpdateMonitor mUpdateMonitor;
    public final boolean mUseOcdSoundPlaybackHandler;
    protected UserTracker.Callback mUserChangedCallback;
    public final UserSwitcherController mUserSwitcherController;
    public final UserTracker mUserTracker;
    public final AnonymousClass5 mViewMediatorCallback;
    public final WallpaperRepository mWallpaperRepository;
    public boolean mWallpaperSupportsAmbientMode;
    public final float mWindowCornerRadius;
    public final List mLockNowCallbacks = new ArrayList();
    public final IBinder mStatusBarDisableToken = new Binder();
    public int mGoingAwayRequestedForUserId = -1;
    public boolean mExternallyEnabled = true;
    public boolean mNeedToReshowWhenReenabled = false;
    public boolean mOccluded = false;
    public boolean mOccludeAnimationPlaying = false;
    public boolean mWakeAndUnlocking = false;
    public final SparseIntArray mLastSimStates = new SparseIntArray();
    public final SparseIntArray mLastSimSubIds = new SparseIntArray();
    public final SparseBooleanArray mSimWasLocked = new SparseBooleanArray();
    public final Object mDismissToken = new Object();
    public final String mPhoneState = TelephonyManager.EXTRA_STATE_IDLE;
    public int mLastShowRequest = 0;
    public int mLastHideRequest = 0;
    public boolean mWaitingUntilKeyguardVisible = false;
    public int mKeyguardDonePendingForUser = -10000;
    public boolean mUnlockingAndWakingFromDream = false;
    public boolean mHideAnimationRun = false;
    public boolean mHideAnimationRunning = false;
    public boolean mIsKeyguardExitAnimationCanceled = false;
    public boolean mPreHideFromPasswordVerify = false;
    public boolean mKeyguardGoingAwayClearedOnSleep = false;
    public final ArrayList mKeyguardStateCallbacks = new ArrayList();
    public boolean mPendingPinLock = false;
    public boolean mPowerGestureIntercepted = false;
    public boolean mSurfaceBehindRemoteAnimationRequested = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements DeviceConfig.OnPropertiesChangedListener {
        public /* synthetic */ KeyguardViewMediator this$0;

        public final void onPropertiesChanged(DeviceConfig.Properties properties) {
            if (properties.getKeyset().contains("nav_bar_handle_show_over_lockscreen")) {
                this.this$0.mShowHomeOverLockscreen = properties.getBoolean("nav_bar_handle_show_over_lockscreen", true);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$10, reason: invalid class name */
    class AnonymousClass10 extends IRemoteAnimationRunner.Stub {
        private ActivityTransitionAnimator.Runner mOplusRunner;
        private ValueAnimator mUnoccludeAnimator;
        private final Matrix mUnoccludeMatrix = new Matrix();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$10$1, reason: invalid class name */
        /* loaded from: classes6.dex */
        class AnonymousClass1 extends IRemoteAnimationFinishedCallback.Stub {
            final /* synthetic */ IRemoteAnimationFinishedCallback val$finishedCallback;

            public AnonymousClass1(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
                this.val$finishedCallback = iRemoteAnimationFinishedCallback;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onAnimationFinished$0() {
                KeyguardViewMediator.this.mUpdateMonitor.updateFingerprintListeningState(2);
            }

            public void onAnimationFinished() {
                this.val$finishedCallback.onAnimationFinished();
                KeyguardViewMediator.this.mKeyguardStateController.getEx().notifyKeyguardUnOccludeAnimation(false);
                Executor mainExecutor = KeyguardViewMediator.this.mContext.getMainExecutor();
                KeyguardViewMediator$$ExternalSyntheticLambda17 keyguardViewMediator$$ExternalSyntheticLambda17 = new KeyguardViewMediator$$ExternalSyntheticLambda17(1);
                keyguardViewMediator$$ExternalSyntheticLambda17.f$0 = this;
                VarHandle.storeStoreFence();
                mainExecutor.execute(keyguardViewMediator$$ExternalSyntheticLambda17);
            }
        }

        public AnonymousClass10() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationCancelled$0() {
            ValueAnimator valueAnimator = this.mUnoccludeAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onAnimationCancelled$1() {
            KeyguardViewMediator.this.mKeyguardStateController.getEx().notifyKeyguardUnOccludeAnimation(false);
            KeyguardViewMediator.this.mUpdateMonitor.updateFingerprintListeningState(2);
            if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().needRetryFaceAuth()) {
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().startFaceAuthUnoccludedChangeToFalse();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationStart$2(boolean z) {
            KeyguardViewMediator keyguardViewMediator = KeyguardViewMediator.this;
            keyguardViewMediator.mOplusKeyguardViewMediator.onUnOccludeAnimationStart(z, (KeyguardViewController) keyguardViewMediator.mKeyguardViewControllerLazy.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationStart$3() {
            KeyguardViewMediator.this.mUpdateMonitor.updateFingerprintListeningState(2);
            KeyguardViewMediator.this.mOplusKeyguardViewMediator.onUnOccludeAnimationStartEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ AnimatedSurface[] lambda$onAnimationStart$4(int i) {
            return new AnimatedSurface[i];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationStart$5() {
            KeyguardViewMediator.this.mUpdateMonitor.updateFingerprintListeningState(2);
            KeyguardViewMediator.this.mOplusKeyguardViewMediator.onUnOccludeAnimationStartEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationStart$6() {
            KeyguardViewMediator.this.mOplusKeyguardViewMediator.onUnOccludeAnimationStartEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onAnimationStart$7(SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float fHeight = KeyguardViewMediator.this.mRemoteAnimationTarget.screenSpaceBounds.height();
            SyncRtSurfaceTransactionApplier.SurfaceParams.Builder builderWithAlpha = new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(KeyguardViewMediator.this.mRemoteAnimationTarget.leash).withAlpha(fFloatValue);
            OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = KeyguardViewMediator.this.mOplusKeyguardViewMediator;
            oplusKeyguardViewMediatorEx.getClass();
            if (oplusKeyguardViewMediatorEx instanceof OplusKeyguardViewMediatorExImpl) {
                KeyguardViewMediator.this.mOplusKeyguardViewMediator.onUnOccludeAnimationUpdate(fFloatValue);
            } else {
                this.mUnoccludeMatrix.setTranslate(0.0f, (1.0f - fFloatValue) * fHeight * 0.1f);
            }
            builderWithAlpha.withMatrix(this.mUnoccludeMatrix).withCornerRadius(KeyguardViewMediator.this.mWindowCornerRadius);
            syncRtSurfaceTransactionApplier.scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{builderWithAlpha.build()});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onAnimationStart$8(boolean z, RemoteAnimationTarget[] remoteAnimationTargetArr, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier) {
            ValueAnimator valueAnimator = this.mUnoccludeAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (!z) {
                KeyguardViewMediator keyguardViewMediator = KeyguardViewMediator.this;
                if (!keyguardViewMediator.mShowCommunalWhenUnoccluding) {
                    if (keyguardViewMediator.mUpdateMonitor.mIsDreaming || !keyguardViewMediator.mDeviceInteractive) {
                        if (LogUtil.getNormalDebug()) {
                            KgdLogUtil.d("KeyguardViewMediator", "is  power off now, not run unocclude anim");
                        }
                        try {
                            iRemoteAnimationFinishedCallback.onAnimationFinished();
                            this.mUnoccludeAnimator = null;
                            KeyguardViewMediator.this.mInteractionJankMonitor.end(64);
                        } catch (RemoteException e) {
                            Log.e("KeyguardViewMediator", "Failed to finish transition", e);
                        }
                        KeyguardViewMediator.this.mKeyguardStateController.getEx().notifyKeyguardUnOccludeAnimation(false);
                        KeyguardViewMediator.this.mUpdateMonitor.updateFingerprintListeningState(2);
                        KeyguardViewMediator.this.mOplusKeyguardViewMediator.onUnOccludeAnimationStartEnd();
                        return;
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    this.mUnoccludeAnimator = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.setDuration(250L);
                    this.mUnoccludeAnimator.setInterpolator(Interpolators.TOUCH_RESPONSE);
                    ValueAnimator valueAnimator2 = this.mUnoccludeAnimator;
                    int i = 1;
                    KeyguardViewMediator$$ExternalSyntheticLambda22 keyguardViewMediator$$ExternalSyntheticLambda22 = new KeyguardViewMediator$$ExternalSyntheticLambda22(i);
                    keyguardViewMediator$$ExternalSyntheticLambda22.f$0 = this;
                    keyguardViewMediator$$ExternalSyntheticLambda22.f$1 = syncRtSurfaceTransactionApplier;
                    VarHandle.storeStoreFence();
                    valueAnimator2.addUpdateListener(keyguardViewMediator$$ExternalSyntheticLambda22);
                    this.mUnoccludeAnimator.addListener(new AnonymousClass16(i, this, iRemoteAnimationFinishedCallback));
                    KeyguardViewMediator.this.mOplusKeyguardViewMediator.addAnimJankListener(this.mUnoccludeAnimator, 503, JankUtils.DESC_KEYGUARD_UNOCCLUDE, "Default");
                    this.mUnoccludeAnimator.start();
                    return;
                }
            }
            Log.d("KeyguardViewMediator", "Start unocclude animation for dream.");
            Intent intent = KeyguardViewMediator.USER_PRESENT_INTENT;
            for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
                if (remoteAnimationTarget.mode == 0) {
                    SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                    try {
                        transaction.setAlpha(remoteAnimationTarget.leash, 1.0f);
                        transaction.apply();
                        transaction.close();
                    } catch (Throwable th) {
                        try {
                            transaction.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            }
            if (!z) {
                ((CommunalTransitionViewModel) KeyguardViewMediator.this.mCommunalTransitionViewModel.get()).snapToCommunal();
            }
            KeyguardViewMediator keyguardViewMediator2 = KeyguardViewMediator.this;
            keyguardViewMediator2.mUnoccludeFinishedCallback = iRemoteAnimationFinishedCallback;
            keyguardViewMediator2.mKeyguardStateController.getEx().notifyKeyguardUnOccludeAnimation(false);
            KeyguardViewMediator.this.mUpdateMonitor.updateFingerprintListeningState(2);
            KeyguardViewMediator.this.mOplusKeyguardViewMediator.onUnOccludeAnimationStartEnd();
            KeyguardViewMediator keyguardViewMediator3 = KeyguardViewMediator.this;
            if (keyguardViewMediator3.mIsKeyguardStateRelevantToDream) {
                return;
            }
            keyguardViewMediator3.finishUnoccludeAnimation();
        }

        public void onAnimationCancelled() {
            ActivityTransitionAnimator.Runner runner = this.mOplusRunner;
            if (runner != null) {
                runner.onAnimationCancelled();
            } else {
                Executor mainExecutor = KeyguardViewMediator.this.mContext.getMainExecutor();
                KeyguardViewMediator$10$$ExternalSyntheticLambda1 keyguardViewMediator$10$$ExternalSyntheticLambda1 = new KeyguardViewMediator$10$$ExternalSyntheticLambda1(0);
                keyguardViewMediator$10$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                mainExecutor.execute(keyguardViewMediator$10$$ExternalSyntheticLambda1);
            }
            Executor mainExecutor2 = KeyguardViewMediator.this.mContext.getMainExecutor();
            KeyguardViewMediator$10$$ExternalSyntheticLambda1 keyguardViewMediator$10$$ExternalSyntheticLambda12 = new KeyguardViewMediator$10$$ExternalSyntheticLambda1(1);
            keyguardViewMediator$10$$ExternalSyntheticLambda12.f$0 = this;
            VarHandle.storeStoreFence();
            mainExecutor2.execute(keyguardViewMediator$10$$ExternalSyntheticLambda12);
            Log.d("KeyguardViewMediator", "Unocclude animation cancelled.");
            KeyguardViewMediator.this.mInteractionJankMonitor.cancel(64);
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            Log.d("KeyguardViewMediator", "UnoccludeAnimator#onAnimationStart. Set occluded = false.");
            KeyguardViewMediator keyguardViewMediator = KeyguardViewMediator.this;
            keyguardViewMediator.mInteractionJankMonitor.begin(keyguardViewMediator.createInteractionJankMonitorConf(64, null).setTag("UNOCCLUDE"));
            ((ActivityTransitionAnimator) KeyguardViewMediator.this.mActivityTransitionAnimator.get()).cancelPendingTimeoutsForTakeover("keyguard_occlude_takeover");
            char c = 1;
            KeyguardViewMediator.this.mKeyguardStateController.getEx().notifyKeyguardUnOccludeAnimation(true);
            boolean zIsNotificationPanelExpanded = KeyguardViewMediator.this.mOplusKeyguardViewMediator.isNotificationPanelExpanded();
            int i2 = 2;
            KeyguardViewMediator$$ExternalSyntheticLambda11 keyguardViewMediator$$ExternalSyntheticLambda11 = new KeyguardViewMediator$$ExternalSyntheticLambda11(i2);
            keyguardViewMediator$$ExternalSyntheticLambda11.f$0 = this;
            keyguardViewMediator$$ExternalSyntheticLambda11.f$1 = zIsNotificationPanelExpanded;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThreadAtFront(keyguardViewMediator$$ExternalSyntheticLambda11);
            KeyguardViewMediator.this.setOccluded(false);
            ((DreamViewModel) KeyguardViewMediator.this.mDreamViewModel.get()).startTransitionFromDream();
            if (!KeyguardViewMediator.this.mDeviceInteractive || remoteAnimationTargetArr == null || remoteAnimationTargetArr.length == 0 || remoteAnimationTargetArr[0] == null) {
                Log.d("KeyguardViewMediator", "No apps provided to unocclude runner; skipping animation and unoccluding.");
                iRemoteAnimationFinishedCallback.onAnimationFinished();
                KeyguardViewMediator.this.mKeyguardStateController.getEx().notifyKeyguardUnOccludeAnimation(false);
                Executor mainExecutor = KeyguardViewMediator.this.mContext.getMainExecutor();
                KeyguardViewMediator$10$$ExternalSyntheticLambda1 keyguardViewMediator$10$$ExternalSyntheticLambda1 = new KeyguardViewMediator$10$$ExternalSyntheticLambda1(i2);
                keyguardViewMediator$10$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                mainExecutor.execute(keyguardViewMediator$10$$ExternalSyntheticLambda1);
                return;
            }
            if (!((KeyguardStateControllerImpl) KeyguardViewMediator.this.mKeyguardStateController).mPrimaryBouncerShowing) {
                AnimatedSurface[] animatedSurfaceArr = (AnimatedSurface[]) Arrays.stream(remoteAnimationTargetArr).map(new KeyguardViewMediator$10$$ExternalSyntheticLambda5()).toArray(new KeyguardViewMediator$$ExternalSyntheticLambda5(c == true ? 1 : 0));
                OplusKgdTransitionAnimationController oplusKgdTransitionAnimationController = KeyguardViewMediator.this.mOplusKeyguardViewMediator.getOplusKgdTransitionAnimationController();
                KeyguardViewMediator keyguardViewMediator2 = KeyguardViewMediator.this;
                ActivityTransitionAnimator.Controller oplusUnOccludeTransitionController = oplusKgdTransitionAnimationController.getOplusUnOccludeTransitionController(keyguardViewMediator2.mContext, animatedSurfaceArr, keyguardViewMediator2.mUnoccludeAnimationRunner);
                if (oplusUnOccludeTransitionController != null) {
                    Log.i("KeyguardViewMediator", "getUnoccludeAnimationRunner by controller=" + oplusUnOccludeTransitionController.getClass());
                    this.mOplusRunner = ((ActivityTransitionAnimator) KeyguardViewMediator.this.mActivityTransitionAnimator.get()).createEphemeralRunner(oplusUnOccludeTransitionController);
                    if (!KeyguardViewMediator.this.mOplusKeyguardViewMediator.shouldRegisterFingerprintAtUnoccludeStart()) {
                        this.mOplusRunner.onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, new AnonymousClass1(iRemoteAnimationFinishedCallback));
                        Executor mainExecutor2 = KeyguardViewMediator.this.mContext.getMainExecutor();
                        KeyguardViewMediator$10$$ExternalSyntheticLambda1 keyguardViewMediator$10$$ExternalSyntheticLambda12 = new KeyguardViewMediator$10$$ExternalSyntheticLambda1(4);
                        keyguardViewMediator$10$$ExternalSyntheticLambda12.f$0 = this;
                        VarHandle.storeStoreFence();
                        mainExecutor2.execute(keyguardViewMediator$10$$ExternalSyntheticLambda12);
                        return;
                    }
                    this.mOplusRunner.onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
                    KeyguardViewMediator.this.mKeyguardStateController.getEx().notifyKeyguardUnOccludeAnimation(false);
                    Executor mainExecutor3 = KeyguardViewMediator.this.mContext.getMainExecutor();
                    KeyguardViewMediator$10$$ExternalSyntheticLambda1 keyguardViewMediator$10$$ExternalSyntheticLambda13 = new KeyguardViewMediator$10$$ExternalSyntheticLambda1(3);
                    keyguardViewMediator$10$$ExternalSyntheticLambda13.f$0 = this;
                    VarHandle.storeStoreFence();
                    mainExecutor3.execute(keyguardViewMediator$10$$ExternalSyntheticLambda13);
                    return;
                }
            }
            KeyguardViewMediator keyguardViewMediator3 = KeyguardViewMediator.this;
            RemoteAnimationTarget remoteAnimationTarget = remoteAnimationTargetArr[0];
            keyguardViewMediator3.mRemoteAnimationTarget = remoteAnimationTarget;
            ActivityManager.RunningTaskInfo runningTaskInfo = remoteAnimationTarget.taskInfo;
            boolean z = runningTaskInfo != null && runningTaskInfo.topActivityType == 5;
            SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier = new SyncRtSurfaceTransactionApplier(((KeyguardViewController) keyguardViewMediator3.mKeyguardViewControllerLazy.get()).getViewRootImpl().getView());
            Executor mainExecutor4 = KeyguardViewMediator.this.mContext.getMainExecutor();
            KeyguardViewMediator$10$$ExternalSyntheticLambda9 keyguardViewMediator$10$$ExternalSyntheticLambda9 = new KeyguardViewMediator$10$$ExternalSyntheticLambda9();
            keyguardViewMediator$10$$ExternalSyntheticLambda9.f$0 = this;
            keyguardViewMediator$10$$ExternalSyntheticLambda9.f$1 = z;
            keyguardViewMediator$10$$ExternalSyntheticLambda9.f$2 = remoteAnimationTargetArr2;
            keyguardViewMediator$10$$ExternalSyntheticLambda9.f$3 = iRemoteAnimationFinishedCallback;
            keyguardViewMediator$10$$ExternalSyntheticLambda9.f$4 = syncRtSurfaceTransactionApplier;
            VarHandle.storeStoreFence();
            mainExecutor4.execute(keyguardViewMediator$10$$ExternalSyntheticLambda9);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$11, reason: invalid class name */
    public final class AnonymousClass11 implements KeyguardStateController.Callback {
        public /* synthetic */ KeyguardViewMediator this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onPrimaryBouncerShowingChanged() {
            synchronized (this.this$0) {
                try {
                    KeyguardViewMediator keyguardViewMediator = this.this$0;
                    KeyguardStateController keyguardStateController = keyguardViewMediator.mKeyguardStateController;
                    if (((KeyguardStateControllerImpl) keyguardStateController).mPrimaryBouncerShowing && !((KeyguardStateControllerImpl) keyguardStateController).mKeyguardGoingAway) {
                        keyguardViewMediator.mPendingPinLock = false;
                    }
                    keyguardViewMediator.adjustStatusBarLocked(((KeyguardStateControllerImpl) keyguardStateController).mPrimaryBouncerShowing, false);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$14, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass14 extends Handler {
        public AnonymousClass14(Looper looper) {
            super(looper, null, true);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            KeyguardViewMediator keyguardViewMediator;
            String str = "";
            int i = 1;
            switch (message.what) {
                case 1:
                    str = "SHOW";
                    KeyguardViewMediator keyguardViewMediator2 = KeyguardViewMediator.this;
                    Bundle bundle = (Bundle) message.obj;
                    Trace.beginSection("KeyguardViewMediator#handleShow");
                    try {
                        keyguardViewMediator2.handleShowInner(bundle);
                        break;
                    } finally {
                        Trace.endSection();
                    }
                case 2:
                    str = "HIDE";
                    KeyguardViewMediator.this.handleHide();
                    break;
                case 3:
                    str = "RESET";
                    KeyguardViewMediator.m5941$$Nest$mhandleReset(KeyguardViewMediator.this, message.arg1 != 0);
                    break;
                case 5:
                    str = "NOTIFY_FINISHED_GOING_TO_SLEEP";
                    KeyguardViewMediator.m5940$$Nest$mhandleNotifyFinishedGoingToSleep(KeyguardViewMediator.this);
                    break;
                case 7:
                    str = "KEYGUARD_DONE";
                    Trace.beginSection("KeyguardViewMediator#handleMessage KEYGUARD_DONE");
                    KeyguardViewMediator.this.handleKeyguardDone();
                    Trace.endSection();
                    break;
                case 8:
                    str = "KEYGUARD_DONE_DRAWING";
                    Trace.beginSection("KeyguardViewMediator#handleMessage KEYGUARD_DONE_DRAWING");
                    KeyguardViewMediator.m5939$$Nest$mhandleKeyguardDoneDrawing(KeyguardViewMediator.this);
                    Trace.endSection();
                    break;
                case 9:
                    str = "SET_OCCLUDED";
                    Trace.beginSection("KeyguardViewMediator#handleMessage SET_OCCLUDED");
                    KeyguardViewMediator.m5942$$Nest$mhandleSetOccluded(KeyguardViewMediator.this, message.arg1 != 0);
                    Trace.endSection();
                    break;
                case 10:
                    str = "KEYGUARD_TIMEOUT";
                    synchronized (KeyguardViewMediator.this) {
                        try {
                            Log.i("KeyguardViewMediator", "handle KEYGUARD_TIMEOUT interactive lock: deviceInteractive=" + KeyguardViewMediator.this.mDeviceInteractive + ", goingToSleep=" + KeyguardViewMediator.this.mUpdateMonitor.mGoingToSleep + ", keyguardShowing=" + KeyguardViewMediator.this.mShowing);
                            if (KeyguardViewMediator.this.mDeviceInteractive && !KeyguardViewMediator.this.mUpdateMonitor.mGoingToSleep) {
                                KeyguardViewMediator keyguardViewMediator3 = KeyguardViewMediator.this;
                                if (!keyguardViewMediator3.mShowing) {
                                    keyguardViewMediator3.mOplusKeyguardViewMediator.notifyLauncherForInteractiveKeyguard();
                                }
                            }
                            KeyguardViewMediator.this.doKeyguardLocked((Bundle) message.obj, true);
                        } finally {
                        }
                    }
                    break;
                case 11:
                    str = "DISMISS";
                    DismissMessage dismissMessage = (DismissMessage) message.obj;
                    KeyguardViewMediator keyguardViewMediator4 = KeyguardViewMediator.this;
                    IKeyguardDismissCallback callback = dismissMessage.getCallback();
                    CharSequence message2 = dismissMessage.getMessage();
                    Lazy lazy = keyguardViewMediator4.mKeyguardViewControllerLazy;
                    if (!keyguardViewMediator4.mShowing) {
                        Log.w("KeyguardViewMediator", "Ignoring request to DISMISS because mShowing=false");
                        if (callback != null) {
                            try {
                                callback.onDismissError();
                                break;
                            } catch (RemoteException e) {
                                Log.i("DismissCallbackWrapper", "Failed to call callback", e);
                                break;
                            }
                        }
                    } else if (!keyguardViewMediator4.mOplusKeyguardViewMediator.handleDismiss(callback, (KeyguardViewController) lazy.get())) {
                        Log.d("KeyguardViewMediator", "dismissKeyguard");
                        if (callback != null) {
                            keyguardViewMediator4.mDismissCallbackRegistry.addCallback(callback);
                        }
                        keyguardViewMediator4.mCustomMessage = message2;
                        ((StatusBarKeyguardViewManager) ((KeyguardViewController) lazy.get())).mActivityStarter.executeRunnableDismissingKeyguard(null, null, true, false, true);
                        break;
                    } else {
                        Log.d("KeyguardViewMediator", "dismissKeyguard keyguardDone");
                        break;
                    }
                    break;
                case 12:
                    str = "START_KEYGUARD_EXIT_ANIM";
                    Trace.beginSection("KeyguardViewMediator#handleMessage START_KEYGUARD_EXIT_ANIM");
                    synchronized (KeyguardViewMediator.this) {
                        keyguardViewMediator = KeyguardViewMediator.this;
                        keyguardViewMediator.mHiding = true;
                    }
                    OplusStartKeyguardExitAnimParams oplusStartKeyguardExitAnimParams = (OplusStartKeyguardExitAnimParams) message.obj;
                    NotificationShadeWindowController notificationShadeWindowController = (NotificationShadeWindowController) keyguardViewMediator.mNotificationShadeWindowControllerLazy.get();
                    KeyguardViewMediator$$ExternalSyntheticLambda10 keyguardViewMediator$$ExternalSyntheticLambda10 = new KeyguardViewMediator$$ExternalSyntheticLambda10(i);
                    keyguardViewMediator$$ExternalSyntheticLambda10.f$0 = this;
                    keyguardViewMediator$$ExternalSyntheticLambda10.f$1 = oplusStartKeyguardExitAnimParams;
                    VarHandle.storeStoreFence();
                    ((NotificationShadeWindowControllerImpl) notificationShadeWindowController).batchApplyWindowLayoutParams(keyguardViewMediator$$ExternalSyntheticLambda10);
                    Trace.endSection();
                    break;
                case 13:
                    str = "KEYGUARD_DONE_PENDING_TIMEOUT";
                    Trace.beginSection("KeyguardViewMediator#handleMessage KEYGUARD_DONE_PENDING_TIMEOUT");
                    Log.w("KeyguardViewMediator", "Timeout while waiting for activity drawn!");
                    Trace.endSection();
                    break;
                case 14:
                    str = "NOTIFY_STARTED_WAKING_UP";
                    Trace.beginSection("KeyguardViewMediator#handleMessage NOTIFY_STARTED_WAKING_UP");
                    KeyguardViewMediator keyguardViewMediator5 = KeyguardViewMediator.this;
                    Trace.beginSection("KeyguardViewMediator#handleMotifyStartedWakingUp");
                    synchronized (keyguardViewMediator5) {
                        Log.d("KeyguardViewMediator", "handleNotifyWakingUp");
                        ((StatusBarKeyguardViewManager) ((KeyguardViewController) keyguardViewMediator5.mKeyguardViewControllerLazy.get())).onStartedWakingUp();
                    }
                    Trace.endSection();
                    Trace.endSection();
                    break;
                case 17:
                    str = "NOTIFY_STARTED_GOING_TO_SLEEP";
                    KeyguardViewMediator keyguardViewMediator6 = KeyguardViewMediator.this;
                    synchronized (keyguardViewMediator6) {
                        Log.d("KeyguardViewMediator", "handleNotifyStartedGoingToSleep");
                        StatusBarKeyguardViewManager statusBarKeyguardViewManager = (StatusBarKeyguardViewManager) ((KeyguardViewController) keyguardViewMediator6.mKeyguardViewControllerLazy.get());
                        statusBarKeyguardViewManager.mIsSleeping = true;
                        NavigationBarView navigationBarView = statusBarKeyguardViewManager.mCentralSurfaces.getNavigationBarView();
                        if (navigationBarView != null) {
                            View view = navigationBarView.mVertical;
                            if (view != null) {
                                view.animate().alpha(0.0f).setDuration(125L).start();
                            }
                            View view2 = navigationBarView.mHorizontal;
                            if (view2 != null) {
                                view2.animate().alpha(0.0f).setDuration(125L).start();
                            }
                        }
                    }
                    break;
                case 18:
                    str = "SYSTEM_READY";
                    KeyguardViewMediator.m5943$$Nest$mhandleSystemReady(KeyguardViewMediator.this);
                    break;
                case 19:
                    str = "CANCEL_KEYGUARD_EXIT_ANIM";
                    Trace.beginSection("KeyguardViewMediator#handleMessage CANCEL_KEYGUARD_EXIT_ANIM");
                    KeyguardViewMediator keyguardViewMediator7 = KeyguardViewMediator.this;
                    OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = keyguardViewMediator7.mOplusKeyguardViewMediator;
                    oplusKeyguardViewMediatorEx.handleCancelKeyguardExitAnimation(keyguardViewMediator7.mPendingLock);
                    int i2 = keyguardViewMediator7.mGoingAwayRequestedForUserId;
                    SelectedUserInteractor selectedUserInteractor = keyguardViewMediator7.mSelectedUserInteractor;
                    if (i2 != selectedUserInteractor.getSelectedUserId() && keyguardViewMediator7.isSecure(selectedUserInteractor.getSelectedUserId())) {
                        Log.e("KeyguardViewMediator", "Setting pendingLock = true due to userId mismatch. Requested: " + keyguardViewMediator7.mGoingAwayRequestedForUserId + ", current: " + selectedUserInteractor.getSelectedUserId());
                        keyguardViewMediator7.setPendingLock(true);
                    }
                    boolean hasStartedGoingToSleepAfterKeyguardExitAnim = oplusKeyguardViewMediatorEx.getHasStartedGoingToSleepAfterKeyguardExitAnim();
                    boolean z = keyguardViewMediator7.mPendingLock || hasStartedGoingToSleepAfterKeyguardExitAnim;
                    StringBuilder sb = new StringBuilder("handleCancelKeyguardExitAnimation pendingLock=");
                    KeyguardLogger$$ExternalSyntheticOutline0.m(" hasScreenOffWhileUnlocking=", " shouldLock=", sb, keyguardViewMediator7.mPendingLock, hasStartedGoingToSleepAfterKeyguardExitAnim);
                    sb.append(z);
                    Log.i("KeyguardViewMediator", sb.toString());
                    if (z) {
                        Log.d("KeyguardViewMediator", "#handleCancelKeyguardExitAnimation: keyguard exit animation cancelled. There's a pending lock, so we were cancelled because the device was locked again during the unlock sequence. We should end up locked.");
                        keyguardViewMediator7.mIsKeyguardExitAnimationCanceled = true;
                        keyguardViewMediator7.finishSurfaceBehindRemoteAnimation(true);
                        keyguardViewMediator7.maybeHandlePendingLock();
                    } else {
                        Log.d("KeyguardViewMediator", "#handleCancelKeyguardExitAnimation: keyguard exit animation cancelled. No pending lock, we should end up unlocked with the app/launcher visible.");
                        keyguardViewMediator7.exitKeyguardAndFinishSurfaceBehindRemoteAnimation();
                    }
                    Trace.endSection();
                    break;
                case 20:
                    str = "BOOT_INTERACTOR";
                    KeyguardViewMediator.this.mTransitionBootInteractor.start();
                    break;
                case 21:
                    str = "BEFORE_USER_SWITCHING";
                    KeyguardViewMediator.this.handleBeforeUserSwitching(message.arg1, (Runnable) message.obj);
                    break;
                case 22:
                    str = "USER_SWITCHING";
                    KeyguardViewMediator.this.handleUserSwitching(message.arg1, (Runnable) message.obj);
                    break;
                case 23:
                    str = "USER_SWITCH_COMPLETE";
                    KeyguardViewMediator.this.handleUserSwitchComplete(message.arg1);
                    break;
            }
            Log.d("KeyguardViewMediator", "KeyguardViewMediator queue processing message: ".concat(str));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$15, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass15 implements Runnable {
        public /* synthetic */ KeyguardViewMediator this$0;

        /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 299
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.KeyguardViewMediator.AnonymousClass15.run():void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$16, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass16 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;
        public final /* synthetic */ Object val$params;

        public /* synthetic */ AnonymousClass16(int i, Object obj, Object obj2) {
            this.$r8$classId = i;
            this.this$0 = obj;
            this.val$params = obj2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    try {
                        try {
                            ((SurfaceTransition.Params) this.val$params).invokeCallback();
                        } catch (RemoteException unused) {
                            Slog.e("KeyguardViewMediator", "RemoteException");
                        }
                        return;
                    } finally {
                        ((KeyguardViewMediator) this.this$0).mInteractionJankMonitor.cancel(29);
                    }
                default:
                    super.onAnimationCancel(animator);
                    return;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    try {
                        try {
                            ((SurfaceTransition.Params) this.val$params).invokeCallback();
                        } catch (RemoteException unused) {
                            Slog.e("KeyguardViewMediator", "RemoteException");
                        }
                        return;
                    } finally {
                        ((KeyguardViewMediator) this.this$0).mInteractionJankMonitor.end(29);
                        ((KeyguardViewMediator) this.this$0).mOplusKeyguardViewMediator.keepWallpaperIfLeaveOpenOnKeyguardScene(false);
                    }
                default:
                    KeyguardViewMediator.this.mOplusKeyguardViewMediator.onUnOccludeAnimationStartEnd();
                    try {
                        ((IRemoteAnimationFinishedCallback) this.val$params).onAnimationFinished();
                        ((AnonymousClass10) this.this$0).mUnoccludeAnimator = null;
                        KeyguardViewMediator.this.mInteractionJankMonitor.end(64);
                        KeyguardViewMediator.this.mKeyguardStateController.getEx().notifyKeyguardUnOccludeAnimation(false);
                        KeyguardViewMediator.this.mUpdateMonitor.updateFingerprintListeningState(2);
                        return;
                    } catch (RemoteException e) {
                        Log.e("KeyguardViewMediator", "Failed to finish transition", e);
                        return;
                    }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$17, reason: invalid class name */
    public final class AnonymousClass17 implements Runnable {
        public /* synthetic */ KeyguardViewMediator this$0;
        public /* synthetic */ String val$command;

        @Override // java.lang.Runnable
        public final void run() {
            String str = "requestKeyguard_" + this.val$command;
            Trace.traceBegin(8L, str);
            Log.d("KeyguardViewMediator", str);
            this.this$0.mOplusKeyguardViewMediator.requestKeyguard(this.val$command);
            Trace.traceEnd(8L);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$18, reason: invalid class name */
    /* loaded from: classes6.dex */
    class AnonymousClass18 extends RemoteTransitionStub {
        final /* synthetic */ IRemoteTransition val$delegate;

        public AnonymousClass18(IRemoteTransition iRemoteTransition) {
            this.val$delegate = iRemoteTransition;
        }

        public void startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            if (((KeyguardViewController) KeyguardViewMediator.this.mKeyguardViewControllerLazy.get()).getViewRootImpl() != null) {
                this.val$delegate.startAnimation(iBinder, transitionInfo, transaction, iRemoteTransitionFinishedCallback);
            } else {
                Log.w("KeyguardViewMediator", "Skipping remote transition - view root not ready");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$19, reason: invalid class name */
    class AnonymousClass19 extends IRemoteAnimationRunner.Stub {
        final /* synthetic */ IRemoteAnimationRunner val$wrapped;

        public AnonymousClass19(IRemoteAnimationRunner iRemoteAnimationRunner) {
            this.val$wrapped = iRemoteAnimationRunner;
        }

        public void onAnimationCancelled() {
            this.val$wrapped.onAnimationCancelled();
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            if (((KeyguardViewController) KeyguardViewMediator.this.mKeyguardViewControllerLazy.get()).getViewRootImpl() != null) {
                this.val$wrapped.onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
            } else {
                Log.w("KeyguardViewMediator", "Skipping remote animation - view root not ready");
                iRemoteAnimationFinishedCallback.onAnimationFinished();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements DreamOverlayStateController.Callback {
        public /* synthetic */ KeyguardViewMediator this$0;

        @Override // com.android.systemui.dreams.DreamOverlayStateController.Callback
        public final void onStateChanged() {
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            keyguardViewMediator.mDreamOverlayShowing = keyguardViewMediator.mDreamOverlayStateController.containsState(1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$4, reason: invalid class name */
    public final class AnonymousClass4 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardViewMediator this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            int selectedUserId = keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId();
            if (keyguardViewMediator.mLockPatternUtils.isSecure(selectedUserId)) {
                keyguardViewMediator.mLockPatternUtils.getDevicePolicyManager().reportFailedBiometricAttempt(selectedUserId);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            SelectedUserInteractor selectedUserInteractor = keyguardViewMediator.mSelectedUserInteractor;
            if (i == selectedUserInteractor.getSelectedUserId() || keyguardViewMediator.mOplusKeyguardViewMediator.isMultiUserBeginSwitch() || i == OsBinderCacheUtils.getStudySpaceUserId()) {
                if (keyguardViewMediator.mLockPatternUtils.isSecure(i)) {
                    keyguardViewMediator.mLockPatternUtils.getDevicePolicyManager().reportSuccessfulBiometricAttempt(i);
                }
            } else {
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onBiometricAuthenticated() invoked for userId: ", ", current userId: ");
                sbM.append(selectedUserInteractor.getSelectedUserId());
                Log.w("KeyguardViewMediator", sbM.toString());
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onCoverViewAttachedStateChange(int i) {
            synchronized (this.this$0) {
                try {
                    KgdLogUtil.i("KeyguardViewMediator", "onCoverViewAttachedStateChange, state:" + i + ",screenState:" + ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).getScreenState());
                    if (((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).getScreenState() != 2 && this.this$0.mPM != null) {
                        Handler workHandler = KeyguardThreadUtil.getWorkHandler();
                        KeyguardViewMediator$$ExternalSyntheticLambda17 keyguardViewMediator$$ExternalSyntheticLambda17 = new KeyguardViewMediator$$ExternalSyntheticLambda17(4);
                        keyguardViewMediator$$ExternalSyntheticLambda17.f$0 = this;
                        VarHandle.storeStoreFence();
                        workHandler.post(keyguardViewMediator$$ExternalSyntheticLambda17);
                    }
                    this.this$0.userActivity();
                    KeyguardViewMediator keyguardViewMediator = this.this$0;
                    if (i == 1) {
                        keyguardViewMediator.doKeyguardLocked(null, true);
                        this.this$0.mUpdateMonitor.cancelFaceAuth();
                    } else {
                        keyguardViewMediator.mUpdateMonitor.requestFaceAuth("Face auth start because cover wake up screen");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onDeviceProvisioned() {
            this.this$0.sendUserPresentBroadcast();
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            synchronized (this.this$0) {
                if (!z) {
                    try {
                        if (this.this$0.mPendingPinLock) {
                            Log.i("KeyguardViewMediator", "PIN lock requested, starting keyguard");
                            KeyguardViewMediator keyguardViewMediator = this.this$0;
                            keyguardViewMediator.mPendingPinLock = false;
                            keyguardViewMediator.doKeyguardLocked(null, true);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onSellModeClearedPassword() {
            synchronized (this.this$0) {
                KgdLogUtil.i("KeyguardViewMediator", "onSellModeClearedPassword(), reset keyguard.");
                this.this$0.resetStateLocked();
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onSideFpTouch(boolean z) {
            if (z && this.this$0.mDeviceInteractive) {
                this.this$0.userActivity();
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onSimStateChanged(int i, int i2, int i3) {
            KeyguardViewMediator keyguardViewMediator;
            boolean z;
            boolean z2;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onSimStateChanged(subId=", i, i2, ", slotId=", ",state=");
            sbM.append(TelephonyManager.simStateToString(i3));
            sbM.append("), keyguardShowing: ");
            ChildHelper$$ExternalSyntheticOutline0.m("KeyguardViewMediator", sbM, this.this$0.mShowing);
            int size = this.this$0.mKeyguardStateCallbacks.size();
            boolean zIsSimPinSecure = this.this$0.mUpdateMonitor.isSimPinSecure();
            int i4 = size - 1;
            while (true) {
                keyguardViewMediator = this.this$0;
                if (i4 < 0) {
                    break;
                }
                try {
                    ((IKeyguardStateCallback) keyguardViewMediator.mKeyguardStateCallbacks.get(i4)).onSimSecureStateChanged(zIsSimPinSecure);
                } catch (RemoteException e) {
                    Slog.w("KeyguardViewMediator", "Failed to call onSimSecureStateChanged", e);
                    if (e instanceof DeadObjectException) {
                        this.this$0.mKeyguardStateCallbacks.remove(i4);
                    }
                }
                i4--;
            }
            synchronized (keyguardViewMediator) {
                try {
                    int i5 = this.this$0.mLastSimStates.get(i2);
                    z = i5 == 2 || i5 == 3;
                    this.this$0.mLastSimStates.append(i2, i3);
                    int i6 = this.this$0.mLastSimSubIds.get(i2, -1);
                    z2 = this.this$0.mShowing && i5 == i3 && (i3 == 2 || i3 == 3) && !(SubscriptionManager.isValidSubscriptionId(i6) && SubscriptionManager.isValidSubscriptionId(i) && i6 != i);
                    if (SubscriptionManager.isValidSubscriptionId(i) || !SubscriptionManager.isValidSubscriptionId(i6)) {
                        this.this$0.mLastSimSubIds.put(i2, i);
                    }
                } finally {
                }
            }
            if (i3 != 0 && i3 != 1) {
                if (i3 == 2 || i3 == 3) {
                    synchronized (this.this$0) {
                        try {
                            if (this.this$0.mOplusKeyguardViewMediator.isSimAlreadyUnlocked(i)) {
                                return;
                            }
                            if (z2) {
                                Log.d("KeyguardViewMediator", "skip reset for repeated SIM security target, subId=" + i + ", slotId=" + i2);
                                return;
                            }
                            this.this$0.mSimWasLocked.append(i2, true);
                            KeyguardViewMediator keyguardViewMediator2 = this.this$0;
                            keyguardViewMediator2.mPendingPinLock = true;
                            if (keyguardViewMediator2.mShowing) {
                                keyguardViewMediator2.mOplusKeyguardViewMediator.clearBiometricRecognized();
                                this.this$0.resetStateLocked();
                            } else {
                                Log.i("KeyguardViewMediator", "SIM lock while keyguard hidden: simState=, deviceInteractive=" + this.this$0.mDeviceInteractive + ", goingToSleep=" + this.this$0.mUpdateMonitor.mGoingToSleep);
                                if (this.this$0.mDeviceInteractive && !this.this$0.mUpdateMonitor.mGoingToSleep) {
                                    this.this$0.mOplusKeyguardViewMediator.notifyLauncherForInteractiveKeyguard();
                                }
                                this.this$0.doKeyguardLocked(null, true);
                            }
                            return;
                        } finally {
                        }
                    }
                }
                if (i3 == 5) {
                    synchronized (this.this$0) {
                        try {
                            KeyguardViewMediator keyguardViewMediator3 = this.this$0;
                            keyguardViewMediator3.mPendingPinLock = false;
                            if (keyguardViewMediator3.mShowing && (keyguardViewMediator3.mSimWasLocked.get(i2, false) || this.this$0.mOplusKeyguardViewMediator.isEsimLockedBySlot(i2))) {
                                this.this$0.mSimWasLocked.append(i2, false);
                                this.this$0.resetStateLocked();
                            }
                        } finally {
                        }
                    }
                    return;
                }
                if (i3 != 6) {
                    if (i3 != 7) {
                        return;
                    }
                    synchronized (this.this$0) {
                        try {
                            KeyguardViewMediator keyguardViewMediator4 = this.this$0;
                            if (!keyguardViewMediator4.mShowing) {
                                keyguardViewMediator4.doKeyguardLocked(null, true);
                            }
                        } finally {
                        }
                    }
                    return;
                }
            }
            if (this.this$0.mOplusKeyguardViewMediator.hasAnySimCardLocked() && ((KeyguardStateControllerImpl) this.this$0.mKeyguardStateController).mKeyguardGoingAway) {
                Log.d("KeyguardViewMediator", "any sim was locked and is keyguardGoingAway,not set mPendingPinLock to false.");
            } else {
                this.this$0.mPendingPinLock = false;
            }
            synchronized (this.this$0) {
                try {
                    if (this.this$0.shouldWaitForProvisioning()) {
                        KeyguardViewMediator keyguardViewMediator5 = this.this$0;
                        if (keyguardViewMediator5.mShowing) {
                            keyguardViewMediator5.resetStateLocked();
                        } else {
                            Log.d("KeyguardViewMediator", "ICC_ABSENT isn't showing, we need to show the keyguard since the device isn't provisioned yet.");
                            this.this$0.doKeyguardLocked(null, true);
                        }
                    }
                    if (i3 == 1 || (i3 == 6 && this.this$0.mOplusKeyguardViewMediator.isEsimLockedBySlot(i2))) {
                        if (z) {
                            Log.d("KeyguardViewMediator", "ABSENT when the previous SIM state was locked");
                            this.this$0.resetStateLocked();
                        }
                        this.this$0.mSimWasLocked.append(i2, false);
                    } else if (i3 == 6 && z) {
                        Log.d("KeyguardViewMediator", "NOT_READY when the previous SIM state was locked");
                        this.this$0.resetStateLocked();
                    }
                } finally {
                }
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onStrongAuthStateChanged(int i) {
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            if (i == keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId() && keyguardViewMediator.mOplusKeyguardViewMediator.needLockWhenStrongAuthChanged()) {
                keyguardViewMediator.doKeyguardLocked(null, true);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTrustChanged(int i) {
            if (i == this.this$0.mSelectedUserInteractor.getSelectedUserId()) {
                synchronized (this.this$0) {
                    KeyguardViewMediator keyguardViewMediator = this.this$0;
                    keyguardViewMediator.notifyTrustedChangedLocked(keyguardViewMediator.mUpdateMonitor.getUserHasTrust(i));
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$5, reason: invalid class name */
    public final class AnonymousClass5 implements ViewMediatorCallback {
        public /* synthetic */ KeyguardViewMediator this$0;

        @Override // com.android.keyguard.ViewMediatorCallback
        public int getBouncerPromptReason() {
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            int selectedUserId = keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId();
            KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardViewMediator.mUpdateMonitor;
            keyguardUpdateMonitor.getClass();
            Assert.isMainThread();
            boolean z = keyguardUpdateMonitor.mUserTrustIsUsuallyManaged.get(selectedUserId);
            boolean z2 = z || (keyguardUpdateMonitor.isUnlockWithFacePossible() || keyguardUpdateMonitor.isUnlockWithFingerprintPossible(selectedUserId));
            KeyguardUpdateMonitor.StrongAuthTracker strongAuthTracker = keyguardUpdateMonitor.getStrongAuthTracker();
            int strongAuthForUser = strongAuthTracker.getStrongAuthForUser(selectedUserId);
            boolean zIsNonStrongBiometricAllowedAfterIdleTimeout = strongAuthTracker.isNonStrongBiometricAllowedAfterIdleTimeout(selectedUserId);
            if (z2 && !strongAuthTracker.hasUserAuthenticatedSinceBoot()) {
                return Objects.equals(keyguardViewMediator.mSystemPropertiesHelper.get(DeviceUnlockedInteractor.SYS_BOOT_REASON_PROP), DeviceUnlockedInteractor.REBOOT_MAINLINE_UPDATE) ? 16 : 1;
            }
            if (z2 && (strongAuthForUser & 16) != 0) {
                return 2;
            }
            if (z2 && (strongAuthForUser & 32) != 0) {
                return 4;
            }
            if ((strongAuthForUser & 2) != 0) {
                return 3;
            }
            if (z2 && ((strongAuthForUser & 8) != 0 || keyguardUpdateMonitor.isFingerprintLockedOut())) {
                return 5;
            }
            if ((strongAuthForUser & 512) != 0) {
                return 9;
            }
            if (z && (strongAuthForUser & 4) != 0) {
                return 4;
            }
            if (z && (strongAuthForUser & 256) != 0) {
                return 8;
            }
            if (z2 && (strongAuthForUser & 64) != 0) {
                return 6;
            }
            if (!z2 || (strongAuthForUser & 128) == 0) {
                return (!z2 || zIsNonStrongBiometricAllowedAfterIdleTimeout) ? 0 : 7;
            }
            return 7;
        }

        public final void keyguardDone(int i) {
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            if (i != keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId() && !keyguardViewMediator.mOplusKeyguardViewMediator.isMultiUserBeginSwitch() && i != OsBinderCacheUtils.getStudySpaceUserId()) {
                Log.d("KeyguardViewMediator", "keyguardDone is return ");
                return;
            }
            keyguardViewMediator.mHideAnimationRunning = false;
            Log.d("KeyguardViewMediator", "keyguardDone: " + i);
            KeyguardViewMediator.m5944$$Nest$mtryKeyguardDone(keyguardViewMediator, i);
        }

        public final void keyguardGone() {
            Trace.beginSection("KeyguardViewMediator.mViewMediatorCallback#keyguardGone");
            Log.d("KeyguardViewMediator", "keyguardGone");
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = keyguardViewMediator.mOplusKeyguardViewMediator;
            oplusKeyguardViewMediatorEx.sendMsgToLauncher("keyguardGone", true);
            KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardViewMediator.mUpdateMonitor;
            keyguardUpdateMonitor.clearFingerprintRecognized();
            oplusKeyguardViewMediatorEx.keyguardGone();
            Lazy lazy = keyguardViewMediator.mKeyguardViewControllerLazy;
            ((KeyguardViewController) lazy.get()).setKeyguardGoingAwayState(false);
            KeyguardDisplayManager keyguardDisplayManager = keyguardViewMediator.mKeyguardDisplayManager;
            keyguardDisplayManager.mRequestEarlyKeyguardPresentation.setValue(Boolean.FALSE);
            if (keyguardDisplayManager.mShowing) {
                MediaRouter mediaRouter = keyguardDisplayManager.mMediaRouter;
                if (mediaRouter != null) {
                    mediaRouter.removeCallback(keyguardDisplayManager.mMediaRouterCallback);
                }
                keyguardDisplayManager.updateDisplays(false);
            }
            keyguardDisplayManager.mShowing = false;
            if (!keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.startBiometricWatchdog()) {
                Executor executor = keyguardUpdateMonitor.mBackgroundExecutor;
                KeyguardUpdateMonitor$$ExternalSyntheticLambda5 keyguardUpdateMonitor$$ExternalSyntheticLambda5 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda5(7);
                keyguardUpdateMonitor$$ExternalSyntheticLambda5.f$0 = keyguardUpdateMonitor;
                VarHandle.storeStoreFence();
                executor.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda5);
            }
            if (keyguardViewMediator.mUnlockingAndWakingFromDream) {
                Log.d("KeyguardViewMediator", "waking from dream after unlock");
                keyguardViewMediator.setUnlockAndWakeFromDream(2, false);
                if (((KeyguardStateControllerImpl) keyguardViewMediator.mKeyguardStateController).mShowing) {
                    Log.d("KeyguardViewMediator", "keyguard showing after keyguardGone, dismiss");
                    ((StatusBarKeyguardViewManager) ((KeyguardViewController) lazy.get())).notifyKeyguardAuthenticated(!keyguardViewMediator.mWakeAndUnlocking);
                } else {
                    Log.d("KeyguardViewMediator", "keyguard gone, waking up from dream");
                    PowerManager powerManager = keyguardViewMediator.mPM;
                    ((SystemClockImpl) keyguardViewMediator.mSystemClock).getClass();
                    powerManager.wakeUp(android.os.SystemClock.uptimeMillis(), keyguardViewMediator.mWakeAndUnlocking ? 17 : 4, "com.android.systemui:UNLOCK_DREAMING");
                }
            }
            Trace.endSection();
        }

        public final void readyForKeyguardDone() {
            Trace.beginSection("KeyguardViewMediator.mViewMediatorCallback#readyForKeyguardDone");
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            int i = keyguardViewMediator.mKeyguardDonePendingForUser;
            if (i != -10000) {
                keyguardViewMediator.mKeyguardDonePendingForUser = -10000;
                KeyguardViewMediator.m5944$$Nest$mtryKeyguardDone(keyguardViewMediator, i);
                KgdLogUtil.i("KeyguardViewMediator", "readyForKeyguardDone#" + Debug.getCallers(5));
            }
            Trace.endSection();
        }

        @Override // com.android.keyguard.ViewMediatorCallback
        public void setCustomMessage(CharSequence charSequence) {
            this.this$0.mCustomMessage = charSequence;
        }

        @Override // com.android.keyguard.ViewMediatorCallback
        public void setNeedsInput(boolean z) {
            ((KeyguardViewController) this.this$0.mKeyguardViewControllerLazy.get()).setNeedsInput(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$6, reason: invalid class name */
    public final class AnonymousClass6 implements ActivityTransitionAnimator.Controller {
        public /* synthetic */ KeyguardViewMediator this$0;

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public final TransitionAnimator.State createAnimatorState() {
            int width = getTransitionContainer().getWidth();
            int height = getTransitionContainer().getHeight();
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            if (keyguardViewMediator.mUpdateMonitor.mSecureCameraLaunched) {
                float f = width;
                float f2 = keyguardViewMediator.mPowerButtonY;
                float f3 = (height / 3.0f) / 2.0f;
                int i = (int) (f - (f / 3.0f));
                float f4 = keyguardViewMediator.mWindowCornerRadius;
                return new TransitionAnimator.State(f4, f4, 0.0f, (int) (f2 - f3), (int) (f2 + f3), i, width);
            }
            ActivityTransitionAnimator.Companion.getClass();
            RemoteAnimationTarget remoteAnimationTarget = keyguardViewMediator.mOccludingRemoteAnimationTarget;
            if (remoteAnimationTarget != null && remoteAnimationTarget.isTranslucent) {
                keyguardViewMediator.mIsOccludingWithTranslucentTask = false;
                return new TransitionAnimator.State(0.0f, 0.0f, 0.0f, 0, height, 0, width);
            }
            float f5 = height;
            float f6 = f5 / 2.0f;
            float f7 = width;
            float f8 = f7 / 2.0f;
            float f9 = f5 - f6;
            float f10 = f7 - f8;
            float f11 = keyguardViewMediator.mWindowCornerRadius;
            return new TransitionAnimator.State(f11, f11, 0.0f, ((int) f9) / 2, (int) ((f9 / 2.0f) + f6), ((int) f10) / 2, (int) ((f10 / 2.0f) + f8));
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
            return super.customApplyStateToWindow(animatedSurface, state, f, syncRtSurfaceTransactionApplier, matrix, view);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ ComponentName getComponent() {
            return super.getComponent();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCouiInterpolators() {
            return super.getCouiInterpolators();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ float[] getCouiSpringConfig() {
            return super.getCouiSpringConfig();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCustomInterpolators() {
            return super.getCustomInterpolators();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.SpringParams getCustomSpringParams() {
            return super.getCustomSpringParams();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.SpringTimings getCustomSpringTimings() {
            return super.getCustomSpringTimings();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.Timings getCustomTimings() {
            return super.getCustomTimings();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getForceDrawHole() {
            return super.getForceDrawHole();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getForceUseWindowCorner() {
            return super.getForceUseWindowCorner();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getManagesLaunchWindowLayerLocally() {
            return super.getManagesLaunchWindowLayerLocally();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ View getOpeningWindowSyncView() {
            return super.getOpeningWindowSyncView();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ SurfaceControl getShadeSurfaceControl() {
            return super.getShadeSurfaceControl();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getSkipAppWindowFadeIn() {
            return super.getSkipAppWindowFadeIn();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ PointF getStartVelocity() {
            return super.getStartVelocity();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public ViewGroup getTransitionContainer() {
            return (ViewGroup) ((KeyguardViewController) this.this$0.mKeyguardViewControllerLazy.get()).getViewRootImpl().getView();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
            return super.getTransitionCookie();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ WindowAnimationState getWindowAnimatorState() {
            return super.getWindowAnimatorState();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getWindowFadeInAfterDrawable() {
            return super.getWindowFadeInAfterDrawable();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ Bundle getZoomBundle() {
            return super.getZoomBundle();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ Boolean isFlingToZoomAnimator() {
            return super.isFlingToZoomAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isLaunching() {
            return true;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
            return super.mergeCustomTransactionToWindowApplied(animatedSurface, state, f);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
            return super.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onTransitionAnimationCancelled(Boolean bool) {
            StringBuilder sb = new StringBuilder("Occlude launch animation cancelled. Occluded state is now: ");
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            ChildHelper$$ExternalSyntheticOutline0.m("KeyguardViewMediator", sb, keyguardViewMediator.mOccluded);
            keyguardViewMediator.mOccludeAnimationPlaying = false;
            keyguardViewMediator.mCentralSurfaces.updateIsKeyguard(false);
            ((ScrimController) keyguardViewMediator.mScrimControllerLazy.get()).setOccludeAnimationPlaying(false);
            OplusKeyguardBottomAreaController.C20372 c20372 = keyguardViewMediator.mOccludeOneTimeFinishedCallback;
            if (c20372 != null) {
                KeyguardAffordanceHelper keyguardAffordanceHelper = c20372.this$0.getKeyguardAffordanceHelper();
                if (keyguardAffordanceHelper != null) {
                    keyguardAffordanceHelper.reset(c20372.$animate, false);
                }
                keyguardViewMediator.mOccludeOneTimeFinishedCallback = null;
            }
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z) {
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            if (z) {
                ((ShadeController) keyguardViewMediator.mShadeController.get()).instantCollapseShade();
            }
            keyguardViewMediator.mOccludeAnimationPlaying = false;
            keyguardViewMediator.mCentralSurfaces.updateIsKeyguard(false);
            ((ScrimController) keyguardViewMediator.mScrimControllerLazy.get()).setOccludeAnimationPlaying(false);
            OplusKeyguardBottomAreaController.C20372 c20372 = keyguardViewMediator.mOccludeOneTimeFinishedCallback;
            if (c20372 != null) {
                KeyguardAffordanceHelper keyguardAffordanceHelper = c20372.this$0.getKeyguardAffordanceHelper();
                if (keyguardAffordanceHelper != null) {
                    keyguardAffordanceHelper.reset(c20372.$animate, false);
                }
                keyguardViewMediator.mOccludeOneTimeFinishedCallback = null;
            }
            keyguardViewMediator.mInteractionJankMonitor.end(64);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
            super.onTransitionAnimationEndStateCustom(state);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
            super.onTransitionAnimationProgress(state, f, f2);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
            super.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationStart(boolean z) {
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            keyguardViewMediator.mOccludeAnimationPlaying = true;
            ((ScrimController) keyguardViewMediator.mScrimControllerLazy.get()).setOccludeAnimationPlaying(true);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
            super.onTransitionAnimationStartQs(z, animatedSurface, function1);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
            super.onTransitionAnimationStartWithWindow(z, animatedSurface);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void setFlingToZoomAnimator(Boolean bool) {
            super.setFlingToZoomAnimator(bool);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public void setTransitionContainer(ViewGroup viewGroup) {
            Log.wtf("KeyguardViewMediator", "Someone tried to change the launch container for the ActivityTransitionAnimator, which should never happen.");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$7, reason: invalid class name */
    class AnonymousClass7 extends IRemoteAnimationRunner.Stub {
        public AnonymousClass7() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ AnimatedSurface[] lambda$onAnimationStart$0(int i) {
            return new AnimatedSurface[i];
        }

        public void onAnimationCancelled() {
            KeyguardViewMediator.this.cancelKeyguardExitAnimation();
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            Trace.beginSection("mExitAnimationRunner.onAnimationStart#startKeyguardExitAnimation");
            KeyguardViewMediator.this.startKeyguardExitAnimation(SurfaceTransition.Params.create(0L, 0L, i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback), i, remoteAnimationTargetArr3 != null ? (AnimatedSurface[]) Arrays.stream(remoteAnimationTargetArr3).map(new KeyguardViewMediator$10$$ExternalSyntheticLambda5()).toArray(new KeyguardViewMediator$$ExternalSyntheticLambda5(2)) : null, iRemoteAnimationFinishedCallback);
            Trace.endSection();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$9, reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass9 extends IRemoteAnimationRunner.Stub {
        private ValueAnimator mOccludeByDreamAnimator;

        public AnonymousClass9() {
        }

        private boolean handleOnAnimationStart(RemoteAnimationTarget[] remoteAnimationTargetArr, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            RemoteAnimationTarget remoteAnimationTarget;
            if (remoteAnimationTargetArr == null || remoteAnimationTargetArr.length == 0 || (remoteAnimationTarget = remoteAnimationTargetArr[0]) == null) {
                Log.d("KeyguardViewMediator", "No apps provided to the OccludeByDream runner; skipping occluding animation.");
                return false;
            }
            ActivityManager.RunningTaskInfo runningTaskInfo = remoteAnimationTarget.taskInfo;
            if (runningTaskInfo == null || runningTaskInfo.topActivityType != 5) {
                Log.w("KeyguardViewMediator", "The occluding app isn't Dream; finishing up. Please check that the config is correct.");
                return false;
            }
            SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier = new SyncRtSurfaceTransactionApplier(((KeyguardViewController) KeyguardViewMediator.this.mKeyguardViewControllerLazy.get()).getViewRootImpl().getView());
            Executor mainExecutor = KeyguardViewMediator.this.mContext.getMainExecutor();
            KeyguardViewMediator$9$$ExternalSyntheticLambda2 keyguardViewMediator$9$$ExternalSyntheticLambda2 = new KeyguardViewMediator$9$$ExternalSyntheticLambda2();
            keyguardViewMediator$9$$ExternalSyntheticLambda2.f$0 = this;
            keyguardViewMediator$9$$ExternalSyntheticLambda2.f$1 = remoteAnimationTarget;
            keyguardViewMediator$9$$ExternalSyntheticLambda2.f$2 = syncRtSurfaceTransactionApplier;
            keyguardViewMediator$9$$ExternalSyntheticLambda2.f$3 = iRemoteAnimationFinishedCallback;
            VarHandle.storeStoreFence();
            mainExecutor.execute(keyguardViewMediator$9$$ExternalSyntheticLambda2);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$handleOnAnimationStart$1(RemoteAnimationTarget remoteAnimationTarget, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, ValueAnimator valueAnimator) {
            syncRtSurfaceTransactionApplier.scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(remoteAnimationTarget.leash).withAlpha(valueAnimator.getAnimatedFraction()).build()});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$handleOnAnimationStart$2(RemoteAnimationTarget remoteAnimationTarget, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, final IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            ValueAnimator valueAnimator = this.mOccludeByDreamAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.mOccludeByDreamAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(KeyguardViewMediator.this.mDreamOpenAnimationDuration);
            ValueAnimator valueAnimator2 = this.mOccludeByDreamAnimator;
            KeyguardViewMediator$$ExternalSyntheticLambda22 keyguardViewMediator$$ExternalSyntheticLambda22 = new KeyguardViewMediator$$ExternalSyntheticLambda22(2);
            keyguardViewMediator$$ExternalSyntheticLambda22.f$0 = remoteAnimationTarget;
            keyguardViewMediator$$ExternalSyntheticLambda22.f$1 = syncRtSurfaceTransactionApplier;
            VarHandle.storeStoreFence();
            valueAnimator2.addUpdateListener(keyguardViewMediator$$ExternalSyntheticLambda22);
            this.mOccludeByDreamAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.keyguard.KeyguardViewMediator.9.1
                public boolean mIsCancelled = false;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    this.mIsCancelled = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    try {
                        if (!this.mIsCancelled) {
                            KeyguardViewMediator.m5942$$Nest$mhandleSetOccluded(KeyguardViewMediator.this, true);
                        }
                        iRemoteAnimationFinishedCallback.onAnimationFinished();
                        AnonymousClass9.this.mOccludeByDreamAnimator = null;
                    } catch (RemoteException e) {
                        Log.e("KeyguardViewMediator", "Failed to finish transition", e);
                    }
                }
            });
            this.mOccludeByDreamAnimator.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAnimationCancelled$0() {
            ValueAnimator valueAnimator = this.mOccludeByDreamAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }

        public void onAnimationCancelled() {
            Executor mainExecutor = KeyguardViewMediator.this.mContext.getMainExecutor();
            KeyguardViewMediator$$ExternalSyntheticLambda17 keyguardViewMediator$$ExternalSyntheticLambda17 = new KeyguardViewMediator$$ExternalSyntheticLambda17(2);
            keyguardViewMediator$$ExternalSyntheticLambda17.f$0 = this;
            VarHandle.storeStoreFence();
            mainExecutor.execute(keyguardViewMediator$$ExternalSyntheticLambda17);
            Log.d("KeyguardViewMediator", "OccludeByDreamAnimator#onAnimationCancelled. Set occluded = true");
            KeyguardViewMediator.this.setOccluded(true);
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            if (handleOnAnimationStart(remoteAnimationTargetArr, iRemoteAnimationFinishedCallback)) {
                return;
            }
            KeyguardViewMediator.this.setOccluded(true);
            iRemoteAnimationFinishedCallback.onAnimationFinished();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    class ActivityLaunchRemoteAnimationRunner extends IRemoteAnimationRunner.Stub {
        private final ActivityTransitionAnimator.Controller mActivityLaunchController;
        private ActivityTransitionAnimator.Runner mRunner;

        public ActivityLaunchRemoteAnimationRunner(ActivityTransitionAnimator.Controller controller) {
            this.mActivityLaunchController = controller;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ AnimatedSurface[] lambda$onAnimationStart$0(int i) {
            return new AnimatedSurface[i];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ AnimatedSurface[] lambda$onAnimationStart$1(int i) {
            return new AnimatedSurface[i];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ AnimatedSurface[] lambda$onAnimationStart$2(int i) {
            return new AnimatedSurface[i];
        }

        public void onAnimationCancelled() {
            ActivityTransitionAnimator.Runner runner = this.mRunner;
            if (runner != null) {
                runner.onAnimationCancelled();
            }
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            ActivityTransitionAnimator.Controller oplusOccludeTransitionControllerWrapper = KeyguardViewMediator.this.mOplusKeyguardViewMediator.getOplusKgdTransitionAnimationController().getOplusOccludeTransitionControllerWrapper(this, KeyguardViewMediator.this.mContext, this.mActivityLaunchController, i, remoteAnimationTargetArr != null ? (AnimatedSurface[]) Arrays.stream(remoteAnimationTargetArr).map(new KeyguardViewMediator$10$$ExternalSyntheticLambda5()).toArray(new KeyguardViewMediator$$ExternalSyntheticLambda5(3)) : null, remoteAnimationTargetArr2 != null ? (AnimatedSurface[]) Arrays.stream(remoteAnimationTargetArr2).map(new KeyguardViewMediator$10$$ExternalSyntheticLambda5()).toArray(new KeyguardViewMediator$$ExternalSyntheticLambda5(4)) : null, remoteAnimationTargetArr3 != null ? (AnimatedSurface[]) Arrays.stream(remoteAnimationTargetArr3).map(new KeyguardViewMediator$10$$ExternalSyntheticLambda5()).toArray(new KeyguardViewMediator$$ExternalSyntheticLambda5(5)) : null, iRemoteAnimationFinishedCallback);
            Log.i("KeyguardViewMediator", "occludeAnimationStart by controller=" + oplusOccludeTransitionControllerWrapper.getClass());
            this.mRunner = ((ActivityTransitionAnimator) KeyguardViewMediator.this.mActivityTransitionAnimator.get()).createEphemeralRunner(oplusOccludeTransitionControllerWrapper);
            KeyguardViewMediator.this.mOplusKeyguardViewMediator.beforeOccludeAnimationStart();
            this.mRunner.onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DismissMessage {
        public IKeyguardDismissCallback mCallback;
        public CharSequence mMessage;

        public IKeyguardDismissCallback getCallback() {
            return this.mCallback;
        }

        public CharSequence getMessage() {
            return this.mMessage;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class LockNowCallback {
        public IRemoteCallback mRemoteCallback;
        public int mUserId;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class OccludeActivityLaunchRemoteAnimationRunner extends ActivityLaunchRemoteAnimationRunner {
        public OccludeActivityLaunchRemoteAnimationRunner(ActivityTransitionAnimator.Controller controller) {
            super(controller);
        }

        @Override // com.android.systemui.keyguard.KeyguardViewMediator.ActivityLaunchRemoteAnimationRunner
        public void onAnimationCancelled() {
            super.onAnimationCancelled();
            Log.d("KeyguardViewMediator", "Occlude animation cancelled by WM.");
            KeyguardViewMediator.this.mInteractionJankMonitor.cancel(64);
        }

        @Override // com.android.systemui.keyguard.KeyguardViewMediator.ActivityLaunchRemoteAnimationRunner
        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            if (remoteAnimationTargetArr.length > 0) {
                KeyguardViewMediator.this.mOccludingRemoteAnimationTarget = remoteAnimationTargetArr[0];
            }
            super.onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
            KeyguardViewMediator keyguardViewMediator = KeyguardViewMediator.this;
            keyguardViewMediator.mInteractionJankMonitor.begin(keyguardViewMediator.createInteractionJankMonitorConf(64, null).setTag("OCCLUDE"));
            Log.d("KeyguardViewMediator", "OccludeAnimator#onAnimationStart. Set occluded = true.");
            KeyguardViewMediator.this.setOccluded(true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    class OccludeActivityLaunchRemoteTransition extends RemoteTransitionStub {
        private final ActivityTransitionAnimator.Controller mController;
        private IRemoteTransition mDelegate;

        public OccludeActivityLaunchRemoteTransition(ActivityTransitionAnimator.Controller controller) {
            this.mController = controller;
        }

        public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            Log.d("KeyguardViewMediator", "Occlude animation cancelled by WM (mergeAnimation).");
            this.mDelegate.mergeAnimation(iBinder, transitionInfo, transaction, iBinder2, iRemoteTransitionFinishedCallback);
            KeyguardViewMediator keyguardViewMediator = KeyguardViewMediator.this;
            keyguardViewMediator.mIsOccludingWithTranslucentTask = false;
            keyguardViewMediator.mInteractionJankMonitor.cancel(64);
        }

        public void onTransitionConsumed(IBinder iBinder, boolean z) {
            Log.d("KeyguardViewMediator", "Occlude animation cancelled by WM (onTransitionConsumed).");
            this.mDelegate.onTransitionConsumed(iBinder, z);
            KeyguardViewMediator keyguardViewMediator = KeyguardViewMediator.this;
            keyguardViewMediator.mIsOccludingWithTranslucentTask = false;
            keyguardViewMediator.mInteractionJankMonitor.cancel(64);
        }

        public void startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                KeyguardViewMediator.this.mIsOccludingWithTranslucentTask = (change.getMode() == 1 || change.getMode() == 3) && (change.getFlags() & 4) != 0;
                if (KeyguardViewMediator.this.mIsOccludingWithTranslucentTask) {
                    break;
                }
            }
            ActivityTransitionAnimator activityTransitionAnimator = (ActivityTransitionAnimator) KeyguardViewMediator.this.mActivityTransitionAnimator.get();
            ActivityTransitionAnimator.Controller controller = this.mController;
            IRemoteTransition iRemoteTransitionCreateOriginTransition = activityTransitionAnimator.createOriginTransition(controller, KeyguardViewMediator.this.mApplicationScope, false, controller.isDialogLaunch(), new KeyguardTransitionHelper());
            this.mDelegate = iRemoteTransitionCreateOriginTransition;
            iRemoteTransitionCreateOriginTransition.startAnimation(iBinder, transitionInfo, transaction, iRemoteTransitionFinishedCallback);
            KeyguardViewMediator keyguardViewMediator = KeyguardViewMediator.this;
            keyguardViewMediator.mInteractionJankMonitor.begin(keyguardViewMediator.createInteractionJankMonitorConf(64, null).setTag("OCCLUDE"));
            Log.d("KeyguardViewMediator", "OccludeAnimator#onAnimationStart. Set occluded = true.");
            KeyguardViewMediator.this.setOccluded(true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnHideAnimationFinished implements Runnable {
        public final int mUserId;

        public OnHideAnimationFinished(int i) {
            this.mUserId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Log.d("KeyguardViewMediator", "OnHideAnimationFinished.run(" + this.mUserId + ")");
            KeyguardViewMediator keyguardViewMediator = KeyguardViewMediator.this;
            keyguardViewMediator.mHideAnimationRunning = false;
            keyguardViewMediator.mPreHideFromPasswordVerify = false;
            int selectedUserId = keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId();
            if (this.mUserId == selectedUserId || KeyguardViewMediator.this.mOplusKeyguardViewMediator.isMultiUserBeginSwitch() || this.mUserId == OsBinderCacheUtils.getStudySpaceUserId()) {
                KeyguardViewMediator.m5944$$Nest$mtryKeyguardDone(KeyguardViewMediator.this, this.mUserId);
                return;
            }
            Log.e("KeyguardViewMediator", "Not executing OnHideAnimationFinished.run() due to userId mismatch. Requested: " + this.mUserId + ", current: " + selectedUserId);
            ((ShadeController) KeyguardViewMediator.this.mShadeController.get()).instantCollapseShade();
            KeyguardViewMediator.this.resetStateLocked();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OplusStartKeyguardExitAnimParams {
        public final AnimatedSurface[] mApps;
        public final IRemoteAnimationFinishedCallback mFinishedCallback;
        public final AnimatedSurface[] mNonApps;
        public String mReason;
        public final boolean mShouldInitGoingAwayRequestedForUserId;
        public final int mTransit;
        public final SurfaceTransition.Params params;

        public OplusStartKeyguardExitAnimParams(SurfaceTransition.Params params, int i, AnimatedSurface[] animatedSurfaceArr, AnimatedSurface[] animatedSurfaceArr2, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback, boolean z, String str) {
            this.params = params;
            this.mTransit = i;
            this.mApps = animatedSurfaceArr;
            this.mNonApps = animatedSurfaceArr2;
            this.mFinishedCallback = iRemoteAnimationFinishedCallback;
            this.mShouldInitGoingAwayRequestedForUserId = z;
            this.mReason = str;
        }
    }

    /* renamed from: -$$Nest$mhandleKeyguardDoneDrawing, reason: not valid java name */
    public static void m5939$$Nest$mhandleKeyguardDoneDrawing(KeyguardViewMediator keyguardViewMediator) {
        Trace.beginSection("KeyguardViewMediator#handleKeyguardDoneDrawing");
        synchronized (keyguardViewMediator) {
            try {
                Log.d("KeyguardViewMediator", "handleKeyguardDoneDrawing");
                if (keyguardViewMediator.mWaitingUntilKeyguardVisible) {
                    Log.d("KeyguardViewMediator", "handleKeyguardDoneDrawing: notifying mWaitingUntilKeyguardVisible");
                    keyguardViewMediator.mWaitingUntilKeyguardVisible = false;
                    keyguardViewMediator.notifyAll();
                    keyguardViewMediator.mHandler.removeMessages(8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Trace.endSection();
    }

    /* renamed from: -$$Nest$mhandleNotifyFinishedGoingToSleep, reason: not valid java name */
    public static void m5940$$Nest$mhandleNotifyFinishedGoingToSleep(KeyguardViewMediator keyguardViewMediator) {
        synchronized (keyguardViewMediator) {
            Log.d("KeyguardViewMediator", "handleNotifyFinishedGoingToSleep");
            StatusBarKeyguardViewManager statusBarKeyguardViewManager = (StatusBarKeyguardViewManager) ((KeyguardViewController) keyguardViewMediator.mKeyguardViewControllerLazy.get());
            if (!statusBarKeyguardViewManager.needsFullscreenBouncer()) {
                statusBarKeyguardViewManager.mPrimaryBouncerInteractor.hide();
            }
            statusBarKeyguardViewManager.updateStates();
        }
    }

    /* renamed from: -$$Nest$mhandleReset, reason: not valid java name */
    public static void m5941$$Nest$mhandleReset(KeyguardViewMediator keyguardViewMediator, boolean z) {
        synchronized (keyguardViewMediator) {
            try {
                keyguardViewMediator.mIsKeyguardExitAnimationCanceled = true;
                if (keyguardViewMediator.mHiding) {
                    keyguardViewMediator.setShowingLocked("handleReset while mHiding == true", true, true);
                    KeyguardStateController keyguardStateController = keyguardViewMediator.mKeyguardStateController;
                    ((KeyguardStateControllerImpl) keyguardStateController).notifyKeyguardState(true, ((KeyguardStateControllerImpl) keyguardStateController).mOccluded);
                    keyguardViewMediator.mKeyguardInteractor.showKeyguard();
                }
                Log.d("KeyguardViewMediator", "handleReset");
                if (keyguardViewMediator.mShowing && !((KeyguardStateControllerImpl) keyguardViewMediator.mKeyguardStateController).mShowing) {
                    Log.d("KeyguardViewMediator", "handleReset set KeyguardStateController showing hideBouncer = " + z);
                    KeyguardStateController keyguardStateController2 = keyguardViewMediator.mKeyguardStateController;
                    ((KeyguardStateControllerImpl) keyguardStateController2).notifyKeyguardState(true, ((KeyguardStateControllerImpl) keyguardStateController2).mOccluded);
                }
                keyguardViewMediator.mUpdateMonitor.clearFingerprintRecognized();
                ((StatusBarKeyguardViewManager) ((KeyguardViewController) keyguardViewMediator.mKeyguardViewControllerLazy.get())).reset(z);
            } catch (Throwable th) {
                throw th;
            }
        }
        keyguardViewMediator.scheduleNonStrongBiometricIdleTimeout();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0049  */
    /* renamed from: -$$Nest$mhandleSetOccluded, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m5942$$Nest$mhandleSetOccluded(com.android.systemui.keyguard.KeyguardViewMediator r4, boolean r5) {
        /*
            r4.getClass()
            java.lang.String r0 = "isOccluded="
            java.lang.String r1 = "KeyguardViewMediator#handleSetOccluded"
            android.os.Trace.beginSection(r1)
            java.lang.String r1 = "KeyguardViewMediator"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "handleSetOccluded("
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r3 = ")"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.util.Log.d(r1, r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r2 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r3}
            r3 = 36080(0x8cf0, float:5.0559E-41)
            android.util.EventLog.writeEvent(r3, r1)
            com.android.internal.jank.InteractionJankMonitor r1 = r4.mInteractionJankMonitor
            r3 = 23
            r1.cancel(r3)
            monitor-enter(r4)
            if (r5 == 0) goto L49
            com.android.keyguard.KeyguardUpdateMonitor r1 = r4.mUpdateMonitor     // Catch: java.lang.Throwable -> L47
            boolean r1 = r1.mSecureCameraLaunched     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto L49
            r1 = 1
            goto L4a
        L47:
            r5 = move-exception
            goto Laf
        L49:
            r1 = r2
        L4a:
            r4.mPowerGestureIntercepted = r1     // Catch: java.lang.Throwable -> L47
            boolean r1 = r4.mOccluded     // Catch: java.lang.Throwable -> L47
            if (r1 == r5) goto L60
            r4.mOccluded = r5     // Catch: java.lang.Throwable -> L47
            dagger.Lazy r1 = r4.mKeyguardViewControllerLazy     // Catch: java.lang.Throwable -> L47
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L47
            com.android.keyguard.KeyguardViewController r1 = (com.android.keyguard.KeyguardViewController) r1     // Catch: java.lang.Throwable -> L47
            r1.setOccluded(r5)     // Catch: java.lang.Throwable -> L47
            r4.adjustStatusBarLocked(r2, r2)     // Catch: java.lang.Throwable -> L47
        L60:
            dagger.Lazy r1 = r4.mNotificationShadeWindowControllerLazy     // Catch: java.lang.Throwable -> L47
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L47
            com.android.systemui.statusbar.NotificationShadeWindowController r1 = (com.android.systemui.statusbar.NotificationShadeWindowController) r1     // Catch: java.lang.Throwable -> L47
            com.android.systemui.shade.NotificationShadeWindowControllerImpl r1 = (com.android.systemui.shade.NotificationShadeWindowControllerImpl) r1     // Catch: java.lang.Throwable -> L47
            r1.setIsAboutToOccluded(r2, r2)     // Catch: java.lang.Throwable -> L47
            java.lang.String r1 = "KeyguardViewMediator"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L47
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L47
            r3.append(r5)     // Catch: java.lang.Throwable -> L47
            java.lang.String r0 = ",mPowerGestureIntercepted="
            r3.append(r0)     // Catch: java.lang.Throwable -> L47
            boolean r0 = r4.mPowerGestureIntercepted     // Catch: java.lang.Throwable -> L47
            r3.append(r0)     // Catch: java.lang.Throwable -> L47
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L47
            android.util.Log.d(r1, r0)     // Catch: java.lang.Throwable -> L47
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L47
            com.android.keyguard.KeyguardUpdateMonitor r0 = r4.mUpdateMonitor
            boolean r4 = r4.mOccludeAnimationPlaying
        L8d:
            java.util.ArrayList r1 = r0.mCallbacks
            int r1 = r1.size()
            if (r2 >= r1) goto Lab
            java.util.ArrayList r1 = r0.mCallbacks
            java.lang.Object r1 = r1.get(r2)
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
            java.lang.Object r1 = r1.get()
            com.android.keyguard.KeyguardUpdateMonitorCallback r1 = (com.android.keyguard.KeyguardUpdateMonitorCallback) r1
            if (r1 == 0) goto La8
            r1.onKeyguardOccludeChange(r5, r4)
        La8:
            int r2 = r2 + 1
            goto L8d
        Lab:
            android.os.Trace.endSection()
            return
        Laf:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L47
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.KeyguardViewMediator.m5942$$Nest$mhandleSetOccluded(com.android.systemui.keyguard.KeyguardViewMediator, boolean):void");
    }

    /* renamed from: -$$Nest$mhandleSystemReady, reason: not valid java name */
    public static void m5943$$Nest$mhandleSystemReady(KeyguardViewMediator keyguardViewMediator) {
        synchronized (keyguardViewMediator) {
            try {
                Log.d("KeyguardViewMediator", "handleSystemReady");
                keyguardViewMediator.mSystemReady = true;
                keyguardViewMediator.doKeyguardLocked(null, true);
                keyguardViewMediator.mOplusKeyguardViewMediator.initAutoCarConnection(((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).getNotificationShadeWindowView());
                keyguardViewMediator.mUpdateMonitor.registerCallback(keyguardViewMediator.mUpdateCallback);
                KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardViewMediator.mUpdateMonitor;
                keyguardUpdateMonitor.mSystemReady = true;
                for (int i = 0; i < keyguardUpdateMonitor.mCallbacks.size(); i++) {
                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i)).get();
                    if (keyguardUpdateMonitorCallback != null) {
                        keyguardUpdateMonitorCallback.onSystemReady();
                    }
                }
                keyguardViewMediator.adjustStatusBarLocked(false, false);
                keyguardViewMediator.mDreamOverlayStateController.addCallback(keyguardViewMediator.mDreamOverlayStateCallback);
                keyguardViewMediator.mHandler.obtainMessage(20).sendToTarget();
                DreamViewModel dreamViewModel = (DreamViewModel) keyguardViewMediator.mDreamViewModel.get();
                CommunalTransitionViewModel communalTransitionViewModel = (CommunalTransitionViewModel) keyguardViewMediator.mCommunalTransitionViewModel.get();
                keyguardViewMediator.mJavaAdapter.alwaysCollectFlow(dreamViewModel.getDreamAlpha(), keyguardViewMediator.getRemoteSurfaceAlphaApplier());
                keyguardViewMediator.mJavaAdapter.alwaysCollectFlow(dreamViewModel.getTransitionEnded(), keyguardViewMediator.getFinishedCallbackConsumerForDream());
                JavaAdapter javaAdapter = keyguardViewMediator.mJavaAdapter;
                Flow transitioningFromOrToDream = dreamViewModel.getTransitioningFromOrToDream();
                KeyguardViewMediator$$ExternalSyntheticLambda1 keyguardViewMediator$$ExternalSyntheticLambda1 = new KeyguardViewMediator$$ExternalSyntheticLambda1(4);
                keyguardViewMediator$$ExternalSyntheticLambda1.f$0 = keyguardViewMediator;
                VarHandle.storeStoreFence();
                javaAdapter.alwaysCollectFlow(transitioningFromOrToDream, keyguardViewMediator$$ExternalSyntheticLambda1);
                JavaAdapter javaAdapter2 = keyguardViewMediator.mJavaAdapter;
                Flow showCommunalFromOccluded = communalTransitionViewModel.getShowCommunalFromOccluded();
                KeyguardViewMediator$$ExternalSyntheticLambda1 keyguardViewMediator$$ExternalSyntheticLambda12 = new KeyguardViewMediator$$ExternalSyntheticLambda1(5);
                keyguardViewMediator$$ExternalSyntheticLambda12.f$0 = keyguardViewMediator;
                VarHandle.storeStoreFence();
                javaAdapter2.alwaysCollectFlow(showCommunalFromOccluded, keyguardViewMediator$$ExternalSyntheticLambda12);
                keyguardViewMediator.mJavaAdapter.alwaysCollectFlow(communalTransitionViewModel.getTransitionFromOccludedEnded(), keyguardViewMediator.getFinishedCallbackConsumer());
                UserTracker userTracker = keyguardViewMediator.mUserTracker;
                if (((UserTrackerImpl) userTracker).isUserSwitching) {
                    keyguardViewMediator.mUserChangedCallback.onUserChanging(userTracker.getUserId(), keyguardViewMediator.mContext, new KeyguardViewMediator$$ExternalSyntheticLambda30());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        keyguardViewMediator.maybeSendUserPresentBroadcast();
        keyguardViewMediator.mOplusKeyguardViewMediator.handleSystemReady(keyguardViewMediator.mViewMediatorCallback);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPreventMode().setViewMediatorCallback(keyguardViewMediator.mViewMediatorCallback);
    }

    /* renamed from: -$$Nest$mtryKeyguardDone, reason: not valid java name */
    public static void m5944$$Nest$mtryKeyguardDone(KeyguardViewMediator keyguardViewMediator, int i) {
        String str;
        if (keyguardViewMediator.mKeyguardDonePendingForUser == -10000) {
            str = "NO_KEYGUARD_DONE_PENDING";
        } else {
            str = "" + keyguardViewMediator.mKeyguardDonePendingForUser;
        }
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("tryKeyguardDone: pendingForUser - ", str, ", animRan - ");
        sbM.append(keyguardViewMediator.mHideAnimationRun);
        sbM.append(" animRunning - ");
        ChildHelper$$ExternalSyntheticOutline0.m("KeyguardViewMediator", sbM, keyguardViewMediator.mHideAnimationRunning);
        if (keyguardViewMediator.mKeyguardDonePendingForUser == -10000 && keyguardViewMediator.mHideAnimationRun && !keyguardViewMediator.mHideAnimationRunning) {
            keyguardViewMediator.handleKeyguardDone();
            return;
        }
        if (keyguardViewMediator.mOplusKeyguardViewMediator.isMultiUserBeginSwitch()) {
            keyguardViewMediator.handleKeyguardDone();
            return;
        }
        if (keyguardViewMediator.mSurfaceBehindRemoteAnimationRunning) {
            keyguardViewMediator.exitKeyguardAndFinishSurfaceBehindRemoteAnimation();
            return;
        }
        if (keyguardViewMediator.mHideAnimationRun) {
            return;
        }
        Log.d("KeyguardViewMediator", "tryKeyguardDone: starting pre-hide animation");
        keyguardViewMediator.mHideAnimationRun = true;
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockIconViewController().updateVisibility$2();
        keyguardViewMediator.mHideAnimationRunning = true;
        if (mPasswordVerifiedMatched) {
            keyguardViewMediator.mPreHideFromPasswordVerify = true;
        }
        ((StatusBarKeyguardViewManager) ((KeyguardViewController) keyguardViewMediator.mKeyguardViewControllerLazy.get())).startPreHideAnimation(keyguardViewMediator.new OnHideAnimationFinished(i));
    }

    /* JADX WARN: Type inference failed for: r7v5, types: [com.android.systemui.keyguard.KeyguardViewMediator$12] */
    /* JADX WARN: Type inference failed for: r7v6, types: [com.android.systemui.keyguard.KeyguardViewMediator$12] */
    public KeyguardViewMediator(Context context, UiEventLogger uiEventLogger, SessionTracker sessionTracker, UserTracker userTracker, FalsingCollector falsingCollector, LockPatternUtils lockPatternUtils, BroadcastDispatcher broadcastDispatcher, Lazy lazy, DismissCallbackRegistry dismissCallbackRegistry, KeyguardUpdateMonitor keyguardUpdateMonitor, DumpManager dumpManager, Executor executor, PowerManager powerManager, TrustManager trustManager, UserSwitcherController userSwitcherController, DeviceConfigProxy deviceConfigProxy, NavigationModeController navigationModeController, KeyguardDisplayManager keyguardDisplayManager, DozeParameters dozeParameters, SysuiStatusBarStateController sysuiStatusBarStateController, KeyguardStateController keyguardStateController, Lazy lazy2, ScreenOffAnimationController screenOffAnimationController, Lazy lazy3, KeyguardTransitions keyguardTransitions, InteractionJankMonitor interactionJankMonitor, DreamOverlayStateController dreamOverlayStateController, JavaAdapter javaAdapter, WallpaperRepository wallpaperRepository, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, IActivityTaskManager iActivityTaskManager, IStatusBarService iStatusBarService, SystemSettings systemSettings, SystemClock systemClock, ProcessWrapper processWrapper, CoroutineScope coroutineScope, Lazy lazy8, Lazy lazy9, SystemPropertiesHelper systemPropertiesHelper, Lazy lazy10, SelectedUserInteractor selectedUserInteractor, KeyguardInteractor keyguardInteractor, KeyguardTransitionBootInteractor keyguardTransitionBootInteractor, Lazy lazy11, Lazy lazy12, OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx, IOplusKeyguardAppearAnimController iOplusKeyguardAppearAnimController, WindowManagerOcclusionManager windowManagerOcclusionManager, Optional optional, Lazy lazy13) {
        boolean z = true;
        z = true;
        final int i = 0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDreamOverlayStateCallback = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateCallback = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mViewMediatorCallback = anonymousClass5;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOccludeAnimationController = anonymousClass6;
        this.mExitTransition = new ExitTransition(this, i);
        this.mExitAnimationRunner = new AnonymousClass7();
        this.mAppearAnimationRunner = new IRemoteAnimationRunner.Stub(this) { // from class: com.android.systemui.keyguard.KeyguardViewMediator.8
            public void onAnimationCancelled() {
            }

            public void onAnimationStart(int i2, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
                try {
                    iRemoteAnimationFinishedCallback.onAnimationFinished();
                } catch (RemoteException e) {
                    Log.e("KeyguardViewMediator", "Failed to finish transition", e);
                }
            }
        };
        this.mOccludeTransition = new OccludeActivityLaunchRemoteTransition(anonymousClass6);
        this.mOccludeAnimationRunner = new OccludeActivityLaunchRemoteAnimationRunner(anonymousClass6);
        this.mOccludeByDreamAnimationRunner = new AnonymousClass9();
        this.mUnoccludeAnimationRunner = new AnonymousClass10();
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        anonymousClass11.this$0 = this;
        VarHandle.storeStoreFence();
        this.mIsOccludingWithTranslucentTask = false;
        this.mShowCommunalWhenUnoccluding = false;
        this.mIsKeyguardStateRelevantToDream = false;
        this.mNeeedSendUserPresentInChildrenOrStudyCenterMode = true;
        this.mDelayedLockBroadcastReceiver = new BroadcastReceiver(this) { // from class: com.android.systemui.keyguard.KeyguardViewMediator.12
            public final /* synthetic */ KeyguardViewMediator this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                KeyguardViewMediator keyguardViewMediator;
                switch (i) {
                    case 0:
                        if ("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_KEYGUARD".equals(intent.getAction())) {
                            this.this$0.doDelayedKeyguardAction(intent.getIntExtra("seq", 0));
                            return;
                        }
                        if ("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_LOCK".equals(intent.getAction())) {
                            int intExtra = intent.getIntExtra("seq", 0);
                            int intExtra2 = intent.getIntExtra("android.intent.extra.USER_ID", 0);
                            if (intExtra2 != 0) {
                                synchronized (this.this$0) {
                                    KeyguardViewMediator keyguardViewMediator2 = this.this$0;
                                    if (keyguardViewMediator2.mDelayedProfileShowingSequence == intExtra) {
                                        keyguardViewMediator2.mTrustManager.setDeviceLockedForUser(intExtra2, true);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if ("android.intent.action.ACTION_SHUTDOWN".equals(intent.getAction())) {
                            synchronized (this.this$0) {
                                keyguardViewMediator = this.this$0;
                                keyguardViewMediator.mShuttingDown = true;
                            }
                            OCDHandler oCDHandler = keyguardViewMediator.mSoundPlaybackHandler;
                            if (oCDHandler != null) {
                                oCDHandler.removeCallbacksAndMessages((Object) null);
                                keyguardViewMediator.mSoundPlaybackHandler.getOcdMessageQueue().quit(true);
                                keyguardViewMediator.mSoundPlaybackHandler = null;
                            }
                        }
                        if (this.this$0.mOplusKeyguardViewMediator.isReceivedFindPhoneBroadcast(intent.getAction(), this.this$0.mShowing)) {
                            KeyguardViewMediator keyguardViewMediator3 = this.this$0;
                            if (keyguardViewMediator3.mShowing) {
                                keyguardViewMediator3.resetStateLocked();
                            } else {
                                keyguardViewMediator3.doKeyguardLocked(null, true);
                            }
                        }
                        if ("com.android.keyguard.disable_esim".equals(intent.getAction())) {
                            Log.d("KeyguardViewMediator", "received com.android.keyguard.disable_esim");
                            KeyguardViewMediator keyguardViewMediator4 = this.this$0;
                            if (keyguardViewMediator4.mShowing) {
                                keyguardViewMediator4.resetStateLocked();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        final int i2 = z ? 1 : 0;
        this.mBroadcastReceiver = new BroadcastReceiver(this) { // from class: com.android.systemui.keyguard.KeyguardViewMediator.12
            public final /* synthetic */ KeyguardViewMediator this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                KeyguardViewMediator keyguardViewMediator;
                switch (i2) {
                    case 0:
                        if ("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_KEYGUARD".equals(intent.getAction())) {
                            this.this$0.doDelayedKeyguardAction(intent.getIntExtra("seq", 0));
                            return;
                        }
                        if ("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_LOCK".equals(intent.getAction())) {
                            int intExtra = intent.getIntExtra("seq", 0);
                            int intExtra2 = intent.getIntExtra("android.intent.extra.USER_ID", 0);
                            if (intExtra2 != 0) {
                                synchronized (this.this$0) {
                                    KeyguardViewMediator keyguardViewMediator2 = this.this$0;
                                    if (keyguardViewMediator2.mDelayedProfileShowingSequence == intExtra) {
                                        keyguardViewMediator2.mTrustManager.setDeviceLockedForUser(intExtra2, true);
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if ("android.intent.action.ACTION_SHUTDOWN".equals(intent.getAction())) {
                            synchronized (this.this$0) {
                                keyguardViewMediator = this.this$0;
                                keyguardViewMediator.mShuttingDown = true;
                            }
                            OCDHandler oCDHandler = keyguardViewMediator.mSoundPlaybackHandler;
                            if (oCDHandler != null) {
                                oCDHandler.removeCallbacksAndMessages((Object) null);
                                keyguardViewMediator.mSoundPlaybackHandler.getOcdMessageQueue().quit(true);
                                keyguardViewMediator.mSoundPlaybackHandler = null;
                            }
                        }
                        if (this.this$0.mOplusKeyguardViewMediator.isReceivedFindPhoneBroadcast(intent.getAction(), this.this$0.mShowing)) {
                            KeyguardViewMediator keyguardViewMediator3 = this.this$0;
                            if (keyguardViewMediator3.mShowing) {
                                keyguardViewMediator3.resetStateLocked();
                            } else {
                                keyguardViewMediator3.doKeyguardLocked(null, true);
                            }
                        }
                        if ("com.android.keyguard.disable_esim".equals(intent.getAction())) {
                            Log.d("KeyguardViewMediator", "received com.android.keyguard.disable_esim");
                            KeyguardViewMediator keyguardViewMediator4 = this.this$0;
                            if (keyguardViewMediator4.mShowing) {
                                keyguardViewMediator4.resetStateLocked();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        AnonymousClass14 anonymousClass14 = new AnonymousClass14(getHandlerLooper());
        this.mHandler = anonymousClass14;
        AnonymousClass15 anonymousClass15 = new AnonymousClass15();
        anonymousClass15.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardGoingAwayRunnable = anonymousClass15;
        this.mContext = context;
        this.mUserTracker = userTracker;
        this.mFalsingCollector = falsingCollector;
        this.mLockPatternUtils = lockPatternUtils;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mKeyguardViewControllerLazy = lazy;
        this.mDismissCallbackRegistry = dismissCallbackRegistry;
        this.mNotificationShadeDepthController = lazy3;
        this.mUiBgExecutor = executor;
        this.mUpdateMonitor = keyguardUpdateMonitor;
        this.mPM = powerManager;
        this.mTrustManager = trustManager;
        this.mUserSwitcherController = userSwitcherController;
        this.mSystemSettings = systemSettings;
        this.mSystemClock = systemClock;
        this.mProcessWrapper = processWrapper;
        this.mSystemPropertiesHelper = systemPropertiesHelper;
        this.mStatusBarService = iStatusBarService;
        this.mKeyguardDisplayManager = keyguardDisplayManager;
        this.mShadeController = lazy4;
        dumpManager.registerDumpable(this);
        this.mKeyguardTransitions = keyguardTransitions;
        this.mNotificationShadeWindowControllerLazy = lazy5;
        deviceConfigProxy.getClass();
        this.mShowHomeOverLockscreen = DeviceConfig.getBoolean("systemui", "nav_bar_handle_show_over_lockscreen", true);
        KeyguardViewMediator$$ExternalSyntheticLambda12 keyguardViewMediator$$ExternalSyntheticLambda12 = new KeyguardViewMediator$$ExternalSyntheticLambda12();
        keyguardViewMediator$$ExternalSyntheticLambda12.f$0 = anonymousClass14;
        VarHandle.storeStoreFence();
        DeviceConfig.addOnPropertiesChangedListener("systemui", keyguardViewMediator$$ExternalSyntheticLambda12, anonymousClass1);
        KeyguardViewMediator$$ExternalSyntheticLambda13 keyguardViewMediator$$ExternalSyntheticLambda13 = new KeyguardViewMediator$$ExternalSyntheticLambda13();
        keyguardViewMediator$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        this.mInGestureNavigationMode = QuickStepContract.isGesturalMode(navigationModeController.addListener(keyguardViewMediator$$ExternalSyntheticLambda13));
        this.mDozeParameters = dozeParameters;
        this.mSelectedUserInteractor = selectedUserInteractor;
        this.mKeyguardInteractor = keyguardInteractor;
        this.mTransitionBootInteractor = keyguardTransitionBootInteractor;
        this.mCommunalSceneInteractor = lazy11;
        this.mCommunalSettingsInteractor = lazy12;
        this.mStatusBarStateController = sysuiStatusBarStateController;
        sysuiStatusBarStateController.addCallback(this);
        this.mKeyguardStateController = keyguardStateController;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) anonymousClass11);
        this.mKeyguardUnlockAnimationControllerLazy = lazy2;
        this.mScreenOffAnimationController = screenOffAnimationController;
        this.mInteractionJankMonitor = interactionJankMonitor;
        this.mDreamOverlayStateController = dreamOverlayStateController;
        this.mJavaAdapter = javaAdapter;
        this.mWallpaperRepository = wallpaperRepository;
        this.mActivityTransitionAnimator = lazy6;
        this.mScrimControllerLazy = lazy7;
        this.mActivityTaskManagerService = iActivityTaskManager;
        this.mPowerButtonY = context.getResources().getDimensionPixelSize(R.dimen.physical_power_button_center_screen_location_y);
        this.mWindowCornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(context);
        this.mDreamOpenAnimationDuration = (int) LockscreenToDreamingTransitionViewModel.DREAMING_ANIMATION_DURATION_MS;
        this.mUiEventLogger = uiEventLogger;
        this.mSessionTracker = sessionTracker;
        this.mDreamViewModel = lazy8;
        this.mCommunalTransitionViewModel = lazy9;
        this.mApplicationScope = coroutineScope;
        this.mOrderUnlockAndWake = context.getResources().getBoolean(android.R.bool.config_supportsHardwareMicToggle);
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "show keyguard");
        this.mShowKeyguardWakeLock = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
        this.mOplusKeyguardViewMediator = oplusKeyguardViewMediatorEx;
        oplusKeyguardViewMediatorEx.init(this, keyguardUpdateMonitor, lockPatternUtils, keyguardStateController, anonymousClass14);
        this.mOplusKeyguardAppearAnimController = iOplusKeyguardAppearAnimController;
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isLihgtOsLowLevel() && (KeyguardFeatureOption.sKeyguardLightOsLevel < 1 || !ScrimUtil.isBAnimLevel(false))) {
            z = false;
        }
        this.mUseOcdSoundPlaybackHandler = z;
        if (z) {
            this.mSoundPlaybackHandler = new OCDHandler(QueueManager.messageQueueCreate("KeyguardSoundPlayback", QueueAttr.QUEUE_FG_TIME, (DispatchQueue) null));
        }
        this.mUiLatencyStatsManager = optional;
    }

    private Consumer<TransitionStep> getFinishedCallbackConsumer() {
        KeyguardViewMediator$$ExternalSyntheticLambda1 keyguardViewMediator$$ExternalSyntheticLambda1 = new KeyguardViewMediator$$ExternalSyntheticLambda1(0);
        keyguardViewMediator$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        return keyguardViewMediator$$ExternalSyntheticLambda1;
    }

    private Consumer<TransitionStep> getFinishedCallbackConsumerForDream() {
        this.mIsKeyguardStateRelevantToDream = false;
        return getFinishedCallbackConsumer();
    }

    private Looper getHandlerLooper() {
        DisplayComponentRepositoryFlag.INSTANCE.getClass();
        return Looper.getMainLooper();
    }

    private Consumer<Float> getRemoteSurfaceAlphaApplier() {
        KeyguardViewMediator$$ExternalSyntheticLambda1 keyguardViewMediator$$ExternalSyntheticLambda1 = new KeyguardViewMediator$$ExternalSyntheticLambda1(1);
        keyguardViewMediator$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        return keyguardViewMediator$$ExternalSyntheticLambda1;
    }

    private synchronized Executor getStatusBarDisableExecutor() {
        try {
            if (this.mStatusBarDisableExecutor == null) {
                this.mStatusBarDisableExecutor = Executors.newSingleThreadExecutor(new KeyguardViewMediator$$ExternalSyntheticLambda19());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mStatusBarDisableExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWallpaperSupportsAmbientMode(boolean z) {
        this.mWallpaperSupportsAmbientMode = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void adjustStatusBarLocked(boolean r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.KeyguardViewMediator.adjustStatusBarLocked(boolean, boolean):void");
    }

    public final void cancelKeyguardExitAnimation() {
        Trace.beginSection("KeyguardViewMediator#cancelKeyguardExitAnimation");
        AnonymousClass14 anonymousClass14 = this.mHandler;
        anonymousClass14.sendMessage(anonymousClass14.obtainMessage(19));
        Trace.endSection();
    }

    public final InteractionJankMonitor.Configuration.Builder createInteractionJankMonitorConf(int i, String str) {
        InteractionJankMonitor.Configuration.Builder builderWithView = InteractionJankMonitor.Configuration.Builder.withView(i, ((KeyguardViewController) this.mKeyguardViewControllerLazy.get()).getViewRootImpl().getView());
        return str != null ? builderWithView.setTag(str) : builderWithView;
    }

    public final void customPlaySoundsForUnlock() {
        if (!TelephonyManager.EXTRA_STATE_IDLE.equals(this.mPhoneState) || this.mHasPlayUnLockSound) {
            return;
        }
        if (!this.mOplusKeyguardViewMediator.getInterruptPlayUnlockSound()) {
            playSound(this.mUnlockSoundId);
        }
        this.mHasPlayUnLockSound = true;
    }

    public final boolean dismiss(IKeyguardDismissCallback iKeyguardDismissCallback, CharSequence charSequence) {
        if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway) {
            Log.i("KeyguardViewMediator", "Ignoring dismiss because we're already going away.");
            return true;
        }
        DismissMessage dismissMessage = new DismissMessage();
        dismissMessage.mCallback = iKeyguardDismissCallback;
        dismissMessage.mMessage = charSequence;
        VarHandle.storeStoreFence();
        this.mHandler.obtainMessage(11, dismissMessage).sendToTarget();
        if (iKeyguardDismissCallback == null) {
            return false;
        }
        this.mOplusKeyguardViewMediator.dismiss();
        return false;
    }

    public void doDelayedKeyguardAction(int i) {
        Fragment$5$$ExternalSyntheticOutline0.m(this.mDelayedShowingSequence, "KeyguardViewMediator", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "received DELAYED_KEYGUARD_ACTION with seq = ", ", mDelayedShowingSequence = "));
        synchronized (this) {
            try {
                if (this.mDelayedShowingSequence == i) {
                    doKeyguardLocked(null, !this.mUpdateMonitor.mIsDreaming);
                }
                this.mLockLater = false;
                this.mOplusKeyguardViewMediator.setLockLater(false);
                this.mOplusKeyguardViewMediator.setLockLaterForFullscreenAod(this.mLockLater);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void doKeyguardForChildProfilesLocked() {
        for (UserInfo userInfo : this.mUserTracker.getUserProfiles()) {
            if (userInfo.isEnabled()) {
                int i = userInfo.id;
                if (this.mLockPatternUtils.isSeparateProfileChallengeEnabled(i)) {
                    this.mTrustManager.setDeviceLockedForUser(i, true);
                }
            }
        }
    }

    public final void doKeyguardLaterLocked(long j) {
        if (this.mOplusKeyguardViewMediator.checkFullscreenAodDelay(this.mDelayedShowingSequence, j)) {
            Log.d("KeyguardViewMediator", "doKeyguardLaterLocked is return");
            return;
        }
        int i = 1;
        int i2 = this.mDelayedShowingSequence + 1;
        this.mDelayedShowingSequence = i2;
        SystemClockImpl systemClockImpl = (SystemClockImpl) this.mSystemClock;
        systemClockImpl.getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime() + j;
        KeyguardViewMediator$$ExternalSyntheticLambda24 keyguardViewMediator$$ExternalSyntheticLambda24 = this.mSetDelayedKeyguardAlarmRunnable;
        if (keyguardViewMediator$$ExternalSyntheticLambda24 != null) {
            SystemUIThreadUtil.removeCallbacksInWorkThread(keyguardViewMediator$$ExternalSyntheticLambda24);
        }
        KeyguardViewMediator$$ExternalSyntheticLambda24 keyguardViewMediator$$ExternalSyntheticLambda242 = new KeyguardViewMediator$$ExternalSyntheticLambda24();
        keyguardViewMediator$$ExternalSyntheticLambda242.f$0 = this;
        keyguardViewMediator$$ExternalSyntheticLambda242.f$1 = i2;
        keyguardViewMediator$$ExternalSyntheticLambda242.f$2 = jElapsedRealtime;
        VarHandle.storeStoreFence();
        this.mSetDelayedKeyguardAlarmRunnable = keyguardViewMediator$$ExternalSyntheticLambda242;
        SystemUIThreadUtil.runOnWorkThread(keyguardViewMediator$$ExternalSyntheticLambda242);
        KgdLogUtil.d("KeyguardViewMediator", "doKeyguardLaterLocked post alarm, timeout=" + j + ", seq=" + i2 + ", when=" + jElapsedRealtime);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (UserInfo userInfo : this.mUserTracker.getUserProfiles()) {
            if (userInfo.isEnabled()) {
                int i3 = userInfo.id;
                if (this.mLockPatternUtils.isSeparateProfileChallengeEnabled(i3)) {
                    long lockTimeout = getLockTimeout(i3);
                    if (lockTimeout == 0) {
                        doKeyguardForChildProfilesLocked();
                    } else {
                        arrayList.add(Integer.valueOf(i3));
                        systemClockImpl.getClass();
                        arrayList2.add(Long.valueOf(android.os.SystemClock.elapsedRealtime() + lockTimeout));
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int i4 = this.mDelayedProfileShowingSequence + 1;
        this.mDelayedProfileShowingSequence = i4;
        ArrayList arrayList3 = new ArrayList(arrayList);
        ArrayList arrayList4 = new ArrayList(arrayList2);
        KeyguardViewMediator$$ExternalSyntheticLambda14 keyguardViewMediator$$ExternalSyntheticLambda14 = this.mSetDelayedProfileLockAlarmsRunnable;
        if (keyguardViewMediator$$ExternalSyntheticLambda14 != null) {
            SystemUIThreadUtil.removeCallbacksInWorkThread(keyguardViewMediator$$ExternalSyntheticLambda14);
        }
        KeyguardViewMediator$$ExternalSyntheticLambda14 keyguardViewMediator$$ExternalSyntheticLambda142 = new KeyguardViewMediator$$ExternalSyntheticLambda14(i);
        keyguardViewMediator$$ExternalSyntheticLambda142.f$0 = this;
        keyguardViewMediator$$ExternalSyntheticLambda142.f$1 = arrayList3;
        keyguardViewMediator$$ExternalSyntheticLambda142.f$2 = arrayList4;
        keyguardViewMediator$$ExternalSyntheticLambda142.f$3 = i4;
        VarHandle.storeStoreFence();
        this.mSetDelayedProfileLockAlarmsRunnable = keyguardViewMediator$$ExternalSyntheticLambda142;
        SystemUIThreadUtil.runOnWorkThread(keyguardViewMediator$$ExternalSyntheticLambda142);
        KgdLogUtil.d("KeyguardViewMediator", "doKeyguardLaterForChildProfilesLocked post, count=" + arrayList.size() + ", seq=" + i4);
    }

    public final void doKeyguardLocked(Bundle bundle, boolean z) {
        boolean z2 = this.mKeyguardGoingAwayClearedOnSleep;
        this.mKeyguardGoingAwayClearedOnSleep = false;
        if (bundle != null && bundle.getBoolean("extra_trigger_hub")) {
            if (!((Boolean) ((CommunalSettingsInteractor) this.mCommunalSettingsInteractor.get()).getAutoOpenEnabled().getValue()).booleanValue()) {
                Log.d("KeyguardViewMediator", "going to sleep due to power button press");
                this.mPM.goToSleep(android.os.SystemClock.uptimeMillis(), 4, 0);
                return;
            }
            ((CommunalSceneInteractor) this.mCommunalSceneInteractor.get()).showHubFromPowerButton();
        }
        int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
        if (bundle != null && bundle.getBinder("onSwitchCallback") != null) {
            IRemoteCallback iRemoteCallbackAsInterface = IRemoteCallback.Stub.asInterface(bundle.getBinder("onSwitchCallback"));
            LockNowCallback lockNowCallback = new LockNowCallback();
            lockNowCallback.mUserId = selectedUserId;
            lockNowCallback.mRemoteCallback = iRemoteCallbackAsInterface;
            VarHandle.storeStoreFence();
            synchronized (this.mLockNowCallbacks) {
                this.mLockNowCallbacks.add(lockNowCallback);
            }
            ExifInterface$$ExternalSyntheticOutline1.m(selectedUserId, "LockNowCallback required for user: ", "KeyguardViewMediator");
        }
        if (!this.mExternallyEnabled && !this.mLockPatternUtils.isUserInLockdown(this.mSelectedUserInteractor.getSelectedUserId())) {
            Log.d("KeyguardViewMediator", "doKeyguard: not showing because externally disabled");
            notifyLockNowCallback();
            this.mNeedToReshowWhenReenabled = true;
            return;
        }
        if (this.mShowing && ((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing) {
            if (!this.mPM.isInteractive() || this.mHiding) {
                Log.e("KeyguardViewMediator", "doKeyguard: already showing, but re-showing because we're interactive or were in the middle of hiding.");
                notifyLockNowCallback();
            } else {
                boolean z3 = (!z2 || this.mSurfaceBehindRemoteAnimationRunning || this.mSurfaceBehindRemoteAnimationRequested || this.mHandler.hasMessages(12)) ? false : true;
                if (!((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway && !z3) {
                    Log.d("KeyguardViewMediator", "doKeyguard: not showing (instead, resetting) because it is already showing, we're interactive, we were not previously hiding. It should be safe to short-circuit here.");
                    if (z) {
                        AnonymousClass14 anonymousClass14 = this.mHandler;
                        Log.d("KeyguardViewMediator", "resetStateLocked");
                        OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = this.mOplusKeyguardViewMediator;
                        if (oplusKeyguardViewMediatorEx.isKeyguardDoneDelayForMultiUserSwitch) {
                            oplusKeyguardViewMediatorEx.resetKeyguardDoneDelayForMultiUserSwitchIfNeeded();
                        }
                        anonymousClass14.sendMessage(anonymousClass14.obtainMessage(3, 0, 0));
                    }
                    notifyLockNowCallback();
                    this.mOplusKeyguardViewMediator.setKeyguardDone(false);
                    return;
                }
                StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("doKeyguard: we're still showing, but going away. Re-show the keyguard rather than short-circuiting and resetting.  scene1:", ",away:", z3);
                sbM.append(((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway);
                Log.e("KeyguardViewMediator", sbM.toString());
            }
        }
        boolean z4 = this.mUpdateMonitor.getEx().isSimPinSecure() || ((SubscriptionManager.isValidSubscriptionId(this.mUpdateMonitor.getNextSubIdForState(1)) || SubscriptionManager.isValidSubscriptionId(this.mUpdateMonitor.getNextSubIdForState(7))) && !SystemProperties.getBoolean("keyguard.no_require_sim", true));
        if (!z4 && (shouldWaitForProvisioning() || this.mOplusKeyguardViewMediator.notShowKeyguardForFactoryVersion(this.mLockPatternUtils))) {
            Log.d("KeyguardViewMediator", "doKeyguard: not showing because device isn't provisioned and the sim is not locked or missing");
            notifyLockNowCallback();
            return;
        }
        boolean z5 = bundle != null && bundle.getBoolean("force_show", false);
        if (this.mLockPatternUtils.isLockScreenDisabled(this.mSelectedUserInteractor.getSelectedUserId()) && !z4 && !z5) {
            Log.d("KeyguardViewMediator", "doKeyguard: not showing because lockscreen is off");
            notifyLockNowCallback();
            return;
        }
        this.mOplusKeyguardViewMediator.setKeyguardDone(false);
        Log.d("KeyguardViewMediator", "doKeyguard: showing the lock screen");
        synchronized (this) {
            IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.mLastFinishedCallback;
            if (iRemoteAnimationFinishedCallback != null) {
                try {
                    iRemoteAnimationFinishedCallback.onAnimationFinished();
                } catch (RemoteException e) {
                    KgdLogUtil.w("KeyguardViewMediator", "Failed to call onAnimationFinished: " + e);
                }
                this.mLastFinishedCallback = null;
                this.mHasPlayUnLockSound = false;
            } else {
                this.mLastFinishedCallback = null;
                this.mHasPlayUnLockSound = false;
            }
        }
        showKeyguard(bundle);
        NotificationCommHelper.Companion.getInstance().updateLastGoKeyguardTime();
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.print("  mSystemReady: ");
        printWriter.println(this.mSystemReady);
        printWriter.print("  mBootCompleted: ");
        printWriter.println(this.mBootCompleted);
        printWriter.print("  mBootSendUserPresent: ");
        printWriter.println(this.mBootSendUserPresent);
        printWriter.print("  mExternallyEnabled: ");
        printWriter.println(this.mExternallyEnabled);
        printWriter.print("  mShuttingDown: ");
        printWriter.println(this.mShuttingDown);
        printWriter.print("  mNeedToReshowWhenReenabled: ");
        printWriter.println(this.mNeedToReshowWhenReenabled);
        printWriter.print("  mShowing: ");
        printWriter.println(this.mShowing);
        printWriter.print("  mInputRestricted: ");
        printWriter.println(this.mInputRestricted);
        printWriter.print("  mOccluded: ");
        printWriter.println(this.mOccluded);
        printWriter.print("  mDelayedShowingSequence: ");
        printWriter.println(this.mDelayedShowingSequence);
        printWriter.print("  mDeviceInteractive: ");
        printWriter.println(this.mDeviceInteractive);
        printWriter.print("  mGoingToSleep: ");
        printWriter.println(this.mGoingToSleep);
        printWriter.print("  mHiding: ");
        printWriter.println(this.mHiding);
        printWriter.print("  mDozing: ");
        printWriter.println(this.mDozing);
        printWriter.print("  mAodShowing: ");
        printWriter.println(this.mAodShowing);
        printWriter.print("  mWaitingUntilKeyguardVisible: ");
        printWriter.println(this.mWaitingUntilKeyguardVisible);
        printWriter.print("  mKeyguardDonePendingForUser: ");
        printWriter.println(this.mKeyguardDonePendingForUser);
        printWriter.print("  mHideAnimationRun: ");
        printWriter.println(this.mHideAnimationRun);
        printWriter.print("  mPendingReset: ");
        printWriter.println(this.mPendingReset);
        printWriter.print("  mPendingLock: ");
        printWriter.println(this.mPendingLock);
        printWriter.print("  wakeAndUnlocking: ");
        printWriter.println(this.mWakeAndUnlocking);
        printWriter.print("  mPendingPinLock: ");
        printWriter.println(this.mPendingPinLock);
        printWriter.print("  mPowerGestureIntercepted: ");
        printWriter.println(this.mPowerGestureIntercepted);
    }

    public final void exitKeyguardAndFinishSurfaceBehindRemoteAnimation() {
        Log.d("KeyguardViewMediator", "exitKeyguardAndFinishSurfaceBehindRemoteAnimation, mSurfaceBehindRemoteAnimationRunning:" + this.mSurfaceBehindRemoteAnimationRunning + ", mSurfaceBehindRemoteAnimationRequested:" + this.mSurfaceBehindRemoteAnimationRequested + ", showKeyguard:false");
        boolean z = this.mSurfaceBehindRemoteAnimationRunning;
        OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = this.mOplusKeyguardViewMediator;
        if (!z && !this.mSurfaceBehindRemoteAnimationRequested) {
            Log.d("KeyguardViewMediator", "skip onKeyguardExitRemoteAnimationFinished showKeyguard=false surfaceAnimationRunning=" + this.mSurfaceBehindRemoteAnimationRunning + " surfaceAnimationRequested=" + this.mSurfaceBehindRemoteAnimationRequested);
            oplusKeyguardViewMediatorEx.exitKeyguardAndFinishSurfaceBehindRemoteAnimation();
            return;
        }
        Trace.traceBegin(8L, "onKeyguardExitRemoteAnimationFinished");
        ((StatusBarKeyguardViewManager) ((KeyguardViewController) this.mKeyguardViewControllerLazy.get())).mShadeLockscreenInteractor.blockExpansionForCurrentTouch();
        boolean z2 = this.mShowing;
        InteractionJankMonitor.getInstance().end(29);
        oplusKeyguardViewMediatorEx.onKeyguardExitRemoteAnimationFinished(this.mIsKeyguardExitAnimationCanceled);
        KeyguardViewMediator$$ExternalSyntheticLambda11 keyguardViewMediator$$ExternalSyntheticLambda11 = new KeyguardViewMediator$$ExternalSyntheticLambda11(0);
        keyguardViewMediator$$ExternalSyntheticLambda11.f$0 = this;
        keyguardViewMediator$$ExternalSyntheticLambda11.f$1 = z2;
        VarHandle.storeStoreFence();
        postAfterTraversal(keyguardViewMediator$$ExternalSyntheticLambda11);
        Trace.traceEnd(8L);
    }

    public final void finishSurfaceBehindRemoteAnimation(boolean z) {
        ((KeyguardUnlockAnimationController) this.mKeyguardUnlockAnimationControllerLazy.get()).notifyFinishedKeyguardExitAnimation(z);
        this.mSurfaceBehindRemoteAnimationRequested = false;
        this.mSurfaceBehindRemoteAnimationRunning = false;
        ((KeyguardStateControllerImpl) this.mKeyguardStateController).notifyKeyguardGoingAway(false);
        this.mUpdateMonitor.setKeyguardGoingAway(false);
        SurfaceTransition.Params params = this.mSurfaceBehindRemoteParams;
        if (params != null && params.hasFinishedCallback()) {
            try {
                this.mSurfaceBehindRemoteParams.invokeCallback();
            } finally {
                try {
                } finally {
                }
            }
        }
        if (z) {
            this.mKeyguardInteractor.showKeyguard();
        }
        this.mOplusKeyguardViewMediator.finishSurfaceBehindRemoteAnimation(z);
    }

    public final void finishUnoccludeAnimation() {
        IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.mUnoccludeFinishedCallback;
        if (iRemoteAnimationFinishedCallback == null) {
            return;
        }
        try {
            iRemoteAnimationFinishedCallback.onAnimationFinished();
            this.mUnoccludeFinishedCallback = null;
        } catch (RemoteException e) {
            Log.e("KeyguardViewMediator", "Wasn't able to callback", e);
        }
        this.mInteractionJankMonitor.end(64);
    }

    public IRemoteAnimationRunner getAppearAnimationRunner() {
        IRemoteAnimationRunner.Stub appearRunner = this.mOplusKeyguardAppearAnimController.getAppearRunner();
        if (appearRunner == null) {
            appearRunner = this.mAppearAnimationRunner;
        }
        return OplusKgdRemoteAnimationRunner.validatingRemoteAnimationRunner(appearRunner, this, (KeyguardViewController) this.mKeyguardViewControllerLazy.get());
    }

    public int getDelayedShowingSequence() {
        return this.mDelayedShowingSequence;
    }

    public IRemoteAnimationRunner getExitAnimationRunner() {
        return new AnonymousClass19(this.mExitAnimationRunner);
    }

    public IRemoteTransition getExitTransition() {
        return new AnonymousClass18(this.mExitTransition);
    }

    public boolean getHideAnimationRunState() {
        return this.mHideAnimationRun;
    }

    public final long getLockTimeout(int i) {
        long jLockAfterTimeout = this.mOplusKeyguardViewMediator.lockAfterTimeout(this.mContext.getContentResolver());
        if (!this.mLockPatternUtils.isSecure(i)) {
            jLockAfterTimeout = 5000;
        }
        long maximumTimeToLock = this.mLockPatternUtils.getDevicePolicyManager().getMaximumTimeToLock(null, i);
        return maximumTimeToLock <= 0 ? jLockAfterTimeout : Math.max(Math.min(maximumTimeToLock - Math.max(this.mSystemSettings.getIntForUser("screen_off_timeout", 30000, i), 0L), jLockAfterTimeout), 0L);
    }

    public IRemoteAnimationRunner getOccludeAnimationRunner() {
        return new AnonymousClass19(this.mOccludeAnimationRunner);
    }

    public IRemoteAnimationRunner getOccludeByDreamAnimationRunner() {
        return new AnonymousClass19(this.mOccludeByDreamAnimationRunner);
    }

    public IRemoteTransition getOccludeTransition() {
        return new AnonymousClass18(this.mOccludeTransition);
    }

    public IRemoteAnimationRunner getUnoccludeAnimationRunner() {
        return new AnonymousClass19(this.mUnoccludeAnimationRunner);
    }

    public ViewMediatorCallback getViewMediatorCallback() {
        return this.mViewMediatorCallback;
    }

    public void handleBeforeUserSwitching(int i, Runnable runnable) {
        Log.d("KeyguardViewMediator", String.format("onBeforeUserSwitching %d", Integer.valueOf(i)));
        synchronized (this) {
            try {
                this.mHandler.removeCallbacksAndMessages(this.mDismissToken);
                this.mHandler.removeMessages(12);
                this.mHandler.removeMessages(11);
                this.mHandler.removeMessages(2);
                this.mIsKeyguardExitAnimationCanceled = true;
                notifyTrustedChangedLocked(this.mUpdateMonitor.getUserHasTrust(i));
                Log.d("KeyguardViewMediator", "setCurrentUser mShowing:" + this.mShowing + ", newUserId:" + i);
                notifyDefaultDisplayCallbacks(this.mShowing);
                this.mOplusKeyguardViewMediator.setMultiUserBeginSwitch(true);
                resetKeyguardDonePendingLocked();
                adjustStatusBarLocked(false, false);
                ((KeyguardStateControllerImpl) this.mKeyguardStateController).notifyKeyguardGoingAway(false);
                this.mUpdateMonitor.setKeyguardGoingAway(false);
                this.mKeyguardGoingAwayClearedOnSleep = false;
                if (!this.mLockPatternUtils.isSecure(i) || this.mShowing || this.mOplusKeyguardViewMediator.isMultiUserSwitching()) {
                    resetStateLocked();
                } else {
                    doKeyguardLocked(null, true);
                }
                runnable.run();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void handleHide() {
        Trace.beginSection("KeyguardViewMediator#handleHide");
        if (this.mAodShowing) {
            PowerManager powerManager = this.mPM;
            ((SystemClockImpl) this.mSystemClock).getClass();
            powerManager.wakeUp(android.os.SystemClock.uptimeMillis(), 4, "com.android.systemui:BOUNCER_DOZING");
        }
        synchronized (this) {
            try {
                Log.d("KeyguardViewMediator", "handleHide");
                boolean z = true;
                this.mHiding = true;
                if (this.mHandler.hasMessages(3)) {
                    KgdLogUtil.i("KeyguardViewMediator", "handleHide remove pending RESET");
                    this.mHandler.removeMessages(3);
                }
                if (this.mOplusKeyguardViewMediator.handleHide(this.mKeyguardGoingAwayRunnable, this.mHideAnimation, this.mShowing, this.mOccluded)) {
                    return;
                }
                if (!this.mWakeAndUnlocking) {
                    if (!this.mStatusBarStateController.isDreaming() || !this.mPM.isInteractive()) {
                        z = false;
                    }
                    setUnlockAndWakeFromDream(0, z);
                }
                if (!this.mBootCompleted || ((!this.mShowing || this.mOccluded) && !this.mUnlockingAndWakingFromDream)) {
                    KeyguardViewController keyguardViewController = (KeyguardViewController) this.mKeyguardViewControllerLazy.get();
                    ((SystemClockImpl) this.mSystemClock).getClass();
                    ((StatusBarKeyguardViewManager) keyguardViewController).hide(android.os.SystemClock.uptimeMillis() + this.mHideAnimation.getStartOffset(), this.mHideAnimation.getDuration());
                    onKeyguardExitFinished("Hiding keyguard while occluded. Just hide the keyguard view and exit.");
                } else {
                    if (this.mUnlockingAndWakingFromDream) {
                        Log.d("KeyguardViewMediator", "hiding keyguard before waking from dream");
                    }
                    this.mLastHideRequest = this.mLastShowRequest;
                    this.mKeyguardGoingAwayRunnable.run();
                }
                if ((this.mDreamOverlayShowing || this.mUpdateMonitor.mIsDreaming) && !this.mOrderUnlockAndWake) {
                    PowerManager powerManager2 = this.mPM;
                    ((SystemClockImpl) this.mSystemClock).getClass();
                    powerManager2.wakeUp(android.os.SystemClock.uptimeMillis(), 4, "com.android.systemui:UNLOCK_DREAMING");
                }
                Trace.endSection();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void handleKeyguardDone() {
        Trace.beginSection("KeyguardViewMediator#handleKeyguardDone");
        int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
        Executor executor = this.mUiBgExecutor;
        KeyguardViewMediator$$ExternalSyntheticLambda2 keyguardViewMediator$$ExternalSyntheticLambda2 = new KeyguardViewMediator$$ExternalSyntheticLambda2(1);
        keyguardViewMediator$$ExternalSyntheticLambda2.f$0 = this;
        keyguardViewMediator$$ExternalSyntheticLambda2.f$1 = selectedUserId;
        VarHandle.storeStoreFence();
        executor.execute(keyguardViewMediator$$ExternalSyntheticLambda2);
        Log.d("KeyguardViewMediator", "handleKeyguardDone");
        this.mOplusKeyguardViewMediator.handleKeyguardDone();
        synchronized (this) {
            resetKeyguardDonePendingLocked();
        }
        if (this.mGoingToSleep) {
            this.mUpdateMonitor.clearFingerprintRecognized(selectedUserId);
            Log.i("KeyguardViewMediator", "Device is going to sleep, aborting keyguardDone");
        } else {
            setPendingLock(false);
            this.mOplusKeyguardViewMediator.setKeyguardDone(true);
            handleHide();
            this.mKeyguardInteractor.keyguardDoneAnimationsFinished();
            if (!this.mOplusKeyguardViewMediator.shouldKeepFingerprintRecognizedOnKeyguardDone()) {
                this.mUpdateMonitor.clearFingerprintRecognized(selectedUserId);
            }
        }
        Trace.endSection();
    }

    public final void handleShowInner(Bundle bundle) {
        boolean z = bundle != null && bundle.getBoolean("show_dismissible", false);
        int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
        if (z) {
            this.mUpdateMonitor.tryForceIsDismissibleKeyguard();
        } else if (this.mLockPatternUtils.isSecure(selectedUserId)) {
            this.mLockPatternUtils.getDevicePolicyManager().reportKeyguardSecured(selectedUserId);
        }
        synchronized (this) {
            try {
                if (!this.mSystemReady) {
                    Log.d("KeyguardViewMediator", "ignoring handleShow because system is not ready.");
                    notifyLockNowCallback();
                    this.mShowKeyguardWakeLock.release();
                    return;
                }
                KeyguardFeatureOption.INSTANCE.getClass();
                if (KeyguardFeatureOption.isSupportSidefps() && this.mUpdateMonitor.isFingerprintAuthenticated()) {
                    Log.d("KeyguardViewMediator", "ignoring handleShow because isFingerprintAuthSucceed.");
                    notifyLockNowCallback();
                    this.mShowKeyguardWakeLock.release();
                    return;
                }
                Log.d("KeyguardViewMediator", KeyguardRapidUnlockUtils.KEYGUARD_HANDLE_SHOW_REASON);
                this.mOplusKeyguardViewMediator.handleShow();
                this.mKeyguardExitTransition = null;
                this.mWakeAndUnlocking = false;
                setUnlockAndWakeFromDream(1, false);
                boolean z2 = this.mHiding || ((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway || (!this.mIsKeyguardExitAnimationCanceled && this.mShowing) || this.mHandler.hasMessages(12);
                if (z2) {
                    Log.d("KeyguardViewMediator", "Forcing setShowingLocked because one of these is true:mHiding=" + this.mHiding + ", keyguardGoingAway=" + ((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway + ", which means we're showing in the middle of hiding.");
                }
                if (this.mHandler.hasMessages(12)) {
                    KgdLogUtil.i("KeyguardViewMediator", "handleShowInner remove msg");
                    this.mHandler.removeMessages(12);
                }
                setShowingLocked("handleShowInner", true, z2);
                this.mHiding = false;
                this.mIsKeyguardExitAnimationCanceled = true;
                this.mHandler.removeMessages(12);
                this.mHandler.removeMessages(2);
                this.mKeyguardInteractor.showKeyguard();
                ((ShadeController) this.mShadeController.get()).instantCollapseShade();
                ((KeyguardStateControllerImpl) this.mKeyguardStateController).notifyKeyguardGoingAway(false);
                ((StatusBarKeyguardViewManager) ((KeyguardViewController) this.mKeyguardViewControllerLazy.get())).show$2();
                resetKeyguardDonePendingLocked();
                this.mHideAnimationRun = false;
                adjustStatusBarLocked(false, false);
                userActivity();
                this.mUpdateMonitor.setKeyguardGoingAway(false);
                ((KeyguardViewController) this.mKeyguardViewControllerLazy.get()).setKeyguardGoingAwayState(false);
                this.mShowKeyguardWakeLock.release();
                setPendingLock(false);
                this.mKeyguardDisplayManager.show();
                scheduleNonStrongBiometricIdleTimeout();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void handleStartKeyguardExitAnimation(OplusStartKeyguardExitAnimParams oplusStartKeyguardExitAnimParams) {
        Trace.beginSection("KeyguardViewMediator#handleStartKeyguardExitAnimation");
        try {
            handleStartKeyguardExitAnimationInner(oplusStartKeyguardExitAnimParams);
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x031d A[Catch: all -> 0x00e3, TryCatch #2 {, blocks: (B:32:0x00c0, B:34:0x00c9, B:36:0x00cd, B:38:0x00d5, B:40:0x00db, B:46:0x00ee, B:48:0x00f9, B:49:0x0106, B:45:0x00e7, B:51:0x0109, B:53:0x0125, B:54:0x0131, B:56:0x0140, B:58:0x0146, B:59:0x015e, B:125:0x033d, B:126:0x0342, B:62:0x0173, B:63:0x017c, B:65:0x0186, B:67:0x018e, B:69:0x0194, B:76:0x01a3, B:72:0x019c, B:74:0x01a0, B:77:0x0233, B:79:0x024f, B:80:0x025a, B:82:0x0260, B:84:0x0266, B:86:0x026f, B:87:0x0274, B:89:0x0290, B:91:0x0294, B:92:0x029b, B:95:0x02a4, B:97:0x02ad, B:105:0x02d6, B:107:0x02e1, B:109:0x02e7, B:124:0x0332, B:117:0x0306, B:119:0x0311, B:121:0x0317, B:122:0x031c, B:112:0x02f4, B:114:0x02ff, B:123:0x031d, B:99:0x02b8, B:101:0x02be, B:104:0x02cc, B:111:0x02ed), top: B:139:0x00c0, inners: #0, #1, #3, #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleStartKeyguardExitAnimationInner(com.android.systemui.keyguard.KeyguardViewMediator.OplusStartKeyguardExitAnimParams r11) {
        /*
            Method dump skipped, instructions count: 886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.KeyguardViewMediator.handleStartKeyguardExitAnimationInner(com.android.systemui.keyguard.KeyguardViewMediator$OplusStartKeyguardExitAnimParams):void");
    }

    public void handleUserSwitchComplete(int i) {
        Log.d("KeyguardViewMediator", String.format("onUserSwitchComplete %d", Integer.valueOf(i)));
        this.mOplusKeyguardViewMediator.onUserSwitchComplete(i);
        int i2 = 0;
        if (this.mLockPatternUtils.isSecure(i)) {
            KeyguardViewMediator$$ExternalSyntheticLambda0 keyguardViewMediator$$ExternalSyntheticLambda0 = new KeyguardViewMediator$$ExternalSyntheticLambda0(i2);
            keyguardViewMediator$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mHandler.postDelayed(keyguardViewMediator$$ExternalSyntheticLambda0, this.mDismissToken, 500L);
        }
        Log.d("KeyguardViewMediator", String.format("onUserSwitchComplete, adjustStatusBarLocked  %d", Integer.valueOf(i)));
        adjustStatusBarLocked(false, false);
    }

    public void handleUserSwitching(int i, Runnable runnable) {
        Log.d("KeyguardViewMediator", String.format("onUserSwitching %d", Integer.valueOf(i)));
        synchronized (this) {
            try {
                if (this.mLockPatternUtils.isSecure(i)) {
                    runnable.run();
                } else {
                    dismiss(null, null);
                    runnable.run();
                }
                adjustStatusBarLocked(false, false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void hideLocked() {
        Trace.beginSection("KeyguardViewMediator#hideLocked");
        Log.d("KeyguardViewMediator", "hideLocked");
        if (Looper.myLooper() == Looper.getMainLooper()) {
            handleHide();
        } else {
            AnonymousClass14 anonymousClass14 = this.mHandler;
            anonymousClass14.sendMessageAtFrontOfQueue(anonymousClass14.obtainMessage(2));
        }
        Trace.endSection();
    }

    public final boolean isAnimatingBetweenKeyguardAndSurfaceBehindOrWillBe() {
        return this.mSurfaceBehindRemoteAnimationRunning || ((KeyguardStateControllerImpl) this.mKeyguardStateController).mFlingingToDismissKeyguard;
    }

    public final boolean isSecure(int i) {
        return this.mLockPatternUtils.isSecure(i) || this.mUpdateMonitor.isSimPinSecure();
    }

    public final boolean isShowingAndNotOccluded() {
        return this.mShowing && !this.mOccluded;
    }

    public final void keyguardDone() {
        Trace.beginSection("KeyguardViewMediator#keyguardDone");
        Log.d("KeyguardViewMediator", "keyguardDone()");
        this.mDelayedShowingSequence++;
        userActivity();
        EventLog.writeEvent(70000, 2);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            handleKeyguardDone();
        } else {
            AnonymousClass14 anonymousClass14 = this.mHandler;
            anonymousClass14.sendMessageAtFrontOfQueue(anonymousClass14.obtainMessage(7));
        }
        Trace.endSection();
    }

    public final void keyguardGoingAway(String str) {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mUpdateMonitor;
        if (!keyguardUpdateMonitor.mKeyguardGoingAway && this.mShowing) {
            Fragment$5$$ExternalSyntheticOutline0.m("keyguardGoingAway ", str, "KeyguardViewMediator");
            this.mLastHideRequest = this.mLastShowRequest;
            this.mKeyguardGoingAwayRunnable.run();
        } else {
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("keyguardGoingAway ", str, " not running, because mUpdateMonitor.isKeyguardGoingAway() = ");
            sbM.append(keyguardUpdateMonitor.mKeyguardGoingAway);
            sbM.append(", mShowing = ");
            ChildHelper$$ExternalSyntheticOutline0.m("KeyguardViewMediator", sbM, this.mShowing);
        }
    }

    public final void maybeHandlePendingLock() {
        if (this.mPendingLock) {
            if (this.mScreenOffAnimationController.shouldDelayKeyguardShow()) {
                Log.d("KeyguardViewMediator", "#maybeHandlePendingLock: not handling because the screen off animation's shouldDelayKeyguardShow() returned true. This should be handled soon by #onStartedWakingUp, or by the end actions of the screen off animation.");
            } else if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway) {
                Log.d("KeyguardViewMediator", "#maybeHandlePendingLock: not handling because the keyguard is going away. This should be handled shortly by StatusBar#finishKeyguardFadingAway.");
            } else {
                Log.d("KeyguardViewMediator", "#maybeHandlePendingLock: handling pending lock; locking keyguard.");
                doKeyguardLocked(null, true);
            }
        }
    }

    public final void maybeSendUserPresentBroadcast() {
        boolean z = this.mSystemReady;
        SelectedUserInteractor selectedUserInteractor = this.mSelectedUserInteractor;
        if (z && this.mLockPatternUtils.isLockScreenDisabled(selectedUserInteractor.getSelectedUserId())) {
            sendUserPresentBroadcast();
        } else if (this.mSystemReady && shouldWaitForProvisioning()) {
            this.mLockPatternUtils.userPresent(selectedUserInteractor.getSelectedUserId());
        }
    }

    public final void notifyDefaultDisplayCallbacks(boolean z) {
        KeyguardViewMediator$$ExternalSyntheticLambda11 keyguardViewMediator$$ExternalSyntheticLambda11 = new KeyguardViewMediator$$ExternalSyntheticLambda11(1);
        keyguardViewMediator$$ExternalSyntheticLambda11.f$0 = this;
        keyguardViewMediator$$ExternalSyntheticLambda11.f$1 = z;
        VarHandle.storeStoreFence();
        DejankUtils.whitelistIpcs(keyguardViewMediator$$ExternalSyntheticLambda11);
        updateInputRestrictedLocked();
        Executor executor = this.mUiBgExecutor;
        TrustManager trustManager = this.mTrustManager;
        Objects.requireNonNull(trustManager);
        KeyguardViewMediator$$ExternalSyntheticLambda17 keyguardViewMediator$$ExternalSyntheticLambda17 = new KeyguardViewMediator$$ExternalSyntheticLambda17(0);
        keyguardViewMediator$$ExternalSyntheticLambda17.f$0 = trustManager;
        VarHandle.storeStoreFence();
        executor.execute(keyguardViewMediator$$ExternalSyntheticLambda17);
    }

    public final void notifyLockNowCallback() {
        ArrayList arrayList;
        synchronized (this.mLockNowCallbacks) {
            arrayList = new ArrayList(this.mLockNowCallbacks);
            this.mLockNowCallbacks.clear();
        }
        for (int i = 0; i < arrayList.size(); i++) {
            LockNowCallback lockNowCallback = (LockNowCallback) arrayList.get(i);
            if (lockNowCallback.mUserId != this.mSelectedUserInteractor.getSelectedUserId()) {
                Log.i("KeyguardViewMediator", "Not notifying lockNowCallback due to user mismatch");
            } else {
                Log.i("KeyguardViewMediator", "Notifying lockNowCallback");
                try {
                    lockNowCallback.mRemoteCallback.sendResult((Bundle) null);
                } catch (RemoteException e) {
                    Log.e("KeyguardViewMediator", "Could not issue LockNowCallback sendResult", e);
                }
            }
        }
    }

    public final void notifyTrustedChangedLocked(boolean z) {
        for (int size = this.mKeyguardStateCallbacks.size() - 1; size >= 0; size--) {
            try {
                ((IKeyguardStateCallback) this.mKeyguardStateCallbacks.get(size)).onTrustedChanged(z);
            } catch (RemoteException e) {
                Slog.w("KeyguardViewMediator", "Failed to call notifyTrustedChangedLocked", e);
                if (e instanceof DeadObjectException) {
                    this.mKeyguardStateCallbacks.remove(size);
                }
            }
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void onBootCompleted() {
        synchronized (this) {
            try {
                this.mOplusKeyguardViewMediator.onBootCompleted();
                if (this.mContext.getResources().getBoolean(android.R.bool.config_notificationReviewPermissions)) {
                    this.mUserSwitcherController.schedulePostBootGuestCreation();
                }
                this.mBootCompleted = true;
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    adjustStatusBarLocked(false, true);
                } else {
                    AnonymousClass14 anonymousClass14 = this.mHandler;
                    KeyguardViewMediator$$ExternalSyntheticLambda0 keyguardViewMediator$$ExternalSyntheticLambda0 = new KeyguardViewMediator$$ExternalSyntheticLambda0(2);
                    keyguardViewMediator$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    anonymousClass14.post(keyguardViewMediator$$ExternalSyntheticLambda0);
                }
                if (this.mBootSendUserPresent) {
                    sendUserPresentBroadcast();
                }
                AnonymousClass14 anonymousClass142 = this.mHandler;
                KeyguardViewMediator$$ExternalSyntheticLambda0 keyguardViewMediator$$ExternalSyntheticLambda02 = new KeyguardViewMediator$$ExternalSyntheticLambda0(3);
                keyguardViewMediator$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                anonymousClass142.post(keyguardViewMediator$$ExternalSyntheticLambda02);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozeAmountChanged(float f, float f2) {
        if (this.mAnimatingScreenOff && this.mDozing && f == 1.0f) {
            this.mAnimatingScreenOff = false;
            if (this.mOplusKeyguardViewMediator.isFullScreenAODMode(true)) {
                return;
            }
            setShowingLocked("onDozeAmountChanged", this.mShowing, true);
        }
    }

    public final void onKeyguardExitFinished(String str) {
        Log.d("KeyguardViewMediator", "onKeyguardExitFinished()");
        int i = 0;
        setShowingLocked("onKeyguardExitFinished: ".concat(str), false, false);
        this.mWakeAndUnlocking = false;
        StringBuilder sb = new StringBuilder("notifyDismissSucceeded(");
        DismissCallbackRegistry dismissCallbackRegistry = this.mDismissCallbackRegistry;
        sb.append(dismissCallbackRegistry.mDismissCallbacks.size());
        sb.append(")");
        Log.d("DismissCallbackRegistry", sb.toString());
        int size = dismissCallbackRegistry.mDismissCallbacks.size();
        while (true) {
            size--;
            ArrayList arrayList = dismissCallbackRegistry.mDismissCallbacks;
            if (size < 0) {
                arrayList.clear();
                resetKeyguardDonePendingLocked();
                this.mHideAnimationRun = false;
                adjustStatusBarLocked(false, false);
                sendUserPresentBroadcast();
                this.mKeyguardGoingAwayClearedOnSleep = false;
                OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = this.mOplusKeyguardViewMediator;
                oplusKeyguardViewMediatorEx.onKeyguardExitFinished();
                this.mKeyguardInteractor.dismissKeyguard();
                oplusKeyguardViewMediatorEx.setStartKeyguardExitAnimHandleState(false);
                return;
            }
            DismissCallbackWrapper dismissCallbackWrapper = (DismissCallbackWrapper) arrayList.get(size);
            Executor executor = dismissCallbackRegistry.mUiBgExecutor;
            Objects.requireNonNull(dismissCallbackWrapper);
            DismissCallbackRegistry$$ExternalSyntheticLambda0 dismissCallbackRegistry$$ExternalSyntheticLambda0 = new DismissCallbackRegistry$$ExternalSyntheticLambda0(i);
            dismissCallbackRegistry$$ExternalSyntheticLambda0.f$0 = dismissCallbackWrapper;
            VarHandle.storeStoreFence();
            executor.execute(dismissCallbackRegistry$$ExternalSyntheticLambda0);
        }
    }

    public final void onWakeAndUnlocking(boolean z) {
        if (this.mWakeAndUnlocking && this.mShowing) {
            KgdLogUtil.i("KeyguardViewMediator", "onWakeAndUnlocking , rapid unlock by biometric unlock, return");
            return;
        }
        Trace.beginSection("KeyguardViewMediator#onWakeAndUnlocking");
        this.mWakeAndUnlocking = true;
        setUnlockAndWakeFromDream(3, z);
        ((StatusBarKeyguardViewManager) ((KeyguardViewController) this.mKeyguardViewControllerLazy.get())).notifyKeyguardAuthenticated(false);
        userActivity();
        Trace.endSection();
    }

    public final void playSound(int i) {
        OCDHandler oCDHandler;
        if (i == 0) {
            return;
        }
        if (this.mSystemSettings.getIntForUser("lockscreen_sounds_enabled", 1, this.mSelectedUserInteractor.getSelectedUserId()) == 1) {
            if (this.mAudioManager == null) {
                AudioManager audioManager = (AudioManager) this.mContext.getSystemService("audio");
                this.mAudioManager = audioManager;
                if (audioManager == null) {
                    return;
                } else {
                    this.mUiSoundsStreamType = audioManager.getUiSoundsStreamType();
                }
            }
            if (this.mUseOcdSoundPlaybackHandler && (oCDHandler = this.mSoundPlaybackHandler) != null) {
                KeyguardViewMediator$$ExternalSyntheticLambda2 keyguardViewMediator$$ExternalSyntheticLambda2 = new KeyguardViewMediator$$ExternalSyntheticLambda2(2);
                keyguardViewMediator$$ExternalSyntheticLambda2.f$0 = this;
                keyguardViewMediator$$ExternalSyntheticLambda2.f$1 = i;
                VarHandle.storeStoreFence();
                oCDHandler.post(keyguardViewMediator$$ExternalSyntheticLambda2);
                return;
            }
            Executor executor = this.mUiBgExecutor;
            KeyguardViewMediator$$ExternalSyntheticLambda2 keyguardViewMediator$$ExternalSyntheticLambda22 = new KeyguardViewMediator$$ExternalSyntheticLambda2(3);
            keyguardViewMediator$$ExternalSyntheticLambda22.f$0 = this;
            keyguardViewMediator$$ExternalSyntheticLambda22.f$1 = i;
            VarHandle.storeStoreFence();
            executor.execute(keyguardViewMediator$$ExternalSyntheticLambda22);
        }
    }

    public void postAfterTraversal(Runnable runnable) {
        DejankUtils.postAfterTraversal(runnable);
    }

    public final void requestKeyguard(String str) {
        if (OplusKeyguardViewMediatorEx.REQUEST_COMMAND_ON_SYSTEM_REBOOTED.equals(str)) {
            this.mUpdateMonitor.setSystemRebooting(true);
        }
        Handler workHandler = SystemUIThreadUtil.getWorkHandler();
        AnonymousClass17 anonymousClass17 = new AnonymousClass17();
        anonymousClass17.this$0 = this;
        anonymousClass17.val$command = str;
        VarHandle.storeStoreFence();
        workHandler.post(anonymousClass17);
    }

    public final void resetKeyguardDonePendingLocked() {
        this.mKeyguardDonePendingForUser = -10000;
        this.mHandler.removeMessages(13);
    }

    public void resetStateLocked() {
        Log.d("KeyguardViewMediator", "resetStateLocked");
        OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = this.mOplusKeyguardViewMediator;
        if (oplusKeyguardViewMediatorEx.isKeyguardDoneDelayForMultiUserSwitch) {
            oplusKeyguardViewMediatorEx.resetKeyguardDoneDelayForMultiUserSwitchIfNeeded();
        }
        AnonymousClass14 anonymousClass14 = this.mHandler;
        anonymousClass14.sendMessage(anonymousClass14.obtainMessage(3, 1, 0));
    }

    public final void scheduleNonStrongBiometricIdleTimeout() {
        int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
        if (this.mUpdateMonitor.isUnlockingWithNonStrongBiometricsPossible(selectedUserId)) {
            ExifInterface$$ExternalSyntheticOutline1.m(selectedUserId, "scheduleNonStrongBiometricIdleTimeout: schedule an alarm for currentUser=", "KeyguardViewMediator");
            this.mLockPatternUtils.scheduleNonStrongBiometricIdleTimeout(selectedUserId);
        }
    }

    public final void sendUserPresentBroadcast() {
        synchronized (this) {
            try {
                if (this.mBootCompleted) {
                    int currentUserId = this.mOplusKeyguardViewMediator.getCurrentUserId();
                    UserHandle userHandle = new UserHandle(currentUserId);
                    UserManager userManager = (UserManager) this.mContext.getSystemService("user");
                    Executor executor = this.mUiBgExecutor;
                    KeyguardViewMediator$$ExternalSyntheticLambda14 keyguardViewMediator$$ExternalSyntheticLambda14 = new KeyguardViewMediator$$ExternalSyntheticLambda14(0);
                    keyguardViewMediator$$ExternalSyntheticLambda14.f$0 = this;
                    keyguardViewMediator$$ExternalSyntheticLambda14.f$1 = userManager;
                    keyguardViewMediator$$ExternalSyntheticLambda14.f$2 = userHandle;
                    keyguardViewMediator$$ExternalSyntheticLambda14.f$3 = currentUserId;
                    VarHandle.storeStoreFence();
                    executor.execute(keyguardViewMediator$$ExternalSyntheticLambda14);
                    this.mUpdateMonitor.updateUserUnLockState();
                } else {
                    this.mBootSendUserPresent = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setBlursDisabledForAppLaunch(boolean z) {
        ((NotificationShadeDepthController) this.mNotificationShadeDepthController.get()).setBlursDisabledForAppLaunch(z);
    }

    public void setDozing(boolean z) {
        if (z == this.mDozing) {
            return;
        }
        this.mDozing = z;
        if (!z) {
            this.mAnimatingScreenOff = false;
        }
        boolean normalDebug = LogUtil.getNormalDebug();
        DozeParameters dozeParameters = this.mDozeParameters;
        if (normalDebug) {
            KgdLogUtil.d("KeyguardViewMediator", "setDozing: mShowing=" + this.mShowing + " mPendingLock=" + this.mPendingLock + " mDozeParameters.canControlUnlockedScreenOff()=" + dozeParameters.canControlUnlockedScreenOff());
        }
        if (!this.mShowing && this.mPendingLock && dozeParameters.canControlUnlockedScreenOff()) {
            return;
        }
        setShowingLocked("setDozing", this.mShowing, false);
    }

    public void setKeyguardEnabled(boolean z) {
        synchronized (this) {
            try {
                Log.d("KeyguardViewMediator", "setKeyguardEnabled(" + z + ")");
                this.mExternallyEnabled = z;
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().setKeyguardEnabled(this.mExternallyEnabled);
                if (z || !this.mShowing) {
                    if (z && this.mNeedToReshowWhenReenabled) {
                        Log.d("KeyguardViewMediator", "previously hidden, reshowing, reenabling status bar expansion");
                        this.mNeedToReshowWhenReenabled = false;
                        updateInputRestrictedLocked();
                        this.mHandler.removeMessages(2);
                        this.mHandler.removeMessages(12);
                        this.mOplusKeyguardViewMediator.setKeyguardDone(false);
                        showKeyguard(null);
                        this.mWaitingUntilKeyguardVisible = true;
                        this.mHandler.sendEmptyMessageDelayed(8, 2000L);
                        Log.d("KeyguardViewMediator", "waiting until mWaitingUntilKeyguardVisible is false");
                        while (this.mWaitingUntilKeyguardVisible) {
                            try {
                                wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                            }
                        }
                        Log.d("KeyguardViewMediator", "done waiting for mWaitingUntilKeyguardVisible");
                    }
                } else {
                    if (this.mLockPatternUtils.isUserInLockdown(this.mSelectedUserInteractor.getSelectedUserId())) {
                        Log.d("KeyguardViewMediator", "keyguardEnabled(false) overridden by user lockdown");
                        return;
                    }
                    Log.d("KeyguardViewMediator", "remembering to reshow, hiding keyguard, disabling status bar expansion");
                    this.mNeedToReshowWhenReenabled = true;
                    updateInputRestrictedLocked();
                    hideLocked();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setLockedLater(boolean z) {
        synchronized (this) {
            this.mLockLater = z;
        }
    }

    public void setOccluded(boolean z) {
        Log.d("KeyguardViewMediator", "setOccluded(" + z + ")");
        Trace.beginSection("KeyguardViewMediator#setOccluded");
        BluetoothUtils$$ExternalSyntheticOutline0.m("setOccluded ", "KeyguardViewMediator", z);
        AnonymousClass14 anonymousClass14 = this.mHandler;
        anonymousClass14.removeMessages(9);
        anonymousClass14.sendMessage(anonymousClass14.obtainMessage(9, z ? 1 : 0, 0));
        Trace.endSection();
    }

    public void setPendingLock(boolean z) {
        if (this.mPendingLock == z) {
            return;
        }
        BluetoothUtils$$ExternalSyntheticOutline0.m("setPendingLock=", "KeyguardViewMediator", z);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().setPendingLock(z);
        this.mPendingLock = z;
        TrackTracer.instantForGroup(SeparateQSStatisicUtil.VALUE_KEYGUARD, "pendingLock", z ? 1 : 0);
    }

    public final void setShowingLocked(String str, boolean z, boolean z2) {
        boolean z3 = this.mDozing && !this.mWakeAndUnlocking && z;
        if (LogUtil.getNormalDebug()) {
            StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("setShowingLocked showing = ", " mShowing = ", z);
            KeyguardLogger$$ExternalSyntheticOutline0.m(" aodShowing = ", " mAodShowing = ", sbM, this.mShowing, z3);
            KeyguardLogger$$ExternalSyntheticOutline0.m(" forceCallbacks = ", " reason = ", sbM, this.mAodShowing, z2);
            sbM.append(str);
            KgdLogUtil.d("KeyguardViewMediator", sbM.toString());
        }
        boolean z4 = this.mShowing;
        boolean z5 = z != z4 || z2;
        boolean z6 = (z == z4 && z3 == this.mAodShowing && !z2) ? false : true;
        this.mShowing = z;
        this.mAodShowing = z3;
        OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = this.mOplusKeyguardViewMediator;
        oplusKeyguardViewMediatorEx.setShowingLocked(z, z5);
        if (z6) {
            if (!oplusKeyguardViewMediatorEx.updateActivityLockScreenState(z, z3, str)) {
                Executor executor = this.mUiBgExecutor;
                KeyguardViewMediator$$ExternalSyntheticLambda21 keyguardViewMediator$$ExternalSyntheticLambda21 = new KeyguardViewMediator$$ExternalSyntheticLambda21();
                keyguardViewMediator$$ExternalSyntheticLambda21.f$0 = this;
                keyguardViewMediator$$ExternalSyntheticLambda21.f$1 = z;
                keyguardViewMediator$$ExternalSyntheticLambda21.f$2 = z3;
                keyguardViewMediator$$ExternalSyntheticLambda21.f$3 = str;
                VarHandle.storeStoreFence();
                executor.execute(keyguardViewMediator$$ExternalSyntheticLambda21);
            } else if (z) {
                notifyLockNowCallback();
            }
        }
        if (z5) {
            notifyDefaultDisplayCallbacks(z);
        }
    }

    public void setSwitchingUser(boolean z) {
        this.mUpdateMonitor.setSwitchingUser(z);
    }

    public final void setUnlockAndWakeFromDream(int i, boolean z) {
        String str;
        if (this.mOrderUnlockAndWake && z != this.mUnlockingAndWakingFromDream) {
            if (i == 0) {
                str = "hiding keyguard";
            } else if (i == 1) {
                str = "showing keyguard";
            } else if (i == 2) {
                str = "fulfilling existing request";
            } else {
                if (i != 3) {
                    Path$$ExternalSyntheticBUOutline0.m$1(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unexpected value: "));
                    return;
                }
                str = "waking to unlock";
            }
            boolean z2 = (z || i == 2) ? false : true;
            this.mUnlockingAndWakingFromDream = z;
            StringBuilder sbM = AuthenticationResultModel$$ExternalSyntheticOutline0.m("Updating waking and unlocking request to ", ". description:[", z2 ? "Interrupting request to wake and unlock" : z ? "Initiating request to wake and unlock" : "Fulfilling request to wake and unlock", z, "]. reason:[");
            sbM.append(str);
            sbM.append("]");
            Log.d("KeyguardViewMediator", sbM.toString());
        }
    }

    public final void setupLocked() {
        boolean zIsEnabled;
        this.mOplusKeyguardViewMediator.setupLocked(this.mBroadcastReceiver, this.mBroadcastDispatcher);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.ACTION_SHUTDOWN");
        intentFilter.addAction("com.android.keyguard.disable_esim");
        this.mBroadcastDispatcher.registerReceiver(this.mBroadcastReceiver, intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_KEYGUARD");
        intentFilter2.addAction("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_LOCK");
        intentFilter2.setPriority(1000);
        this.mContext.registerReceiver(this.mDelayedLockBroadcastReceiver, intentFilter2, "com.android.systemui.permission.SELF", null, 2);
        this.mAlarmManager = (AlarmManager) this.mContext.getSystemService("alarm");
        if (this.mOplusKeyguardViewMediator.notShowKeyguardForFactoryVersion(this.mLockPatternUtils)) {
            setShowingLocked("notShowKeyguardForFactoryVersion", false, true);
        } else {
            try {
                zIsEnabled = this.mContext.getPackageManager().getServiceInfo(new ComponentName(this.mContext, (Class<?>) KeyguardService.class), 0).isEnabled();
            } catch (PackageManager.NameNotFoundException unused) {
                zIsEnabled = true;
            }
            if (zIsEnabled) {
                setShowingLocked("setupLocked - keyguard service enabled", (shouldWaitForProvisioning() || this.mLockPatternUtils.isLockScreenDisabled(this.mSelectedUserInteractor.getSelectedUserId())) ? false : true, true);
            } else {
                setShowingLocked("setupLocked - keyguard service disabled", false, true);
            }
        }
        KeyguardTransitions keyguardTransitions = this.mKeyguardTransitions;
        ActivityTransitionAnimator.Companion.getClass();
        final IRemoteAnimationRunner exitAnimationRunner = getExitAnimationRunner();
        Lazy lazy = KeyguardService.mKeyguardServiceEx;
        RemoteTransitionStub remoteTransitionStub = new RemoteTransitionStub() { // from class: com.android.systemui.keyguard.KeyguardService.1

            @GuardedBy({"mLeashMap"})
            private final ArrayMap<SurfaceControl, SurfaceControl> mLeashMap = new ArrayMap<>();
            private final CounterRotator mCounterRotator = new CounterRotator();

            @GuardedBy({"mLeashMap"})
            private final Map<IBinder, IRemoteTransitionFinishedCallback> mFinishCallbacks = new WeakHashMap();
            private OplusRemoteAnimationFinishedCallbackWrapper mCustomFinishedCallback = null;
            private IRemoteTransitionFinishedCallback mMergeFinishCallback = null;

            /* JADX INFO: Access modifiers changed from: private */
            public void finish(IBinder iBinder) {
                SurfaceControl.Transaction transaction;
                IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallbackRemove;
                OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = exitAnimationRunner;
                if (oplusRemoteAnimationFinishedCallbackWrapper instanceof OplusRemoteAnimationFinishedCallbackWrapper) {
                    this.mCustomFinishedCallback = null;
                    oplusRemoteAnimationFinishedCallbackWrapper.onAnimationFinished();
                }
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.setBlockAlphaFlag(false);
                synchronized (this.mLeashMap) {
                    try {
                        if (this.mCounterRotator.getSurface() == null || !this.mCounterRotator.getSurface().isValid()) {
                            transaction = null;
                        } else {
                            transaction = new SurfaceControl.Transaction();
                            this.mCounterRotator.cleanUp(transaction);
                        }
                        this.mLeashMap.clear();
                        iRemoteTransitionFinishedCallbackRemove = this.mFinishCallbacks.remove(iBinder);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (iRemoteTransitionFinishedCallbackRemove == null) {
                    if (transaction != null) {
                        transaction.apply();
                    }
                } else {
                    iRemoteTransitionFinishedCallbackRemove.onTransitionFinished((WindowContainerTransaction) null, transaction);
                    if (this.mMergeFinishCallback != null) {
                        Log.i("KeyguardService", "mergeFinishCallback call");
                        this.mMergeFinishCallback.onTransitionFinished((WindowContainerTransaction) null, (SurfaceControl.Transaction) null);
                        this.mMergeFinishCallback = null;
                    }
                }
            }

            private static void initAlphaForAnimationTargets(@NonNull SurfaceControl.Transaction transaction, @NonNull RemoteAnimationTarget[] remoteAnimationTargetArr) {
                for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
                    if (remoteAnimationTarget.mode == 0) {
                        transaction.setAlpha(remoteAnimationTarget.leash, 0.0f);
                    }
                }
            }

            private boolean isNeedDelayMergeFinishCallback(TransitionInfo transitionInfo) {
                if (this.mCustomFinishedCallback == null || transitionInfo.getType() != 12) {
                    return false;
                }
                if (this.mCustomFinishedCallback.getAnimType() == 1) {
                    Log.w("KeyguardService", "delay in spruce anim");
                    return true;
                }
                if (this.mCustomFinishedCallback.isKeyguardGoingAwayTransition() && transitionInfo.getDebugId() != -1) {
                    Log.w("KeyguardService", "delay sleep merge in unlock anim");
                    return true;
                }
                if (!this.mCustomFinishedCallback.isKeyguardToFrontTransitionInWorkshopDimming() || transitionInfo.getDebugId() != -1) {
                    return false;
                }
                Log.w("KeyguardService", "delay sleep merge in lock anim");
                return true;
            }

            public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
                boolean z = false;
                boolean z2 = (transitionInfo.getFlags() & 64) != 0;
                OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = this.mCustomFinishedCallback;
                if (oplusRemoteAnimationFinishedCallbackWrapper != null) {
                    boolean z3 = (transitionInfo.getFlags() & 256) != 0;
                    boolean z4 = (oplusRemoteAnimationFinishedCallbackWrapper.getInfoFlags() & 256) != 0;
                    boolean z5 = (oplusRemoteAnimationFinishedCallbackWrapper.getInfoFlags() & 64) != 0;
                    OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = this.val$keyguardViewMediator.mOplusKeyguardViewMediator;
                    boolean z6 = z4 && z2;
                    if (z5 && z3) {
                        z = true;
                    }
                    oplusKeyguardViewMediatorEx.onMergeAnimation(z6, z);
                } else if (z2) {
                    this.val$keyguardViewMediator.mOplusKeyguardViewMediator.onMergeAnimation(true, false);
                }
                Log.i("KeyguardService", "mergeAnimation: id=" + transitionInfo.getDebugId() + ", type=" + WindowManager.transitTypeToString(transitionInfo.getType()));
                if ((transitionInfo.getFlags() & 2048) != 0) {
                    Log.i("KeyguardService", "Transition merged with keyguard appearing, setPendingLock(true) and cancelKeyguardExitAnimation()");
                    this.val$keyguardViewMediator.setPendingLock(true);
                    this.val$keyguardViewMediator.cancelKeyguardExitAnimation();
                } else {
                    if (this.mCustomFinishedCallback != null && transitionInfo.getType() == com.oplus.wrapper.view.WindowManager.TRANSIT_OPEN && this.mCustomFinishedCallback.isKeyguardGoingAwayTransition()) {
                        Log.i("KeyguardService", "if transit is open type, not need cancel IRemoteAnimationRunner");
                        return;
                    }
                    if (isNeedDelayMergeFinishCallback(transitionInfo)) {
                        Log.w("KeyguardService", "delay new transition finish after current transition finish");
                        this.mMergeFinishCallback = iRemoteTransitionFinishedCallback;
                    } else {
                        try {
                            exitAnimationRunner.onAnimationCancelled();
                            finish(iBinder2);
                        } catch (RemoteException unused2) {
                        }
                    }
                }
            }

            public void onTransitionConsumed(IBinder iBinder, boolean z) {
                KgdLogUtil.i("KeyguardService", "onTransitionConsumed transition:" + iBinder.toString() + ", boolean:" + z);
                Lazy lazy2 = KeyguardService.mKeyguardServiceEx;
                if (lazy2 != null) {
                    ((OplusKeyguardServiceEx) lazy2.get()).onTransitionConsumed(iBinder, z);
                } else {
                    Log.e("KeyguardService", "mKeyguardServiceEx is null, cannot call onTransitionConsumed");
                }
            }

            public void startAnimation(final IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
                RemoteAnimationTarget[] remoteAnimationTargetArrM5935$$Nest$smwrap;
                RemoteAnimationTarget[] remoteAnimationTargetArrM5935$$Nest$smwrap2;
                Slog.d("KeyguardService", "Starts IRemoteAnimationRunner: id=" + transitionInfo.getDebugId() + ", type=" + WindowManager.transitTypeToString(transitionInfo.getType()) + ", flag=0x" + Integer.toHexString(transitionInfo.getFlags()));
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.modifyTransitionInfoIfNeed(transitionInfo);
                this.mMergeFinishCallback = null;
                int i = 0;
                RemoteAnimationTarget[] remoteAnimationTargetArr = new RemoteAnimationTarget[0];
                synchronized (this.mLeashMap) {
                    remoteAnimationTargetArrM5935$$Nest$smwrap = KeyguardService.m5935$$Nest$smwrap(transitionInfo, false, transaction, this.mLeashMap, this.mCounterRotator);
                    remoteAnimationTargetArrM5935$$Nest$smwrap2 = KeyguardService.m5935$$Nest$smwrap(transitionInfo, true, transaction, this.mLeashMap, this.mCounterRotator);
                    this.mFinishCallbacks.put(iBinder, iRemoteTransitionFinishedCallback);
                }
                for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                    if (TransitionInfo.isIndependent(change, transitionInfo)) {
                        transaction.setAlpha(change.getLeash(), this.val$keyguardViewMediator.mOplusKeyguardViewMediator.hookRemoteChangeLeashAlphaInit(change.getTaskInfo()));
                        this.val$keyguardViewMediator.mOplusKeyguardViewMediator.modifyRemoteChangeIfNeed(transitionInfo, transaction, change);
                    }
                }
                initAlphaForAnimationTargets(transaction, remoteAnimationTargetArrM5935$$Nest$smwrap);
                boolean z = transitionInfo.getType() == com.oplus.wrapper.view.WindowManager.TRANSIT_OPEN && remoteAnimationTargetArrM5935$$Nest$smwrap2 != null && remoteAnimationTargetArrM5935$$Nest$smwrap2.length == 1 && transitionInfo.getFlags() == 8256;
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.setBlockAlphaFlag(z);
                if (!z) {
                    initAlphaForAnimationTargets(transaction, remoteAnimationTargetArrM5935$$Nest$smwrap2);
                }
                if ((transitionInfo.getFlags() & 256) != 0) {
                    int length = remoteAnimationTargetArrM5935$$Nest$smwrap.length;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        RemoteAnimationTarget remoteAnimationTarget = remoteAnimationTargetArrM5935$$Nest$smwrap[i];
                        ActivityManager.RunningTaskInfo runningTaskInfo = remoteAnimationTarget.taskInfo;
                        if (runningTaskInfo != null && runningTaskInfo.getActivityType() == 5 && remoteAnimationTarget.mode == 1) {
                            transaction.hide(remoteAnimationTarget.leash);
                            break;
                        }
                        i++;
                    }
                }
                transaction.apply();
                OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback = this.val$keyguardViewMediator.mOplusKeyguardViewMediator.getOplusKgdTransitionAnimationController().wrapRemoteFinishedCallback(new IRemoteAnimationFinishedCallback.Stub() { // from class: com.android.systemui.keyguard.KeyguardService.1.1
                    public void onAnimationFinished() {
                        Slog.d("KeyguardService", "Finish IRemoteAnimationRunner.");
                        finish(iBinder);
                    }
                });
                if (oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback instanceof OplusRemoteAnimationFinishedCallbackWrapper) {
                    OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback;
                    oplusRemoteAnimationFinishedCallbackWrapper.onAnimationStartForNewTransition(transitionInfo, remoteAnimationTargetArrM5935$$Nest$smwrap, remoteAnimationTargetArrM5935$$Nest$smwrap2, remoteAnimationTargetArr);
                    this.mCustomFinishedCallback = oplusRemoteAnimationFinishedCallbackWrapper;
                }
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.notifyLauncherSurfaceControlIfNeeded(transitionInfo);
                OplusKgdRemoteAnimationRunner oplusKgdRemoteAnimationRunner = exitAnimationRunner;
                if (oplusKgdRemoteAnimationRunner instanceof OplusKgdRemoteAnimationRunner) {
                    oplusKgdRemoteAnimationRunner.onAnimationStart(transitionInfo, KeyguardService.m5934$$Nest$smgetTransitionOldType(transitionInfo.getType(), transitionInfo.getFlags(), remoteAnimationTargetArrM5935$$Nest$smwrap), remoteAnimationTargetArrM5935$$Nest$smwrap, remoteAnimationTargetArrM5935$$Nest$smwrap2, remoteAnimationTargetArr, oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback);
                } else {
                    oplusKgdRemoteAnimationRunner.onAnimationStart(KeyguardService.m5934$$Nest$smgetTransitionOldType(transitionInfo.getType(), transitionInfo.getFlags(), remoteAnimationTargetArrM5935$$Nest$smwrap), remoteAnimationTargetArrM5935$$Nest$smwrap, remoteAnimationTargetArrM5935$$Nest$smwrap2, remoteAnimationTargetArr, oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback);
                }
            }
        };
        final IRemoteAnimationRunner appearAnimationRunner = getAppearAnimationRunner();
        RemoteTransitionStub remoteTransitionStub2 = new RemoteTransitionStub() { // from class: com.android.systemui.keyguard.KeyguardService.1

            @GuardedBy({"mLeashMap"})
            private final ArrayMap<SurfaceControl, SurfaceControl> mLeashMap = new ArrayMap<>();
            private final CounterRotator mCounterRotator = new CounterRotator();

            @GuardedBy({"mLeashMap"})
            private final Map<IBinder, IRemoteTransitionFinishedCallback> mFinishCallbacks = new WeakHashMap();
            private OplusRemoteAnimationFinishedCallbackWrapper mCustomFinishedCallback = null;
            private IRemoteTransitionFinishedCallback mMergeFinishCallback = null;

            /* JADX INFO: Access modifiers changed from: private */
            public void finish(IBinder iBinder) {
                SurfaceControl.Transaction transaction;
                IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallbackRemove;
                OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = appearAnimationRunner;
                if (oplusRemoteAnimationFinishedCallbackWrapper instanceof OplusRemoteAnimationFinishedCallbackWrapper) {
                    this.mCustomFinishedCallback = null;
                    oplusRemoteAnimationFinishedCallbackWrapper.onAnimationFinished();
                }
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.setBlockAlphaFlag(false);
                synchronized (this.mLeashMap) {
                    try {
                        if (this.mCounterRotator.getSurface() == null || !this.mCounterRotator.getSurface().isValid()) {
                            transaction = null;
                        } else {
                            transaction = new SurfaceControl.Transaction();
                            this.mCounterRotator.cleanUp(transaction);
                        }
                        this.mLeashMap.clear();
                        iRemoteTransitionFinishedCallbackRemove = this.mFinishCallbacks.remove(iBinder);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (iRemoteTransitionFinishedCallbackRemove == null) {
                    if (transaction != null) {
                        transaction.apply();
                    }
                } else {
                    iRemoteTransitionFinishedCallbackRemove.onTransitionFinished((WindowContainerTransaction) null, transaction);
                    if (this.mMergeFinishCallback != null) {
                        Log.i("KeyguardService", "mergeFinishCallback call");
                        this.mMergeFinishCallback.onTransitionFinished((WindowContainerTransaction) null, (SurfaceControl.Transaction) null);
                        this.mMergeFinishCallback = null;
                    }
                }
            }

            private static void initAlphaForAnimationTargets(@NonNull SurfaceControl.Transaction transaction, @NonNull RemoteAnimationTarget[] remoteAnimationTargetArr) {
                for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
                    if (remoteAnimationTarget.mode == 0) {
                        transaction.setAlpha(remoteAnimationTarget.leash, 0.0f);
                    }
                }
            }

            private boolean isNeedDelayMergeFinishCallback(TransitionInfo transitionInfo) {
                if (this.mCustomFinishedCallback == null || transitionInfo.getType() != 12) {
                    return false;
                }
                if (this.mCustomFinishedCallback.getAnimType() == 1) {
                    Log.w("KeyguardService", "delay in spruce anim");
                    return true;
                }
                if (this.mCustomFinishedCallback.isKeyguardGoingAwayTransition() && transitionInfo.getDebugId() != -1) {
                    Log.w("KeyguardService", "delay sleep merge in unlock anim");
                    return true;
                }
                if (!this.mCustomFinishedCallback.isKeyguardToFrontTransitionInWorkshopDimming() || transitionInfo.getDebugId() != -1) {
                    return false;
                }
                Log.w("KeyguardService", "delay sleep merge in lock anim");
                return true;
            }

            public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
                boolean z = false;
                boolean z2 = (transitionInfo.getFlags() & 64) != 0;
                OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = this.mCustomFinishedCallback;
                if (oplusRemoteAnimationFinishedCallbackWrapper != null) {
                    boolean z3 = (transitionInfo.getFlags() & 256) != 0;
                    boolean z4 = (oplusRemoteAnimationFinishedCallbackWrapper.getInfoFlags() & 256) != 0;
                    boolean z5 = (oplusRemoteAnimationFinishedCallbackWrapper.getInfoFlags() & 64) != 0;
                    OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = this.val$keyguardViewMediator.mOplusKeyguardViewMediator;
                    boolean z6 = z4 && z2;
                    if (z5 && z3) {
                        z = true;
                    }
                    oplusKeyguardViewMediatorEx.onMergeAnimation(z6, z);
                } else if (z2) {
                    this.val$keyguardViewMediator.mOplusKeyguardViewMediator.onMergeAnimation(true, false);
                }
                Log.i("KeyguardService", "mergeAnimation: id=" + transitionInfo.getDebugId() + ", type=" + WindowManager.transitTypeToString(transitionInfo.getType()));
                if ((transitionInfo.getFlags() & 2048) != 0) {
                    Log.i("KeyguardService", "Transition merged with keyguard appearing, setPendingLock(true) and cancelKeyguardExitAnimation()");
                    this.val$keyguardViewMediator.setPendingLock(true);
                    this.val$keyguardViewMediator.cancelKeyguardExitAnimation();
                } else {
                    if (this.mCustomFinishedCallback != null && transitionInfo.getType() == com.oplus.wrapper.view.WindowManager.TRANSIT_OPEN && this.mCustomFinishedCallback.isKeyguardGoingAwayTransition()) {
                        Log.i("KeyguardService", "if transit is open type, not need cancel IRemoteAnimationRunner");
                        return;
                    }
                    if (isNeedDelayMergeFinishCallback(transitionInfo)) {
                        Log.w("KeyguardService", "delay new transition finish after current transition finish");
                        this.mMergeFinishCallback = iRemoteTransitionFinishedCallback;
                    } else {
                        try {
                            appearAnimationRunner.onAnimationCancelled();
                            finish(iBinder2);
                        } catch (RemoteException unused2) {
                        }
                    }
                }
            }

            public void onTransitionConsumed(IBinder iBinder, boolean z) {
                KgdLogUtil.i("KeyguardService", "onTransitionConsumed transition:" + iBinder.toString() + ", boolean:" + z);
                Lazy lazy2 = KeyguardService.mKeyguardServiceEx;
                if (lazy2 != null) {
                    ((OplusKeyguardServiceEx) lazy2.get()).onTransitionConsumed(iBinder, z);
                } else {
                    Log.e("KeyguardService", "mKeyguardServiceEx is null, cannot call onTransitionConsumed");
                }
            }

            public void startAnimation(final IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
                RemoteAnimationTarget[] remoteAnimationTargetArrM5935$$Nest$smwrap;
                RemoteAnimationTarget[] remoteAnimationTargetArrM5935$$Nest$smwrap2;
                Slog.d("KeyguardService", "Starts IRemoteAnimationRunner: id=" + transitionInfo.getDebugId() + ", type=" + WindowManager.transitTypeToString(transitionInfo.getType()) + ", flag=0x" + Integer.toHexString(transitionInfo.getFlags()));
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.modifyTransitionInfoIfNeed(transitionInfo);
                this.mMergeFinishCallback = null;
                int i = 0;
                RemoteAnimationTarget[] remoteAnimationTargetArr = new RemoteAnimationTarget[0];
                synchronized (this.mLeashMap) {
                    remoteAnimationTargetArrM5935$$Nest$smwrap = KeyguardService.m5935$$Nest$smwrap(transitionInfo, false, transaction, this.mLeashMap, this.mCounterRotator);
                    remoteAnimationTargetArrM5935$$Nest$smwrap2 = KeyguardService.m5935$$Nest$smwrap(transitionInfo, true, transaction, this.mLeashMap, this.mCounterRotator);
                    this.mFinishCallbacks.put(iBinder, iRemoteTransitionFinishedCallback);
                }
                for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                    if (TransitionInfo.isIndependent(change, transitionInfo)) {
                        transaction.setAlpha(change.getLeash(), this.val$keyguardViewMediator.mOplusKeyguardViewMediator.hookRemoteChangeLeashAlphaInit(change.getTaskInfo()));
                        this.val$keyguardViewMediator.mOplusKeyguardViewMediator.modifyRemoteChangeIfNeed(transitionInfo, transaction, change);
                    }
                }
                initAlphaForAnimationTargets(transaction, remoteAnimationTargetArrM5935$$Nest$smwrap);
                boolean z = transitionInfo.getType() == com.oplus.wrapper.view.WindowManager.TRANSIT_OPEN && remoteAnimationTargetArrM5935$$Nest$smwrap2 != null && remoteAnimationTargetArrM5935$$Nest$smwrap2.length == 1 && transitionInfo.getFlags() == 8256;
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.setBlockAlphaFlag(z);
                if (!z) {
                    initAlphaForAnimationTargets(transaction, remoteAnimationTargetArrM5935$$Nest$smwrap2);
                }
                if ((transitionInfo.getFlags() & 256) != 0) {
                    int length = remoteAnimationTargetArrM5935$$Nest$smwrap.length;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        RemoteAnimationTarget remoteAnimationTarget = remoteAnimationTargetArrM5935$$Nest$smwrap[i];
                        ActivityManager.RunningTaskInfo runningTaskInfo = remoteAnimationTarget.taskInfo;
                        if (runningTaskInfo != null && runningTaskInfo.getActivityType() == 5 && remoteAnimationTarget.mode == 1) {
                            transaction.hide(remoteAnimationTarget.leash);
                            break;
                        }
                        i++;
                    }
                }
                transaction.apply();
                OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback = this.val$keyguardViewMediator.mOplusKeyguardViewMediator.getOplusKgdTransitionAnimationController().wrapRemoteFinishedCallback(new IRemoteAnimationFinishedCallback.Stub() { // from class: com.android.systemui.keyguard.KeyguardService.1.1
                    public void onAnimationFinished() {
                        Slog.d("KeyguardService", "Finish IRemoteAnimationRunner.");
                        finish(iBinder);
                    }
                });
                if (oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback instanceof OplusRemoteAnimationFinishedCallbackWrapper) {
                    OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback;
                    oplusRemoteAnimationFinishedCallbackWrapper.onAnimationStartForNewTransition(transitionInfo, remoteAnimationTargetArrM5935$$Nest$smwrap, remoteAnimationTargetArrM5935$$Nest$smwrap2, remoteAnimationTargetArr);
                    this.mCustomFinishedCallback = oplusRemoteAnimationFinishedCallbackWrapper;
                }
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.notifyLauncherSurfaceControlIfNeeded(transitionInfo);
                OplusKgdRemoteAnimationRunner oplusKgdRemoteAnimationRunner = appearAnimationRunner;
                if (oplusKgdRemoteAnimationRunner instanceof OplusKgdRemoteAnimationRunner) {
                    oplusKgdRemoteAnimationRunner.onAnimationStart(transitionInfo, KeyguardService.m5934$$Nest$smgetTransitionOldType(transitionInfo.getType(), transitionInfo.getFlags(), remoteAnimationTargetArrM5935$$Nest$smwrap), remoteAnimationTargetArrM5935$$Nest$smwrap, remoteAnimationTargetArrM5935$$Nest$smwrap2, remoteAnimationTargetArr, oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback);
                } else {
                    oplusKgdRemoteAnimationRunner.onAnimationStart(KeyguardService.m5934$$Nest$smgetTransitionOldType(transitionInfo.getType(), transitionInfo.getFlags(), remoteAnimationTargetArrM5935$$Nest$smwrap), remoteAnimationTargetArrM5935$$Nest$smwrap, remoteAnimationTargetArrM5935$$Nest$smwrap2, remoteAnimationTargetArr, oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback);
                }
            }
        };
        final IRemoteAnimationRunner occludeAnimationRunner = getOccludeAnimationRunner();
        RemoteTransitionStub remoteTransitionStub3 = new RemoteTransitionStub() { // from class: com.android.systemui.keyguard.KeyguardService.1

            @GuardedBy({"mLeashMap"})
            private final ArrayMap<SurfaceControl, SurfaceControl> mLeashMap = new ArrayMap<>();
            private final CounterRotator mCounterRotator = new CounterRotator();

            @GuardedBy({"mLeashMap"})
            private final Map<IBinder, IRemoteTransitionFinishedCallback> mFinishCallbacks = new WeakHashMap();
            private OplusRemoteAnimationFinishedCallbackWrapper mCustomFinishedCallback = null;
            private IRemoteTransitionFinishedCallback mMergeFinishCallback = null;

            /* JADX INFO: Access modifiers changed from: private */
            public void finish(IBinder iBinder) {
                SurfaceControl.Transaction transaction;
                IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallbackRemove;
                OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = occludeAnimationRunner;
                if (oplusRemoteAnimationFinishedCallbackWrapper instanceof OplusRemoteAnimationFinishedCallbackWrapper) {
                    this.mCustomFinishedCallback = null;
                    oplusRemoteAnimationFinishedCallbackWrapper.onAnimationFinished();
                }
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.setBlockAlphaFlag(false);
                synchronized (this.mLeashMap) {
                    try {
                        if (this.mCounterRotator.getSurface() == null || !this.mCounterRotator.getSurface().isValid()) {
                            transaction = null;
                        } else {
                            transaction = new SurfaceControl.Transaction();
                            this.mCounterRotator.cleanUp(transaction);
                        }
                        this.mLeashMap.clear();
                        iRemoteTransitionFinishedCallbackRemove = this.mFinishCallbacks.remove(iBinder);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (iRemoteTransitionFinishedCallbackRemove == null) {
                    if (transaction != null) {
                        transaction.apply();
                    }
                } else {
                    iRemoteTransitionFinishedCallbackRemove.onTransitionFinished((WindowContainerTransaction) null, transaction);
                    if (this.mMergeFinishCallback != null) {
                        Log.i("KeyguardService", "mergeFinishCallback call");
                        this.mMergeFinishCallback.onTransitionFinished((WindowContainerTransaction) null, (SurfaceControl.Transaction) null);
                        this.mMergeFinishCallback = null;
                    }
                }
            }

            private static void initAlphaForAnimationTargets(@NonNull SurfaceControl.Transaction transaction, @NonNull RemoteAnimationTarget[] remoteAnimationTargetArr) {
                for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
                    if (remoteAnimationTarget.mode == 0) {
                        transaction.setAlpha(remoteAnimationTarget.leash, 0.0f);
                    }
                }
            }

            private boolean isNeedDelayMergeFinishCallback(TransitionInfo transitionInfo) {
                if (this.mCustomFinishedCallback == null || transitionInfo.getType() != 12) {
                    return false;
                }
                if (this.mCustomFinishedCallback.getAnimType() == 1) {
                    Log.w("KeyguardService", "delay in spruce anim");
                    return true;
                }
                if (this.mCustomFinishedCallback.isKeyguardGoingAwayTransition() && transitionInfo.getDebugId() != -1) {
                    Log.w("KeyguardService", "delay sleep merge in unlock anim");
                    return true;
                }
                if (!this.mCustomFinishedCallback.isKeyguardToFrontTransitionInWorkshopDimming() || transitionInfo.getDebugId() != -1) {
                    return false;
                }
                Log.w("KeyguardService", "delay sleep merge in lock anim");
                return true;
            }

            public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
                boolean z = false;
                boolean z2 = (transitionInfo.getFlags() & 64) != 0;
                OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = this.mCustomFinishedCallback;
                if (oplusRemoteAnimationFinishedCallbackWrapper != null) {
                    boolean z3 = (transitionInfo.getFlags() & 256) != 0;
                    boolean z4 = (oplusRemoteAnimationFinishedCallbackWrapper.getInfoFlags() & 256) != 0;
                    boolean z5 = (oplusRemoteAnimationFinishedCallbackWrapper.getInfoFlags() & 64) != 0;
                    OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = this.val$keyguardViewMediator.mOplusKeyguardViewMediator;
                    boolean z6 = z4 && z2;
                    if (z5 && z3) {
                        z = true;
                    }
                    oplusKeyguardViewMediatorEx.onMergeAnimation(z6, z);
                } else if (z2) {
                    this.val$keyguardViewMediator.mOplusKeyguardViewMediator.onMergeAnimation(true, false);
                }
                Log.i("KeyguardService", "mergeAnimation: id=" + transitionInfo.getDebugId() + ", type=" + WindowManager.transitTypeToString(transitionInfo.getType()));
                if ((transitionInfo.getFlags() & 2048) != 0) {
                    Log.i("KeyguardService", "Transition merged with keyguard appearing, setPendingLock(true) and cancelKeyguardExitAnimation()");
                    this.val$keyguardViewMediator.setPendingLock(true);
                    this.val$keyguardViewMediator.cancelKeyguardExitAnimation();
                } else {
                    if (this.mCustomFinishedCallback != null && transitionInfo.getType() == com.oplus.wrapper.view.WindowManager.TRANSIT_OPEN && this.mCustomFinishedCallback.isKeyguardGoingAwayTransition()) {
                        Log.i("KeyguardService", "if transit is open type, not need cancel IRemoteAnimationRunner");
                        return;
                    }
                    if (isNeedDelayMergeFinishCallback(transitionInfo)) {
                        Log.w("KeyguardService", "delay new transition finish after current transition finish");
                        this.mMergeFinishCallback = iRemoteTransitionFinishedCallback;
                    } else {
                        try {
                            occludeAnimationRunner.onAnimationCancelled();
                            finish(iBinder2);
                        } catch (RemoteException unused2) {
                        }
                    }
                }
            }

            public void onTransitionConsumed(IBinder iBinder, boolean z) {
                KgdLogUtil.i("KeyguardService", "onTransitionConsumed transition:" + iBinder.toString() + ", boolean:" + z);
                Lazy lazy2 = KeyguardService.mKeyguardServiceEx;
                if (lazy2 != null) {
                    ((OplusKeyguardServiceEx) lazy2.get()).onTransitionConsumed(iBinder, z);
                } else {
                    Log.e("KeyguardService", "mKeyguardServiceEx is null, cannot call onTransitionConsumed");
                }
            }

            public void startAnimation(final IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
                RemoteAnimationTarget[] remoteAnimationTargetArrM5935$$Nest$smwrap;
                RemoteAnimationTarget[] remoteAnimationTargetArrM5935$$Nest$smwrap2;
                Slog.d("KeyguardService", "Starts IRemoteAnimationRunner: id=" + transitionInfo.getDebugId() + ", type=" + WindowManager.transitTypeToString(transitionInfo.getType()) + ", flag=0x" + Integer.toHexString(transitionInfo.getFlags()));
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.modifyTransitionInfoIfNeed(transitionInfo);
                this.mMergeFinishCallback = null;
                int i = 0;
                RemoteAnimationTarget[] remoteAnimationTargetArr = new RemoteAnimationTarget[0];
                synchronized (this.mLeashMap) {
                    remoteAnimationTargetArrM5935$$Nest$smwrap = KeyguardService.m5935$$Nest$smwrap(transitionInfo, false, transaction, this.mLeashMap, this.mCounterRotator);
                    remoteAnimationTargetArrM5935$$Nest$smwrap2 = KeyguardService.m5935$$Nest$smwrap(transitionInfo, true, transaction, this.mLeashMap, this.mCounterRotator);
                    this.mFinishCallbacks.put(iBinder, iRemoteTransitionFinishedCallback);
                }
                for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                    if (TransitionInfo.isIndependent(change, transitionInfo)) {
                        transaction.setAlpha(change.getLeash(), this.val$keyguardViewMediator.mOplusKeyguardViewMediator.hookRemoteChangeLeashAlphaInit(change.getTaskInfo()));
                        this.val$keyguardViewMediator.mOplusKeyguardViewMediator.modifyRemoteChangeIfNeed(transitionInfo, transaction, change);
                    }
                }
                initAlphaForAnimationTargets(transaction, remoteAnimationTargetArrM5935$$Nest$smwrap);
                boolean z = transitionInfo.getType() == com.oplus.wrapper.view.WindowManager.TRANSIT_OPEN && remoteAnimationTargetArrM5935$$Nest$smwrap2 != null && remoteAnimationTargetArrM5935$$Nest$smwrap2.length == 1 && transitionInfo.getFlags() == 8256;
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.setBlockAlphaFlag(z);
                if (!z) {
                    initAlphaForAnimationTargets(transaction, remoteAnimationTargetArrM5935$$Nest$smwrap2);
                }
                if ((transitionInfo.getFlags() & 256) != 0) {
                    int length = remoteAnimationTargetArrM5935$$Nest$smwrap.length;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        RemoteAnimationTarget remoteAnimationTarget = remoteAnimationTargetArrM5935$$Nest$smwrap[i];
                        ActivityManager.RunningTaskInfo runningTaskInfo = remoteAnimationTarget.taskInfo;
                        if (runningTaskInfo != null && runningTaskInfo.getActivityType() == 5 && remoteAnimationTarget.mode == 1) {
                            transaction.hide(remoteAnimationTarget.leash);
                            break;
                        }
                        i++;
                    }
                }
                transaction.apply();
                OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback = this.val$keyguardViewMediator.mOplusKeyguardViewMediator.getOplusKgdTransitionAnimationController().wrapRemoteFinishedCallback(new IRemoteAnimationFinishedCallback.Stub() { // from class: com.android.systemui.keyguard.KeyguardService.1.1
                    public void onAnimationFinished() {
                        Slog.d("KeyguardService", "Finish IRemoteAnimationRunner.");
                        finish(iBinder);
                    }
                });
                if (oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback instanceof OplusRemoteAnimationFinishedCallbackWrapper) {
                    OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback;
                    oplusRemoteAnimationFinishedCallbackWrapper.onAnimationStartForNewTransition(transitionInfo, remoteAnimationTargetArrM5935$$Nest$smwrap, remoteAnimationTargetArrM5935$$Nest$smwrap2, remoteAnimationTargetArr);
                    this.mCustomFinishedCallback = oplusRemoteAnimationFinishedCallbackWrapper;
                }
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.notifyLauncherSurfaceControlIfNeeded(transitionInfo);
                OplusKgdRemoteAnimationRunner oplusKgdRemoteAnimationRunner = occludeAnimationRunner;
                if (oplusKgdRemoteAnimationRunner instanceof OplusKgdRemoteAnimationRunner) {
                    oplusKgdRemoteAnimationRunner.onAnimationStart(transitionInfo, KeyguardService.m5934$$Nest$smgetTransitionOldType(transitionInfo.getType(), transitionInfo.getFlags(), remoteAnimationTargetArrM5935$$Nest$smwrap), remoteAnimationTargetArrM5935$$Nest$smwrap, remoteAnimationTargetArrM5935$$Nest$smwrap2, remoteAnimationTargetArr, oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback);
                } else {
                    oplusKgdRemoteAnimationRunner.onAnimationStart(KeyguardService.m5934$$Nest$smgetTransitionOldType(transitionInfo.getType(), transitionInfo.getFlags(), remoteAnimationTargetArrM5935$$Nest$smwrap), remoteAnimationTargetArrM5935$$Nest$smwrap, remoteAnimationTargetArrM5935$$Nest$smwrap2, remoteAnimationTargetArr, oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback);
                }
            }
        };
        final IRemoteAnimationRunner occludeByDreamAnimationRunner = getOccludeByDreamAnimationRunner();
        RemoteTransitionStub remoteTransitionStub4 = new RemoteTransitionStub() { // from class: com.android.systemui.keyguard.KeyguardService.1

            @GuardedBy({"mLeashMap"})
            private final ArrayMap<SurfaceControl, SurfaceControl> mLeashMap = new ArrayMap<>();
            private final CounterRotator mCounterRotator = new CounterRotator();

            @GuardedBy({"mLeashMap"})
            private final Map<IBinder, IRemoteTransitionFinishedCallback> mFinishCallbacks = new WeakHashMap();
            private OplusRemoteAnimationFinishedCallbackWrapper mCustomFinishedCallback = null;
            private IRemoteTransitionFinishedCallback mMergeFinishCallback = null;

            /* JADX INFO: Access modifiers changed from: private */
            public void finish(IBinder iBinder) {
                SurfaceControl.Transaction transaction;
                IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallbackRemove;
                OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = occludeByDreamAnimationRunner;
                if (oplusRemoteAnimationFinishedCallbackWrapper instanceof OplusRemoteAnimationFinishedCallbackWrapper) {
                    this.mCustomFinishedCallback = null;
                    oplusRemoteAnimationFinishedCallbackWrapper.onAnimationFinished();
                }
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.setBlockAlphaFlag(false);
                synchronized (this.mLeashMap) {
                    try {
                        if (this.mCounterRotator.getSurface() == null || !this.mCounterRotator.getSurface().isValid()) {
                            transaction = null;
                        } else {
                            transaction = new SurfaceControl.Transaction();
                            this.mCounterRotator.cleanUp(transaction);
                        }
                        this.mLeashMap.clear();
                        iRemoteTransitionFinishedCallbackRemove = this.mFinishCallbacks.remove(iBinder);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (iRemoteTransitionFinishedCallbackRemove == null) {
                    if (transaction != null) {
                        transaction.apply();
                    }
                } else {
                    iRemoteTransitionFinishedCallbackRemove.onTransitionFinished((WindowContainerTransaction) null, transaction);
                    if (this.mMergeFinishCallback != null) {
                        Log.i("KeyguardService", "mergeFinishCallback call");
                        this.mMergeFinishCallback.onTransitionFinished((WindowContainerTransaction) null, (SurfaceControl.Transaction) null);
                        this.mMergeFinishCallback = null;
                    }
                }
            }

            private static void initAlphaForAnimationTargets(@NonNull SurfaceControl.Transaction transaction, @NonNull RemoteAnimationTarget[] remoteAnimationTargetArr) {
                for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
                    if (remoteAnimationTarget.mode == 0) {
                        transaction.setAlpha(remoteAnimationTarget.leash, 0.0f);
                    }
                }
            }

            private boolean isNeedDelayMergeFinishCallback(TransitionInfo transitionInfo) {
                if (this.mCustomFinishedCallback == null || transitionInfo.getType() != 12) {
                    return false;
                }
                if (this.mCustomFinishedCallback.getAnimType() == 1) {
                    Log.w("KeyguardService", "delay in spruce anim");
                    return true;
                }
                if (this.mCustomFinishedCallback.isKeyguardGoingAwayTransition() && transitionInfo.getDebugId() != -1) {
                    Log.w("KeyguardService", "delay sleep merge in unlock anim");
                    return true;
                }
                if (!this.mCustomFinishedCallback.isKeyguardToFrontTransitionInWorkshopDimming() || transitionInfo.getDebugId() != -1) {
                    return false;
                }
                Log.w("KeyguardService", "delay sleep merge in lock anim");
                return true;
            }

            public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
                boolean z = false;
                boolean z2 = (transitionInfo.getFlags() & 64) != 0;
                OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = this.mCustomFinishedCallback;
                if (oplusRemoteAnimationFinishedCallbackWrapper != null) {
                    boolean z3 = (transitionInfo.getFlags() & 256) != 0;
                    boolean z4 = (oplusRemoteAnimationFinishedCallbackWrapper.getInfoFlags() & 256) != 0;
                    boolean z5 = (oplusRemoteAnimationFinishedCallbackWrapper.getInfoFlags() & 64) != 0;
                    OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = this.val$keyguardViewMediator.mOplusKeyguardViewMediator;
                    boolean z6 = z4 && z2;
                    if (z5 && z3) {
                        z = true;
                    }
                    oplusKeyguardViewMediatorEx.onMergeAnimation(z6, z);
                } else if (z2) {
                    this.val$keyguardViewMediator.mOplusKeyguardViewMediator.onMergeAnimation(true, false);
                }
                Log.i("KeyguardService", "mergeAnimation: id=" + transitionInfo.getDebugId() + ", type=" + WindowManager.transitTypeToString(transitionInfo.getType()));
                if ((transitionInfo.getFlags() & 2048) != 0) {
                    Log.i("KeyguardService", "Transition merged with keyguard appearing, setPendingLock(true) and cancelKeyguardExitAnimation()");
                    this.val$keyguardViewMediator.setPendingLock(true);
                    this.val$keyguardViewMediator.cancelKeyguardExitAnimation();
                } else {
                    if (this.mCustomFinishedCallback != null && transitionInfo.getType() == com.oplus.wrapper.view.WindowManager.TRANSIT_OPEN && this.mCustomFinishedCallback.isKeyguardGoingAwayTransition()) {
                        Log.i("KeyguardService", "if transit is open type, not need cancel IRemoteAnimationRunner");
                        return;
                    }
                    if (isNeedDelayMergeFinishCallback(transitionInfo)) {
                        Log.w("KeyguardService", "delay new transition finish after current transition finish");
                        this.mMergeFinishCallback = iRemoteTransitionFinishedCallback;
                    } else {
                        try {
                            occludeByDreamAnimationRunner.onAnimationCancelled();
                            finish(iBinder2);
                        } catch (RemoteException unused2) {
                        }
                    }
                }
            }

            public void onTransitionConsumed(IBinder iBinder, boolean z) {
                KgdLogUtil.i("KeyguardService", "onTransitionConsumed transition:" + iBinder.toString() + ", boolean:" + z);
                Lazy lazy2 = KeyguardService.mKeyguardServiceEx;
                if (lazy2 != null) {
                    ((OplusKeyguardServiceEx) lazy2.get()).onTransitionConsumed(iBinder, z);
                } else {
                    Log.e("KeyguardService", "mKeyguardServiceEx is null, cannot call onTransitionConsumed");
                }
            }

            public void startAnimation(final IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
                RemoteAnimationTarget[] remoteAnimationTargetArrM5935$$Nest$smwrap;
                RemoteAnimationTarget[] remoteAnimationTargetArrM5935$$Nest$smwrap2;
                Slog.d("KeyguardService", "Starts IRemoteAnimationRunner: id=" + transitionInfo.getDebugId() + ", type=" + WindowManager.transitTypeToString(transitionInfo.getType()) + ", flag=0x" + Integer.toHexString(transitionInfo.getFlags()));
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.modifyTransitionInfoIfNeed(transitionInfo);
                this.mMergeFinishCallback = null;
                int i = 0;
                RemoteAnimationTarget[] remoteAnimationTargetArr = new RemoteAnimationTarget[0];
                synchronized (this.mLeashMap) {
                    remoteAnimationTargetArrM5935$$Nest$smwrap = KeyguardService.m5935$$Nest$smwrap(transitionInfo, false, transaction, this.mLeashMap, this.mCounterRotator);
                    remoteAnimationTargetArrM5935$$Nest$smwrap2 = KeyguardService.m5935$$Nest$smwrap(transitionInfo, true, transaction, this.mLeashMap, this.mCounterRotator);
                    this.mFinishCallbacks.put(iBinder, iRemoteTransitionFinishedCallback);
                }
                for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                    if (TransitionInfo.isIndependent(change, transitionInfo)) {
                        transaction.setAlpha(change.getLeash(), this.val$keyguardViewMediator.mOplusKeyguardViewMediator.hookRemoteChangeLeashAlphaInit(change.getTaskInfo()));
                        this.val$keyguardViewMediator.mOplusKeyguardViewMediator.modifyRemoteChangeIfNeed(transitionInfo, transaction, change);
                    }
                }
                initAlphaForAnimationTargets(transaction, remoteAnimationTargetArrM5935$$Nest$smwrap);
                boolean z = transitionInfo.getType() == com.oplus.wrapper.view.WindowManager.TRANSIT_OPEN && remoteAnimationTargetArrM5935$$Nest$smwrap2 != null && remoteAnimationTargetArrM5935$$Nest$smwrap2.length == 1 && transitionInfo.getFlags() == 8256;
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.setBlockAlphaFlag(z);
                if (!z) {
                    initAlphaForAnimationTargets(transaction, remoteAnimationTargetArrM5935$$Nest$smwrap2);
                }
                if ((transitionInfo.getFlags() & 256) != 0) {
                    int length = remoteAnimationTargetArrM5935$$Nest$smwrap.length;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        RemoteAnimationTarget remoteAnimationTarget = remoteAnimationTargetArrM5935$$Nest$smwrap[i];
                        ActivityManager.RunningTaskInfo runningTaskInfo = remoteAnimationTarget.taskInfo;
                        if (runningTaskInfo != null && runningTaskInfo.getActivityType() == 5 && remoteAnimationTarget.mode == 1) {
                            transaction.hide(remoteAnimationTarget.leash);
                            break;
                        }
                        i++;
                    }
                }
                transaction.apply();
                OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback = this.val$keyguardViewMediator.mOplusKeyguardViewMediator.getOplusKgdTransitionAnimationController().wrapRemoteFinishedCallback(new IRemoteAnimationFinishedCallback.Stub() { // from class: com.android.systemui.keyguard.KeyguardService.1.1
                    public void onAnimationFinished() {
                        Slog.d("KeyguardService", "Finish IRemoteAnimationRunner.");
                        finish(iBinder);
                    }
                });
                if (oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback instanceof OplusRemoteAnimationFinishedCallbackWrapper) {
                    OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback;
                    oplusRemoteAnimationFinishedCallbackWrapper.onAnimationStartForNewTransition(transitionInfo, remoteAnimationTargetArrM5935$$Nest$smwrap, remoteAnimationTargetArrM5935$$Nest$smwrap2, remoteAnimationTargetArr);
                    this.mCustomFinishedCallback = oplusRemoteAnimationFinishedCallbackWrapper;
                }
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.notifyLauncherSurfaceControlIfNeeded(transitionInfo);
                OplusKgdRemoteAnimationRunner oplusKgdRemoteAnimationRunner = occludeByDreamAnimationRunner;
                if (oplusKgdRemoteAnimationRunner instanceof OplusKgdRemoteAnimationRunner) {
                    oplusKgdRemoteAnimationRunner.onAnimationStart(transitionInfo, KeyguardService.m5934$$Nest$smgetTransitionOldType(transitionInfo.getType(), transitionInfo.getFlags(), remoteAnimationTargetArrM5935$$Nest$smwrap), remoteAnimationTargetArrM5935$$Nest$smwrap, remoteAnimationTargetArrM5935$$Nest$smwrap2, remoteAnimationTargetArr, oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback);
                } else {
                    oplusKgdRemoteAnimationRunner.onAnimationStart(KeyguardService.m5934$$Nest$smgetTransitionOldType(transitionInfo.getType(), transitionInfo.getFlags(), remoteAnimationTargetArrM5935$$Nest$smwrap), remoteAnimationTargetArrM5935$$Nest$smwrap, remoteAnimationTargetArrM5935$$Nest$smwrap2, remoteAnimationTargetArr, oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback);
                }
            }
        };
        final IRemoteAnimationRunner unoccludeAnimationRunner = getUnoccludeAnimationRunner();
        keyguardTransitions.register(remoteTransitionStub, remoteTransitionStub2, remoteTransitionStub3, remoteTransitionStub4, new RemoteTransitionStub() { // from class: com.android.systemui.keyguard.KeyguardService.1

            @GuardedBy({"mLeashMap"})
            private final ArrayMap<SurfaceControl, SurfaceControl> mLeashMap = new ArrayMap<>();
            private final CounterRotator mCounterRotator = new CounterRotator();

            @GuardedBy({"mLeashMap"})
            private final Map<IBinder, IRemoteTransitionFinishedCallback> mFinishCallbacks = new WeakHashMap();
            private OplusRemoteAnimationFinishedCallbackWrapper mCustomFinishedCallback = null;
            private IRemoteTransitionFinishedCallback mMergeFinishCallback = null;

            /* JADX INFO: Access modifiers changed from: private */
            public void finish(IBinder iBinder) {
                SurfaceControl.Transaction transaction;
                IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallbackRemove;
                OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = unoccludeAnimationRunner;
                if (oplusRemoteAnimationFinishedCallbackWrapper instanceof OplusRemoteAnimationFinishedCallbackWrapper) {
                    this.mCustomFinishedCallback = null;
                    oplusRemoteAnimationFinishedCallbackWrapper.onAnimationFinished();
                }
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.setBlockAlphaFlag(false);
                synchronized (this.mLeashMap) {
                    try {
                        if (this.mCounterRotator.getSurface() == null || !this.mCounterRotator.getSurface().isValid()) {
                            transaction = null;
                        } else {
                            transaction = new SurfaceControl.Transaction();
                            this.mCounterRotator.cleanUp(transaction);
                        }
                        this.mLeashMap.clear();
                        iRemoteTransitionFinishedCallbackRemove = this.mFinishCallbacks.remove(iBinder);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (iRemoteTransitionFinishedCallbackRemove == null) {
                    if (transaction != null) {
                        transaction.apply();
                    }
                } else {
                    iRemoteTransitionFinishedCallbackRemove.onTransitionFinished((WindowContainerTransaction) null, transaction);
                    if (this.mMergeFinishCallback != null) {
                        Log.i("KeyguardService", "mergeFinishCallback call");
                        this.mMergeFinishCallback.onTransitionFinished((WindowContainerTransaction) null, (SurfaceControl.Transaction) null);
                        this.mMergeFinishCallback = null;
                    }
                }
            }

            private static void initAlphaForAnimationTargets(@NonNull SurfaceControl.Transaction transaction, @NonNull RemoteAnimationTarget[] remoteAnimationTargetArr) {
                for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
                    if (remoteAnimationTarget.mode == 0) {
                        transaction.setAlpha(remoteAnimationTarget.leash, 0.0f);
                    }
                }
            }

            private boolean isNeedDelayMergeFinishCallback(TransitionInfo transitionInfo) {
                if (this.mCustomFinishedCallback == null || transitionInfo.getType() != 12) {
                    return false;
                }
                if (this.mCustomFinishedCallback.getAnimType() == 1) {
                    Log.w("KeyguardService", "delay in spruce anim");
                    return true;
                }
                if (this.mCustomFinishedCallback.isKeyguardGoingAwayTransition() && transitionInfo.getDebugId() != -1) {
                    Log.w("KeyguardService", "delay sleep merge in unlock anim");
                    return true;
                }
                if (!this.mCustomFinishedCallback.isKeyguardToFrontTransitionInWorkshopDimming() || transitionInfo.getDebugId() != -1) {
                    return false;
                }
                Log.w("KeyguardService", "delay sleep merge in lock anim");
                return true;
            }

            public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
                boolean z = false;
                boolean z2 = (transitionInfo.getFlags() & 64) != 0;
                OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = this.mCustomFinishedCallback;
                if (oplusRemoteAnimationFinishedCallbackWrapper != null) {
                    boolean z3 = (transitionInfo.getFlags() & 256) != 0;
                    boolean z4 = (oplusRemoteAnimationFinishedCallbackWrapper.getInfoFlags() & 256) != 0;
                    boolean z5 = (oplusRemoteAnimationFinishedCallbackWrapper.getInfoFlags() & 64) != 0;
                    OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = this.val$keyguardViewMediator.mOplusKeyguardViewMediator;
                    boolean z6 = z4 && z2;
                    if (z5 && z3) {
                        z = true;
                    }
                    oplusKeyguardViewMediatorEx.onMergeAnimation(z6, z);
                } else if (z2) {
                    this.val$keyguardViewMediator.mOplusKeyguardViewMediator.onMergeAnimation(true, false);
                }
                Log.i("KeyguardService", "mergeAnimation: id=" + transitionInfo.getDebugId() + ", type=" + WindowManager.transitTypeToString(transitionInfo.getType()));
                if ((transitionInfo.getFlags() & 2048) != 0) {
                    Log.i("KeyguardService", "Transition merged with keyguard appearing, setPendingLock(true) and cancelKeyguardExitAnimation()");
                    this.val$keyguardViewMediator.setPendingLock(true);
                    this.val$keyguardViewMediator.cancelKeyguardExitAnimation();
                } else {
                    if (this.mCustomFinishedCallback != null && transitionInfo.getType() == com.oplus.wrapper.view.WindowManager.TRANSIT_OPEN && this.mCustomFinishedCallback.isKeyguardGoingAwayTransition()) {
                        Log.i("KeyguardService", "if transit is open type, not need cancel IRemoteAnimationRunner");
                        return;
                    }
                    if (isNeedDelayMergeFinishCallback(transitionInfo)) {
                        Log.w("KeyguardService", "delay new transition finish after current transition finish");
                        this.mMergeFinishCallback = iRemoteTransitionFinishedCallback;
                    } else {
                        try {
                            unoccludeAnimationRunner.onAnimationCancelled();
                            finish(iBinder2);
                        } catch (RemoteException unused2) {
                        }
                    }
                }
            }

            public void onTransitionConsumed(IBinder iBinder, boolean z) {
                KgdLogUtil.i("KeyguardService", "onTransitionConsumed transition:" + iBinder.toString() + ", boolean:" + z);
                Lazy lazy2 = KeyguardService.mKeyguardServiceEx;
                if (lazy2 != null) {
                    ((OplusKeyguardServiceEx) lazy2.get()).onTransitionConsumed(iBinder, z);
                } else {
                    Log.e("KeyguardService", "mKeyguardServiceEx is null, cannot call onTransitionConsumed");
                }
            }

            public void startAnimation(final IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
                RemoteAnimationTarget[] remoteAnimationTargetArrM5935$$Nest$smwrap;
                RemoteAnimationTarget[] remoteAnimationTargetArrM5935$$Nest$smwrap2;
                Slog.d("KeyguardService", "Starts IRemoteAnimationRunner: id=" + transitionInfo.getDebugId() + ", type=" + WindowManager.transitTypeToString(transitionInfo.getType()) + ", flag=0x" + Integer.toHexString(transitionInfo.getFlags()));
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.modifyTransitionInfoIfNeed(transitionInfo);
                this.mMergeFinishCallback = null;
                int i = 0;
                RemoteAnimationTarget[] remoteAnimationTargetArr = new RemoteAnimationTarget[0];
                synchronized (this.mLeashMap) {
                    remoteAnimationTargetArrM5935$$Nest$smwrap = KeyguardService.m5935$$Nest$smwrap(transitionInfo, false, transaction, this.mLeashMap, this.mCounterRotator);
                    remoteAnimationTargetArrM5935$$Nest$smwrap2 = KeyguardService.m5935$$Nest$smwrap(transitionInfo, true, transaction, this.mLeashMap, this.mCounterRotator);
                    this.mFinishCallbacks.put(iBinder, iRemoteTransitionFinishedCallback);
                }
                for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                    if (TransitionInfo.isIndependent(change, transitionInfo)) {
                        transaction.setAlpha(change.getLeash(), this.val$keyguardViewMediator.mOplusKeyguardViewMediator.hookRemoteChangeLeashAlphaInit(change.getTaskInfo()));
                        this.val$keyguardViewMediator.mOplusKeyguardViewMediator.modifyRemoteChangeIfNeed(transitionInfo, transaction, change);
                    }
                }
                initAlphaForAnimationTargets(transaction, remoteAnimationTargetArrM5935$$Nest$smwrap);
                boolean z = transitionInfo.getType() == com.oplus.wrapper.view.WindowManager.TRANSIT_OPEN && remoteAnimationTargetArrM5935$$Nest$smwrap2 != null && remoteAnimationTargetArrM5935$$Nest$smwrap2.length == 1 && transitionInfo.getFlags() == 8256;
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.setBlockAlphaFlag(z);
                if (!z) {
                    initAlphaForAnimationTargets(transaction, remoteAnimationTargetArrM5935$$Nest$smwrap2);
                }
                if ((transitionInfo.getFlags() & 256) != 0) {
                    int length = remoteAnimationTargetArrM5935$$Nest$smwrap.length;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        RemoteAnimationTarget remoteAnimationTarget = remoteAnimationTargetArrM5935$$Nest$smwrap[i];
                        ActivityManager.RunningTaskInfo runningTaskInfo = remoteAnimationTarget.taskInfo;
                        if (runningTaskInfo != null && runningTaskInfo.getActivityType() == 5 && remoteAnimationTarget.mode == 1) {
                            transaction.hide(remoteAnimationTarget.leash);
                            break;
                        }
                        i++;
                    }
                }
                transaction.apply();
                OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback = this.val$keyguardViewMediator.mOplusKeyguardViewMediator.getOplusKgdTransitionAnimationController().wrapRemoteFinishedCallback(new IRemoteAnimationFinishedCallback.Stub() { // from class: com.android.systemui.keyguard.KeyguardService.1.1
                    public void onAnimationFinished() {
                        Slog.d("KeyguardService", "Finish IRemoteAnimationRunner.");
                        finish(iBinder);
                    }
                });
                if (oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback instanceof OplusRemoteAnimationFinishedCallbackWrapper) {
                    OplusRemoteAnimationFinishedCallbackWrapper oplusRemoteAnimationFinishedCallbackWrapper = oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback;
                    oplusRemoteAnimationFinishedCallbackWrapper.onAnimationStartForNewTransition(transitionInfo, remoteAnimationTargetArrM5935$$Nest$smwrap, remoteAnimationTargetArrM5935$$Nest$smwrap2, remoteAnimationTargetArr);
                    this.mCustomFinishedCallback = oplusRemoteAnimationFinishedCallbackWrapper;
                }
                this.val$keyguardViewMediator.mOplusKeyguardViewMediator.notifyLauncherSurfaceControlIfNeeded(transitionInfo);
                OplusKgdRemoteAnimationRunner oplusKgdRemoteAnimationRunner = unoccludeAnimationRunner;
                if (oplusKgdRemoteAnimationRunner instanceof OplusKgdRemoteAnimationRunner) {
                    oplusKgdRemoteAnimationRunner.onAnimationStart(transitionInfo, KeyguardService.m5934$$Nest$smgetTransitionOldType(transitionInfo.getType(), transitionInfo.getFlags(), remoteAnimationTargetArrM5935$$Nest$smwrap), remoteAnimationTargetArrM5935$$Nest$smwrap, remoteAnimationTargetArrM5935$$Nest$smwrap2, remoteAnimationTargetArr, oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback);
                } else {
                    oplusKgdRemoteAnimationRunner.onAnimationStart(KeyguardService.m5934$$Nest$smgetTransitionOldType(transitionInfo.getType(), transitionInfo.getFlags(), remoteAnimationTargetArrM5935$$Nest$smwrap), remoteAnimationTargetArrM5935$$Nest$smwrap, remoteAnimationTargetArrM5935$$Nest$smwrap2, remoteAnimationTargetArr, oplusRemoteAnimationFinishedCallbackWrapperWrapRemoteFinishedCallback);
                }
            }
        });
        ContentResolver contentResolver = this.mContext.getContentResolver();
        this.mDeviceInteractive = this.mPM.isInteractive();
        int i = 2;
        this.mLockSounds = new SoundPool.Builder().setMaxStreams(ScrimUtil.isBAnimLevel(false) ? 2 : 1).setAudioAttributes(new AudioAttributes.Builder().setUsage(13).setContentType(4).build()).build();
        String string = Settings.Global.getString(contentResolver, "lock_sound");
        if (string != null) {
            this.mLockSoundId = this.mLockSounds.load(string, 1);
        }
        if (string == null || this.mLockSoundId == 0) {
            MotionLayout$$ExternalSyntheticOutline0.m("failed to load lock sound from ", string, "KeyguardViewMediator");
        }
        String string2 = Settings.Global.getString(contentResolver, "unlock_sound");
        if (string2 != null) {
            this.mUnlockSoundId = this.mLockSounds.load(string2, 1);
        }
        if (string2 == null || this.mUnlockSoundId == 0) {
            MotionLayout$$ExternalSyntheticOutline0.m("failed to load unlock sound from ", string2, "KeyguardViewMediator");
        }
        String string3 = Settings.Global.getString(contentResolver, "trusted_sound");
        if (string3 != null) {
            this.mTrustedSoundId = this.mLockSounds.load(string3, 1);
        }
        if (string3 == null || this.mTrustedSoundId == 0) {
            MotionLayout$$ExternalSyntheticOutline0.m("failed to load trusted sound from ", string3, "KeyguardViewMediator");
        }
        this.mLockSoundVolume = (float) Math.pow(10.0d, this.mContext.getResources().getInteger(android.R.integer.config_nightDisplayColorTemperatureMin) / 20.0f);
        this.mHideAnimation = AnimationUtils.loadAnimation(this.mContext, android.R.anim.lock_screen_behind_enter);
        new WorkLockActivityController(this.mContext, this.mUserTracker, TaskStackChangeListeners.getInstance(), ActivityTaskManager.getService());
        this.mUserTracker.addCallback(this.mUserChangedCallback, this.mContext.getMainExecutor());
        UserTracker userTracker = this.mUserTracker;
        if (((UserTrackerImpl) userTracker).isUserSwitching) {
            handleBeforeUserSwitching(userTracker.getUserId(), new KeyguardViewMediator$$ExternalSyntheticLambda30());
            handleUserSwitching(this.mUserTracker.getUserId(), new KeyguardViewMediator$$ExternalSyntheticLambda30());
        }
        JavaAdapter javaAdapter = this.mJavaAdapter;
        Flow wallpaperSupportsAmbientMode = this.mWallpaperRepository.getWallpaperSupportsAmbientMode();
        KeyguardViewMediator$$ExternalSyntheticLambda1 keyguardViewMediator$$ExternalSyntheticLambda1 = new KeyguardViewMediator$$ExternalSyntheticLambda1(i);
        keyguardViewMediator$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(wallpaperSupportsAmbientMode, keyguardViewMediator$$ExternalSyntheticLambda1);
        JavaAdapter javaAdapter2 = this.mJavaAdapter;
        Flow dozeTimeTick = this.mKeyguardInteractor.getDozeTimeTick();
        KeyguardViewMediator$$ExternalSyntheticLambda1 keyguardViewMediator$$ExternalSyntheticLambda12 = new KeyguardViewMediator$$ExternalSyntheticLambda1(3);
        keyguardViewMediator$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter2.alwaysCollectFlow(dozeTimeTick, keyguardViewMediator$$ExternalSyntheticLambda12);
    }

    public final boolean shouldWaitForProvisioning() {
        return (this.mUpdateMonitor.mDeviceProvisioned || isSecure(this.mSelectedUserInteractor.getSelectedUserId())) ? false : true;
    }

    public final void showKeyguard(Bundle bundle) {
        Trace.beginSection("KeyguardViewMediator#showKeyguard acquiring mShowKeyguardWakeLock");
        Log.d("KeyguardViewMediator", "showKeyguard");
        this.mShowKeyguardWakeLock.acquire();
        this.mLastShowRequest++;
        AnonymousClass14 anonymousClass14 = this.mHandler;
        anonymousClass14.sendMessageAtFrontOfQueue(anonymousClass14.obtainMessage(1, bundle));
        Trace.endSection();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mOplusKeyguardViewMediator.start();
        synchronized (this) {
            setupLocked();
        }
    }

    public final void startKeyguardExitAnimation(SurfaceTransition.Params params, int i, AnimatedSurface[] animatedSurfaceArr, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        AnimatedSurface[] animatedSurfaceArr2;
        AnimatedSurface[] animatedSurfaceArr3;
        Trace.beginSection("KeyguardViewMediator#startKeyguardExitAnimation");
        this.mInteractionJankMonitor.cancel(23);
        AnimatedSurface[] apps = params.getApps();
        Log.d("KeyguardViewMediator", "startKeyguardExitAnimation startTime=" + params.startTime + ",fadeoutDuration=" + params.fadeoutDuration + ", apps=" + Arrays.toString(apps) + ", wallpapers=" + Arrays.toString(params.getApps()) + ", nonApps=" + Arrays.toString(animatedSurfaceArr) + ", finishedCallback=" + iRemoteAnimationFinishedCallback);
        if (!this.mShowing) {
            if (iRemoteAnimationFinishedCallback != null) {
                try {
                    iRemoteAnimationFinishedCallback.onAnimationFinished();
                    return;
                } catch (RemoteException e) {
                    Slog.w("KeyguardViewMediator", "Failed to call onAnimationFinished", e);
                    return;
                }
            }
            return;
        }
        if (this.mOplusKeyguardViewMediator.needRapidUnlock(apps)) {
            if (!this.mOplusKeyguardViewMediator.willSupportLockOneShotLater()) {
                this.mOplusKeyguardViewMediator.sendMsgToLauncher("rapidUnlock", true);
            }
            if (iRemoteAnimationFinishedCallback != null) {
                try {
                    iRemoteAnimationFinishedCallback.onAnimationFinished();
                } catch (RemoteException unused) {
                }
            }
            animatedSurfaceArr3 = null;
            animatedSurfaceArr2 = null;
        } else {
            animatedSurfaceArr2 = animatedSurfaceArr;
            animatedSurfaceArr3 = apps;
        }
        this.mOplusKeyguardViewMediator.tryCleanWillLauncherSupportRapidUnlockOneShot();
        synchronized (this) {
            if (iRemoteAnimationFinishedCallback != null) {
                try {
                    this.mLastFinishedCallback = iRemoteAnimationFinishedCallback;
                } catch (Throwable th) {
                    throw th;
                }
            }
            OplusStartKeyguardExitAnimParams oplusStartKeyguardExitAnimParams = new OplusStartKeyguardExitAnimParams(params, i, animatedSurfaceArr3, animatedSurfaceArr2, iRemoteAnimationFinishedCallback, false, "default");
            if (!this.mOplusKeyguardViewMediator.startKeyguardExitAnimation(oplusStartKeyguardExitAnimParams, this.mHiding)) {
                this.mHandler.sendMessage(this.mHandler.obtainMessage(12, oplusStartKeyguardExitAnimParams));
            }
        }
        Trace.endSection();
    }

    public final void statusBarServiceDisableForUser(int i, String str) {
        KeyguardViewMediator$$ExternalSyntheticLambda15 keyguardViewMediator$$ExternalSyntheticLambda15 = new KeyguardViewMediator$$ExternalSyntheticLambda15();
        keyguardViewMediator$$ExternalSyntheticLambda15.f$0 = this;
        keyguardViewMediator$$ExternalSyntheticLambda15.f$1 = i;
        keyguardViewMediator$$ExternalSyntheticLambda15.f$2 = str;
        VarHandle.storeStoreFence();
        Log.i("KeyguardViewMediator", "disableForUser enqueue flags=" + i + " mode=dedicated");
        getStatusBarDisableExecutor().execute(keyguardViewMediator$$ExternalSyntheticLambda15);
    }

    public final void updateInputRestrictedLocked() {
        boolean z = this.mShowing || this.mNeedToReshowWhenReenabled;
        if (this.mInputRestricted != z) {
            this.mInputRestricted = z;
            for (int size = this.mKeyguardStateCallbacks.size() - 1; size >= 0; size--) {
                IKeyguardStateCallback iKeyguardStateCallback = (IKeyguardStateCallback) this.mKeyguardStateCallbacks.get(size);
                try {
                    iKeyguardStateCallback.onInputRestrictedStateChanged(z);
                } catch (RemoteException e) {
                    Slog.w("KeyguardViewMediator", "Failed to call onDeviceProvisioned", e);
                    if (e instanceof DeadObjectException) {
                        this.mKeyguardStateCallbacks.remove(iKeyguardStateCallback);
                    }
                }
            }
        }
    }

    public final void userActivity() {
        this.mOplusKeyguardViewMediator.userActivity(this.mPM);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    class ExitTransition extends RemoteTransitionStub {
        private final KeyguardTransitionHelper mHelper;

        private ExitTransition() {
            this.mHelper = new KeyguardTransitionHelper();
        }

        public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            KeyguardViewMediator.this.cancelKeyguardExitAnimation();
            this.mHelper.mergeAnimation(transitionInfo, transaction, iBinder2);
        }

        public void startAnimation(final IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            Trace.beginSection("ExitTransition.startAnimation#startKeyguardExitAnimation");
            this.mHelper.setUpAnimation(iBinder, transitionInfo, transaction, iRemoteTransitionFinishedCallback);
            transaction.apply();
            KeyguardViewMediator.this.startKeyguardExitAnimation(SurfaceTransition.Params.create(0L, 0L, iBinder, transitionInfo, transaction, new IRemoteTransitionFinishedCallback.Stub() { // from class: com.android.systemui.keyguard.KeyguardViewMediator.ExitTransition.1
                public void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction2) {
                    ExitTransition.this.mHelper.cleanUpAnimation(iBinder, transaction2);
                }
            }), 0, null, null);
            Trace.endSection();
        }

        public /* synthetic */ ExitTransition(KeyguardViewMediator keyguardViewMediator, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardViewMediator$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 implements UserTracker.Callback {
        public /* synthetic */ KeyguardViewMediator this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onBeforeUserSwitching(int i, Runnable runnable) {
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = keyguardViewMediator.mOplusKeyguardViewMediator;
            oplusKeyguardViewMediatorEx.onBeforeUserSwitching();
            if (oplusKeyguardViewMediatorEx.isKeyguardDoneDelayForMultiUserSwitch) {
                Log.d("KeyguardViewMediator", "onBeforeUserSwitching(), do keyguardDone first");
                oplusKeyguardViewMediatorEx.resetKeyguardDoneDelayForMultiUserSwitchIfNeeded();
                keyguardViewMediator.keyguardDone();
            } else if (oplusKeyguardViewMediatorEx.getUserSwitchShouldKeyguardDoneDelay()) {
                Log.d("KeyguardViewMediator", "onBeforeUserSwitching(), reset KeyguardDoneDelay");
                oplusKeyguardViewMediatorEx.consumeKeyguardDoneDelay();
            }
            AnonymousClass14 anonymousClass14 = keyguardViewMediator.mHandler;
            anonymousClass14.sendMessage(anonymousClass14.obtainMessage(21, i, 0, runnable));
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            AnonymousClass14 anonymousClass14 = this.this$0.mHandler;
            anonymousClass14.sendMessage(anonymousClass14.obtainMessage(23, i, 0));
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanging(int i, Context context, Runnable runnable) {
            AnonymousClass14 anonymousClass14 = this.this$0.mHandler;
            anonymousClass14.sendMessage(anonymousClass14.obtainMessage(22, i, 0, runnable));
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }
    }
}
