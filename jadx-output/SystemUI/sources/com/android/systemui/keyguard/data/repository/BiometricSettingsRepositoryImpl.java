package com.android.systemui.keyguard.data.repository;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.IntentFilter;
import android.hardware.biometrics.BiometricManager;
import android.os.Looper;
import android.os.UserHandle;
import android.util.Log;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.data.repository.FacePropertyRepository;
import com.android.systemui.biometrics.data.repository.FingerprintPropertyRepository;
import com.android.systemui.biometrics.shared.model.FaceSensorInfo;
import com.android.systemui.biometrics.shared.model.SensorStrength;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.shared.model.DevicePosture;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.user.data.repository.UserRepository;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BiometricSettingsRepositoryImpl implements BiometricSettingsRepository, Dumpable {
    private final Flow areBiometricsEnabledForDeviceEntryFromUserSetting;
    private final StateFlow authenticationFlags;
    private final Flow devicePolicyChangedForAllUsers;
    private final FacePropertyRepository facePropertyRepository;
    private final Flow isCurrentUserInLockdown;
    private final StateFlow isFaceAuthCurrentlyAllowed;
    private final StateFlow isFaceAuthEnrolledAndEnabled;
    private final StateFlow isFaceAuthSupportedInCurrentPosture;
    private final Flow isFaceAuthenticationEnabled;
    private final StateFlow isFaceBiometricsAllowed;
    private final StateFlow isFaceClass3;
    private final Flow isFaceEnabledByDevicePolicy;
    private final Flow isFaceEnabledForCurrentUser;
    private final Flow isFaceEnrolled;
    private final StateFlow isFingerprintAuthCurrentlyAllowed;
    private final Flow isFingerprintBiometricAllowed;
    private final Flow isFingerprintEnabledByDevicePolicy;
    private final Flow isFingerprintEnabledForCurrentUser;
    private final Flow isFingerprintEnrolled;
    private final StateFlow isFingerprintEnrolledAndEnabled;
    private final StateFlow isNonStrongBiometricAllowed;
    private final StateFlow isStrongBiometricAllowed;
    private final Flow requiresPrimaryAuthForSecureLockDevice;
    private final Flow requiresStrongBiometricAuthForSecureLockDevice;
    private final Flow selectedUserId;
    private final StrongAuthTracker strongAuthTracker;
    private final UserRepository userRepository;
    private final Map<Integer, Boolean> biometricsEnabledForUser = new LinkedHashMap();
    private final Map<Integer, Boolean> fingerprintEnabledForUser = new LinkedHashMap();
    private final Map<Integer, Boolean> faceEnabledForUser = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Log.d("BiometricsRepositoryImpl", "isFaceAuthSupportedInCurrentPosture value changed to: " + z);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceAuthCurrentlyAllowed$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(4, (Continuation) obj4);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            anonymousClass1.Z$2 = zBooleanValue3;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2 && z3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceAuthEnrolledAndEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C13811 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            C13811 c13811 = new C13811(4, (Continuation) obj4);
            c13811.Z$0 = zBooleanValue;
            c13811.Z$1 = zBooleanValue2;
            c13811.Z$2 = zBooleanValue3;
            return c13811.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2 && !z3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFingerprintAuthCurrentlyAllowed$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C13821 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            C13821 c13821 = new C13821(3, (Continuation) obj3);
            c13821.Z$0 = zBooleanValue;
            c13821.Z$1 = zBooleanValue2;
            return c13821.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFingerprintEnrolledAndEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C13831 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            C13831 c13831 = new C13831(4, (Continuation) obj4);
            c13831.Z$0 = zBooleanValue;
            c13831.Z$1 = zBooleanValue2;
            c13831.Z$2 = zBooleanValue3;
            return c13831.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2 && z3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public BiometricSettingsRepositoryImpl(Context context, LockPatternUtils lockPatternUtils, BroadcastDispatcher broadcastDispatcher, AuthController authController, UserRepository userRepository, DevicePolicyManager devicePolicyManager, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Looper looper, BiometricManager biometricManager, DevicePostureRepository devicePostureRepository, FacePropertyRepository facePropertyRepository, FingerprintPropertyRepository fingerprintPropertyRepository, MobileConnectionsRepository mobileConnectionsRepository, DumpManager dumpManager) {
        Flow flowFlowOf;
        this.userRepository = userRepository;
        this.facePropertyRepository = facePropertyRepository;
        StrongAuthTracker strongAuthTracker = new StrongAuthTracker(userRepository, context, looper, coroutineScope);
        this.strongAuthTracker = strongAuthTracker;
        this.authenticationFlags = strongAuthTracker.getCurrentUserAuthFlags();
        StateFlow authenticationFlags = getAuthenticationFlags();
        BiometricSettingsRepositoryImpl$special$$inlined$map$1 biometricSettingsRepositoryImpl$special$$inlined$map$1 = new BiometricSettingsRepositoryImpl$special$$inlined$map$1(0);
        biometricSettingsRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = authenticationFlags;
        VarHandle.storeStoreFence();
        this.isCurrentUserInLockdown = biometricSettingsRepositoryImpl$special$$inlined$map$1;
        StateFlow authenticationFlags2 = getAuthenticationFlags();
        BiometricSettingsRepositoryImpl$special$$inlined$map$1 biometricSettingsRepositoryImpl$special$$inlined$map$12 = new BiometricSettingsRepositoryImpl$special$$inlined$map$1(1);
        biometricSettingsRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = authenticationFlags2;
        VarHandle.storeStoreFence();
        this.requiresPrimaryAuthForSecureLockDevice = biometricSettingsRepositoryImpl$special$$inlined$map$12;
        StateFlow authenticationFlags3 = getAuthenticationFlags();
        BiometricSettingsRepositoryImpl$special$$inlined$map$1 biometricSettingsRepositoryImpl$special$$inlined$map$13 = new BiometricSettingsRepositoryImpl$special$$inlined$map$1(2);
        biometricSettingsRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = authenticationFlags3;
        VarHandle.storeStoreFence();
        this.requiresStrongBiometricAuthForSecureLockDevice = biometricSettingsRepositoryImpl$special$$inlined$map$13;
        Log.d("BiometricsRepositoryImpl", "Registering StrongAuthTracker");
        lockPatternUtils.registerStrongAuthTracker(strongAuthTracker);
        dumpManager.registerDumpable(this);
        DevicePosture posture = DevicePosture.Companion.toPosture(context.getResources().getInteger(R.integer.config_face_auth_supported_posture));
        DevicePosture devicePosture = DevicePosture.UNKNOWN;
        if (posture == devicePosture) {
            flowFlowOf = FlowKt.flowOf(Boolean.TRUE);
        } else {
            Flow flowMo5957getCurrentDevicePosture = devicePostureRepository.mo5957getCurrentDevicePosture();
            BiometricSettingsRepositoryImpl$special$$inlined$map$4 biometricSettingsRepositoryImpl$special$$inlined$map$4 = new BiometricSettingsRepositoryImpl$special$$inlined$map$4();
            biometricSettingsRepositoryImpl$special$$inlined$map$4.$this_unsafeTransform$inlined = flowMo5957getCurrentDevicePosture;
            biometricSettingsRepositoryImpl$special$$inlined$map$4.$configFaceAuthSupportedPosture$inlined = posture;
            VarHandle.storeStoreFence();
            flowFlowOf = biometricSettingsRepositoryImpl$special$$inlined$map$4;
        }
        Flow flowOnEach = FlowKt.onEach(flowFlowOf, new AnonymousClass2(2, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.isFaceAuthSupportedInCurrentPosture = FlowKt.stateIn(flowOnEach, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(posture == devicePosture || devicePostureRepository.getCurrentDevicePosture() == posture));
        Flow flowSelectedUserInfo = userRepository.selectedUserInfo();
        BiometricSettingsRepositoryImpl$special$$inlined$map$1 biometricSettingsRepositoryImpl$special$$inlined$map$14 = new BiometricSettingsRepositoryImpl$special$$inlined$map$1(4);
        biometricSettingsRepositoryImpl$special$$inlined$map$14.$this_unsafeTransform$inlined = flowSelectedUserInfo;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(biometricSettingsRepositoryImpl$special$$inlined$map$14);
        this.selectedUserId = flowDistinctUntilChanged;
        Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED"), UserHandle.ALL, 0, (String) null, 12);
        this.devicePolicyChangedForAllUsers = flowBroadcastFlow$default;
        Flow flowTransformLatest = FlowKt.transformLatest(flowDistinctUntilChanged, new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$1(null, authController));
        this.isFingerprintEnrolled = flowTransformLatest;
        Flow flowTransformLatest2 = FlowKt.transformLatest(flowDistinctUntilChanged, new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$2(null, authController));
        this.isFaceEnrolled = flowTransformLatest2;
        Flow flowTransformLatest3 = FlowKt.transformLatest(userRepository.selectedUserInfo(), new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$3(this, null));
        this.isFingerprintEnabledForCurrentUser = flowTransformLatest3;
        Flow flowTransformLatest4 = FlowKt.transformLatest(userRepository.selectedUserInfo(), new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$4(this, null));
        this.isFaceEnabledForCurrentUser = flowTransformLatest4;
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowKt.onStart(FlowKt.combine(flowDistinctUntilChanged, flowBroadcastFlow$default, new BiometricSettingsRepositoryImpl$isFaceEnabledByDevicePolicy$1(devicePolicyManager, null)), new BiometricSettingsRepositoryImpl$isFaceEnabledByDevicePolicy$2(devicePolicyManager, this, null)), coroutineDispatcher));
        this.isFaceEnabledByDevicePolicy = flowDistinctUntilChanged2;
        Flow flowCombine = FlowKt.combine(flowTransformLatest4, flowDistinctUntilChanged2, new BiometricSettingsRepositoryImpl$isFaceAuthenticationEnabled$1(3, null));
        this.isFaceAuthenticationEnabled = flowCombine;
        Flow flowOnEach2 = FlowKt.onEach(FlowKt.callbackFlow(new BiometricSettingsRepositoryImpl$areBiometricsEnabledForDeviceEntryFromUserSetting$1(biometricManager, null)), new BiometricSettingsRepositoryImpl$areBiometricsEnabledForDeviceEntryFromUserSetting$2(this, null));
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.FALSE;
        this.areBiometricsEnabledForDeviceEntryFromUserSetting = FlowKt.stateIn(flowOnEach2, coroutineScope, eagerly, new Triple(0, bool, 0));
        StateFlow stateFlowStateIn = FlowKt.stateIn(strongAuthTracker.isStrongBiometricAllowed(), coroutineScope, companion.getEagerly(), Boolean.valueOf(strongAuthTracker.isBiometricAllowedForUser(true, userRepository.getSelectedUserInfo().id)));
        this.isStrongBiometricAllowed = stateFlowStateIn;
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(strongAuthTracker.isNonStrongBiometricAllowed(), coroutineScope, companion.getEagerly(), Boolean.valueOf(strongAuthTracker.isBiometricAllowedForUser(false, userRepository.getSelectedUserInfo().id)));
        this.isNonStrongBiometricAllowed = stateFlowStateIn2;
        Flow flowTransformLatest5 = FlowKt.transformLatest(fingerprintPropertyRepository.getStrength(), new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$5(this, null));
        this.isFingerprintBiometricAllowed = flowTransformLatest5;
        Flow flowTransformLatest6 = FlowKt.transformLatest(facePropertyRepository.getSensorInfo(), new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$6(this, null));
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        FaceSensorInfo faceSensorInfo = (FaceSensorInfo) facePropertyRepository.getSensorInfo().getValue();
        StateFlow stateFlowStateIn3 = FlowKt.stateIn(flowTransformLatest6, coroutineScope, sharingStartedWhileSubscribed$default, Boolean.valueOf((faceSensorInfo != null ? faceSensorInfo.getStrength() : null) == SensorStrength.STRONG ? ((Boolean) stateFlowStateIn.getValue()).booleanValue() : ((Boolean) stateFlowStateIn2.getValue()).booleanValue()));
        this.isFaceBiometricsAllowed = stateFlowStateIn3;
        Flow flowTransformLatest7 = FlowKt.transformLatest(flowDistinctUntilChanged, new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$7(null, this, coroutineDispatcher, devicePolicyManager));
        this.isFingerprintEnabledByDevicePolicy = flowTransformLatest7;
        this.isFingerprintEnrolledAndEnabled = FlowKt.stateIn(FlowKt.combine(flowTransformLatest, flowTransformLatest3, flowTransformLatest7, new C13831(4, null)), coroutineScope, companion.getEagerly(), bool);
        this.isFingerprintAuthCurrentlyAllowed = FlowKt.stateIn(FlowKt.combine(isFingerprintEnrolledAndEnabled(), flowTransformLatest5, new C13821(3, null)), coroutineScope, companion.getEagerly(), bool);
        this.isFaceAuthEnrolledAndEnabled = FlowKt.stateIn(FlowKt.combine(flowCombine, flowTransformLatest2, mobileConnectionsRepository.isAnySimSecure(), new C13811(4, null)), coroutineScope, companion.getEagerly(), bool);
        this.isFaceAuthCurrentlyAllowed = FlowKt.stateIn(FlowKt.combine(isFaceAuthEnrolledAndEnabled(), stateFlowStateIn3, isFaceAuthSupportedInCurrentPosture(), new AnonymousClass1(4, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(((Boolean) isFaceAuthEnrolledAndEnabled().getValue()).booleanValue() && ((Boolean) stateFlowStateIn3.getValue()).booleanValue() && ((Boolean) isFaceAuthSupportedInCurrentPosture().getValue()).booleanValue()));
        StateFlow sensorInfo = facePropertyRepository.getSensorInfo();
        BiometricSettingsRepositoryImpl$special$$inlined$map$1 biometricSettingsRepositoryImpl$special$$inlined$map$15 = new BiometricSettingsRepositoryImpl$special$$inlined$map$1(3);
        biometricSettingsRepositoryImpl$special$$inlined$map$15.$this_unsafeTransform$inlined = sensorInfo;
        VarHandle.storeStoreFence();
        this.isFaceClass3 = FlowKt.stateIn(biometricSettingsRepositoryImpl$special$$inlined$map$15, coroutineScope, companion.getEagerly(), bool);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("isFingerprintEnrolledAndEnabled=" + isFingerprintEnrolledAndEnabled().getValue());
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("isFingerprintAuthCurrentlyAllowed=", isFingerprintAuthCurrentlyAllowed().getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("isNonStrongBiometricAllowed=", this.isNonStrongBiometricAllowed.getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("isStrongBiometricAllowed=", this.isStrongBiometricAllowed.getValue(), printWriter);
    }

    @Override // com.android.systemui.keyguard.data.repository.BiometricSettingsRepository
    public StateFlow getAuthenticationFlags() {
        return this.authenticationFlags;
    }

    public final FacePropertyRepository getFacePropertyRepository() {
        return this.facePropertyRepository;
    }

    @Override // com.android.systemui.keyguard.data.repository.BiometricSettingsRepository
    public Flow getRequiresPrimaryAuthForSecureLockDevice() {
        return this.requiresPrimaryAuthForSecureLockDevice;
    }

    @Override // com.android.systemui.keyguard.data.repository.BiometricSettingsRepository
    public Flow getRequiresStrongBiometricAuthForSecureLockDevice() {
        return this.requiresStrongBiometricAuthForSecureLockDevice;
    }

    @Override // com.android.systemui.keyguard.data.repository.BiometricSettingsRepository
    public Flow isCurrentUserInLockdown() {
        return this.isCurrentUserInLockdown;
    }

    @Override // com.android.systemui.keyguard.data.repository.BiometricSettingsRepository
    public StateFlow isFaceAuthCurrentlyAllowed() {
        return this.isFaceAuthCurrentlyAllowed;
    }

    @Override // com.android.systemui.keyguard.data.repository.BiometricSettingsRepository
    public StateFlow isFaceAuthEnrolledAndEnabled() {
        return this.isFaceAuthEnrolledAndEnabled;
    }

    @Override // com.android.systemui.keyguard.data.repository.BiometricSettingsRepository
    public StateFlow isFaceAuthSupportedInCurrentPosture() {
        return this.isFaceAuthSupportedInCurrentPosture;
    }

    @Override // com.android.systemui.keyguard.data.repository.BiometricSettingsRepository
    public StateFlow isFaceClass3() {
        return this.isFaceClass3;
    }

    @Override // com.android.systemui.keyguard.data.repository.BiometricSettingsRepository
    public StateFlow isFingerprintAuthCurrentlyAllowed() {
        return this.isFingerprintAuthCurrentlyAllowed;
    }

    @Override // com.android.systemui.keyguard.data.repository.BiometricSettingsRepository
    public StateFlow isFingerprintEnrolledAndEnabled() {
        return this.isFingerprintEnrolledAndEnabled;
    }
}
