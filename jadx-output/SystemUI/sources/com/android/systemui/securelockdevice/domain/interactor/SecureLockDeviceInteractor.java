package com.android.systemui.securelockdevice.domain.interactor;

import android.security.authenticationpolicy.AuthenticationPolicyManager;
import android.security.authenticationpolicy.DisableSecureLockDeviceParams;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.domain.interactor.FacePropertyInteractor;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.FaceSensorInfo;
import com.android.systemui.biometrics.shared.model.FingerprintSensorInfo;
import com.android.systemui.biometrics.shared.model.SensorStrength;
import com.android.systemui.biometrics.ui.viewmodel.PromptAuthState;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricSettingsInteractor;
import com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.securelockdevice.data.repository.SecureLockDeviceRepository;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SecureLockDeviceInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SecureLockDeviceInteractor";
    private final MutableStateFlow _isBiometricAuthVisible;
    private final MutableStateFlow _isFullyUnlockedAndReadyToDismiss;
    private final MutableStateFlow _showConfirmBiometricAuthButton;
    private final MutableStateFlow _showTryAgainButton;
    private final MutableStateFlow _showingError;
    private final MutableStateFlow _strongBiometricAuthenticationComplete;
    private final AuthenticationPolicyManager authenticationPolicyManager;
    private final Lazy deviceEntryFaceAuthInteractor;
    private Runnable disappearAnimationFinishedRunnable;
    private final kotlin.Lazy enrolledStrongBiometricModalities$delegate;
    private final kotlin.Lazy hasFace$delegate;
    private final kotlin.Lazy hasFingerprint$delegate;
    private final StateFlow isAuthenticatedButPendingDismissal;
    private final StateFlow isBiometricAuthVisible;
    private final StateFlow isFullyUnlockedAndReadyToDismiss;
    private final StateFlow isSecureLockDeviceEnabled;
    private final Lazy keyguardTransitionInteractor;
    private Long lastProcessedFaceAuthSuccessTime;
    private final LockPatternUtils lockPatternUtils;
    private final LogBuffer logBuffer;
    private final StateFlow requiresPrimaryAuthForSecureLockDevice;
    private final StateFlow requiresStrongBiometricAuthForSecureLockDevice;
    private final SecureLockDeviceRepository secureLockDeviceRepository;
    private final SelectedUserInteractor selectedUserInteractor;
    private final Flow shouldListenForBiometricAuth;
    private final StateFlow showConfirmBiometricAuthButton;
    private final StateFlow showTryAgainButton;
    private final StateFlow showingError;
    private final StateFlow suppressBouncerMessageUpdates;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor$1$4, reason: invalid class name */
        public final class AnonymousClass4 implements FlowCollector {
            public /* synthetic */ SecureLockDeviceInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ((Boolean) obj).getClass();
                this.this$0.onGoneTransitionFinished();
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SecureLockDeviceInteractor.this.new AnonymousClass1(continuation);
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
                StateFlow stateFlowIsFullyUnlockedAndReadyToDismiss = SecureLockDeviceInteractor.this.isFullyUnlockedAndReadyToDismiss();
                SecureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1 secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1 = new SecureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1(0);
                secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = stateFlowIsFullyUnlockedAndReadyToDismiss;
                VarHandle.storeStoreFence();
                Flow flowTransformLatest = FlowKt.transformLatest(secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1, new SecureLockDeviceInteractor$1$invokeSuspend$$inlined$flatMapLatest$1(SecureLockDeviceInteractor.this, null));
                SecureLockDeviceInteractor secureLockDeviceInteractor = SecureLockDeviceInteractor.this;
                AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                anonymousClass4.this$0 = secureLockDeviceInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                SecureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$2$2 secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$2$2 = new SecureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$2$2();
                secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$2$2.$this_unsafeFlow = anonymousClass4;
                VarHandle.storeStoreFence();
                Object objCollect = flowTransformLatest.collect(secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$2$2, this);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.INSTANCE;
                }
                if (objCollect == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor$isAuthenticatedButPendingDismissal$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C15801 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            C15801 c15801 = new C15801(3, (Continuation) obj3);
            c15801.Z$0 = zBooleanValue;
            c15801.Z$1 = zBooleanValue2;
            return c15801.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z || z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public SecureLockDeviceInteractor(CoroutineScope coroutineScope, LogBuffer logBuffer, SecureLockDeviceRepository secureLockDeviceRepository, DeviceEntryBiometricSettingsInteractor deviceEntryBiometricSettingsInteractor, Lazy lazy, Lazy lazy2, FacePropertyInteractor facePropertyInteractor, LockPatternUtils lockPatternUtils, AuthenticationPolicyManager authenticationPolicyManager, SelectedUserInteractor selectedUserInteractor, Lazy lazy3) {
        this.logBuffer = logBuffer;
        this.secureLockDeviceRepository = secureLockDeviceRepository;
        this.deviceEntryFaceAuthInteractor = lazy;
        this.lockPatternUtils = lockPatternUtils;
        this.authenticationPolicyManager = authenticationPolicyManager;
        this.selectedUserInteractor = selectedUserInteractor;
        this.keyguardTransitionInteractor = lazy3;
        Flow flowIsSecureLockDeviceEnabled = secureLockDeviceRepository.isSecureLockDeviceEnabled();
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.isSecureLockDeviceEnabled = FlowKt.stateIn(flowIsSecureLockDeviceEnabled, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this.requiresPrimaryAuthForSecureLockDevice = FlowKt.stateIn(secureLockDeviceRepository.getRequiresPrimaryAuthForSecureLockDevice(), coroutineScope, companion.getEagerly(), bool);
        StateFlow stateFlowStateIn = FlowKt.stateIn(secureLockDeviceRepository.getRequiresStrongBiometricAuthForSecureLockDevice(), coroutineScope, companion.getEagerly(), bool);
        this.requiresStrongBiometricAuthForSecureLockDevice = stateFlowStateIn;
        this.suppressBouncerMessageUpdates = FlowKt.stateIn(secureLockDeviceRepository.getSuppressBouncerMessageUpdates(), coroutineScope, companion.getEagerly(), bool);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isBiometricAuthVisible = MutableStateFlow;
        this.isBiometricAuthVisible = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._strongBiometricAuthenticationComplete = MutableStateFlow2;
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._isFullyUnlockedAndReadyToDismiss = MutableStateFlow3;
        StateFlow stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow3);
        this.isFullyUnlockedAndReadyToDismiss = stateFlowAsStateFlow;
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3);
        this.isAuthenticatedButPendingDismissal = FlowKt.stateIn(FlowKt.combine(MutableStateFlow2, stateFlowAsStateFlow, new C15801(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._showConfirmBiometricAuthButton = MutableStateFlow4;
        StateFlow stateFlowAsStateFlow2 = FlowKt.asStateFlow(MutableStateFlow4);
        this.showConfirmBiometricAuthButton = stateFlowAsStateFlow2;
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(bool);
        this._showTryAgainButton = MutableStateFlow5;
        StateFlow stateFlowAsStateFlow3 = FlowKt.asStateFlow(MutableStateFlow5);
        this.showTryAgainButton = stateFlowAsStateFlow3;
        MutableStateFlow MutableStateFlow6 = StateFlowKt.MutableStateFlow(bool);
        this._showingError = MutableStateFlow6;
        this.showingError = FlowKt.asStateFlow(MutableStateFlow6);
        this.shouldListenForBiometricAuth = FlowKt.combine(stateFlowStateIn, stateFlowAsStateFlow2, stateFlowAsStateFlow3, new SecureLockDeviceInteractor$shouldListenForBiometricAuth$1(4, null));
        SecureLockDeviceInteractor$$ExternalSyntheticLambda1 secureLockDeviceInteractor$$ExternalSyntheticLambda1 = new SecureLockDeviceInteractor$$ExternalSyntheticLambda1();
        secureLockDeviceInteractor$$ExternalSyntheticLambda1.f$0 = deviceEntryBiometricSettingsInteractor;
        secureLockDeviceInteractor$$ExternalSyntheticLambda1.f$1 = lazy2;
        secureLockDeviceInteractor$$ExternalSyntheticLambda1.f$2 = facePropertyInteractor;
        secureLockDeviceInteractor$$ExternalSyntheticLambda1.f$3 = this;
        secureLockDeviceInteractor$$ExternalSyntheticLambda1.f$4 = coroutineScope;
        VarHandle.storeStoreFence();
        this.enrolledStrongBiometricModalities$delegate = LazyKt__LazyJVMKt.lazy(secureLockDeviceInteractor$$ExternalSyntheticLambda1);
        SecureLockDeviceInteractor$$ExternalSyntheticLambda2 secureLockDeviceInteractor$$ExternalSyntheticLambda2 = new SecureLockDeviceInteractor$$ExternalSyntheticLambda2(0);
        secureLockDeviceInteractor$$ExternalSyntheticLambda2.f$0 = this;
        secureLockDeviceInteractor$$ExternalSyntheticLambda2.f$1 = coroutineScope;
        VarHandle.storeStoreFence();
        this.hasFingerprint$delegate = LazyKt__LazyJVMKt.lazy(secureLockDeviceInteractor$$ExternalSyntheticLambda2);
        SecureLockDeviceInteractor$$ExternalSyntheticLambda2 secureLockDeviceInteractor$$ExternalSyntheticLambda22 = new SecureLockDeviceInteractor$$ExternalSyntheticLambda2(1);
        secureLockDeviceInteractor$$ExternalSyntheticLambda22.f$0 = this;
        secureLockDeviceInteractor$$ExternalSyntheticLambda22.f$1 = coroutineScope;
        VarHandle.storeStoreFence();
        this.hasFace$delegate = LazyKt__LazyJVMKt.lazy(secureLockDeviceInteractor$$ExternalSyntheticLambda22);
    }

    public static BiometricModalities getBiometricModalities(boolean z, boolean z2, FingerprintSensorInfo fingerprintSensorInfo, FaceSensorInfo faceSensorInfo) {
        boolean z3 = false;
        boolean z4 = z && fingerprintSensorInfo.getStrength() == SensorStrength.STRONG;
        if (z2) {
            if ((faceSensorInfo != null ? faceSensorInfo.getStrength() : null) == SensorStrength.STRONG) {
                z3 = true;
            }
        }
        return (z4 && z3) ? new BiometricModalities(fingerprintSensorInfo, faceSensorInfo) : z4 ? new BiometricModalities(fingerprintSensorInfo, null) : z3 ? new BiometricModalities(null, faceSensorInfo) : new BiometricModalities(null, null);
    }

    public final StateFlow getEnrolledStrongBiometricModalities() {
        return (StateFlow) this.enrolledStrongBiometricModalities$delegate.getValue();
    }

    public final StateFlow getHasFace() {
        return (StateFlow) this.hasFace$delegate.getValue();
    }

    public final StateFlow getHasFingerprint() {
        return (StateFlow) this.hasFingerprint$delegate.getValue();
    }

    public final Long getLastProcessedFaceAuthSuccessTime() {
        return this.lastProcessedFaceAuthSuccessTime;
    }

    public final StateFlow getRequiresPrimaryAuthForSecureLockDevice() {
        return this.requiresPrimaryAuthForSecureLockDevice;
    }

    public final StateFlow getRequiresStrongBiometricAuthForSecureLockDevice() {
        return this.requiresStrongBiometricAuthForSecureLockDevice;
    }

    public final Flow getShouldListenForBiometricAuth() {
        return this.shouldListenForBiometricAuth;
    }

    public final StateFlow getShowConfirmBiometricAuthButton() {
        return this.showConfirmBiometricAuthButton;
    }

    public final StateFlow getShowTryAgainButton() {
        return this.showTryAgainButton;
    }

    public final StateFlow getShowingError() {
        return this.showingError;
    }

    public final StateFlow getSuppressBouncerMessageUpdates() {
        return this.suppressBouncerMessageUpdates;
    }

    public final StateFlow isAuthenticatedButPendingDismissal() {
        return this.isAuthenticatedButPendingDismissal;
    }

    public final StateFlow isBiometricAuthVisible() {
        return this.isBiometricAuthVisible;
    }

    public final StateFlow isFullyUnlockedAndReadyToDismiss() {
        return this.isFullyUnlockedAndReadyToDismiss;
    }

    public final StateFlow isSecureLockDeviceEnabled() {
        return this.isSecureLockDeviceEnabled;
    }

    public final void onBiometricAuthRequested() {
        this.logBuffer.log(TAG, LogLevel.DEBUG, "onBiometricAuthRequested", (Throwable) null);
        resetBiometricAuthState(true);
        this._isFullyUnlockedAndReadyToDismiss.setValue(Boolean.FALSE);
        this._isBiometricAuthVisible.setValue(Boolean.TRUE);
        SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = (SystemUIDeviceEntryFaceAuthInteractor) this.deviceEntryFaceAuthInteractor.get();
        systemUIDeviceEntryFaceAuthInteractor.getClass();
        systemUIDeviceEntryFaceAuthInteractor.runFaceAuth(FaceAuthUiEvent.FACE_AUTH_UPDATED_BIOMETRIC_ENABLED_ON_KEYGUARD, false);
    }

    public final void onBiometricAuthUiHidden() {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SecureLockDeviceInteractor$$ExternalSyntheticLambda0 secureLockDeviceInteractor$$ExternalSyntheticLambda0 = new SecureLockDeviceInteractor$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, secureLockDeviceInteractor$$ExternalSyntheticLambda0, null);
            logMessageObtain.setBool1(((Boolean) this._isFullyUnlockedAndReadyToDismiss.getValue()).booleanValue());
            logBuffer.commit(logMessageObtain);
        }
        ((SystemUIDeviceEntryFaceAuthInteractor) this.deviceEntryFaceAuthInteractor.get()).onSecureLockDeviceBiometricAuthHidden();
        if (((Boolean) this._isFullyUnlockedAndReadyToDismiss.getValue()).booleanValue()) {
            return;
        }
        this.logBuffer.log(TAG, logLevel, "User exited secure lock device biometric auth screen without authenticating, set secure lock device strong auth flag.", (Throwable) null);
        this.lockPatternUtils.requireStrongAuth(2048, this.selectedUserInteractor.getSelectedUserId());
        resetBiometricAuthState(false);
    }

    public final void onBiometricAuthenticatedStateUpdated(PromptAuthState promptAuthState) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SecureLockDeviceInteractor$$ExternalSyntheticLambda0 secureLockDeviceInteractor$$ExternalSyntheticLambda0 = new SecureLockDeviceInteractor$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, secureLockDeviceInteractor$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(promptAuthState.toString());
            logBuffer.commit(logMessageObtain);
        }
        boolean needsUserConfirmation = promptAuthState.getNeedsUserConfirmation();
        this._showConfirmBiometricAuthButton.setValue(Boolean.valueOf(needsUserConfirmation));
        ((SystemUIDeviceEntryFaceAuthInteractor) this.deviceEntryFaceAuthInteractor.get()).onSecureLockDeviceConfirmButtonShowingChanged(needsUserConfirmation);
        this._strongBiometricAuthenticationComplete.setValue(Boolean.valueOf(promptAuthState.isAuthenticated && !promptAuthState.needsUserConfirmation));
    }

    public final void onDisappearAnimationFinished() {
        Runnable runnable = this.disappearAnimationFinishedRunnable;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void onGoneTransitionFinished() {
        this.logBuffer.log(TAG, LogLevel.DEBUG, "onGoneTransitionFinished", (Throwable) null);
        AuthenticationPolicyManager authenticationPolicyManager = this.authenticationPolicyManager;
        if (authenticationPolicyManager != null) {
            authenticationPolicyManager.disableSecureLockDevice(new DisableSecureLockDeviceParams("Disabling secure lock device on completed two-factor primary and strong biometric authentication"));
        }
        resetBiometricAuthState(false);
        MutableStateFlow mutableStateFlow = this._isFullyUnlockedAndReadyToDismiss;
        Boolean bool = Boolean.FALSE;
        mutableStateFlow.setValue(bool);
        this._strongBiometricAuthenticationComplete.setValue(bool);
    }

    public final void onReadyToDismissBiometricAuth() {
        this.logBuffer.log(TAG, LogLevel.DEBUG, "onReadyToDismissBiometricAuth", (Throwable) null);
        this._isFullyUnlockedAndReadyToDismiss.setValue(Boolean.TRUE);
    }

    public final void onRetryAvailableChanged(boolean z) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SecureLockDeviceInteractor$$ExternalSyntheticLambda0 secureLockDeviceInteractor$$ExternalSyntheticLambda0 = new SecureLockDeviceInteractor$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, secureLockDeviceInteractor$$ExternalSyntheticLambda0, null);
            logMessageObtain.setBool1(z);
            logBuffer.commit(logMessageObtain);
        }
        this._showTryAgainButton.setValue(Boolean.valueOf(z));
        ((SystemUIDeviceEntryFaceAuthInteractor) this.deviceEntryFaceAuthInteractor.get()).onSecureLockDeviceTryAgainButtonShowingChanged(z);
    }

    public final void onShowingError(boolean z) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SecureLockDeviceInteractor$$ExternalSyntheticLambda0 secureLockDeviceInteractor$$ExternalSyntheticLambda0 = new SecureLockDeviceInteractor$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, secureLockDeviceInteractor$$ExternalSyntheticLambda0, null);
            logMessageObtain.setBool1(z);
            logBuffer.commit(logMessageObtain);
        }
        this._showingError.setValue(Boolean.valueOf(z));
    }

    public final void onUserRequestedRetry() {
        this.logBuffer.log(TAG, LogLevel.DEBUG, "onUserRequestedRetry", (Throwable) null);
        MutableStateFlow suppressBouncerMessageUpdates = this.secureLockDeviceRepository.getSuppressBouncerMessageUpdates();
        Boolean bool = Boolean.FALSE;
        suppressBouncerMessageUpdates.setValue(bool);
        this._showTryAgainButton.setValue(bool);
        this._showingError.setValue(bool);
        ((SystemUIDeviceEntryFaceAuthInteractor) this.deviceEntryFaceAuthInteractor.get()).onSecureLockDeviceTryAgainButtonShowingChanged(false);
    }

    public final void resetBiometricAuthState(boolean z) {
        this.logBuffer.log(TAG, LogLevel.DEBUG, OplusLockIconView$$ExternalSyntheticOutline0.m("resetBiometricAuthState(isBiometricAuthRequested ", ")", z), (Throwable) null);
        MutableStateFlow suppressBouncerMessageUpdates = this.secureLockDeviceRepository.getSuppressBouncerMessageUpdates();
        Boolean bool = Boolean.FALSE;
        suppressBouncerMessageUpdates.setValue(bool);
        if (!z) {
            this._isBiometricAuthVisible.setValue(bool);
        }
        this._showConfirmBiometricAuthButton.setValue(bool);
        this._showTryAgainButton.setValue(bool);
        this._showingError.setValue(bool);
    }

    public final void setDisappearAnimationFinishedRunnable(Runnable runnable) {
        this.disappearAnimationFinishedRunnable = runnable;
    }

    public final void setLastProcessedFaceAuthSuccessTime(Long l) {
        this.lastProcessedFaceAuthSuccessTime = l;
    }

    public final void suppressBouncerMessages() {
        this.logBuffer.log(TAG, LogLevel.DEBUG, "suppressBouncerMessages", (Throwable) null);
        this.secureLockDeviceRepository.getSuppressBouncerMessageUpdates().setValue(Boolean.TRUE);
    }
}
