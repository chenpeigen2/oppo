package com.android.systemui.bouncer.domain.interactor;

import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.biometrics.data.repository.FacePropertyRepository;
import com.android.systemui.biometrics.shared.model.FaceSensorInfo;
import com.android.systemui.biometrics.shared.model.SensorStrength;
import com.android.systemui.bouncer.data.repository.BouncerMessageRepository;
import com.android.systemui.bouncer.shared.model.BouncerMessageModel;
import com.android.systemui.bouncer.shared.model.BouncerMessageStrings;
import com.android.systemui.bouncer.shared.model.LockoutMessageModel;
import com.android.systemui.bouncer.shared.model.Message;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricsAllowedInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import com.android.systemui.flags.SystemPropertiesHelper;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepository;
import com.android.systemui.keyguard.data.repository.TrustRepository;
import com.android.systemui.keyguard.shared.model.AuthenticationFlags;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.repository.UserRepository;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BouncerMessageInteractor {
    private final CoroutineScope applicationScope;
    private final StateFlow authenticationFlags;
    private final CoroutineScope backgroundScope;
    private final BiometricSettingsRepository biometricSettingsRepository;
    private final Flow bouncerMessage;
    private final CountDownTimerUtil countDownTimerUtil;
    private final FacePropertyRepository facePropertyRepository;
    private final Flow initialBouncerMessage;
    private final Flow isAnyBiometricsEnabledAndEnrolled;
    private final StateFlow isFaceAuthCurrentlyAllowedOnBouncer;
    private final StateFlow isFingerprintAuthCurrentlyAllowedOnBouncer;
    private final BouncerMessageInteractor$kumCallback$1 kumCallback;
    private final BouncerMessageRepository repository;
    private final Resources resources;
    private final Lazy secureLockDeviceInteractor;
    private final KeyguardSecurityModel securityModel;
    private final SystemPropertiesHelper systemPropertiesHelper;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            ((Boolean) obj3).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(4, (Continuation) obj4);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.L$0 = (BouncerMessageModel) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            BouncerMessageModel bouncerMessageModel = (BouncerMessageModel) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (z) {
                return bouncerMessageModel;
            }
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = BouncerMessageInteractor.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((BouncerMessageModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BouncerMessageModel bouncerMessageModel = (BouncerMessageModel) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BouncerMessageInteractor.this.setMessage(bouncerMessageModel, null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor$onPrimaryAuthLockedOut$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12471 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $countdownUserId;
        final /* synthetic */ long $msBeforeReset;
        int label;
        final /* synthetic */ BouncerMessageInteractor this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor$onPrimaryAuthLockedOut$1$1, reason: invalid class name and collision with other inner class name */
        final class C01291 extends SuspendLambda implements Function2 {
            final /* synthetic */ int $countdownUserId;
            int label;
            final /* synthetic */ BouncerMessageInteractor this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor$onPrimaryAuthLockedOut$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C01301 extends SuspendLambda implements Function2 {
                final /* synthetic */ int $countdownUserId;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01301(int i, Continuation continuation) {
                    super(2, continuation);
                    this.$countdownUserId = i;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C01301 c01301 = new C01301(this.$countdownUserId, continuation);
                    c01301.L$0 = obj;
                    return c01301;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01301) create((SelectedUserModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    SelectedUserModel selectedUserModel = (SelectedUserModel) this.L$0;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        return Boxing.boxBoolean(selectedUserModel.getUserInfo().id != this.$countdownUserId);
                    }
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01291(BouncerMessageInteractor bouncerMessageInteractor, int i, Continuation continuation) {
                super(2, continuation);
                this.this$0 = bouncerMessageInteractor;
                this.$countdownUserId = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01291(this.this$0, this.$countdownUserId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01291) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow selectedUser = this.this$0.userRepository.getSelectedUser();
                    C01301 c01301 = new C01301(this.$countdownUserId, null);
                    this.label = 1;
                    if (FlowKt.first(selectedUser, c01301, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.countDownTimerUtil.cancelTimer();
                BouncerMessageInteractor bouncerMessageInteractor = this.this$0;
                bouncerMessageInteractor.setMessage(bouncerMessageInteractor.getDefaultMessage(), null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12471(long j, BouncerMessageInteractor bouncerMessageInteractor, int i, Continuation continuation) {
            super(2, continuation);
            this.$msBeforeReset = j;
            this.this$0 = bouncerMessageInteractor;
            this.$countdownUserId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C12471(this.$msBeforeReset, this.this$0, this.$countdownUserId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12471) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.$msBeforeReset;
                C01291 c01291 = new C01291(this.this$0, this.$countdownUserId, null);
                this.label = 1;
                if (TimeoutKt.withTimeoutOrNull(j, c01291, this) == coroutine_suspended) {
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

    public BouncerMessageInteractor(BouncerMessageRepository bouncerMessageRepository, UserRepository userRepository, CountDownTimerUtil countDownTimerUtil, KeyguardUpdateMonitor keyguardUpdateMonitor, TrustRepository trustRepository, BiometricSettingsRepository biometricSettingsRepository, SystemPropertiesHelper systemPropertiesHelper, PrimaryBouncerInteractor primaryBouncerInteractor, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, FacePropertyRepository facePropertyRepository, KeyguardSecurityModel keyguardSecurityModel, DeviceEntryBiometricsAllowedInteractor deviceEntryBiometricsAllowedInteractor, Lazy lazy, Resources resources) {
        this.repository = bouncerMessageRepository;
        this.userRepository = userRepository;
        this.countDownTimerUtil = countDownTimerUtil;
        this.biometricSettingsRepository = biometricSettingsRepository;
        this.systemPropertiesHelper = systemPropertiesHelper;
        this.applicationScope = coroutineScope;
        this.backgroundScope = coroutineScope2;
        this.facePropertyRepository = facePropertyRepository;
        this.securityModel = keyguardSecurityModel;
        this.secureLockDeviceInteractor = lazy;
        this.resources = resources;
        Flow flowIsFaceCurrentlyAllowedOnBouncer = deviceEntryBiometricsAllowedInteractor.isFaceCurrentlyAllowedOnBouncer();
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.FALSE;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowIsFaceCurrentlyAllowedOnBouncer, coroutineScope, eagerly, bool);
        this.isFaceAuthCurrentlyAllowedOnBouncer = stateFlowStateIn;
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(deviceEntryBiometricsAllowedInteractor.isFingerprintCurrentlyAllowedOnBouncer(), coroutineScope, companion.getEagerly(), bool);
        this.isFingerprintAuthCurrentlyAllowedOnBouncer = stateFlowStateIn2;
        StateFlow stateFlowStateIn3 = FlowKt.stateIn(biometricSettingsRepository.getAuthenticationFlags(), coroutineScope, companion.getEagerly(), new AuthenticationFlags(getCurrentUserId(), 0));
        this.authenticationFlags = stateFlowStateIn3;
        BouncerMessageInteractor$kumCallback$1 bouncerMessageInteractor$kumCallback$1 = new BouncerMessageInteractor$kumCallback$1();
        bouncerMessageInteractor$kumCallback$1.$deviceEntryBiometricsAllowedInteractor = deviceEntryBiometricsAllowedInteractor;
        bouncerMessageInteractor$kumCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.kumCallback = bouncerMessageInteractor$kumCallback$1;
        Flow flowFlowCombine = FlowKt.flowCombine(biometricSettingsRepository.isFaceAuthEnrolledAndEnabled(), biometricSettingsRepository.isFingerprintEnrolledAndEnabled(), new BouncerMessageInteractorKt$or$1(3, null));
        this.isAnyBiometricsEnabledAndEnrolled = flowFlowCombine;
        Flow[] flowArr = {primaryBouncerInteractor.getLastShownSecurityMode(), stateFlowStateIn3, trustRepository.isCurrentUserTrustManaged(), flowFlowCombine, deviceEntryBiometricsAllowedInteractor.isFingerprintLockedOut(), deviceEntryBiometricsAllowedInteractor.isFaceLockedOut(), stateFlowStateIn2, stateFlowStateIn, ((SecureLockDeviceInteractor) lazy.get()).getEnrolledStrongBiometricModalities()};
        BouncerMessageInteractor$special$$inlined$combine$1 bouncerMessageInteractor$special$$inlined$combine$1 = new BouncerMessageInteractor$special$$inlined$combine$1();
        bouncerMessageInteractor$special$$inlined$combine$1.$flows$inlined = flowArr;
        VarHandle.storeStoreFence();
        BouncerMessageInteractor$special$$inlined$map$1 bouncerMessageInteractor$special$$inlined$map$1 = new BouncerMessageInteractor$special$$inlined$map$1();
        bouncerMessageInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = bouncerMessageInteractor$special$$inlined$combine$1;
        bouncerMessageInteractor$special$$inlined$map$1.$trustRepository$inlined = trustRepository;
        bouncerMessageInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.initialBouncerMessage = bouncerMessageInteractor$special$$inlined$map$1;
        this.bouncerMessage = bouncerMessageRepository.getBouncerMessage();
        keyguardUpdateMonitor.registerCallback(bouncerMessageInteractor$kumCallback$1);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.filterNotNull(FlowKt.combine(primaryBouncerInteractor.isShowing(), bouncerMessageInteractor$special$$inlined$map$1, ((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled(), new AnonymousClass1(4, null))), new AnonymousClass2(null)), coroutineScope);
    }

    public static final boolean access$isFaceAuthClass3(BouncerMessageInteractor bouncerMessageInteractor) {
        FaceSensorInfo faceSensorInfo = (FaceSensorInfo) bouncerMessageInteractor.facePropertyRepository.getSensorInfo().getValue();
        return (faceSensorInfo != null ? faceSensorInfo.getStrength() : null) == SensorStrength.STRONG;
    }

    public static final BouncerMessageModel access$toMessage(BouncerMessageInteractor bouncerMessageInteractor, LockoutMessageModel lockoutMessageModel) {
        String str = null;
        int i = 5;
        return new BouncerMessageModel(new Message(str, Integer.valueOf(lockoutMessageModel.getPrimaryMessage()), lockoutMessageModel.primaryFormatterArgs(), i), new Message(str, Integer.valueOf(lockoutMessageModel.getSecondaryMessage()), lockoutMessageModel.secondaryFormatterArgs(bouncerMessageInteractor.resources), i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KeyguardSecurityModel.SecurityMode getCurrentSecurityMode() {
        return this.securityModel.getSecurityMode(getCurrentUserId());
    }

    private final int getCurrentUserId() {
        return this.userRepository.getSelectedUserInfo().id;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BouncerMessageModel getDefaultMessage() {
        return BouncerMessageInteractorKt.toMessage(BouncerMessageStrings.INSTANCE.defaultMessage(BouncerMessageInteractorKt.toAuthModel(getCurrentSecurityMode()), ((Boolean) this.isFingerprintAuthCurrentlyAllowedOnBouncer.getValue()).booleanValue(), ((Boolean) this.isFaceAuthCurrentlyAllowedOnBouncer.getValue()).booleanValue(), isSecureLockDeviceEnabled()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getWasRebootedForMainlineUpdate() {
        return Intrinsics.areEqual(this.systemPropertiesHelper.get(DeviceUnlockedInteractor.SYS_BOOT_REASON_PROP), DeviceUnlockedInteractor.REBOOT_MAINLINE_UPDATE);
    }

    public final CoroutineScope getBackgroundScope() {
        return this.backgroundScope;
    }

    public final Flow getBouncerMessage() {
        return this.bouncerMessage;
    }

    public final boolean isSecureLockDeviceEnabled() {
        return ((Boolean) ((SecureLockDeviceInteractor) this.secureLockDeviceInteractor.get()).isSecureLockDeviceEnabled().getValue()).booleanValue();
    }

    public final void onPrimaryAuthIncorrectAttempt(boolean z) {
        setMessage(BouncerMessageInteractorKt.toMessage(BouncerMessageStrings.INSTANCE.incorrectSecurityInput(BouncerMessageInteractorKt.toAuthModel(getCurrentSecurityMode()), ((Boolean) this.isFingerprintAuthCurrentlyAllowedOnBouncer.getValue()).booleanValue(), isSecureLockDeviceEnabled(), z)), null);
    }

    public final void onPrimaryAuthLockedOut(long j) throws Throwable {
        BouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1 bouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1 = new BouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1();
        bouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1.this$0 = this;
        VarHandle.storeStoreFence();
        long j2 = j * 1000;
        this.countDownTimerUtil.startTimer(j2, 1000L, bouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1);
        BuildersKt.launch$default(this.backgroundScope, null, null, new C12471(j2, this, getCurrentUserId(), null), 3);
    }

    public final void onPrimaryBouncerUserInput() {
        setMessage(getDefaultMessage(), null);
    }

    public final void onSecureLockDeviceRetryAuthentication(boolean z) {
        if (isSecureLockDeviceEnabled()) {
            if (z) {
                setMessage(BouncerMessageInteractorKt.toMessage(BouncerMessageStrings.INSTANCE.incorrectFaceInput(BouncerMessageInteractorKt.toAuthModel(getCurrentSecurityMode()), ((Boolean) ((SecureLockDeviceInteractor) this.secureLockDeviceInteractor.get()).getHasFingerprint().getValue()).booleanValue())), null);
            } else {
                setMessage(BouncerMessageInteractorKt.toMessage(BouncerMessageStrings.INSTANCE.retryAuthenticationForSecureLockDevice(((Boolean) ((SecureLockDeviceInteractor) this.secureLockDeviceInteractor.get()).getHasFingerprint().getValue()).booleanValue(), ((Boolean) ((SecureLockDeviceInteractor) this.secureLockDeviceInteractor.get()).getHasFace().getValue()).booleanValue())), null);
            }
        }
    }

    public final void onSecureLockDeviceUnlock() {
        setMessage(getDefaultMessage(), null);
    }

    public final void setCustomMessage(String str) {
        setMessage(BouncerMessageInteractorKt.defaultMessage(getCurrentSecurityMode(), str, ((Boolean) this.isFingerprintAuthCurrentlyAllowedOnBouncer.getValue()).booleanValue(), ((Boolean) this.isFaceAuthCurrentlyAllowedOnBouncer.getValue()).booleanValue(), false), null);
    }

    public final void setFaceAcquisitionMessage(String str) {
        setMessage(BouncerMessageInteractorKt.defaultMessage(getCurrentSecurityMode(), str, ((Boolean) this.isFingerprintAuthCurrentlyAllowedOnBouncer.getValue()).booleanValue(), ((Boolean) this.isFaceAuthCurrentlyAllowedOnBouncer.getValue()).booleanValue(), isSecureLockDeviceEnabled()), BiometricSourceType.FACE);
    }

    public final void setFingerprintAcquisitionMessage(String str) {
        setMessage(BouncerMessageInteractorKt.defaultMessage(getCurrentSecurityMode(), str, ((Boolean) this.isFingerprintAuthCurrentlyAllowedOnBouncer.getValue()).booleanValue(), ((Boolean) this.isFaceAuthCurrentlyAllowedOnBouncer.getValue()).booleanValue(), isSecureLockDeviceEnabled()), BiometricSourceType.FINGERPRINT);
    }

    public final void setMessage(BouncerMessageModel bouncerMessageModel, BiometricSourceType biometricSourceType) {
        if (((Boolean) ((SecureLockDeviceInteractor) this.secureLockDeviceInteractor.get()).getSuppressBouncerMessageUpdates().getValue()).booleanValue()) {
            return;
        }
        this.repository.setMessage(bouncerMessageModel, biometricSourceType);
    }

    public final void setUnlockToContinueMessage(String str) {
        setMessage(BouncerMessageInteractorKt.defaultMessage(getCurrentSecurityMode(), str, ((Boolean) this.isFingerprintAuthCurrentlyAllowedOnBouncer.getValue()).booleanValue(), ((Boolean) this.isFaceAuthCurrentlyAllowedOnBouncer.getValue()).booleanValue(), false), null);
    }
}
