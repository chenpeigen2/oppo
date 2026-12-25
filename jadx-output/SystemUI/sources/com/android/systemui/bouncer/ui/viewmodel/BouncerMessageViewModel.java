package com.android.systemui.bouncer.ui.viewmodel;

import android.content.Context;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.SimBouncerInteractor;
import com.android.systemui.bouncer.shared.model.BouncerMessageStrings;
import com.android.systemui.bouncer.shared.model.BouncerMessageStringsKt;
import com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricsAllowedInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import com.android.systemui.deviceentry.shared.model.DeviceEntryRestrictionReason;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.user.ui.viewmodel.UserSwitcherViewModel;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerMessageViewModel extends ExclusiveActivatable {
    public static final Companion Companion = new Companion();
    public static final long DEFAULT_MESSAGE_DURATION;
    private final AccessibilityInteractor a11yInteractor;
    private final Context applicationContext;
    private final AuthenticationInteractor authenticationInteractor;
    private final BiometricMessageInteractor biometricMessageInteractor;
    private final BouncerInteractor bouncerInteractor;
    private final SystemClock clock;
    private final DeviceEntryBiometricsAllowedInteractor deviceEntryBiometricsAllowedInteractor;
    private final DeviceUnlockedInteractor deviceUnlockedInteractor;
    private final DeviceEntryFaceAuthInteractor faceAuthInteractor;
    private final Flow isLockoutMessagePresent;
    private Job lockoutCountdownJob;
    private final MutableStateFlow lockoutMessage;
    private final MutableStateFlow message;
    private final Lazy messageDuration$delegate;
    private final MutableSharedFlow resetToDefault;
    private final SecureLockDeviceInteractor secureLockDeviceInteractor;
    private final SimBouncerInteractor simBouncerInteractor;
    private final UserSwitcherViewModel userSwitcherViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getDEFAULT_MESSAGE_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5513getDEFAULT_MESSAGE_DURATIONUwyO8pc() {
            return BouncerMessageViewModel.DEFAULT_MESSAGE_DURATION;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        BouncerMessageViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeviceEntryRestrictionReason.values().length];
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason = DeviceEntryRestrictionReason.UserLockdown;
                iArr[12] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason2 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[13] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason3 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason4 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[14] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason5 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[1] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason6 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[3] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason7 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[4] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason8 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[2] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason9 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[5] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason10 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[6] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason11 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[7] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason12 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[8] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason13 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[9] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason14 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[10] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DEFAULT_MESSAGE_DURATION = DurationKt.toDuration(2, DurationUnit.SECONDS);
    }

    public BouncerMessageViewModel(Context context, BouncerInteractor bouncerInteractor, SimBouncerInteractor simBouncerInteractor, AuthenticationInteractor authenticationInteractor, UserSwitcherViewModel userSwitcherViewModel, SystemClock systemClock, BiometricMessageInteractor biometricMessageInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, DeviceUnlockedInteractor deviceUnlockedInteractor, DeviceEntryBiometricsAllowedInteractor deviceEntryBiometricsAllowedInteractor, SecureLockDeviceInteractor secureLockDeviceInteractor, AccessibilityInteractor accessibilityInteractor) {
        Pair<Integer, Integer> pairAuthRequiredForSecureLockDevicePrimaryAuth;
        MessageViewModel messageViewModel;
        this.applicationContext = context;
        this.bouncerInteractor = bouncerInteractor;
        this.simBouncerInteractor = simBouncerInteractor;
        this.authenticationInteractor = authenticationInteractor;
        this.userSwitcherViewModel = userSwitcherViewModel;
        this.clock = systemClock;
        this.biometricMessageInteractor = biometricMessageInteractor;
        this.faceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.deviceUnlockedInteractor = deviceUnlockedInteractor;
        this.deviceEntryBiometricsAllowedInteractor = deviceEntryBiometricsAllowedInteractor;
        this.secureLockDeviceInteractor = secureLockDeviceInteractor;
        this.a11yInteractor = accessibilityInteractor;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.lockoutMessage = MutableStateFlow;
        BouncerMessageViewModel$special$$inlined$map$1 bouncerMessageViewModel$special$$inlined$map$1 = new BouncerMessageViewModel$special$$inlined$map$1();
        bouncerMessageViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = MutableStateFlow;
        VarHandle.storeStoreFence();
        this.isLockoutMessagePresent = bouncerMessageViewModel$special$$inlined$map$1;
        AuthenticationMethodModel authenticationMethodModel = (AuthenticationMethodModel) authenticationInteractor.getAuthenticationMethod().getValue();
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Sim.INSTANCE)) {
            messageViewModel = new MessageViewModel(simBouncerInteractor.getDefaultMessage(), null, true);
        } else {
            DeviceEntryRestrictionReason deviceEntryRestrictionReasonCurrentDeviceEntryRestrictionReason = deviceUnlockedInteractor.currentDeviceEntryRestrictionReason();
            boolean zBooleanValue = ((Boolean) deviceEntryBiometricsAllowedInteractor.isFingerprintCurrentlyAllowedOnBouncer().getValue()).booleanValue();
            BiometricModalities biometricModalities = (BiometricModalities) secureLockDeviceInteractor.getEnrolledStrongBiometricModalities().getValue();
            switch (deviceEntryRestrictionReasonCurrentDeviceEntryRestrictionReason == null ? -1 : WhenMappings.$EnumSwitchMapping$0[deviceEntryRestrictionReasonCurrentDeviceEntryRestrictionReason.ordinal()]) {
                case 1:
                    pairAuthRequiredForSecureLockDevicePrimaryAuth = BouncerMessageStrings.INSTANCE.authRequiredForSecureLockDevicePrimaryAuth(authenticationMethodModel);
                    break;
                case 2:
                    pairAuthRequiredForSecureLockDevicePrimaryAuth = BouncerMessageStrings.INSTANCE.authRequiredForSecureLockDeviceStrongBiometricAuth(biometricModalities.getHasFingerprint(), biometricModalities.getHasFace());
                    break;
                case 3:
                    pairAuthRequiredForSecureLockDevicePrimaryAuth = BouncerMessageStrings.INSTANCE.authRequiredAfterUserLockdown(authenticationMethodModel);
                    break;
                case 4:
                    pairAuthRequiredForSecureLockDevicePrimaryAuth = BouncerMessageStrings.INSTANCE.authRequiredToSignIn(authenticationMethodModel);
                    break;
                case 5:
                    pairAuthRequiredForSecureLockDevicePrimaryAuth = BouncerMessageStrings.INSTANCE.authRequiredAfterReboot(authenticationMethodModel);
                    break;
                case 6:
                    pairAuthRequiredForSecureLockDevicePrimaryAuth = BouncerMessageStrings.INSTANCE.authRequiredAfterAdminLockdown(authenticationMethodModel);
                    break;
                case 7:
                    pairAuthRequiredForSecureLockDevicePrimaryAuth = BouncerMessageStrings.INSTANCE.authRequiredForUnattendedUpdate(authenticationMethodModel);
                    break;
                case 8:
                    pairAuthRequiredForSecureLockDevicePrimaryAuth = BouncerMessageStrings.INSTANCE.authRequiredForMainlineUpdate(authenticationMethodModel);
                    break;
                case 9:
                    pairAuthRequiredForSecureLockDevicePrimaryAuth = BouncerMessageStrings.INSTANCE.authRequiredAfterPrimaryAuthTimeout(authenticationMethodModel);
                    break;
                case 10:
                    pairAuthRequiredForSecureLockDevicePrimaryAuth = BouncerMessageStrings.INSTANCE.class3AuthLockedOut(authenticationMethodModel, false);
                    break;
                case 11:
                    pairAuthRequiredForSecureLockDevicePrimaryAuth = BouncerMessageStrings.INSTANCE.faceLockedOut(authenticationMethodModel, zBooleanValue);
                    break;
                case 12:
                    pairAuthRequiredForSecureLockDevicePrimaryAuth = BouncerMessageStrings.INSTANCE.nonStrongAuthTimeout(authenticationMethodModel, zBooleanValue);
                    break;
                case 13:
                    pairAuthRequiredForSecureLockDevicePrimaryAuth = BouncerMessageStrings.INSTANCE.trustAgentDisabled(authenticationMethodModel, zBooleanValue);
                    break;
                case 14:
                    pairAuthRequiredForSecureLockDevicePrimaryAuth = BouncerMessageStrings.INSTANCE.authRequiredAfterAdaptiveAuthRequest(authenticationMethodModel, zBooleanValue);
                    break;
                default:
                    pairAuthRequiredForSecureLockDevicePrimaryAuth = BouncerMessageStrings.INSTANCE.defaultMessage(authenticationMethodModel, zBooleanValue, false, false);
                    break;
            }
            int primaryMessage = BouncerMessageStringsKt.getPrimaryMessage(pairAuthRequiredForSecureLockDevicePrimaryAuth);
            String string = primaryMessage == 0 ? "" : context.getString(primaryMessage);
            int secondaryMessage = BouncerMessageStringsKt.getSecondaryMessage(pairAuthRequiredForSecureLockDevicePrimaryAuth);
            messageViewModel = new MessageViewModel(string, secondaryMessage != 0 ? context.getString(secondaryMessage) : "", true);
        }
        this.message = StateFlowKt.MutableStateFlow(messageViewModel);
        BouncerMessageViewModel$$ExternalSyntheticLambda0 bouncerMessageViewModel$$ExternalSyntheticLambda0 = new BouncerMessageViewModel$$ExternalSyntheticLambda0();
        bouncerMessageViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.messageDuration$delegate = LazyKt__LazyJVMKt.lazy(bouncerMessageViewModel$$ExternalSyntheticLambda0);
        this.resetToDefault = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6);
    }

    /* renamed from: getMessageDuration-UwyO8pc, reason: not valid java name */
    private final long m5512getMessageDurationUwyO8pc() {
        return ((Duration) this.messageDuration$delegate.getValue()).rawValue;
    }

    public final MutableStateFlow getMessage() {
        return this.message;
    }

    public final Flow isLockoutMessagePresent() {
        return this.isLockoutMessagePresent;
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        return Unit.INSTANCE;
    }

    public final void showDefaultMessage$2() {
        this.resetToDefault.tryEmit(Unit.INSTANCE);
    }
}
