package com.android.systemui.deviceentry.domain.interactor;

import android.app.trust.TrustManager;
import android.content.Context;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.biometrics.data.repository.CameraInfo;
import com.android.systemui.biometrics.data.repository.FacePropertyRepository;
import com.android.systemui.biometrics.shared.model.FaceSensorInfo;
import com.android.systemui.biometrics.shared.model.SensorStrength;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.camera.domain.interactor.CameraSensorPrivacyInteractor;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfig;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.log.FaceAuthenticationLogger;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SystemUIDeviceEntryFaceAuthInteractor implements DeviceEntryFaceAuthInteractor {
    public static final Companion Companion = new Companion();
    public static final String TAG = "DeviceEntryFaceAuthInteractor";
    private final MutableStateFlow _pendingFaceAuthConfirmationInSecureLockDevice;
    private final MutableStateFlow _pendingRetryBiometricAuthInSecureLockDevice;
    private final AlternateBouncerInteractor alternateBouncerInteractor;
    private final CoroutineScope applicationScope;
    private final Lazy authenticationStatus$delegate;
    private final BiometricSettingsRepository biometricSettingsRepository;
    private final Context context;
    private final Lazy detectionStatus$delegate;
    private final DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor;
    private final FaceAuthenticationLogger faceAuthenticationLogger;
    private final MutableStateFlow faceAuthenticationStatusOverride;
    private final FacePropertyRepository facePropertyRepository;
    private final Lazy faceSuccess$delegate;
    private final FaceWakeUpTriggersConfig faceWakeUpTriggersConfig;
    private final Lazy isAuthenticated$delegate;
    private final Lazy isBouncerShowingSoon$delegate;
    private final Lazy isBouncerVisible$delegate;
    private final Lazy isBypassEnabled$delegate;
    private final StateFlow isCameraPrivacyInterfering;
    private final Lazy isLockedOut$delegate;
    private final KeyguardUpdateMonitorCallback keyguardCallback;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final List<FaceAuthenticationListener> listeners = new ArrayList();
    private final CoroutineDispatcher mainDispatcher;
    private final MobileConnectionsRepository mobileConnectionsRepository;
    private final PowerInteractor powerInteractor;
    private final dagger.Lazy primaryBouncerInteractor;
    private final dagger.Lazy repositoryLazy;
    private final dagger.Lazy sceneInteractor;
    private final SelectedUserInteractor selectedUserInteractor;
    private final TrustManager trustManager;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$hydrateTableLogBuffer$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = SystemUIDeviceEntryFaceAuthInteractor.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = SystemUIDeviceEntryFaceAuthInteractor.this;
                SystemUIDeviceEntryFaceAuthInteractor$hydrateTableLogBuffer$2$listener$1 systemUIDeviceEntryFaceAuthInteractor$hydrateTableLogBuffer$2$listener$1 = new SystemUIDeviceEntryFaceAuthInteractor$hydrateTableLogBuffer$2$listener$1();
                systemUIDeviceEntryFaceAuthInteractor$hydrateTableLogBuffer$2$listener$1.$$this$conflatedCallbackFlow = producerScope;
                systemUIDeviceEntryFaceAuthInteractor$hydrateTableLogBuffer$2$listener$1.this$0 = systemUIDeviceEntryFaceAuthInteractor;
                VarHandle.storeStoreFence();
                systemUIDeviceEntryFaceAuthInteractor.registerListener(systemUIDeviceEntryFaceAuthInteractor$hydrateTableLogBuffer$2$listener$1);
                SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor2 = SystemUIDeviceEntryFaceAuthInteractor.this;
                SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda2 systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda2 = new SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda2(i2);
                systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda2.f$0 = systemUIDeviceEntryFaceAuthInteractor2;
                systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda2.f$1 = systemUIDeviceEntryFaceAuthInteractor$hydrateTableLogBuffer$2$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(systemUIDeviceEntryFaceAuthInteractor$hydrateTableLogBuffer$2$listener$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda2, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$10, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass10 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass10 INSTANCE = new AnonymousClass10();

        public AnonymousClass10() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new Pair(Boxing.boxBoolean(((Boolean) obj).booleanValue()), Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$15, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass15 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass15 INSTANCE = new AnonymousClass15();

        public AnonymousClass15() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new Pair(Boxing.boxBoolean(((Boolean) obj).booleanValue()), (SelectedUserModel) obj2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$16, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass16 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        Object L$1;
        boolean Z$0;
        int label;

        public AnonymousClass16(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass16 anonymousClass16 = SystemUIDeviceEntryFaceAuthInteractor.this.new AnonymousClass16(continuation);
            anonymousClass16.L$0 = obj;
            return anonymousClass16;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass16) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                SelectedUserModel selectedUserModel = (SelectedUserModel) pair.component2();
                SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = SystemUIDeviceEntryFaceAuthInteractor.this;
                if (zBooleanValue) {
                    systemUIDeviceEntryFaceAuthInteractor.faceAuthenticationLogger.faceLockedOut("Fingerprint locked out");
                    if (SystemUIDeviceEntryFaceAuthInteractor.this.isFaceAuthEnabledAndEnrolled()) {
                        SystemUIDeviceEntryFaceAuthInteractor.this.getRepository().setLockedOut(true);
                    }
                } else {
                    int i2 = selectedUserModel.getUserInfo().id;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(selectedUserModel);
                    this.Z$0 = zBooleanValue;
                    this.label = 1;
                    if (SystemUIDeviceEntryFaceAuthInteractor.access$resetLockedOutState(systemUIDeviceEntryFaceAuthInteractor, i2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$21, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass21 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass21 INSTANCE = new AnonymousClass21();

        public AnonymousClass21() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new Pair(Boxing.boxInt(((Number) obj).intValue()), Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$22, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass22 extends SuspendLambda implements Function2 {
        int I$0;
        /* synthetic */ Object L$0;
        boolean Z$0;
        int label;

        public AnonymousClass22(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass22 anonymousClass22 = SystemUIDeviceEntryFaceAuthInteractor.this.new AnonymousClass22(continuation);
            anonymousClass22.L$0 = obj;
            return anonymousClass22;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass22) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
        
            if (kotlinx.coroutines.YieldKt.yield(r7) == r1) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                kotlin.Pair r0 = (kotlin.Pair) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r7.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L25
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r8)
                goto L70
            L16:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L1d:
                boolean r2 = r7.Z$0
                int r4 = r7.I$0
                kotlin.ResultKt.throwOnFailure(r8)
                goto L5d
            L25:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r0.component1()
                java.lang.Number r8 = (java.lang.Number) r8
                int r8 = r8.intValue()
                java.lang.Object r2 = r0.component2()
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor r5 = com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor.this
                boolean r5 = r5.isFaceAuthEnabledAndEnrolled()
                if (r5 != 0) goto L47
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L47:
                com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor r5 = com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor.this
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r7.L$0 = r6
                r7.I$0 = r8
                r7.Z$0 = r2
                r7.label = r4
                java.lang.Object r4 = com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor.access$resetLockedOutState(r5, r8, r7)
                if (r4 != r1) goto L5c
                goto L6f
            L5c:
                r4 = r8
            L5d:
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r7.L$0 = r8
                r7.I$0 = r4
                r7.Z$0 = r2
                r7.label = r3
                java.lang.Object r7 = kotlinx.coroutines.YieldKt.yield(r7)
                if (r7 != r1) goto L70
            L6f:
                return r1
            L70:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor.AnonymousClass22.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$23, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass23 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass23(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass23 anonymousClass23 = SystemUIDeviceEntryFaceAuthInteractor.this.new AnonymousClass23(continuation);
            anonymousClass23.L$0 = obj;
            return anonymousClass23;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass23) create((CameraInfo) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CameraInfo cameraInfo = (CameraInfo) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (cameraInfo != null) {
                SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = SystemUIDeviceEntryFaceAuthInteractor.this;
                if (systemUIDeviceEntryFaceAuthInteractor.isAuthRunning() || systemUIDeviceEntryFaceAuthInteractor.isDetectRunning()) {
                    ((DeviceEntryFaceAuthRepositoryImpl) SystemUIDeviceEntryFaceAuthInteractor.this.getRepository()).cancel();
                    SystemUIDeviceEntryFaceAuthInteractor.this.runFaceAuth(FaceAuthUiEvent.FACE_AUTH_CAMERA_AVAILABLE_CHANGED, true);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SystemUIDeviceEntryFaceAuthInteractor.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass3) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SystemUIDeviceEntryFaceAuthInteractor.this.faceAuthenticationLogger.alternateBouncerVisibilityChanged();
            SystemUIDeviceEntryFaceAuthInteractor.this.runFaceAuth(FaceAuthUiEvent.FACE_AUTH_TRIGGERED_ALTERNATE_BIOMETRIC_BOUNCER_SHOWN, false);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$6, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass6(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SystemUIDeviceEntryFaceAuthInteractor.this.new AnonymousClass6(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((TransitionStep) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            WakefulnessModel wakefulnessModel = (WakefulnessModel) SystemUIDeviceEntryFaceAuthInteractor.this.powerInteractor.getDetailedWakefulness().getValue();
            SystemUIDeviceEntryFaceAuthInteractor.this.faceAuthenticationLogger.lockscreenBecameVisible(wakefulnessModel);
            FaceAuthUiEvent faceAuthUiEvent = FaceAuthUiEvent.FACE_AUTH_UPDATED_KEYGUARD_VISIBILITY_CHANGED;
            faceAuthUiEvent.setExtraInfo(wakefulnessModel.getLastWakeReason().getPowerManagerWakeReason());
            SystemUIDeviceEntryFaceAuthInteractor.this.runFaceAuth(faceAuthUiEvent, true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$7, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass7 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass7(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SystemUIDeviceEntryFaceAuthInteractor.this.new AnonymousClass7(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass7) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SystemUIDeviceEntryFaceAuthInteractor.this.runFaceAuth(FaceAuthUiEvent.FACE_AUTH_SIM_PIN_SUCCESS, true);
            return Unit.INSTANCE;
        }
    }

    public SystemUIDeviceEntryFaceAuthInteractor(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, dagger.Lazy lazy, dagger.Lazy lazy2, AlternateBouncerInteractor alternateBouncerInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, FaceAuthenticationLogger faceAuthenticationLogger, KeyguardUpdateMonitor keyguardUpdateMonitor, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, UserRepository userRepository, FacePropertyRepository facePropertyRepository, FaceWakeUpTriggersConfig faceWakeUpTriggersConfig, PowerInteractor powerInteractor, BiometricSettingsRepository biometricSettingsRepository, TrustManager trustManager, dagger.Lazy lazy3, DeviceEntryFaceAuthStatusInteractor deviceEntryFaceAuthStatusInteractor, CameraSensorPrivacyInteractor cameraSensorPrivacyInteractor, MobileConnectionsRepository mobileConnectionsRepository, SelectedUserInteractor selectedUserInteractor) {
        this.context = context;
        this.applicationScope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.repositoryLazy = lazy;
        this.primaryBouncerInteractor = lazy2;
        this.alternateBouncerInteractor = alternateBouncerInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.faceAuthenticationLogger = faceAuthenticationLogger;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.deviceEntryFingerprintAuthInteractor = deviceEntryFingerprintAuthInteractor;
        this.userRepository = userRepository;
        this.facePropertyRepository = facePropertyRepository;
        this.faceWakeUpTriggersConfig = faceWakeUpTriggersConfig;
        this.powerInteractor = powerInteractor;
        this.biometricSettingsRepository = biometricSettingsRepository;
        this.trustManager = trustManager;
        this.sceneInteractor = lazy3;
        this.mobileConnectionsRepository = mobileConnectionsRepository;
        this.selectedUserInteractor = selectedUserInteractor;
        SystemUIDeviceEntryFaceAuthInteractor$keyguardCallback$1 systemUIDeviceEntryFaceAuthInteractor$keyguardCallback$1 = new SystemUIDeviceEntryFaceAuthInteractor$keyguardCallback$1();
        systemUIDeviceEntryFaceAuthInteractor$keyguardCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardCallback = systemUIDeviceEntryFaceAuthInteractor$keyguardCallback$1;
        int i = 0;
        SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0 systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0 = new SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0(i);
        systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isBouncerVisible$delegate = LazyKt__LazyJVMKt.lazy(systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0);
        SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0 systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda02 = new SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0(1);
        systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.isBouncerShowingSoon$delegate = LazyKt__LazyJVMKt.lazy(systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda02);
        Boolean bool = Boolean.FALSE;
        this._pendingFaceAuthConfirmationInSecureLockDevice = StateFlowKt.MutableStateFlow(bool);
        this._pendingRetryBiometricAuthInSecureLockDevice = StateFlowKt.MutableStateFlow(bool);
        this.faceAuthenticationStatusOverride = StateFlowKt.MutableStateFlow(null);
        SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda2 systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda2 = new SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda2(i);
        systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda2.f$0 = this;
        systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda2.f$1 = deviceEntryFaceAuthStatusInteractor;
        VarHandle.storeStoreFence();
        this.authenticationStatus$delegate = LazyKt__LazyJVMKt.lazy(systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda2);
        SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0 systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda03 = new SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0(2);
        systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.detectionStatus$delegate = LazyKt__LazyJVMKt.lazy(systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda03);
        SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0 systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda04 = new SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0(3);
        systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.isLockedOut$delegate = LazyKt__LazyJVMKt.lazy(systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda04);
        SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0 systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda05 = new SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0(4);
        systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        this.isAuthenticated$delegate = LazyKt__LazyJVMKt.lazy(systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda05);
        this.isCameraPrivacyInterfering = FlowKt.stateIn(FlowKt.transformLatest(biometricSettingsRepository.isFaceAuthEnrolledAndEnabled(), new SystemUIDeviceEntryFaceAuthInteractor$special$$inlined$flatMapLatest$1(null, cameraSensorPrivacyInteractor)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), bool);
        SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0 systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda06 = new SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0(5);
        systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        this.isBypassEnabled$delegate = LazyKt__LazyJVMKt.lazy(systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda06);
        SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0 systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda07 = new SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0(6);
        systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda07.f$0 = this;
        VarHandle.storeStoreFence();
        this.faceSuccess$delegate = LazyKt__LazyJVMKt.lazy(systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda07);
    }

    public static final Flow access$isBouncerShowingSoon(SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor) {
        return (Flow) systemUIDeviceEntryFaceAuthInteractor.isBouncerShowingSoon$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$resetLockedOutState(com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor r4, int r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$resetLockedOutState$1
            if (r0 == 0) goto L16
            r0 = r6
            com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$resetLockedOutState$1 r0 = (com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$resetLockedOutState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$resetLockedOutState$1 r0 = new com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$resetLockedOutState$1
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.biometrics.data.repository.FacePropertyRepository r6 = r4.facePropertyRepository
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.getLockoutMode(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.android.systemui.biometrics.shared.model.LockoutMode r6 = (com.android.systemui.biometrics.shared.model.LockoutMode) r6
            com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository r4 = r4.getRepository()
            com.android.systemui.biometrics.shared.model.LockoutMode r5 = com.android.systemui.biometrics.shared.model.LockoutMode.PERMANENT
            if (r6 == r5) goto L53
            com.android.systemui.biometrics.shared.model.LockoutMode r5 = com.android.systemui.biometrics.shared.model.LockoutMode.TIMED
            if (r6 != r5) goto L52
            goto L53
        L52:
            r3 = 0
        L53:
            r4.setLockedOut(r3)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor.access$resetLockedOutState(com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceEntryFaceAuthRepository getRepository() {
        return (DeviceEntryFaceAuthRepository) this.repositoryLazy.get();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean canFaceAuthRun() {
        return ((Boolean) getRepository().getCanRunFaceAuth().getValue()).booleanValue();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void cancelFaceAuth() {
        ((DeviceEntryFaceAuthRepositoryImpl) getRepository()).cancel();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public boolean getAuthenticatedValue() {
        return getRepository().getAuthenticatedValue();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    /* renamed from: getAuthenticationStatus */
    public Flow mo5710getAuthenticationStatus() {
        return (Flow) this.authenticationStatus$delegate.getValue();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public Flow getDetectionStatus() {
        return (Flow) this.detectionStatus$delegate.getValue();
    }

    public final Flow getFaceSuccess() {
        return (Flow) this.faceSuccess$delegate.getValue();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public Object hydrateTableLogBuffer(TableLogBuffer tableLogBuffer, Continuation continuation) {
        Object objCollect = FlowKt.collect(DiffableExtensionsKt.logDiffsForTable(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass2(null)), tableLogBuffer, "", "isFaceAuthEnabledAndEnrolled", isFaceAuthEnabledAndEnrolled()), continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean isAuthRunning() {
        return ((Boolean) getRepository().isAuthRunning().getValue()).booleanValue();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public StateFlow isAuthenticated() {
        return (StateFlow) this.isAuthenticated$delegate.getValue();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public StateFlow isBypassEnabled() {
        return (StateFlow) this.isBypassEnabled$delegate.getValue();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public StateFlow isCameraPrivacyInterfering() {
        return this.isCameraPrivacyInterfering;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean isDetectRunning() {
        return ((Boolean) getRepository().isDetectRunning().getValue()).booleanValue();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean isFaceAuthEnabledAndEnrolled() {
        return ((Boolean) this.biometricSettingsRepository.isFaceAuthEnrolledAndEnabled().getValue()).booleanValue();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean isFaceAuthRunning() {
        return ((DeviceEntryFaceAuthRepositoryImpl) getRepository()).isFaceAuthRunning();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean isFaceAuthStrong() {
        FaceSensorInfo faceSensorInfo = (FaceSensorInfo) this.facePropertyRepository.getSensorInfo().getValue();
        return (faceSensorInfo != null ? faceSensorInfo.getStrength() : null) == SensorStrength.STRONG;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean isFaceClass3() {
        return ((DeviceEntryFaceAuthRepositoryImpl) getRepository()).isFaceClass3();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public StateFlow isLockedOut() {
        return (StateFlow) this.isLockedOut$delegate.getValue();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean isOplusFaceLockedOutPermanent() {
        return ((DeviceEntryFaceAuthRepositoryImpl) getRepository()).isOplusFaceLockedOutPermanent();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onAccessibilityAction() {
        runFaceAuth(FaceAuthUiEvent.FACE_AUTH_ACCESSIBILITY_ACTION, false);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onAssistantTriggeredOnLockScreen() {
        runFaceAuth(FaceAuthUiEvent.FACE_AUTH_UPDATED_ASSISTANT_VISIBILITY_CHANGED, true);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onDeviceLifted() {
        runFaceAuth(FaceAuthUiEvent.FACE_AUTH_TRIGGERED_PICK_UP_GESTURE_TRIGGERED, true);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onNotificationPanelClicked() {
        runFaceAuth(FaceAuthUiEvent.FACE_AUTH_TRIGGERED_NOTIFICATION_PANEL_CLICKED, true);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onPrimaryBouncerUserInput() {
        ((DeviceEntryFaceAuthRepositoryImpl) getRepository()).cancel();
    }

    public final void onSecureLockDeviceBiometricAuthHidden() {
        ((DeviceEntryFaceAuthRepositoryImpl) getRepository()).cancel();
    }

    public final void onSecureLockDeviceConfirmButtonShowingChanged(boolean z) {
        this._pendingFaceAuthConfirmationInSecureLockDevice.setValue(Boolean.valueOf(z));
        if (z) {
            ((DeviceEntryFaceAuthRepositoryImpl) getRepository()).cancel();
        }
    }

    public final void onSecureLockDeviceTryAgainButtonShowingChanged(boolean z) {
        this._pendingRetryBiometricAuthInSecureLockDevice.setValue(Boolean.valueOf(z));
        if (z) {
            ((DeviceEntryFaceAuthRepositoryImpl) getRepository()).cancel();
        }
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onShadeExpansionStarted() {
        runFaceAuth(FaceAuthUiEvent.FACE_AUTH_TRIGGERED_QS_EXPANDED, false);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onSwipeUpOnBouncer() {
        runFaceAuth(FaceAuthUiEvent.FACE_AUTH_TRIGGERED_SWIPE_UP_ON_BOUNCER, false);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onUdfpsSensorTouched() {
        runFaceAuth(FaceAuthUiEvent.FACE_AUTH_TRIGGERED_UDFPS_POINTER_DOWN, false);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onWalletLaunched() {
        FaceSensorInfo faceSensorInfo = (FaceSensorInfo) this.facePropertyRepository.getSensorInfo().getValue();
        if ((faceSensorInfo != null ? faceSensorInfo.getStrength() : null) == SensorStrength.STRONG) {
            runFaceAuth(FaceAuthUiEvent.FACE_AUTH_TRIGGERED_OCCLUDING_APP_REQUESTED, true);
        }
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public void registerListener(FaceAuthenticationListener faceAuthenticationListener) {
        this.listeners.add(faceAuthenticationListener);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public void requestFaceAuth(FaceAuthUiEvent faceAuthUiEvent) {
        runFaceAuth(faceAuthUiEvent, true);
    }

    public final void runFaceAuth(FaceAuthUiEvent faceAuthUiEvent, boolean z) {
        if (((Boolean) this._pendingFaceAuthConfirmationInSecureLockDevice.getValue()).booleanValue() || ((Boolean) this._pendingRetryBiometricAuthInSecureLockDevice.getValue()).booleanValue()) {
            return;
        }
        Log.d(TAG, "runFaceAuth repository.isLockedOut.value = " + getRepository().isLockedOut().getValue());
        if (!((Boolean) getRepository().isLockedOut().getValue()).booleanValue() || ((Boolean) isBypassEnabled().getValue()).booleanValue()) {
            this.keyguardUpdateMonitor.getClass();
            boolean zShouldListenForFace = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().shouldListenForFace(0, faceAuthUiEvent);
            getRepository().setCanFaceRun(zShouldListenForFace);
            this.keyguardUpdateMonitor.setFaceStartType(faceAuthUiEvent);
            Log.d(TAG, "runFaceAuth should = " + zShouldListenForFace);
            if (zShouldListenForFace) {
                this.faceAuthenticationStatusOverride.setValue(null);
                this.faceAuthenticationLogger.authRequested(faceAuthUiEvent);
                getRepository().requestAuthenticate(faceAuthUiEvent, z);
            }
        }
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public void setFaceAuthenticatedValue(boolean z) {
        getRepository().setIsAuthenticated(z);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.keyguardUpdateMonitor.setFaceAuthInteractor(this);
        this.keyguardUpdateMonitor.registerCallback(this.keyguardCallback);
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(mo5710getAuthenticationStatus(), new SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$1(this, null)), this.mainDispatcher), this.applicationScope);
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(getDetectionStatus(), new SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$2(this, null)), this.mainDispatcher), this.applicationScope);
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(getRepository().isLockedOut(), new SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$3(this, null)), this.mainDispatcher), this.applicationScope);
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(getRepository().isAuthRunning(), new SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$4(this, null)), this.mainDispatcher), this.applicationScope);
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.onEach(com.android.systemui.util.kotlin.FlowKt.sample(getRepository().isCurrentUserAuthenticated(), this.userRepository.selectedUserInfo(), SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$7.INSTANCE), new SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$8(this, null)), new SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$9(this, null)), this.mainDispatcher), this.applicationScope);
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(this.biometricSettingsRepository.isFaceAuthEnrolledAndEnabled(), new SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$10(this, null)), this.mainDispatcher), this.applicationScope);
        FlowKt.launchIn(isCameraPrivacyInterfering(), this.applicationScope);
        this.faceAuthenticationLogger.interactorStarted();
        FlowKt.launchIn(FlowKt.transformLatest(this.selectedUserInteractor.isUserSwitching(), new SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$flatMapLatest$1(this, null)), this.applicationScope);
        Flow flowPairwise = com.android.systemui.util.kotlin.FlowKt.pairwise(this.alternateBouncerInteractor.isVisible());
        int i = 0;
        SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1 systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1 = new SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1(i);
        systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1.$this_unsafeTransform$inlined = flowPairwise;
        VarHandle.storeStoreFence();
        SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1 systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1 = new SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1(i);
        systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1.$this_unsafeTransform$inlined = systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1, new AnonymousClass3(null)), this.applicationScope);
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        KeyguardTransitionInteractor keyguardTransitionInteractor = this.keyguardTransitionInteractor;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.AOD;
        KeyguardState keyguardState2 = KeyguardState.LOCKSCREEN;
        listCreateListBuilder.add(keyguardTransitionInteractor.transition(companion.create(keyguardState, keyguardState2)));
        listCreateListBuilder.add(this.keyguardTransitionInteractor.transition(companion.create(KeyguardState.OFF, keyguardState2)));
        listCreateListBuilder.add(this.keyguardTransitionInteractor.transition(companion.create(KeyguardState.DOZING, keyguardState2)));
        listCreateListBuilder.add(this.keyguardTransitionInteractor.transition(companion.create(Scenes.Dream, keyguardState2), companion.create(KeyguardState.DREAMING, keyguardState2)));
        Flow flowMerge = FlowKt.merge(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder));
        SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1 systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1 = new SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1(0);
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1.$this_unsafeTransform$inlined = flowMerge;
        VarHandle.storeStoreFence();
        SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2 systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2 = new SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2();
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2.$this_unsafeTransform$inlined = systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1;
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2, new AnonymousClass6(null)), this.applicationScope);
        Flow flowPairwise2 = com.android.systemui.util.kotlin.FlowKt.pairwise(this.mobileConnectionsRepository.isAnySimSecure());
        int i2 = 1;
        SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1 systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$12 = new SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1(i2);
        systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$12.$this_unsafeTransform$inlined = flowPairwise2;
        VarHandle.storeStoreFence();
        SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1 systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$12 = new SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1(i2);
        systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$12.$this_unsafeTransform$inlined = systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$12;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$12, new AnonymousClass7(null)), this.applicationScope);
        Flow flowSample = com.android.systemui.util.kotlin.FlowKt.sample(this.deviceEntryFingerprintAuthInteractor.isLockedOut(), this.biometricSettingsRepository.isFaceAuthEnrolledAndEnabled(), AnonymousClass10.INSTANCE);
        SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1 systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$12 = new SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1(2);
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$12.$this_unsafeTransform$inlined = flowSample;
        VarHandle.storeStoreFence();
        SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$1 systemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$1 = new SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$1(i);
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$1.$this_unsafeTransform$inlined = systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$12;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(com.android.systemui.util.kotlin.FlowKt.sample(systemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$1, this.userRepository.getSelectedUser(), AnonymousClass15.INSTANCE), new AnonymousClass16(null)), this.applicationScope);
        Flow flowPairwise3 = com.android.systemui.util.kotlin.FlowKt.pairwise(this.userRepository.getSelectedUser());
        SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1 systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$13 = new SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1(3);
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$13.$this_unsafeTransform$inlined = flowPairwise3;
        VarHandle.storeStoreFence();
        SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$1 systemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$12 = new SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$1(i2);
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$12.$this_unsafeTransform$inlined = systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$13;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(com.android.systemui.util.kotlin.FlowKt.sample(systemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$12, (Flow) this.isBouncerVisible$delegate.getValue(), AnonymousClass21.INSTANCE), new AnonymousClass22(null)), this.applicationScope);
        FlowKt.launchIn(FlowKt.onEach(this.facePropertyRepository.getCameraInfo(), new AnonymousClass23(null)), this.applicationScope);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public void unregisterListener(FaceAuthenticationListener faceAuthenticationListener) {
        this.listeners.remove(faceAuthenticationListener);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public int getAuthenticationStatus() {
        return getRepository().getAuthenticationStatus();
    }
}
