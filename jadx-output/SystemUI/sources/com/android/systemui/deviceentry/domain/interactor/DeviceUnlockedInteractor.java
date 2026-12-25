package com.android.systemui.deviceentry.domain.interactor;

import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.deviceentry.data.repository.DeviceEntryRepository;
import com.android.systemui.deviceentry.shared.model.DeviceEntryRestrictionReason;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import com.android.systemui.flags.SystemPropertiesHelper;
import com.android.systemui.keyguard.domain.interactor.BiometricUnlockInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.LockAfterDelayInteractor;
import com.android.systemui.keyguard.domain.interactor.TrustInteractor;
import com.android.systemui.keyguard.shared.model.AuthenticationFlags;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import com.android.systemui.user.data.repository.UserSwitcherRepository;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceUnlockedInteractor extends ExclusiveActivatable {
    public static final Companion Companion = new Companion();
    public static final String REBOOT_MAINLINE_UPDATE = "reboot,mainline_update";
    public static final String SYS_BOOT_REASON_PROP = "sys.boot.reason.last";
    private static final String TAG = "DeviceUnlockedInteractor";
    private final AuthenticationInteractor authenticationInteractor;
    private final DeviceEntryBiometricSettingsInteractor biometricSettingsInteractor;
    private final Flow deviceEntryRestrictionReason;
    private final Flow deviceUnlockSource;
    private final StateFlow deviceUnlockStatus;
    private final DeviceEntryFaceAuthInteractor faceAuthInteractor;
    private final StateFlow faceEnrolledAndEnabled;
    private final Flow faceOrFingerprintOrTrustEnabled;
    private final DeviceEntryFingerprintAuthInteractor fingerprintAuthInteractor;
    private final StateFlow fingerprintEnrolledAndEnabled;
    private final Flow isFullyUnlockedAndReadyToDismissInSecureLockDevice;
    private final Flow isInLockdown;
    private final Flow isSecureLockDeviceEnabled;
    private final KeyguardEnabledInteractor keyguardEnabledInteractor;
    private final KeyguardInteractor keyguardInteractor;
    private final LockAfterDelayInteractor lockAfterDelayInteractor;
    private final Channel lockNowRequests;
    private final Flow onUnlockFromBouncer;
    private final PowerInteractor powerInteractor;
    private final DeviceEntryRepository repository;
    private final SecureSettingsRepository secureSettingsRepository;
    private final SystemPropertiesHelper systemPropertiesHelper;
    private final TableLogBuffer tableLogBuffer;
    private final StateFlow trustAgentEnabled;
    private final TrustInteractor trustInteractor;
    private final Channel unlockForPowerButtonGestureRequests;
    private final UserSwitcherRepository userSwitcherRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Activator implements CoreStartable {
        private final CoroutineScope applicationScope;
        private final DeviceUnlockedInteractor interactor;

        public Activator(CoroutineScope coroutineScope, DeviceUnlockedInteractor deviceUnlockedInteractor) {
            this.applicationScope = coroutineScope;
            this.interactor = deviceUnlockedInteractor;
        }

        @Override // com.android.systemui.CoreStartable
        public final void start() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getREBOOT_MAINLINE_UPDATE$annotations() {
        }

        public static /* synthetic */ void getSYS_BOOT_REASON_PROP$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ExpectLockWithDelay implements LockEvent {
        private final String debugReason;

        public ExpectLockWithDelay(String str) {
            this.debugReason = str;
        }

        public final String component1() {
            return this.debugReason;
        }

        public final ExpectLockWithDelay copy(String str) {
            return new ExpectLockWithDelay(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ExpectLockWithDelay) && Intrinsics.areEqual(this.debugReason, ((ExpectLockWithDelay) obj).debugReason);
        }

        @Override // com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.LockEvent
        public String getDebugReason() {
            return this.debugReason;
        }

        public final int hashCode() {
            return this.debugReason.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("ExpectLockWithDelay(debugReason=", this.debugReason, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface LockEvent {
        String getDebugReason();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class LockImmediately implements LockEvent {
        private final String debugReason;

        public LockImmediately(String str) {
            this.debugReason = str;
        }

        public final String component1() {
            return this.debugReason;
        }

        public final LockImmediately copy(String str) {
            return new LockImmediately(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LockImmediately) && Intrinsics.areEqual(this.debugReason, ((LockImmediately) obj).debugReason);
        }

        @Override // com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.LockEvent
        public String getDebugReason() {
            return this.debugReason;
        }

        public final int hashCode() {
            return this.debugReason.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("LockImmediately(debugReason=", this.debugReason, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeviceEntryRestrictionReason.values().length];
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason = DeviceEntryRestrictionReason.UserLockdown;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason2 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason3 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[12] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason4 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[13] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason5 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[1] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason6 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[11] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason7 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[10] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason8 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[8] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason9 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[9] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason10 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[6] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason11 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[5] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason12 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[2] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason13 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[4] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason14 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[7] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason15 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[14] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onActivated$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DeviceUnlockedInteractor this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onActivated$2$1$3, reason: invalid class name */
            final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
                public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                public AnonymousClass3() {
                    super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return new Pair((AuthenticationMethodModel) obj, Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onActivated$2$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                /* synthetic */ Object L$0;
                Object L$1;
                boolean Z$0;
                int label;
                final /* synthetic */ DeviceUnlockedInteractor this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(DeviceUnlockedInteractor deviceUnlockedInteractor, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = deviceUnlockedInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0, continuation);
                    anonymousClass4.L$0 = obj;
                    return anonymousClass4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass4) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Pair pair = (Pair) this.L$0;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        AuthenticationMethodModel authenticationMethodModel = (AuthenticationMethodModel) pair.component1();
                        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Sim.INSTANCE)) {
                            Log.d(DeviceUnlockedInteractor.TAG, "remaining locked because SIM locked");
                            this.this$0.repository.getDeviceUnlockStatus().setValue(new DeviceUnlockStatus(false, null));
                        } else if (authenticationMethodModel.isSecure && zBooleanValue) {
                            DeviceUnlockedInteractor deviceUnlockedInteractor = this.this$0;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(authenticationMethodModel);
                            this.Z$0 = zBooleanValue;
                            this.label = 1;
                            if (DeviceUnlockedInteractor.access$handleLockAndUnlockEvents(deviceUnlockedInteractor, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            Log.d(DeviceUnlockedInteractor.TAG, "remaining unlocked because auth method is " + (authenticationMethodModel.isSecure ? "secure" : "not secure") + " or keyguard is " + (zBooleanValue ? FrameLayoutTouchPassthrough.COL_CLIP_ENABLED : "disabled"));
                            this.this$0.repository.getDeviceUnlockStatus().setValue(new DeviceUnlockStatus(true, null));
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DeviceUnlockedInteractor deviceUnlockedInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = deviceUnlockedInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                    Flow flowCombine = FlowKt.combine(this.this$0.authenticationInteractor.getAuthenticationMethod(), this.this$0.keyguardEnabledInteractor.isKeyguardEnabled(), AnonymousClass3.INSTANCE);
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(flowCombine, anonymousClass4, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C01742 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DeviceUnlockedInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01742(DeviceUnlockedInteractor deviceUnlockedInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = deviceUnlockedInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01742(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01742) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow deviceUnlockStatus = this.this$0.getDeviceUnlockStatus();
                    DeviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2 deviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2 = new DeviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2(4);
                    deviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2.$this_unsafeTransform$inlined = deviceUnlockStatus;
                    VarHandle.storeStoreFence();
                    Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(deviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2, this.this$0.tableLogBuffer, "", "isUnlocked", ((DeviceUnlockStatus) this.this$0.getDeviceUnlockStatus().getValue()).isUnlocked);
                    this.label = 1;
                    if (FlowKt.collect(flowLogDiffsForTable, this) == coroutine_suspended) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = DeviceUnlockedInteractor.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(DeviceUnlockedInteractor.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new C01742(DeviceUnlockedInteractor.this, null), 3);
        }
    }

    public DeviceUnlockedInteractor(AuthenticationInteractor authenticationInteractor, DeviceEntryRepository deviceEntryRepository, TrustInteractor trustInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, PowerInteractor powerInteractor, DeviceEntryBiometricSettingsInteractor deviceEntryBiometricSettingsInteractor, Lazy lazy, SystemPropertiesHelper systemPropertiesHelper, SecureSettingsRepository secureSettingsRepository, KeyguardInteractor keyguardInteractor, TableLogBuffer tableLogBuffer, BiometricUnlockInteractor biometricUnlockInteractor, KeyguardEnabledInteractor keyguardEnabledInteractor, LockAfterDelayInteractor lockAfterDelayInteractor, UserSwitcherRepository userSwitcherRepository) {
        this.authenticationInteractor = authenticationInteractor;
        this.repository = deviceEntryRepository;
        this.trustInteractor = trustInteractor;
        this.faceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.fingerprintAuthInteractor = deviceEntryFingerprintAuthInteractor;
        this.powerInteractor = powerInteractor;
        this.biometricSettingsInteractor = deviceEntryBiometricSettingsInteractor;
        this.systemPropertiesHelper = systemPropertiesHelper;
        this.secureSettingsRepository = secureSettingsRepository;
        this.keyguardInteractor = keyguardInteractor;
        this.tableLogBuffer = tableLogBuffer;
        this.keyguardEnabledInteractor = keyguardEnabledInteractor;
        this.lockAfterDelayInteractor = lockAfterDelayInteractor;
        this.userSwitcherRepository = userSwitcherRepository;
        StateFlow stateFlowIsFaceAuthEnrolledAndEnabled = deviceEntryBiometricSettingsInteractor.isFaceAuthEnrolledAndEnabled();
        this.faceEnrolledAndEnabled = stateFlowIsFaceAuthEnrolledAndEnabled;
        StateFlow stateFlowIsFingerprintAuthEnrolledAndEnabled = deviceEntryBiometricSettingsInteractor.isFingerprintAuthEnrolledAndEnabled();
        this.fingerprintEnrolledAndEnabled = stateFlowIsFingerprintAuthEnrolledAndEnabled;
        StateFlow stateFlowIsEnrolledAndEnabled = trustInteractor.isEnrolledAndEnabled();
        this.trustAgentEnabled = stateFlowIsEnrolledAndEnabled;
        Flow flowCombine = FlowKt.combine(stateFlowIsFaceAuthEnrolledAndEnabled, stateFlowIsFingerprintAuthEnrolledAndEnabled, stateFlowIsEnrolledAndEnabled, DeviceUnlockedInteractor$faceOrFingerprintOrTrustEnabled$3.INSTANCE);
        this.faceOrFingerprintOrTrustEnabled = flowCombine;
        Flow flowTransformLatest = FlowKt.transformLatest(flowCombine, new DeviceUnlockedInteractor$special$$inlined$flatMapLatest$1(this, null));
        this.deviceEntryRestrictionReason = flowTransformLatest;
        DeviceUnlockedInteractor$special$$inlined$map$1 deviceUnlockedInteractor$special$$inlined$map$1 = new DeviceUnlockedInteractor$special$$inlined$map$1();
        deviceUnlockedInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransformLatest;
        deviceUnlockedInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isInLockdown = deviceUnlockedInteractor$special$$inlined$map$1;
        StateFlow stateFlowIsSecureLockDeviceEnabled = ((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled();
        this.isSecureLockDeviceEnabled = stateFlowIsSecureLockDeviceEnabled;
        this.isFullyUnlockedAndReadyToDismissInSecureLockDevice = ((SecureLockDeviceInteractor) lazy.get()).isFullyUnlockedAndReadyToDismiss();
        Flow onAuthenticationResult = authenticationInteractor.getOnAuthenticationResult();
        DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$1 = new DeviceUnlockedInteractor$special$$inlined$filter$1(0);
        deviceUnlockedInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = onAuthenticationResult;
        VarHandle.storeStoreFence();
        this.onUnlockFromBouncer = deviceUnlockedInteractor$special$$inlined$filter$1;
        this.deviceUnlockSource = FlowKt.transformLatest(stateFlowIsSecureLockDeviceEnabled, new DeviceUnlockedInteractor$special$$inlined$flatMapLatest$2(null, this, biometricUnlockInteractor));
        this.deviceUnlockStatus = FlowKt.asStateFlow(deviceEntryRepository.getDeviceUnlockStatus());
        this.lockNowRequests = ChannelKt.Channel$default(-1, 6, null);
        this.unlockForPowerButtonGestureRequests = ChannelKt.Channel$default(0, 7, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$handleLockAndUnlockEvents(com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockAndUnlockEvents$1
            if (r0 == 0) goto L16
            r0 = r7
            com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockAndUnlockEvents$1 r0 = (com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockAndUnlockEvents$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockAndUnlockEvents$1 r0 = new com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockAndUnlockEvents$1
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            java.lang.String r4 = "stopped watching for lock and unlock events"
            r5 = 1
            if (r2 == 0) goto L38
            if (r2 != r5) goto L32
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L30
            goto L51
        L30:
            r6 = move-exception
            goto L5b
        L32:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.String r7 = com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.TAG     // Catch: java.lang.Throwable -> L30
            java.lang.String r2 = "started watching for lock and unlock events"
            android.util.Log.d(r7, r2)     // Catch: java.lang.Throwable -> L30
            com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockAndUnlockEvents$2 r7 = new com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockAndUnlockEvents$2     // Catch: java.lang.Throwable -> L30
            r7.<init>(r6, r3)     // Catch: java.lang.Throwable -> L30
            r0.label = r5     // Catch: java.lang.Throwable -> L30
            java.lang.Object r7 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r7, r0)     // Catch: java.lang.Throwable -> L30
            if (r7 != r1) goto L51
            return r1
        L51:
            kotlinx.coroutines.Job r7 = (kotlinx.coroutines.Job) r7     // Catch: java.lang.Throwable -> L30
            java.lang.String r6 = com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.TAG
            android.util.Log.d(r6, r4)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L5b:
            java.lang.String r7 = com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.TAG
            android.util.Log.d(r7, r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.access$handleLockAndUnlockEvents(com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Object access$handleLockEvents(DeviceUnlockedInteractor deviceUnlockedInteractor, Continuation continuation) {
        Flow flowFlatMapLatestConflated = LatestConflatedKt.flatMapLatestConflated(deviceUnlockedInteractor.trustInteractor.isTrusted(), new DeviceUnlockedInteractor$handleLockEvents$2(deviceUnlockedInteractor, null));
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(deviceUnlockedInteractor.isInLockdown);
        DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$1 = new DeviceUnlockedInteractor$special$$inlined$filter$1(4);
        deviceUnlockedInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        DeviceUnlockedInteractor$handleLockEvents$$inlined$map$1 deviceUnlockedInteractor$handleLockEvents$$inlined$map$1 = new DeviceUnlockedInteractor$handleLockEvents$$inlined$map$1(0);
        deviceUnlockedInteractor$handleLockEvents$$inlined$map$1.$this_unsafeTransform$inlined = deviceUnlockedInteractor$special$$inlined$filter$1;
        VarHandle.storeStoreFence();
        Flow flowReceiveAsFlow = FlowKt.receiveAsFlow(deviceUnlockedInteractor.lockNowRequests);
        DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$12 = new DeviceUnlockedInteractor$special$$inlined$filter$1(5);
        deviceUnlockedInteractor$special$$inlined$filter$12.$this_unsafeTransform$inlined = flowReceiveAsFlow;
        VarHandle.storeStoreFence();
        Object objCollectLatest = FlowKt.collectLatest(FlowKt.merge(flowFlatMapLatestConflated, deviceUnlockedInteractor$handleLockEvents$$inlined$map$1, deviceUnlockedInteractor$special$$inlined$filter$12), new DeviceUnlockedInteractor$handleLockEvents$6(2, deviceUnlockedInteractor, DeviceUnlockedInteractor.class, "onLockEvent", "onLockEvent(Lcom/android/systemui/deviceentry/domain/interactor/DeviceUnlockedInteractor$LockEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final Object access$handleUnlockEvents(DeviceUnlockedInteractor deviceUnlockedInteractor, Continuation continuation) {
        Flow flow = deviceUnlockedInteractor.deviceUnlockSource;
        DeviceUnlockedInteractor$handleUnlockEvents$2 deviceUnlockedInteractor$handleUnlockEvents$2 = new DeviceUnlockedInteractor$handleUnlockEvents$2();
        deviceUnlockedInteractor$handleUnlockEvents$2.this$0 = deviceUnlockedInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(deviceUnlockedInteractor$handleUnlockEvents$2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$onLockEvent(com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor r8, com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.LockEvent r9, kotlin.coroutines.Continuation r10) {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onLockEvent$1
            if (r0 == 0) goto L16
            r0 = r10
            com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onLockEvent$1 r0 = (com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onLockEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onLockEvent$1 r0 = new com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onLockEvent$1
            r0.<init>(r8, r10)
        L1b:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 0
            r5 = 1
            java.lang.String r6 = "\""
            if (r2 == 0) goto L3e
            if (r2 != r5) goto L38
            java.lang.Object r9 = r0.L$1
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r0 = r0.L$0
            com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$LockEvent r0 = (com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.LockEvent) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L88
        L38:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r3
        L3e:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.String r10 = r9.getDebugReason()
            boolean r2 = r9 instanceof com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.LockImmediately
            if (r2 == 0) goto L6e
            java.lang.String r9 = com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.TAG
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "locking without delay due to \""
            r0.<init>(r1)
            r0.append(r10)
            r0.append(r6)
            java.lang.String r10 = r0.toString()
            android.util.Log.i(r9, r10)
            com.android.systemui.deviceentry.data.repository.DeviceEntryRepository r8 = r8.repository
            kotlinx.coroutines.flow.MutableStateFlow r8 = r8.getDeviceUnlockStatus()
            com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus r9 = new com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus
            r9.<init>(r4, r3)
            r8.setValue(r9)
            goto Ld0
        L6e:
            boolean r2 = r9 instanceof com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.ExpectLockWithDelay
            if (r2 == 0) goto Ld3
            com.android.systemui.keyguard.domain.interactor.LockAfterDelayInteractor r2 = r8.lockAfterDelayInteractor
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r9
            r0.L$1 = r10
            r0.label = r5
            java.lang.Object r9 = r2.delayLockIsImmediate(r0)
            if (r9 != r1) goto L85
            return r1
        L85:
            r7 = r10
            r10 = r9
            r9 = r7
        L88:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lb5
            java.lang.String r10 = com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.TAG
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "lock timeout is 0, so locking immediately due to \""
            r0.<init>(r1)
            r0.append(r9)
            r0.append(r6)
            java.lang.String r9 = r0.toString()
            android.util.Log.i(r10, r9)
            com.android.systemui.deviceentry.data.repository.DeviceEntryRepository r8 = r8.repository
            kotlinx.coroutines.flow.MutableStateFlow r8 = r8.getDeviceUnlockStatus()
            com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus r9 = new com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus
            r9.<init>(r4, r3)
            r8.setValue(r9)
            goto Ld0
        Lb5:
            java.lang.String r8 = com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.TAG
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "waiting for lock timeout due to \""
            r10.<init>(r0)
            r10.append(r9)
            r10.append(r6)
            java.lang.String r9 = r10.toString()
            int r8 = android.util.Log.i(r8, r9)
            kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
        Ld0:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        Ld3:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.access$onLockEvent(com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor, com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$LockEvent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean getCurrentFaceOrFingerprintOrTrustEnabled() {
        return ((Boolean) this.faceEnrolledAndEnabled.getValue()).booleanValue() || ((Boolean) this.fingerprintEnrolledAndEnabled.getValue()).booleanValue() || ((Boolean) this.trustAgentEnabled.getValue()).booleanValue();
    }

    public final DeviceEntryRestrictionReason currentDeviceEntryRestrictionReason() {
        AuthenticationFlags authenticationFlags = (AuthenticationFlags) this.biometricSettingsInteractor.getAuthenticationFlags().getValue();
        if (getCurrentFaceOrFingerprintOrTrustEnabled()) {
            return getDeviceEntryRestrictionReason(authenticationFlags, ((Boolean) this.faceAuthInteractor.isLockedOut().getValue()).booleanValue(), ((Boolean) this.fingerprintAuthInteractor.isLockedOut().getValue()).booleanValue(), ((Boolean) this.trustAgentEnabled.getValue()).booleanValue(), ((Boolean) this.trustInteractor.isTrustAgentCurrentlyAllowed().getValue()).booleanValue());
        }
        if (authenticationFlags.isInUserLockdown) {
            return DeviceEntryRestrictionReason.UserLockdown;
        }
        if (authenticationFlags.isPrimaryAuthRequiredAfterDpmLockdown) {
            return DeviceEntryRestrictionReason.PolicyLockdown;
        }
        return null;
    }

    public final DeviceEntryRestrictionReason getDeviceEntryRestrictionReason(AuthenticationFlags authenticationFlags, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = authenticationFlags.isPrimaryAuthRequiredForSecureLockDevice;
        boolean z6 = authenticationFlags.isPrimaryAuthRequiredAfterReboot;
        if (z5) {
            return DeviceEntryRestrictionReason.SecureLockDevicePrimaryAuth;
        }
        if (authenticationFlags.isStrongBiometricAuthRequiredForSecureLockDevice) {
            return DeviceEntryRestrictionReason.SecureLockDeviceStrongBiometricOnlyAuth;
        }
        if (z6 && Intrinsics.areEqual(this.systemPropertiesHelper.get(SYS_BOOT_REASON_PROP), REBOOT_MAINLINE_UPDATE)) {
            return DeviceEntryRestrictionReason.DeviceNotUnlockedSinceMainlineUpdate;
        }
        if (z6) {
            return DeviceEntryRestrictionReason.DeviceNotUnlockedSinceReboot;
        }
        if (authenticationFlags.isPrimaryAuthRequiredAfterDpmLockdown) {
            return DeviceEntryRestrictionReason.PolicyLockdown;
        }
        if (authenticationFlags.isInUserLockdown) {
            return DeviceEntryRestrictionReason.UserLockdown;
        }
        if (authenticationFlags.isPrimaryAuthRequiredForUnattendedUpdate) {
            return DeviceEntryRestrictionReason.UnattendedUpdate;
        }
        if (authenticationFlags.isPrimaryAuthRequiredAfterTimeout) {
            return DeviceEntryRestrictionReason.SecurityTimeout;
        }
        if (z2) {
            return DeviceEntryRestrictionReason.StrongBiometricsLockedOut;
        }
        if (z && this.faceAuthInteractor.isFaceAuthStrong()) {
            return DeviceEntryRestrictionReason.StrongBiometricsLockedOut;
        }
        if (z) {
            return DeviceEntryRestrictionReason.NonStrongFaceLockedOut;
        }
        if (authenticationFlags.isSomeAuthRequiredAfterAdaptiveAuthRequest) {
            return DeviceEntryRestrictionReason.AdaptiveAuthRequest;
        }
        if (z3 && !z4 && (authenticationFlags.getSomeAuthRequiredAfterTrustAgentExpired() || authenticationFlags.getSomeAuthRequiredAfterUserRequest())) {
            return DeviceEntryRestrictionReason.TrustAgentDisabled;
        }
        if (authenticationFlags.getStrongerAuthRequiredAfterNonStrongBiometricsTimeout()) {
            return DeviceEntryRestrictionReason.NonStrongBiometricsSecurityTimeout;
        }
        return null;
    }

    public final StateFlow getDeviceUnlockStatus() {
        return this.deviceUnlockStatus;
    }

    public final Flow isInLockdown() {
        return this.isInLockdown;
    }

    public final Flow isSecureLockDeviceEnabled() {
        return this.isSecureLockDeviceEnabled;
    }

    public final boolean isUnlocked() {
        return ((DeviceUnlockStatus) this.deviceUnlockStatus.getValue()).isUnlocked;
    }

    public final void lockNow(String str) {
        this.lockNowRequests.mo11133trySendJP2dKIU(str);
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void unlockNowForPowerButtonGesture(String str) {
        this.unlockForPowerButtonGestureRequests.mo11133trySendJP2dKIU(str);
    }

    public final Flow getDeviceEntryRestrictionReason() {
        return this.deviceEntryRestrictionReason;
    }
}
