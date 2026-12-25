package com.android.systemui.bouncer.domain.interactor;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Debug;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DejankUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository;
import com.android.systemui.bouncer.data.repository.KeyguardBouncerRepositoryImpl;
import com.android.systemui.bouncer.shared.model.BouncerDismissActionModel;
import com.android.systemui.bouncer.shared.model.BouncerShowMessageModel;
import com.android.systemui.bouncer.ui.BouncerView;
import com.android.systemui.bouncer.ui.BouncerViewDelegate;
import com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$delegate$1;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.keyguard.DismissCallbackRegistry;
import com.android.systemui.keyguard.data.repository.TrustRepository;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl$$ExternalSyntheticLambda0;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.Assert;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PrimaryBouncerInteractor {
    private static final String ACTION_BUTTON_DISMISS_BOUNCER_REASON = "StatusBarKeyguardViewManager#dismissWithAction";
    private static final String AUTOMATIC_SHOW_DELAY_LOG_PREFIX = "[AutomaticBouncerDelay]";
    private static final String AUTOMATIC_SHOW_TRIGGER_ACTION_BUTTON = "ActionButton";
    private static final String AUTOMATIC_SHOW_TRIGGER_FINGERPRINT_FAILURE = "FingerprintFailure";
    private static final String AUTOMATIC_SHOW_TRIGGER_FP_TOUCH = "FpTouch";
    public static final Companion Companion = new Companion();
    private static final String FINGERPRINT_FAILURE_BOUNCER_REASON = "BiometricUnlockController#MODE_SHOW_BOUNCER";
    private static final String TAG = "PrimaryBouncerInteractor";
    private final CoroutineScope applicationScope;
    public long automaticShowDelayArmedUntil;
    private String automaticShowDelayExpectedReason;
    public int automaticShowDelayGeneration;
    private final Object automaticShowDelayLock;
    public long automaticShowDelayMs;
    private String automaticShowDelayTrigger;
    private final Handler bgHandler;
    private final Flow bouncerExpansion;
    private final Context context;
    public boolean currentUserActiveUnlockRunning;
    private final DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor;
    private final DismissCallbackRegistry dismissCallbackRegistry;
    private final FalsingCollector falsingCollector;
    public boolean fingerprintFailureBouncerPending;
    private final Flow isBackButtonEnabled;
    public boolean isFirstGcOnKeyguardDone;
    private final Flow isInteractable;
    private final StateFlow isShowing;
    private final StateFlow isShowingSoon;
    private final Flow keyguardAuthenticatedBiometrics;
    private final Flow keyguardAuthenticatedBiometricsHandled;
    private final Flow keyguardAuthenticatedPrimaryAuth;
    private final Flow keyguardPosition;
    private final KeyguardSecurityModel keyguardSecurityModel;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final StateFlow lastShownSecurityMode;
    private final Handler mainHandler;
    private final Flow panelExpansionAmount;
    public boolean panelMovingToShow;
    public final long passiveAuthBouncerDelay;
    private Runnable pendingAutomaticShow;
    private final PrimaryBouncerCallbackInteractor primaryBouncerCallbackInteractor;
    private final BouncerView primaryBouncerView;
    private final KeyguardBouncerRepository repository;
    private final Flow resourceUpdateRequests;
    private final ScrimBlurStateUtilEx scrimblurStateUtils;
    private final Flow scrimed;
    private final SelectedUserInteractor selectedUserInteractor;
    private final Flow showMessage;
    private final Runnable showRunnable;
    private final Flow startingDisappearAnimation;
    private final Flow startingToHide;
    private final SysuiStatusBarStateController statusBarStateController;
    private final TrustRepository trustRepository;
    private final Flow userRequestedBouncerWhenAlreadyAuthenticated;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01311 implements FlowCollector {
            public /* synthetic */ PrimaryBouncerInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.this$0.currentUserActiveUnlockRunning = ((Boolean) obj).booleanValue();
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PrimaryBouncerInteractor.this.new AnonymousClass1(continuation);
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
                Flow flowIsCurrentUserActiveUnlockEnabled = PrimaryBouncerInteractor.this.trustRepository.isCurrentUserActiveUnlockEnabled();
                PrimaryBouncerInteractor primaryBouncerInteractor = PrimaryBouncerInteractor.this;
                C01311 c01311 = new C01311();
                c01311.this$0 = primaryBouncerInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowIsCurrentUserActiveUnlockEnabled.collect(c01311, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public PrimaryBouncerInteractor(KeyguardBouncerRepository keyguardBouncerRepository, BouncerView bouncerView, Handler handler, KeyguardStateController keyguardStateController, KeyguardSecurityModel keyguardSecurityModel, PrimaryBouncerCallbackInteractor primaryBouncerCallbackInteractor, FalsingCollector falsingCollector, DismissCallbackRegistry dismissCallbackRegistry, Context context, KeyguardUpdateMonitor keyguardUpdateMonitor, TrustRepository trustRepository, CoroutineScope coroutineScope, SelectedUserInteractor selectedUserInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, SysuiStatusBarStateController sysuiStatusBarStateController, ScrimBlurStateUtilEx scrimBlurStateUtilEx) {
        this.repository = keyguardBouncerRepository;
        this.primaryBouncerView = bouncerView;
        this.mainHandler = handler;
        this.keyguardStateController = keyguardStateController;
        this.keyguardSecurityModel = keyguardSecurityModel;
        this.primaryBouncerCallbackInteractor = primaryBouncerCallbackInteractor;
        this.falsingCollector = falsingCollector;
        this.dismissCallbackRegistry = dismissCallbackRegistry;
        this.context = context;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.trustRepository = trustRepository;
        this.applicationScope = coroutineScope;
        this.selectedUserInteractor = selectedUserInteractor;
        this.deviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.scrimblurStateUtils = scrimBlurStateUtilEx;
        this.passiveAuthBouncerDelay = context.getResources().getInteger(R.integer.primary_bouncer_passive_auth_delay);
        int i = 0;
        PrimaryBouncerInteractor$showRunnable$1 primaryBouncerInteractor$showRunnable$1 = new PrimaryBouncerInteractor$showRunnable$1(i);
        primaryBouncerInteractor$showRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.showRunnable = primaryBouncerInteractor$showRunnable$1;
        this.keyguardAuthenticatedPrimaryAuth = keyguardBouncerRepository.getKeyguardAuthenticatedPrimaryAuth();
        this.keyguardAuthenticatedBiometrics = FlowKt.filterNotNull(keyguardBouncerRepository.getKeyguardAuthenticatedBiometrics());
        StateFlow keyguardAuthenticatedBiometrics = keyguardBouncerRepository.getKeyguardAuthenticatedBiometrics();
        PrimaryBouncerInteractor$special$$inlined$filter$1 primaryBouncerInteractor$special$$inlined$filter$1 = new PrimaryBouncerInteractor$special$$inlined$filter$1(i);
        primaryBouncerInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = keyguardAuthenticatedBiometrics;
        VarHandle.storeStoreFence();
        PrimaryBouncerInteractor$special$$inlined$map$1 primaryBouncerInteractor$special$$inlined$map$1 = new PrimaryBouncerInteractor$special$$inlined$map$1(i);
        primaryBouncerInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = primaryBouncerInteractor$special$$inlined$filter$1;
        VarHandle.storeStoreFence();
        this.keyguardAuthenticatedBiometricsHandled = primaryBouncerInteractor$special$$inlined$map$1;
        this.userRequestedBouncerWhenAlreadyAuthenticated = FlowKt.filterNotNull(keyguardBouncerRepository.getUserRequestedBouncerWhenAlreadyAuthenticated());
        this.isShowing = keyguardBouncerRepository.getPrimaryBouncerShow();
        this.isShowingSoon = keyguardBouncerRepository.getPrimaryBouncerShowingSoon();
        StateFlow primaryBouncerStartingToHide = keyguardBouncerRepository.getPrimaryBouncerStartingToHide();
        int i2 = 1;
        PrimaryBouncerInteractor$special$$inlined$filter$1 primaryBouncerInteractor$special$$inlined$filter$12 = new PrimaryBouncerInteractor$special$$inlined$filter$1(i2);
        primaryBouncerInteractor$special$$inlined$filter$12.$this_unsafeTransform$inlined = primaryBouncerStartingToHide;
        VarHandle.storeStoreFence();
        PrimaryBouncerInteractor$special$$inlined$map$1 primaryBouncerInteractor$special$$inlined$map$12 = new PrimaryBouncerInteractor$special$$inlined$map$1(i2);
        primaryBouncerInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = primaryBouncerInteractor$special$$inlined$filter$12;
        VarHandle.storeStoreFence();
        this.startingToHide = primaryBouncerInteractor$special$$inlined$map$12;
        this.isBackButtonEnabled = FlowKt.filterNotNull(keyguardBouncerRepository.isBackButtonEnabled());
        this.showMessage = FlowKt.filterNotNull(keyguardBouncerRepository.getShowMessage());
        this.startingDisappearAnimation = FlowKt.filterNotNull(keyguardBouncerRepository.getPrimaryBouncerStartingDisappearAnimation());
        StateFlow resourceUpdateRequests = keyguardBouncerRepository.getResourceUpdateRequests();
        int i3 = 2;
        PrimaryBouncerInteractor$special$$inlined$filter$1 primaryBouncerInteractor$special$$inlined$filter$13 = new PrimaryBouncerInteractor$special$$inlined$filter$1(i3);
        primaryBouncerInteractor$special$$inlined$filter$13.$this_unsafeTransform$inlined = resourceUpdateRequests;
        VarHandle.storeStoreFence();
        this.resourceUpdateRequests = primaryBouncerInteractor$special$$inlined$filter$13;
        this.keyguardPosition = FlowKt.filterNotNull(keyguardBouncerRepository.getKeyguardPosition());
        this.panelExpansionAmount = keyguardBouncerRepository.getPanelExpansionAmount();
        this.lastShownSecurityMode = keyguardBouncerRepository.getLastShownSecurityMode();
        Flow flowCombine = FlowKt.combine(keyguardBouncerRepository.getPanelExpansionAmount(), keyguardBouncerRepository.getPrimaryBouncerShow(), new PrimaryBouncerInteractor$bouncerExpansion$1(3, null));
        this.bouncerExpansion = flowCombine;
        PrimaryBouncerInteractor$special$$inlined$map$1 primaryBouncerInteractor$special$$inlined$map$13 = new PrimaryBouncerInteractor$special$$inlined$map$1(i3);
        primaryBouncerInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        this.isInteractable = primaryBouncerInteractor$special$$inlined$map$13;
        this.scrimed = keyguardBouncerRepository.getPrimaryBouncerScrimmed();
        this.automaticShowDelayLock = new Object();
        this.bgHandler = new PrimaryBouncerInteractor$bgHandler$1(KeyguardThreadUtil.Companion.getGcHandler().getOcdMessageQueue());
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFingerprintFailureBouncerPending(boolean z) {
        synchronized (this.automaticShowDelayLock) {
            if (this.fingerprintFailureBouncerPending == z) {
                return;
            }
            this.fingerprintFailureBouncerPending = z;
            Log.i(TAG, "[AutomaticBouncerDelay] fingerprintFailureBouncerPending=" + z);
            Handler handler = this.mainHandler;
            PrimaryBouncerInteractor$showRunnable$1 primaryBouncerInteractor$showRunnable$1 = new PrimaryBouncerInteractor$showRunnable$1(1);
            primaryBouncerInteractor$showRunnable$1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(primaryBouncerInteractor$showRunnable$1);
        }
    }

    public final void armAutomaticShowDelay(long j, String str, String str2) {
        Runnable runnable;
        int i;
        synchronized (this.automaticShowDelayLock) {
            runnable = this.pendingAutomaticShow;
            this.pendingAutomaticShow = null;
            this.automaticShowDelayTrigger = str;
            this.automaticShowDelayExpectedReason = str2;
            this.automaticShowDelayMs = j;
            i = this.automaticShowDelayGeneration + 1;
            this.automaticShowDelayGeneration = i;
            this.automaticShowDelayArmedUntil = SystemClock.elapsedRealtime() + 1500;
            setFingerprintFailureBouncerPending(false);
        }
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "[AutomaticBouncerDelay] armed trigger=", str, " generation=", " window=1500ms expectedReason=");
        sbM4621m.append(str2);
        sbM4621m.append(" delay=");
        sbM4621m.append(j);
        sbM4621m.append("ms");
        Log.i(TAG, sbM4621m.toString());
    }

    public final void cancelAutomaticShowDelay(String str) {
        Runnable runnable;
        boolean z;
        int i;
        synchronized (this.automaticShowDelayLock) {
            runnable = this.pendingAutomaticShow;
            z = (this.automaticShowDelayArmedUntil == 0 && runnable == null) ? false : true;
            this.pendingAutomaticShow = null;
            this.automaticShowDelayArmedUntil = 0L;
            this.automaticShowDelayTrigger = null;
            this.automaticShowDelayExpectedReason = null;
            this.automaticShowDelayMs = 0L;
            i = this.automaticShowDelayGeneration + 1;
            this.automaticShowDelayGeneration = i;
            setFingerprintFailureBouncerPending(false);
        }
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        if (z) {
            Log.i(TAG, "[AutomaticBouncerDelay] cancel reason=" + str + " generation=" + i);
        }
    }

    public final void finishFingerprintFailureBouncerPending() {
        if (isFingerprintFailureBouncerPending() && isBouncerShowing() && !((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isScreenOff()) {
            setFingerprintFailureBouncerPending(false);
        }
    }

    public final BouncerDismissActionModel getBouncerDismissAction() {
        return this.repository.getBouncerDismissActionModel();
    }

    public final Flow getBouncerExpansion() {
        return this.bouncerExpansion;
    }

    public final Flow getKeyguardAuthenticatedBiometrics() {
        return this.keyguardAuthenticatedBiometrics;
    }

    public final Flow getKeyguardAuthenticatedBiometricsHandled() {
        return this.keyguardAuthenticatedBiometricsHandled;
    }

    public final Flow getKeyguardAuthenticatedPrimaryAuth() {
        return this.keyguardAuthenticatedPrimaryAuth;
    }

    public final Flow getKeyguardPosition() {
        return this.keyguardPosition;
    }

    public final StateFlow getLastShownSecurityMode() {
        return this.lastShownSecurityMode;
    }

    public final Flow getPanelExpansionAmount() {
        return this.panelExpansionAmount;
    }

    public final Flow getResourceUpdateRequests() {
        return this.resourceUpdateRequests;
    }

    public final Flow getScrimed() {
        return this.scrimed;
    }

    public final Flow getShowMessage() {
        return this.showMessage;
    }

    public final Runnable getShowRunnable() {
        return this.showRunnable;
    }

    public final Flow getStartingDisappearAnimation() {
        return this.startingDisappearAnimation;
    }

    public final Flow getStartingToHide() {
        return this.startingToHide;
    }

    public final Flow getUserRequestedBouncerWhenAlreadyAuthenticated() {
        return this.userRequestedBouncerWhenAlreadyAuthenticated;
    }

    public final void hide() {
        cancelAutomaticShowDelay("hide");
        Trace.beginSection("KeyguardBouncer#hide");
        if (this.keyguardUpdateMonitor.getSecureLockDeviceListeningForBiometrics() && !this.keyguardUpdateMonitor.isFingerprintAuthenticated() && !this.keyguardUpdateMonitor.getIsFaceAuthenticated()) {
            ((SecureLockDeviceInteractor) this.keyguardUpdateMonitor.getSecureLockDeviceInteractor().get()).onBiometricAuthUiHidden();
        }
        if (isFullyShowing()) {
            SysUiStatsLog.write(63, 1);
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguardStateController;
            if (keyguardStateControllerImpl.mShowing || !keyguardStateControllerImpl.mKeyguardFadingAway) {
                this.dismissCallbackRegistry.notifyDismissCancelled();
            }
        }
        if (LogUtil.panicEnabled) {
            Log.i(TAG, "KeyguardBouncer#hide" + Debug.getCallers(5));
        } else {
            Log.i(TAG, "KeyguardBouncer#hide");
        }
        this.statusBarStateController.setKeepStayOnKeyguard(false);
        this.statusBarStateController.setSkipActionDueToUserSwitch(false);
        this.repository.setPrimaryStartDisappearAnimation(null);
        this.falsingCollector.onBouncerHidden();
        KeyguardStateControllerImpl keyguardStateControllerImpl2 = (KeyguardStateControllerImpl) this.keyguardStateController;
        if (keyguardStateControllerImpl2.mPrimaryBouncerShowing) {
            keyguardStateControllerImpl2.mPrimaryBouncerShowing = false;
            keyguardStateControllerImpl2.invokeForEachCallback(new KeyguardStateControllerImpl$$ExternalSyntheticLambda0(5));
        }
        Runnable runnable = this.showRunnable;
        boolean z = DejankUtils.STRICT_MODE_ENABLED;
        Assert.isMainThread();
        DejankUtils.sPendingRunnables.remove(runnable);
        Handler handler = DejankUtils.sHandler;
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
        this.mainHandler.removeCallbacks(this.showRunnable);
        this.repository.setPrimaryShowingSoon(false);
        this.repository.setPrimaryShow(false);
        this.repository.setPanelExpansion(1.0f);
        this.primaryBouncerCallbackInteractor.dispatchVisibilityChanged(4);
        this.repository.setPrimaryScrimmed(false);
        Trace.endSection();
        if (this.isFirstGcOnKeyguardDone || !((KeyguardStateControllerImpl) this.keyguardStateController).mKeyguardGoingAway) {
            return;
        }
        Log.i(TAG, "First boot unlock completes and triggers GC");
        this.bgHandler.removeMessages(1);
        this.bgHandler.sendEmptyMessageDelayed(1, 5000L);
        this.isFirstGcOnKeyguardDone = true;
    }

    public final boolean isAnimatingAway() {
        return ((KeyguardBouncerRepositoryImpl) this.repository).isPrimaryBouncerStartingDisappearAnimation();
    }

    public final Flow isBackButtonEnabled() {
        return this.isBackButtonEnabled;
    }

    public final boolean isBouncerShowing() {
        return ((Boolean) this.isShowing.getValue()).booleanValue();
    }

    public final boolean isFingerprintFailureBouncerPending() {
        boolean z;
        synchronized (this.automaticShowDelayLock) {
            z = this.fingerprintFailureBouncerPending;
        }
        return z;
    }

    public final boolean isFullyShowing() {
        return (((Boolean) this.repository.getPrimaryBouncerShowingSoon().getValue()).booleanValue() || isBouncerShowing()) && ((Number) this.repository.getPanelExpansionAmount().getValue()).floatValue() == 0.0f && !((KeyguardBouncerRepositoryImpl) this.repository).isPrimaryBouncerStartingDisappearAnimation();
    }

    public final boolean isInTransit() {
        if (((Boolean) this.repository.getPrimaryBouncerShowingSoon().getValue()).booleanValue()) {
            return true;
        }
        return (((Number) this.repository.getPanelExpansionAmount().getValue()).floatValue() == 1.0f || ((Number) this.repository.getPanelExpansionAmount().getValue()).floatValue() == 0.0f) ? false : true;
    }

    public final Flow isInteractable() {
        return this.isInteractable;
    }

    public final boolean isScrimmed() {
        return ((Boolean) this.repository.getPrimaryBouncerScrimmed().getValue()).booleanValue();
    }

    public final StateFlow isShowing() {
        return this.isShowing;
    }

    public final StateFlow isShowingSoon() {
        return this.isShowingSoon;
    }

    public final void notifyKeyguardAuthenticatedBiometrics(boolean z) {
        this.repository.setKeyguardAuthenticatedBiometrics(Boolean.valueOf(z));
    }

    public final void notifyKeyguardAuthenticatedHandled() {
        this.repository.setKeyguardAuthenticatedBiometrics(null);
    }

    public final void notifyUpdatedResources() {
        this.repository.setResourceUpdateRequests(false);
    }

    public final void onMessageShown() {
        this.repository.setShowMessage(null);
    }

    public final void setBackButtonEnabled(boolean z) {
        this.repository.setIsBackButtonEnabled(z);
    }

    public final void setDismissAction(ActivityStarter.OnDismissAction onDismissAction, Runnable runnable) {
        this.repository.setBouncerDismissActionModel((onDismissAction == null || runnable == null) ? null : new BouncerDismissActionModel(onDismissAction, runnable));
        BouncerViewDelegate delegate = this.primaryBouncerView.getDelegate();
        if (delegate != null) {
            ((KeyguardBouncerViewBinder$bind$delegate$1) delegate).setDismissAction(onDismissAction, runnable);
        }
    }

    public final void setKeyguardPosition(float f) {
        this.repository.setKeyguardPosition(f);
    }

    public final void setLastShownPrimarySecurityScreen(KeyguardSecurityModel.SecurityMode securityMode) {
        this.repository.setLastShownSecurityMode(securityMode);
    }

    public final void setPanelExpansion(float f) {
        float fFloatValue = ((Number) this.repository.getPanelExpansionAmount().getValue()).floatValue();
        boolean z = fFloatValue == f;
        if (!((KeyguardBouncerRepositoryImpl) this.repository).isPrimaryBouncerStartingDisappearAnimation()) {
            if (!z) {
                this.panelMovingToShow = f < fFloatValue;
            }
            this.repository.setPanelExpansion(f);
        }
        if (f == 0.0f && fFloatValue != 0.0f) {
            this.falsingCollector.onBouncerShown();
            this.primaryBouncerCallbackInteractor.dispatchFullyShown();
        } else if (f == 1.0f && fFloatValue != 1.0f) {
            hide();
            PrimaryBouncerInteractor$showRunnable$1 primaryBouncerInteractor$showRunnable$1 = new PrimaryBouncerInteractor$showRunnable$1(2);
            primaryBouncerInteractor$showRunnable$1.this$0 = this;
            VarHandle.storeStoreFence();
            DejankUtils.postAfterTraversal(primaryBouncerInteractor$showRunnable$1);
            this.primaryBouncerCallbackInteractor.dispatchFullyHidden();
        } else if (f != 0.0f && fFloatValue == 0.0f) {
            this.primaryBouncerCallbackInteractor.dispatchStartingToHide();
            this.repository.setPrimaryStartingToHide(true);
        }
        if (z) {
            return;
        }
        this.primaryBouncerCallbackInteractor.dispatchExpansionChanged(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x030c A[Catch: all -> 0x0321, TryCatch #0 {all -> 0x0321, blocks: (B:45:0x0172, B:47:0x01bd, B:53:0x01f3, B:55:0x01fb, B:57:0x0200, B:58:0x0206, B:60:0x020e, B:64:0x022d, B:66:0x0234, B:67:0x0239, B:69:0x0252, B:71:0x0256, B:68:0x024b, B:74:0x026b, B:89:0x02fe, B:90:0x0303, B:92:0x030c, B:93:0x0316, B:77:0x02b3, B:79:0x02b7, B:83:0x02c3, B:85:0x02e3, B:88:0x02ed, B:49:0x01cf), top: B:101:0x0172 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean show(boolean r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor.show(boolean, java.lang.String):boolean");
    }

    public final void showMessage(String str, ColorStateList colorStateList) {
        this.repository.setShowMessage(new BouncerShowMessageModel(str, colorStateList));
    }

    public final void startDisappearAnimation(Runnable runnable) {
        if (willRunDismissFromKeyguard()) {
            runnable.run();
            return;
        }
        BouncerViewDelegate delegate = this.primaryBouncerView.getDelegate();
        if (delegate != null) {
            ((KeyguardBouncerViewBinder$bind$delegate$1) delegate).startDisappearAnimation(runnable);
        }
        this.repository.setPrimaryStartDisappearAnimation(runnable);
    }

    public final void updateResources() {
        this.repository.setResourceUpdateRequests(true);
    }

    public final boolean willDismissWithAction() {
        BouncerViewDelegate delegate = this.primaryBouncerView.getDelegate();
        if (delegate == null) {
            return false;
        }
        KeyguardSecurityContainerController keyguardSecurityContainerController = ((KeyguardBouncerViewBinder$bind$delegate$1) delegate).$securityContainerController;
        return (keyguardSecurityContainerController.mDismissAction == null && keyguardSecurityContainerController.mCancelAction == null) ? false : true;
    }

    public final boolean willRunDismissFromKeyguard() {
        BouncerViewDelegate delegate = this.primaryBouncerView.getDelegate();
        return delegate != null && ((KeyguardBouncerViewBinder$bind$delegate$1) delegate).$securityContainerController.mWillRunDismissFromKeyguard;
    }
}
