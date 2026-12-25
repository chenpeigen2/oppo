package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.ColorStateList;
import android.hardware.biometrics.BiometricSourceType;
import android.os.AsyncTask;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.animation.Interpolator;
import android.window.BackEvent;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.internal.util.LatencyTracker;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.KeyguardViewController;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.TrustGrantFlags;
import com.android.keyguard.ViewMediatorCallback;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DejankUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.back.FlingOnBackAnimationCallback;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.bouncer.ui.BouncerView;
import com.android.systemui.bouncer.ui.BouncerViewDelegate;
import com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$delegate$1;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.dock.DockManager;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.keyguard.DismissCallbackRegistry;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.OplusKeyguardBouncerEx;
import com.android.systemui.keyguard.domain.interactor.KeyguardDismissTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.TaskbarDelegate;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.shade.CameraLauncher;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.shade.ShadeExpansionListener;
import com.android.systemui.shade.ShadeStateListener;
import com.android.systemui.shade.ShadeSurface;
import com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.domain.interactor.StatusBarKeyguardViewManagerInteractor;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.unfold.FoldAodAnimationController;
import com.android.systemui.unfold.SysUIUnfoldComponent;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.MessageRouterImpl;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class StatusBarKeyguardViewManager implements RemoteInputController.Callback, StatusBarStateController.StateListener, ConfigurationController.ConfigurationListener, ShadeExpansionListener, NavigationModeController.ModeChangedListener, KeyguardViewController, FoldAodAnimationController.FoldAodAnimationStatus {
    public final ActivityStarter mActivityStarter;
    public ActivityStarter.OnDismissAction mAfterKeyguardGoneAction;
    public final ArrayList mAfterKeyguardGoneRunnables;
    public final AlternateBouncerInteractor mAlternateBouncerInteractor;
    public BiometricUnlockController mBiometricUnlockController;
    public boolean mBouncerShowingOverDream;
    public final Set mCallbacks;
    public CentralSurfacesImpl mCentralSurfaces;
    public boolean mCentralSurfacesRegistered;
    public final CommunalSceneInteractor mCommunalSceneInteractor;
    public final ConfigurationController mConfigurationController;
    public final Context mContext;
    public boolean mDismissActionWillAnimateOnKeyguard;
    public final DismissCallbackRegistry mDismissCallbackRegistry;
    public final AnonymousClass3 mDockEventListener;
    public final DockManager mDockManager;
    public boolean mDozing;
    public final DreamOverlayStateController mDreamOverlayStateController;
    public final AnonymousClass1 mExpansionCallback;
    public boolean mFirstUpdate;
    public final FoldAodAnimationController mFoldAodAnimationController;
    public boolean mGesturalNav;
    public boolean mGlobalActionsVisible;
    public boolean mIsBackCallbackRegistered;
    public final JavaAdapter mJavaAdapter;
    public final KeyguardDismissTransitionInteractor mKeyguardDismissTransitionInteractor;
    public Runnable mKeyguardGoneCancelAction;
    public final KeyguardSecurityModel mKeyguardSecurityModel;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitor mKeyguardUpdateManager;
    public int mLastBiometricMode;
    public boolean mLastBouncerDismissible;
    public boolean mLastDozing;
    public boolean mLastGesturalNav;
    public boolean mLastGlobalActionsVisible;
    public boolean mLastOccluded;
    public boolean mLastPrimaryBouncerIsOrWillBeShowing;
    public boolean mLastPrimaryBouncerShowing;
    public boolean mLastPulsing;
    public boolean mLastRemoteInputActive;
    public boolean mLastScreenOffAnimationPlaying;
    public boolean mLastShowing;
    public final LatencyTracker mLatencyTracker;
    public final LockPatternUtils mLockPatternUtils;
    public final AnonymousClass9 mMakeNavigationBarVisibleRunnable;
    public View mNotificationContainer;
    public final Lazy mNotificationPanelViewController;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public final AnonymousClass2 mOnBackInvokedCallback;
    public DismissWithActionRequest mPendingWakeupAction;
    public final PrimaryBouncerCallbackInteractor mPrimaryBouncerCallbackInteractor;
    public final PrimaryBouncerInteractor mPrimaryBouncerInteractor;
    public final BouncerView mPrimaryBouncerView;
    public boolean mPulsing;
    public float mQsExpansion;
    public boolean mRemoteInputActive;
    public boolean mScreenOffAnimationPlaying;
    public final ScrimBlurStateUtilEx mScrimBlurStateUtils;
    public boolean mSecureLockDeviceBiometricAuthVisible;
    public boolean mSecureLockDeviceEnabled;
    public final Lazy mSecureLockDeviceInteractor;
    public boolean mSecureLockDeviceUnlockComplete;
    public final SelectedUserInteractor mSelectedUserInteractor;
    public final Lazy mShadeController;
    public ShadeLockscreenInteractor mShadeLockscreenInteractor;
    public final SysuiStatusBarStateController mStatusBarStateController;
    public TaskbarDelegate mTaskbarDelegate;
    public final KeyguardUpdateMonitorCallback mUpdateMonitorCallback;
    public final ViewMediatorCallback mViewMediatorCallback;
    public Job mListenForCanShowAlternateBouncer = null;
    public float mFraction = -1.0f;
    public boolean mTracking = false;
    public volatile boolean mIsSleeping = false;
    public boolean mIsFbeBouncerModeForCurrentSleep = false;
    public boolean mFbeBouncerPendingScreenOn = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback {
        public boolean mPrimaryBouncerAnimating;
        public /* synthetic */ StatusBarKeyguardViewManager this$0;

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onExpansionChanged(float f) {
            if (this.mPrimaryBouncerAnimating) {
                this.this$0.mCentralSurfaces.setPrimaryBouncerHiddenFraction(f);
            }
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onFullyHidden() {
            this.mPrimaryBouncerAnimating = false;
            this.this$0.updateStates();
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onFullyShown() {
            this.mPrimaryBouncerAnimating = false;
            this.this$0.updateStates();
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onStartingToHide() {
            this.mPrimaryBouncerAnimating = true;
            this.this$0.updateStates();
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onStartingToShow() {
            this.mPrimaryBouncerAnimating = true;
            this.this$0.updateStates();
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onVisibilityChanged(boolean z) {
            ViewRootImpl viewRootImpl;
            ViewRootImpl viewRootImpl2;
            StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.this$0;
            AnonymousClass2 anonymousClass2 = statusBarKeyguardViewManager.mOnBackInvokedCallback;
            statusBarKeyguardViewManager.mBouncerShowingOverDream = z && statusBarKeyguardViewManager.mDreamOverlayStateController.containsState(1);
            if (!z) {
                statusBarKeyguardViewManager.mCentralSurfaces.setPrimaryBouncerHiddenFraction(1.0f);
            }
            boolean z2 = statusBarKeyguardViewManager.mIsBackCallbackRegistered;
            if (z) {
                if (z2 || (viewRootImpl2 = statusBarKeyguardViewManager.getViewRootImpl()) == null) {
                    return;
                }
                viewRootImpl2.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, anonymousClass2);
                statusBarKeyguardViewManager.mIsBackCallbackRegistered = true;
                return;
            }
            if (!z2 || (viewRootImpl = statusBarKeyguardViewManager.getViewRootImpl()) == null) {
                return;
            }
            viewRootImpl.getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(anonymousClass2);
            statusBarKeyguardViewManager.mIsBackCallbackRegistered = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass3 implements DockManager.DockEventListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass4 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ StatusBarKeyguardViewManager this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onEmergencyCallAction() {
            StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.this$0;
            if (((KeyguardStateControllerImpl) statusBarKeyguardViewManager.mKeyguardStateController).mOccluded) {
                statusBarKeyguardViewManager.reset(true);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTrustGrantedForCurrentUser(boolean z, TrustGrantFlags trustGrantFlags, String str) {
            StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.this$0;
            AlternateBouncerInteractor alternateBouncerInteractor = statusBarKeyguardViewManager.mAlternateBouncerInteractor;
            statusBarKeyguardViewManager.updateAlternateBouncerShowing((!alternateBouncerInteractor.isVisibleState() || ((Boolean) alternateBouncerInteractor.getCanShowAlternateBouncer().getValue()).booleanValue()) ? false : alternateBouncerInteractor.hide());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager$5, reason: invalid class name */
    public final class AnonymousClass5 implements ShadeStateListener {
        public /* synthetic */ StatusBarKeyguardViewManager this$0;

        @Override // com.android.systemui.shade.ShadeStateListener
        public final void onNotificationPanelStateChanged(int i) {
            StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.this$0;
            PrimaryBouncerInteractor primaryBouncerInteractor = statusBarKeyguardViewManager.mPrimaryBouncerInteractor;
            OplusLockIconView$$ExternalSyntheticOutline0.m(i, "hidePrimaryBouncerIfNotificationPanelOpen state=", "StatusBarKeyguardViewManager");
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) statusBarKeyguardViewManager.mKeyguardStateController;
            boolean z = (!keyguardStateControllerImpl.mShowing || keyguardStateControllerImpl.mKeyguardGoingAway || keyguardStateControllerImpl.mKeyguardFadingAway) ? false : true;
            boolean z2 = i == 2;
            boolean zIsBouncerShowing = primaryBouncerInteractor.isBouncerShowing();
            if (z && z2 && zIsBouncerShowing) {
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "hidePrimaryBouncerIfNotificationPanelOpen fallback hide, state=", ", keyguardShowing=");
                sbM.append(keyguardStateControllerImpl.mShowing);
                sbM.append(", primaryBouncerShowing=");
                KgdLogUtil.i("StatusBarKeyguardViewManager", sbM.toString());
                primaryBouncerInteractor.hide();
                statusBarKeyguardViewManager.updateStates();
            }
        }

        @Override // com.android.systemui.shade.ShadeStateListener
        public final void onPanelStateChanged(int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager$7, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass7 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ StatusBarKeyguardViewManager this$0;
        public /* synthetic */ boolean val$wasFlingingToDismissKeyguard;

        public /* synthetic */ AnonymousClass7(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    CentralSurfacesImpl centralSurfacesImpl = this.this$0.mCentralSurfaces;
                    centralSurfacesImpl.mStatusBarStateController.setKeyguardRequested(false);
                    centralSurfacesImpl.updateIsKeyguard(false);
                    this.this$0.mNotificationShadeWindowController.setKeyguardFadingAway(false);
                    if (this.val$wasFlingingToDismissKeyguard) {
                        this.this$0.mCentralSurfaces.finishKeyguardFadingAway();
                    }
                    ((KeyguardViewMediator.AnonymousClass5) this.this$0.mViewMediatorCallback).keyguardGone();
                    this.this$0.executeAfterKeyguardGoneAction();
                    break;
                default:
                    this.this$0.mNotificationShadeWindowController.setKeyguardFadingAway(false);
                    if (this.val$wasFlingingToDismissKeyguard) {
                        this.this$0.mCentralSurfaces.finishKeyguardFadingAway();
                    }
                    StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.this$0;
                    if (!statusBarKeyguardViewManager.primaryBouncerIsOrWillBeShowing()) {
                        statusBarKeyguardViewManager.mAfterKeyguardGoneAction = null;
                        statusBarKeyguardViewManager.mDismissActionWillAnimateOnKeyguard = false;
                        Runnable runnable = statusBarKeyguardViewManager.mKeyguardGoneCancelAction;
                        if (runnable != null) {
                            runnable.run();
                            statusBarKeyguardViewManager.mKeyguardGoneCancelAction = null;
                            break;
                        }
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager$9, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass9 implements Runnable {
        public /* synthetic */ StatusBarKeyguardViewManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            NavigationBarView navigationBarView = this.this$0.mCentralSurfaces.getNavigationBarView();
            if (navigationBarView != null) {
                navigationBarView.setVisibility(0);
            }
            this.this$0.mNotificationShadeWindowController.getWindowRootView().getWindowInsetsController().show(WindowInsets.Type.navigationBars());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class DismissWithActionRequest {
        public boolean afterKeyguardGone;
        public Runnable cancelAction;
        public ActivityStarter.OnDismissAction dismissAction;
        public String message;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface KeyguardViewManagerCallback {
        void onQSExpansionChanged(float f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OccludingAppBiometricUI {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager$2] */
    public StatusBarKeyguardViewManager(Context context, ViewMediatorCallback viewMediatorCallback, LockPatternUtils lockPatternUtils, SysuiStatusBarStateController sysuiStatusBarStateController, ConfigurationController configurationController, KeyguardUpdateMonitor keyguardUpdateMonitor, DreamOverlayStateController dreamOverlayStateController, NavigationModeController navigationModeController, DockManager dockManager, NotificationShadeWindowController notificationShadeWindowController, KeyguardStateController keyguardStateController, Optional<SysUIUnfoldComponent> optional, Lazy lazy, LatencyTracker latencyTracker, KeyguardSecurityModel keyguardSecurityModel, PrimaryBouncerCallbackInteractor primaryBouncerCallbackInteractor, PrimaryBouncerInteractor primaryBouncerInteractor, BouncerView bouncerView, AlternateBouncerInteractor alternateBouncerInteractor, ActivityStarter activityStarter, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor, CoroutineDispatcher coroutineDispatcher, Lazy lazy2, SelectedUserInteractor selectedUserInteractor, JavaAdapter javaAdapter, Lazy lazy3, StatusBarKeyguardViewManagerInteractor statusBarKeyguardViewManagerInteractor, DelayableExecutor delayableExecutor, Lazy lazy4, DismissCallbackRegistry dismissCallbackRegistry, Lazy lazy5, ScrimBlurStateUtilEx scrimBlurStateUtilEx, Lazy lazy6, CommunalSceneInteractor communalSceneInteractor, Lazy lazy7) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mExpansionCallback = anonymousClass1;
        this.mOnBackInvokedCallback = new FlingOnBackAnimationCallback() { // from class: com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager.2
            {
                Interpolator interpolator = Interpolators.BACK_GESTURE;
            }

            @Override // com.android.systemui.animation.back.FlingOnBackAnimationCallback
            public final void onBackCancelledCompat() {
                if (StatusBarKeyguardViewManager.this.needsFullscreenBouncer() || StatusBarKeyguardViewManager.this.mPrimaryBouncerView.getDelegate() == null) {
                    return;
                }
                ((KeyguardBouncerViewBinder$bind$delegate$1) StatusBarKeyguardViewManager.this.mPrimaryBouncerView.getDelegate()).getBackCallback().onBackCancelled();
            }

            @Override // com.android.systemui.animation.back.FlingOnBackAnimationCallback
            public final void onBackInvokedCompat() {
                StatusBarKeyguardViewManager.this.onBackPressed();
                if (StatusBarKeyguardViewManager.this.needsFullscreenBouncer() || StatusBarKeyguardViewManager.this.mPrimaryBouncerView.getDelegate() == null) {
                    return;
                }
                ((KeyguardBouncerViewBinder$bind$delegate$1) StatusBarKeyguardViewManager.this.mPrimaryBouncerView.getDelegate()).getBackCallback().onBackInvoked();
            }

            @Override // com.android.systemui.animation.back.FlingOnBackAnimationCallback
            public final void onBackProgressedCompat(BackEvent backEvent) {
                if (StatusBarKeyguardViewManager.this.needsFullscreenBouncer() || StatusBarKeyguardViewManager.this.mPrimaryBouncerView.getDelegate() == null) {
                    return;
                }
                ((KeyguardBouncerViewBinder$bind$delegate$1) StatusBarKeyguardViewManager.this.mPrimaryBouncerView.getDelegate()).getBackCallback().onBackProgressed(backEvent);
            }

            @Override // com.android.systemui.animation.back.FlingOnBackAnimationCallback
            public final void onBackStartedCompat(BackEvent backEvent) {
                if (StatusBarKeyguardViewManager.this.needsFullscreenBouncer() || StatusBarKeyguardViewManager.this.mPrimaryBouncerView.getDelegate() == null) {
                    return;
                }
                ((KeyguardBouncerViewBinder$bind$delegate$1) StatusBarKeyguardViewManager.this.mPrimaryBouncerView.getDelegate()).getBackCallback().onBackStarted(backEvent);
            }
        };
        this.mIsBackCallbackRegistered = false;
        this.mGlobalActionsVisible = false;
        this.mLastGlobalActionsVisible = false;
        this.mFirstUpdate = true;
        this.mCallbacks = new HashSet();
        this.mSecureLockDeviceBiometricAuthVisible = false;
        this.mSecureLockDeviceEnabled = false;
        this.mSecureLockDeviceUnlockComplete = false;
        this.mAfterKeyguardGoneRunnables = new ArrayList();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateMonitorCallback = anonymousClass4;
        AnonymousClass9 anonymousClass9 = new AnonymousClass9();
        anonymousClass9.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMakeNavigationBarVisibleRunnable = anonymousClass9;
        this.mContext = context;
        this.mViewMediatorCallback = viewMediatorCallback;
        this.mLockPatternUtils = lockPatternUtils;
        this.mConfigurationController = configurationController;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        this.mDreamOverlayStateController = dreamOverlayStateController;
        this.mKeyguardStateController = keyguardStateController;
        this.mKeyguardUpdateManager = keyguardUpdateMonitor;
        this.mStatusBarStateController = sysuiStatusBarStateController;
        this.mShadeController = lazy;
        this.mLatencyTracker = latencyTracker;
        this.mKeyguardSecurityModel = keyguardSecurityModel;
        this.mPrimaryBouncerCallbackInteractor = primaryBouncerCallbackInteractor;
        this.mPrimaryBouncerInteractor = primaryBouncerInteractor;
        this.mPrimaryBouncerView = bouncerView;
        this.mFoldAodAnimationController = (FoldAodAnimationController) optional.map(new DozeParameters$$ExternalSyntheticLambda1()).orElse(null);
        this.mAlternateBouncerInteractor = alternateBouncerInteractor;
        this.mActivityStarter = activityStarter;
        this.mKeyguardDismissTransitionInteractor = keyguardDismissTransitionInteractor;
        this.mSelectedUserInteractor = selectedUserInteractor;
        this.mJavaAdapter = javaAdapter;
        this.mDismissCallbackRegistry = dismissCallbackRegistry;
        this.mCommunalSceneInteractor = communalSceneInteractor;
        this.mScrimBlurStateUtils = scrimBlurStateUtilEx;
        this.mSecureLockDeviceInteractor = lazy7;
        this.mNotificationPanelViewController = lazy6;
    }

    private long getNavBarShowDelay() {
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        return ((KeyguardStateControllerImpl) keyguardStateController).mKeyguardFadingAway ? keyguardStateController.getKeyguardFadingAwayDelay() : isBouncerShowing() ? 320L : 0L;
    }

    private void setDozing(boolean z) {
        if (this.mDozing != z) {
            this.mDozing = z;
            if (z || needsFullscreenBouncer() || ((KeyguardStateControllerImpl) this.mKeyguardStateController).mOccluded) {
                reset(z);
            }
            updateStates();
            if (z) {
                return;
            }
            launchPendingWakeupAction();
        }
    }

    private void setRootViewAnimationDisabled(boolean z) {
        WindowInsetsController windowInsetsController;
        ViewGroup windowRootView = this.mNotificationShadeWindowController.getWindowRootView();
        if (windowRootView == null || (windowInsetsController = windowRootView.getWindowInsetsController()) == null) {
            return;
        }
        windowInsetsController.setAnimationsDisabled(z);
    }

    public final void addCallback(KeyguardViewManagerCallback keyguardViewManagerCallback) {
        this.mCallbacks.add(keyguardViewManagerCallback);
    }

    public void consumeFromAlternateBouncerTransitionSteps(TransitionStep transitionStep) {
        hideAlternateBouncer(false);
    }

    public void consumeKeyguardAuthenticatedBiometricsHandled(Unit unit) {
        if (this.mAlternateBouncerInteractor.isVisibleState()) {
            hideAlternateBouncer(false);
        }
    }

    public final void dismissWithAction(ActivityStarter.OnDismissAction onDismissAction, Runnable runnable, boolean z, String str) {
        int mode;
        Runnable runnable2;
        AlternateBouncerInteractor alternateBouncerInteractor = this.mAlternateBouncerInteractor;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        if (keyguardStateControllerImpl.mShowing) {
            try {
                Trace.beginSection("StatusBarKeyguardViewManager#dismissWithAction");
                DismissWithActionRequest dismissWithActionRequest = this.mPendingWakeupAction;
                this.mPendingWakeupAction = null;
                if (dismissWithActionRequest != null && (runnable2 = dismissWithActionRequest.cancelAction) != null) {
                    runnable2.run();
                }
                if (this.mDozing && (mode = this.mBiometricUnlockController.getMode()) != 1 && mode != 2) {
                    DismissWithActionRequest dismissWithActionRequest2 = new DismissWithActionRequest();
                    dismissWithActionRequest2.dismissAction = onDismissAction;
                    dismissWithActionRequest2.cancelAction = runnable;
                    dismissWithActionRequest2.afterKeyguardGone = z;
                    dismissWithActionRequest2.message = str;
                    VarHandle.storeStoreFence();
                    this.mPendingWakeupAction = dismissWithActionRequest2;
                    return;
                }
                this.mAfterKeyguardGoneAction = onDismissAction;
                this.mKeyguardGoneCancelAction = runnable;
                this.mDismissActionWillAnimateOnKeyguard = onDismissAction != null && onDismissAction.willRunAnimationOnKeyguard();
                boolean zBooleanValue = ((Boolean) alternateBouncerInteractor.getCanShowAlternateBouncer().getValue()).booleanValue();
                PrimaryBouncerInteractor primaryBouncerInteractor = this.mPrimaryBouncerInteractor;
                if (zBooleanValue) {
                    if (!z) {
                        primaryBouncerInteractor.setDismissAction(this.mAfterKeyguardGoneAction, this.mKeyguardGoneCancelAction);
                        this.mAfterKeyguardGoneAction = null;
                        this.mKeyguardGoneCancelAction = null;
                    }
                    Log.d("StatusBarKeyguardViewManager", "dismissWithAction:alternateBouncer.forceShow()");
                    alternateBouncerInteractor.forceShow();
                    updateAlternateBouncerShowing(alternateBouncerInteractor.isVisibleState());
                    setKeyguardMessage(str, null);
                    return;
                }
                ((KeyguardViewMediator.AnonymousClass5) this.mViewMediatorCallback).setCustomMessage(str);
                if (z) {
                    primaryBouncerInteractor.show(true, "StatusBarKeyguardViewManager#dismissWithAction, afterKeyguardGone");
                } else {
                    primaryBouncerInteractor.setDismissAction(this.mAfterKeyguardGoneAction, this.mKeyguardGoneCancelAction);
                    if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBouncer().isRepairModeWhenReboot()) {
                        KgdLogUtil.i("StatusBarKeyguardViewManager", "isRepairModeWhenReboot, set expanded height 0f");
                        ((NotificationPanelViewController) this.mNotificationPanelViewController.get()).setExpandedHeight(0.0f);
                    }
                    primaryBouncerInteractor.show(true, "StatusBarKeyguardViewManager#dismissWithAction");
                    this.mAfterKeyguardGoneAction = null;
                    this.mKeyguardGoneCancelAction = null;
                }
            } finally {
                Trace.endSection();
            }
        } else {
            Log.w("StatusBarKeyguardViewManager", "Ignoring request to dismiss, dumping state: ");
            StringWriter stringWriter = new StringWriter();
            keyguardStateControllerImpl.dump(new PrintWriter(stringWriter), null);
            Log.w("StatusBarKeyguardViewManager", stringWriter.toString());
        }
        updateStates();
    }

    public final void executeAfterKeyguardGoneAction() {
        ActivityStarter.OnDismissAction onDismissAction = this.mAfterKeyguardGoneAction;
        if (onDismissAction != null) {
            onDismissAction.onDismiss();
            this.mAfterKeyguardGoneAction = null;
        }
        this.mKeyguardGoneCancelAction = null;
        int i = 0;
        this.mDismissActionWillAnimateOnKeyguard = false;
        while (true) {
            int size = this.mAfterKeyguardGoneRunnables.size();
            ArrayList arrayList = this.mAfterKeyguardGoneRunnables;
            if (i >= size) {
                arrayList.clear();
                return;
            } else {
                ((Runnable) arrayList.get(i)).run();
                i++;
            }
        }
    }

    public ActivityStarter.OnDismissAction getAfterKeyguardGoneAction() {
        return this.mAfterKeyguardGoneAction;
    }

    public boolean getLastNavBarVisible() {
        boolean z = this.mLastShowing && !this.mLastOccluded;
        boolean z2 = this.mLastDozing;
        return !(z || (z2 && this.mLastBiometricMode != 2) || this.mLastScreenOffAnimationPlaying) || this.mLastRemoteInputActive || (((z && !z2 && !this.mLastScreenOffAnimationPlaying) || this.mLastPulsing) && this.mLastGesturalNav) || this.mLastGlobalActionsVisible;
    }

    public float getQsExpansion() {
        return this.mQsExpansion;
    }

    @Override // com.android.keyguard.KeyguardViewController
    public ViewRootImpl getViewRootImpl() {
        ViewGroup windowRootView = this.mNotificationShadeWindowController.getWindowRootView();
        if (windowRootView != null) {
            return windowRootView.getViewRootImpl();
        }
        return null;
    }

    public final void hide(long j, long j2) {
        StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "hide startTime: ", " , fadeoutDuration: ");
        long j3 = j2;
        sbM.append(j3);
        Log.i("StatusBarKeyguardViewManager", sbM.toString());
        Trace.beginSection("StatusBarKeyguardViewManager#hide");
        NotificationShadeWindowController notificationShadeWindowController = this.mNotificationShadeWindowController;
        DejankUtils.notifyRendererOfExpensiveFrame(notificationShadeWindowController.getWindowRootView(), "StatusBarKeyguardViewManager#hide");
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        int i = 0;
        keyguardStateControllerImpl.notifyKeyguardState(false, keyguardStateControllerImpl.mOccluded);
        launchPendingWakeupAction();
        if (this.mKeyguardUpdateManager.mNeedsSlowUnlockTransition) {
            j3 = 2000;
        }
        long jMax = Math.max(0L, ((-48) + j) - SystemClock.uptimeMillis());
        boolean z = keyguardStateControllerImpl.mFlingingToDismissKeyguard;
        int i2 = 1;
        if (z) {
            CentralSurfacesImpl centralSurfacesImpl = this.mCentralSurfaces;
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(i);
            anonymousClass7.this$0 = this;
            anonymousClass7.val$wasFlingingToDismissKeyguard = z;
            VarHandle.storeStoreFence();
            AnonymousClass7 anonymousClass72 = new AnonymousClass7(i2);
            anonymousClass72.this$0 = this;
            anonymousClass72.val$wasFlingingToDismissKeyguard = z;
            VarHandle.storeStoreFence();
            ((MessageRouterImpl) centralSurfacesImpl.mMessageRouter).cancelMessages(1003);
            centralSurfacesImpl.mLaunchTransitionEndRunnable = anonymousClass7;
            centralSurfacesImpl.mLaunchTransitionCancelRunnable = anonymousClass72;
            centralSurfacesImpl.mKeyguardStateController.setLaunchTransitionFadingAway(true);
            notificationShadeWindowController.setKeyguardShowing(false);
            notificationShadeWindowController.setKeyguardFadingAway(true);
            hideBouncer(true);
            updateStates();
            centralSurfacesImpl.updateScrimController();
            centralSurfacesImpl.mShadeSurface.resetAlpha();
            ShadeSurface shadeSurface = centralSurfacesImpl.mShadeSurface;
            long jFadeKeyguardDuration = OplusCentralSurfacesEx.Companion.fadeKeyguardDuration(centralSurfacesImpl.mContext);
            CentralSurfacesImpl$$ExternalSyntheticLambda5 centralSurfacesImpl$$ExternalSyntheticLambda5 = new CentralSurfacesImpl$$ExternalSyntheticLambda5(3);
            centralSurfacesImpl$$ExternalSyntheticLambda5.f$0 = centralSurfacesImpl;
            VarHandle.storeStoreFence();
            shadeSurface.fadeOut(100L, jFadeKeyguardDuration, centralSurfacesImpl$$ExternalSyntheticLambda5);
            centralSurfacesImpl.mCommandQueue.appTransitionStarting(centralSurfacesImpl.mDisplayId, SystemClock.uptimeMillis(), 100L, true);
        } else {
            executeAfterKeyguardGoneAction();
            CentralSurfacesImpl centralSurfacesImpl2 = this.mCentralSurfaces;
            centralSurfacesImpl2.mCommandQueue.appTransitionStarting(centralSurfacesImpl2.mDisplayId, (j + j3) - 100, 100L, true);
            centralSurfacesImpl2.mCommandQueue.recomputeDisableFlags(centralSurfacesImpl2.mDisplayId, j3 > 0);
            centralSurfacesImpl2.mCommandQueue.appTransitionStarting(centralSurfacesImpl2.mDisplayId, j - 100, 100L, true);
            ((KeyguardStateControllerImpl) centralSurfacesImpl2.mKeyguardStateController).notifyKeyguardFadingAway(jMax, j3);
            final BiometricUnlockController biometricUnlockController = this.mBiometricUnlockController;
            biometricUnlockController.mHandler.postDelayed(new Runnable() { // from class: com.android.systemui.statusbar.phone.BiometricUnlockController.2
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    BiometricUnlockController.this.mNotificationShadeWindowController.setForceDozeBrightness(false);
                }
            }, 96L);
            hideBouncer(true);
            boolean zLeaveOpenOnKeyguardHide = ((StatusBarStateControllerImpl) this.mStatusBarStateController).leaveOpenOnKeyguardHide();
            Log.i("StatusBarKeyguardViewManager", "hide staying: " + zLeaveOpenOnKeyguardHide);
            if (zLeaveOpenOnKeyguardHide) {
                CentralSurfacesImpl centralSurfacesImpl3 = this.mCentralSurfaces;
                centralSurfacesImpl3.mStatusBarStateController.setKeyguardRequested(false);
                centralSurfacesImpl3.updateIsKeyguard(false);
                this.mCentralSurfaces.finishKeyguardFadingAway();
                BiometricUnlockController biometricUnlockController2 = this.mBiometricUnlockController;
                if (biometricUnlockController2.isWakeAndUnlock()) {
                    biometricUnlockController2.mFadedAwayAfterWakeAndUnlock = true;
                }
                biometricUnlockController2.resetMode();
            } else {
                notificationShadeWindowController.setKeyguardFadingAway(true);
                if (this.mBiometricUnlockController.isWakeAndUnlock() && this.mLatencyTracker.isEnabled()) {
                    this.mLatencyTracker.onActionEnd(this.mBiometricUnlockController.getBiometricType() == BiometricSourceType.FACE ? 7 : 2);
                }
                CentralSurfacesImpl centralSurfacesImpl4 = this.mCentralSurfaces;
                centralSurfacesImpl4.mStatusBarStateController.setKeyguardRequested(false);
                centralSurfacesImpl4.updateIsKeyguard(false);
                this.mCentralSurfaces.updateScrimController();
            }
            updateStates();
            notificationShadeWindowController.setKeyguardShowing(false);
            ((KeyguardViewMediator.AnonymousClass5) this.mViewMediatorCallback).keyguardGone();
        }
        SysUiStatsLog.write(62, 1);
        Trace.endSection();
    }

    public final void hideAlternateBouncer(boolean z) {
        updateAlternateBouncerShowing(this.mAlternateBouncerInteractor.hide() && z);
    }

    public void hideBouncer(boolean z) {
        Runnable runnable;
        this.mPrimaryBouncerInteractor.hide();
        if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing && !primaryBouncerIsOrWillBeShowing()) {
            this.mAfterKeyguardGoneAction = null;
            this.mDismissActionWillAnimateOnKeyguard = false;
            Runnable runnable2 = this.mKeyguardGoneCancelAction;
            if (runnable2 != null) {
                runnable2.run();
                this.mKeyguardGoneCancelAction = null;
            }
        }
        DismissWithActionRequest dismissWithActionRequest = this.mPendingWakeupAction;
        this.mPendingWakeupAction = null;
        if (dismissWithActionRequest == null || (runnable = dismissWithActionRequest.cancelAction) == null) {
            return;
        }
        runnable.run();
    }

    public final boolean isBouncerShowing() {
        return this.mPrimaryBouncerInteractor.isFullyShowing() || this.mAlternateBouncerInteractor.isVisibleState();
    }

    public final boolean isFullscreenBouncer() {
        BouncerView bouncerView = this.mPrimaryBouncerView;
        if (bouncerView.getDelegate() == null) {
            return false;
        }
        KeyguardSecurityModel.SecurityMode currentSecurityMode = ((KeyguardBouncerViewBinder$bind$delegate$1) bouncerView.getDelegate()).$securityContainerController.getCurrentSecurityMode();
        OplusKeyguardBouncerEx oplusKeyguardBouncer = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBouncer();
        currentSecurityMode.getClass();
        return oplusKeyguardBouncer.isFullScreenBouncer(currentSecurityMode);
    }

    public final boolean isNavBarVisible() {
        BiometricUnlockController biometricUnlockController = this.mBiometricUnlockController;
        boolean z = biometricUnlockController != null && biometricUnlockController.getMode() == 2;
        boolean zIsVisible = this.mKeyguardStateController.isVisible();
        boolean z2 = this.mDozing;
        boolean z3 = z2 && !z;
        boolean z4 = zIsVisible && !z2 && !this.mScreenOffAnimationPlaying && this.mGesturalNav;
        if (LogUtil.getNormalDebug()) {
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("isNavBarVisible keyguardVisible:", " hideWhileDozing:", " mScreenOffAnimationPlaying:", zIsVisible, z3);
            sbM.append(this.mScreenOffAnimationPlaying);
            sbM.append(" mRemoteInputActive:");
            KeyguardLogger$$ExternalSyntheticOutline0.m(" keyguardWithGestureNav:", " mGlobalActionsVisible:", sbM, this.mRemoteInputActive, z4);
            sbM.append(this.mGlobalActionsVisible);
            sbM.append(" primaryBouncerIsShowing:");
            sbM.append(this.mPrimaryBouncerInteractor.isFullyShowing());
            KgdLogUtil.d("StatusBarKeyguardViewManager", sbM.toString());
        }
        return !(zIsVisible || z3 || this.mScreenOffAnimationPlaying) || this.mRemoteInputActive || z4 || this.mGlobalActionsVisible;
    }

    public final boolean isSecure() {
        return this.mKeyguardSecurityModel.getSecurityMode(this.mSelectedUserInteractor.getSelectedUserId()) != KeyguardSecurityModel.SecurityMode.None;
    }

    public final void launchPendingWakeupAction() {
        DismissWithActionRequest dismissWithActionRequest = this.mPendingWakeupAction;
        this.mPendingWakeupAction = null;
        if (dismissWithActionRequest != null) {
            boolean z = ((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing;
            ActivityStarter.OnDismissAction onDismissAction = dismissWithActionRequest.dismissAction;
            if (z) {
                dismissWithAction(onDismissAction, dismissWithActionRequest.cancelAction, dismissWithActionRequest.afterKeyguardGone, dismissWithActionRequest.message);
            } else if (onDismissAction != null) {
                onDismissAction.onDismiss();
            }
        }
    }

    public final boolean needsFullscreenBouncer() {
        if (this.mContext.getResources().getBoolean(R.bool.config_alwaysShowBouncerWhenLocked)) {
            return true;
        }
        return ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBouncer().isFullScreenBouncer(this.mKeyguardSecurityModel.getSecurityMode(this.mSelectedUserInteractor.getSelectedUserId()));
    }

    public final void notifyKeyguardAuthenticated(boolean z) {
        if (this.mSecureLockDeviceEnabled) {
            return;
        }
        this.mPrimaryBouncerInteractor.notifyKeyguardAuthenticatedBiometrics(z);
        if (this.mAlternateBouncerInteractor.isVisibleState()) {
            executeAfterKeyguardGoneAction();
        }
    }

    public void notifySecureLockDeviceBiometricAuthVisibilityChange(boolean z) {
        if (!this.mSecureLockDeviceUnlockComplete && this.mSecureLockDeviceBiometricAuthVisible && !z) {
            reset(true);
        }
        this.mSecureLockDeviceBiometricAuthVisible = z;
    }

    public void notifySecureLockDeviceEnabledChange(boolean z) {
        this.mSecureLockDeviceEnabled = z;
    }

    public final void onBackPressed() {
        PrimaryBouncerInteractor primaryBouncerInteractor = this.mPrimaryBouncerInteractor;
        if (primaryBouncerInteractor.isFullyShowing()) {
            if (this.mSecureLockDeviceEnabled && this.mSecureLockDeviceBiometricAuthVisible) {
                ((SecureLockDeviceInteractor) this.mSecureLockDeviceInteractor.get()).onBiometricAuthUiHidden();
            }
            SysuiStatusBarStateController sysuiStatusBarStateController = this.mStatusBarStateController;
            sysuiStatusBarStateController.setLeaveOpenOnKeyguardHide(false);
            sysuiStatusBarStateController.setLeaveOpenOnKeyguardHideForQS(false);
            boolean z = true;
            boolean z2 = this.mCentralSurfaces.mScrimController.getState() == ScrimState.BOUNCER_SCRIMMED;
            if (!isBouncerShowing() || (!this.mDreamOverlayStateController.containsState(1) && !((Boolean) this.mCommunalSceneInteractor.isIdleOnCommunal().getValue()).booleanValue())) {
                z = false;
            }
            CentralSurfacesImpl centralSurfacesImpl = this.mCentralSurfaces;
            centralSurfacesImpl.releaseGestureWakeLock();
            ((CameraLauncher) centralSurfacesImpl.mCameraLauncherLazy.get()).setLaunchingAffordance(false);
            ScrimBlurStateUtilEx scrimBlurStateUtilEx = this.mScrimBlurStateUtils;
            if (!z && (!primaryBouncerInteractor.isScrimmed() || needsFullscreenBouncer() || !((StatusBarStateControllerImpl) sysuiStatusBarStateController).mKeyguardRequested)) {
                scrimBlurStateUtilEx.setNeedClearScrimAlphaWhenUnlock(false);
                reset(z2);
                if (z2) {
                    sysuiStatusBarStateController.setLeaveOpenOnKeyguardHide(false);
                    return;
                } else {
                    this.mShadeLockscreenInteractor.expandToNotifications();
                    return;
                }
            }
            if (scrimBlurStateUtilEx.getControlCenterFraction() != 1.0f) {
                StatusBarKeyguardViewManager$$ExternalSyntheticLambda3 statusBarKeyguardViewManager$$ExternalSyntheticLambda3 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda3();
                statusBarKeyguardViewManager$$ExternalSyntheticLambda3.f$0 = this;
                statusBarKeyguardViewManager$$ExternalSyntheticLambda3.f$1 = z2;
                VarHandle.storeStoreFence();
                scrimBlurStateUtilEx.startFrontScrimBlurAnim(0.0f, 300L, statusBarKeyguardViewManager$$ExternalSyntheticLambda3);
            }
            BouncerViewDelegate delegate = this.mPrimaryBouncerView.getDelegate();
            StatusBarKeyguardViewManager$$ExternalSyntheticLambda4 statusBarKeyguardViewManager$$ExternalSyntheticLambda4 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda4();
            statusBarKeyguardViewManager$$ExternalSyntheticLambda4.f$0 = this;
            statusBarKeyguardViewManager$$ExternalSyntheticLambda4.f$1 = z2;
            VarHandle.storeStoreFence();
            ((KeyguardBouncerViewBinder$bind$delegate$1) delegate).startRetractBouncerAnimation(statusBarKeyguardViewManager$$ExternalSyntheticLambda4);
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        if (primaryBouncerIsOrWillBeShowing()) {
            KgdLogUtil.w("StatusBarKeyguardViewManager", "onDensityOrFontScaleChanged() primaryBouncerIsOrWillBeShowing return.");
        } else {
            hideBouncer(true);
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
        setDozing(z);
    }

    @Override // com.android.systemui.unfold.FoldAodAnimationController.FoldAodAnimationStatus
    public final void onFoldToAodAnimationChanged() {
        FoldAodAnimationController foldAodAnimationController = this.mFoldAodAnimationController;
        if (foldAodAnimationController != null) {
            this.mScreenOffAnimationPlaying = foldAodAnimationController.shouldPlayAnimation;
        }
    }

    public void onFullyUnlockedAndReadyToDismissInSecureLockDevice(boolean z) {
        this.mSecureLockDeviceUnlockComplete = z;
        if (z) {
            this.mPrimaryBouncerInteractor.notifyKeyguardAuthenticatedBiometrics(true);
            this.mKeyguardDismissTransitionInteractor.startDismissKeyguardTransition("SBKVM#onSecureLockDeviceBiometricAuthComplete");
        }
    }

    public final void onKeyguardFadedAway() {
        View view = this.mNotificationContainer;
        StatusBarKeyguardViewManager$$ExternalSyntheticLambda0 statusBarKeyguardViewManager$$ExternalSyntheticLambda0 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda0(2);
        statusBarKeyguardViewManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        view.postDelayed(statusBarKeyguardViewManager$$ExternalSyntheticLambda0, 100L);
        this.mShadeLockscreenInteractor.resetViewGroupFade();
        this.mCentralSurfaces.finishKeyguardFadingAway();
        BiometricUnlockController biometricUnlockController = this.mBiometricUnlockController;
        if (biometricUnlockController.isWakeAndUnlock()) {
            biometricUnlockController.mFadedAwayAfterWakeAndUnlock = true;
        }
        biometricUnlockController.resetMode();
    }

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        boolean zIsGesturalMode = QuickStepContract.isGesturalMode(i);
        if (zIsGesturalMode != this.mGesturalNav) {
            this.mGesturalNav = zIsGesturalMode;
            updateStates();
        }
    }

    @Override // com.android.systemui.shade.ShadeExpansionListener
    public final void onPanelExpansionChanged(ShadeExpansionChangeEvent shadeExpansionChangeEvent) {
        float fraction = shadeExpansionChangeEvent.getFraction();
        boolean tracking = shadeExpansionChangeEvent.getTracking();
        if (this.mFraction == fraction && this.mTracking == tracking) {
            return;
        }
        this.mFraction = fraction;
        this.mTracking = tracking;
        boolean z = this.mDreamOverlayStateController.containsState(1) && (this.mShadeLockscreenInteractor.isExpanded() || ((ShadeController) this.mShadeController.get()).isExpandingOrCollapsing());
        boolean z2 = shadeExpansionChangeEvent.getFraction() != 1.0f && shadeExpansionChangeEvent.getTracking();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        boolean z3 = keyguardStateControllerImpl.mShowing;
        PrimaryBouncerInteractor primaryBouncerInteractor = this.mPrimaryBouncerInteractor;
        if (z3 && !primaryBouncerIsOrWillBeShowing() && !keyguardStateControllerImpl.mKeyguardGoingAway && z2 && !z && !keyguardStateControllerImpl.mOccluded && !keyguardStateControllerImpl.mCanDismissLockScreen && !primaryBouncerInteractor.isAnimatingAway() && this.mStatusBarStateController.getState() != 2) {
            primaryBouncerInteractor.show(false, "StatusBarKeyguardViewManager#onPanelExpansionChanged");
        }
        if (primaryBouncerIsOrWillBeShowing()) {
            if (keyguardStateControllerImpl.mShowing) {
                primaryBouncerInteractor.setPanelExpansion(fraction);
            } else {
                primaryBouncerInteractor.setPanelExpansion(1.0f);
            }
        }
    }

    @Override // com.android.systemui.statusbar.RemoteInputController.Callback
    public final void onRemoteInputActive(boolean z) {
        this.mRemoteInputActive = z;
        updateStates();
    }

    public final void onStartedWakingUp() {
        this.mIsSleeping = false;
        setRootViewAnimationDisabled(false);
        NavigationBarView navigationBarView = this.mCentralSurfaces.getNavigationBarView();
        if (navigationBarView != null) {
            View view = navigationBarView.mVertical;
            if (view != null) {
                view.animate().alpha(1.0f).setDuration(125L).start();
            }
            View view2 = navigationBarView.mHorizontal;
            if (view2 != null) {
                view2.animate().alpha(1.0f).setDuration(125L).start();
            }
        }
        if (this.mKeyguardUpdateManager.isSimPinSecure()) {
            showBouncerOrKeyguard("onStartedWakingUp", false);
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        this.mPrimaryBouncerInteractor.updateResources();
    }

    public final boolean primaryBouncerIsOrWillBeShowing() {
        return isBouncerShowing() || this.mPrimaryBouncerInteractor.isInTransit();
    }

    public final boolean primaryBouncerNeedsScrimming() {
        if (!((KeyguardStateControllerImpl) this.mKeyguardStateController).mOccluded || this.mDreamOverlayStateController.containsState(1)) {
            PrimaryBouncerInteractor primaryBouncerInteractor = this.mPrimaryBouncerInteractor;
            if (!primaryBouncerInteractor.willDismissWithAction() && ((!primaryBouncerInteractor.isFullyShowing() || !primaryBouncerInteractor.isScrimmed()) && !isFullscreenBouncer())) {
                return false;
            }
        }
        return true;
    }

    public final void readyForKeyguardDone() {
        ((KeyguardViewMediator.AnonymousClass5) this.mViewMediatorCallback).readyForKeyguardDone();
    }

    public final void reset(boolean z) {
        CentralSurfacesImpl centralSurfacesImpl;
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("reset hideBouncerWhenShowing: ", ", isShowing: ", z);
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        sbM.append(keyguardStateControllerImpl.mShowing);
        sbM.append(", bouncerIsAnimatingAway: ");
        PrimaryBouncerInteractor primaryBouncerInteractor = this.mPrimaryBouncerInteractor;
        sbM.append(primaryBouncerInteractor.isAnimatingAway());
        Log.i("StatusBarKeyguardViewManager", sbM.toString());
        if (z && this.mSecureLockDeviceEnabled) {
            ((SecureLockDeviceInteractor) this.mSecureLockDeviceInteractor.get()).onBiometricAuthUiHidden();
        }
        if (keyguardStateControllerImpl.mShowing) {
            boolean z2 = keyguardStateControllerImpl.mOccluded;
            this.mShadeLockscreenInteractor.resetViews(!z2);
            if (!z2 || this.mDozing || (centralSurfacesImpl = this.mCentralSurfaces) == null) {
                showBouncerOrKeyguard("reset", z);
            } else {
                centralSurfacesImpl.mStatusBarStateController.setKeyguardRequested(false);
                centralSurfacesImpl.updateIsKeyguard(false);
                ScrimBlurStateUtilEx scrimBlurStateUtilEx = this.mScrimBlurStateUtils;
                if (z || needsFullscreenBouncer()) {
                    if (scrimBlurStateUtilEx.isNeedClearScrimAlphaWhenUnlock) {
                        hideBouncer(false);
                        updateStates();
                    } else {
                        StatusBarKeyguardViewManager$$ExternalSyntheticLambda1 statusBarKeyguardViewManager$$ExternalSyntheticLambda1 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda1();
                        statusBarKeyguardViewManager$$ExternalSyntheticLambda1.f$0 = this;
                        VarHandle.storeStoreFence();
                        scrimBlurStateUtilEx.startFrontScrimBlurAnim(0.0f, 300L, statusBarKeyguardViewManager$$ExternalSyntheticLambda1);
                        BouncerViewDelegate delegate = this.mPrimaryBouncerView.getDelegate();
                        Objects.requireNonNull(delegate);
                        StatusBarKeyguardViewManager$$ExternalSyntheticLambda0 statusBarKeyguardViewManager$$ExternalSyntheticLambda0 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda0(1);
                        statusBarKeyguardViewManager$$ExternalSyntheticLambda0.f$0 = this;
                        VarHandle.storeStoreFence();
                        ((KeyguardBouncerViewBinder$bind$delegate$1) delegate).startRetractBouncerAnimation(statusBarKeyguardViewManager$$ExternalSyntheticLambda0);
                    }
                }
                scrimBlurStateUtilEx.setNeedClearScrimAlphaWhenUnlock(true);
            }
            if (z && isBouncerShowing()) {
                hideAlternateBouncer(true);
                this.mDismissCallbackRegistry.notifyDismissCancelled();
                primaryBouncerInteractor.setDismissAction(null, null);
            }
            obtainMessage(312).sendToTarget();
            updateStates();
        }
    }

    public void setAttemptsToShowBouncer(int i) {
    }

    public void setFbeBouncerModeForCurrentSleep(boolean z) {
        this.mIsFbeBouncerModeForCurrentSleep = z;
        if (z) {
            return;
        }
        this.mFbeBouncerPendingScreenOn = false;
    }

    public void setGlobalActionsVisible(boolean z) {
        this.mGlobalActionsVisible = z;
        updateStates();
        this.mKeyguardUpdateManager.updateFingerprintListeningState(2);
    }

    @Override // com.android.keyguard.KeyguardViewController
    public void setKeyguardGoingAwayState(boolean z) {
        this.mNotificationShadeWindowController.setKeyguardGoingAway(z);
    }

    public final void setKeyguardMessage(String str, ColorStateList colorStateList) {
        if (this.mAlternateBouncerInteractor.isVisibleState()) {
            return;
        }
        this.mPrimaryBouncerInteractor.showMessage(str, colorStateList);
    }

    @Override // com.android.keyguard.KeyguardViewController
    public void setNeedsInput(boolean z) {
        this.mNotificationShadeWindowController.setKeyguardNeedsInput(z);
    }

    @Override // com.android.keyguard.KeyguardViewController
    public void setOccluded(boolean z) {
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        boolean z2 = keyguardStateControllerImpl.mOccluded;
        boolean z3 = !z2 && z;
        boolean z4 = z2 && !z;
        keyguardStateControllerImpl.notifyKeyguardState(keyguardStateControllerImpl.mShowing, z);
        updateStates();
        boolean z5 = keyguardStateControllerImpl.mShowing;
        keyguardStateController.getClass();
        if (z5 && z3) {
            SysUiStatsLog.write(62, 3);
            CentralSurfacesImpl centralSurfacesImpl = this.mCentralSurfaces;
            if (centralSurfacesImpl.mIsLaunchingActivityOverLockscreen) {
                StatusBarKeyguardViewManager$$ExternalSyntheticLambda0 statusBarKeyguardViewManager$$ExternalSyntheticLambda0 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda0(0);
                statusBarKeyguardViewManager$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                if (centralSurfacesImpl.mDismissingShadeForActivityLaunch) {
                    ((ShadeController) this.mShadeController.get()).addPostCollapseAction(statusBarKeyguardViewManager$$ExternalSyntheticLambda0);
                    return;
                } else {
                    statusBarKeyguardViewManager$$ExternalSyntheticLambda0.run();
                    return;
                }
            }
        } else if (z5 && z4) {
            SysUiStatsLog.write(62, 2);
        }
        if (this.mDozing || ((KeyguardStateControllerImpl) keyguardStateController).mKeyguardGoingAway) {
            return;
        }
        this.mScrimBlurStateUtils.setNeedClearScrimAlphaWhenUnlock(true);
        reset(z3);
    }

    public void setOccludingAppBiometricUI(OccludingAppBiometricUI occludingAppBiometricUI) {
    }

    public void setPulsing(boolean z) {
        if (this.mPulsing != z) {
            this.mPulsing = z;
            updateStates();
        }
    }

    public void setQsExpansion(float f) {
        this.mQsExpansion = f;
        Iterator it = ((HashSet) this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((KeyguardViewManagerCallback) it.next()).onQSExpansionChanged(this.mQsExpansion);
        }
    }

    public void setTaskbarDelegate(TaskbarDelegate taskbarDelegate) {
        this.mTaskbarDelegate = taskbarDelegate;
    }

    public final void show$2() {
        Trace.beginSection("StatusBarKeyguardViewManager#show");
        this.mNotificationShadeWindowController.setKeyguardShowing(true);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().setPendingFpState(true);
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        keyguardStateControllerImpl.notifyKeyguardState(true, keyguardStateControllerImpl.mOccluded);
        reset(true);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().showUdfpsOverlayReset();
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().setPendingFpState(false);
        SysUiStatsLog.write(62, 2);
        Trace.endSection();
    }

    public final void showBouncerOrKeyguard(String str, boolean z) {
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("showBouncerOrKeyguard hideBouncerWhenShowing: ", ", needsFullscreenBouncer: ", z);
        sbM.append(needsFullscreenBouncer());
        sbM.append(", mDozing: ");
        sbM.append(this.mDozing);
        sbM.append(", primaryBouncerIsShowing: ");
        sbM.append(this.mPrimaryBouncerInteractor.isFullyShowing());
        Log.i("StatusBarKeyguardViewManager", sbM.toString());
        boolean z2 = needsFullscreenBouncer() && !this.mDozing && this.mIsSleeping && this.mIsFbeBouncerModeForCurrentSleep;
        if (z2) {
            this.mFbeBouncerPendingScreenOn = true;
            Log.i("StatusBarKeyguardViewManager", "defer FBE bouncer until screen turned on, reason: ".concat(str));
        }
        if (!needsFullscreenBouncer() || this.mDozing || z2) {
            CentralSurfacesImpl centralSurfacesImpl = this.mCentralSurfaces;
            SysuiStatusBarStateController sysuiStatusBarStateController = centralSurfacesImpl.mStatusBarStateController;
            sysuiStatusBarStateController.setKeyguardRequested(true);
            sysuiStatusBarStateController.setLeaveOpenOnKeyguardHide(false);
            sysuiStatusBarStateController.setLeaveOpenOnKeyguardHideForQS(false);
            centralSurfacesImpl.updateIsKeyguard(false);
            AssistManager assistManager = (AssistManager) centralSurfacesImpl.mAssistManagerLazy.get();
            assistManager.getClass();
            AssistManager.AnonymousClass6 anonymousClass6 = new AssistManager.AnonymousClass6();
            anonymousClass6.this$0 = assistManager;
            VarHandle.storeStoreFence();
            AsyncTask.execute(anonymousClass6);
            if (z || z2) {
                hideBouncer(false);
            }
        } else {
            CentralSurfacesImpl centralSurfacesImpl2 = this.mCentralSurfaces;
            centralSurfacesImpl2.mStatusBarStateController.setKeyguardRequested(false);
            centralSurfacesImpl2.updateIsKeyguard(false);
            this.mPrimaryBouncerInteractor.show(true, str);
        }
        updateStates();
    }

    public final void showPrimaryBouncer(String str, boolean z) {
        hideAlternateBouncer(false);
        if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing && !isBouncerShowing()) {
            this.mPrimaryBouncerInteractor.show(z, str);
        }
        updateStates();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startPreHideAnimation(com.android.systemui.keyguard.KeyguardViewMediator.OnHideAnimationFinished r4) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "startPreHideAnimation, finishRunnable: "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StatusBarKeyguardViewManager"
            android.util.Log.i(r1, r0)
            com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor r0 = r3.mPrimaryBouncerInteractor
            boolean r1 = r0.isFullyShowing()
            if (r1 == 0) goto L3f
            int r1 = com.android.keyguard.KeyguardUpdateMonitor.getCurrentUser()
            boolean r2 = r3.isSecure()
            if (r2 != 0) goto L2e
            com.android.internal.widget.LockPatternUtils r2 = r3.mLockPatternUtils
            boolean r1 = r2.isSecure(r1)
            if (r1 == 0) goto L3f
        L2e:
            boolean r1 = com.oplusos.systemui.common.utils.Util.isChildrenOrStudyCenterMode()
            if (r1 != 0) goto L3f
            r0.startDisappearAnimation(r4)
            boolean r4 = r3.mDismissActionWillAnimateOnKeyguard
            if (r4 == 0) goto L42
            r3.updateStates()
            goto L42
        L3f:
            r4.run()
        L42:
            com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor r3 = r3.mShadeLockscreenInteractor
            r3.blockExpansionForCurrentTouch()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager.startPreHideAnimation(com.android.systemui.keyguard.KeyguardViewMediator$OnHideAnimationFinished):void");
    }

    public final void updateAlternateBouncerShowing(boolean z) {
        if (this.mCentralSurfacesRegistered) {
            this.mKeyguardUpdateManager.setAlternateBouncerShowing(this.mAlternateBouncerInteractor.isVisibleState());
            if (z) {
                this.mCentralSurfaces.updateScrimController();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateStates() {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager.updateStates():void");
    }
}
