package com.android.systemui.deviceentry.data.repository;

import android.hardware.face.FaceManager;
import android.hardware.face.FaceSensorPropertiesInternal;
import android.os.CancellationSignal;
import android.os.SystemClock;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.deviceentry.shared.model.AcquiredFaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.ErrorFaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.FailedFaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepository;
import com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepository;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.SysUiFaceAuthenticateOptions;
import com.android.systemui.log.FaceAuthenticationLogger;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DeviceEntryFaceAuthRepositoryImpl implements DeviceEntryFaceAuthRepository, Dumpable {
    public static final Companion Companion = new Companion();
    public static final String TAG = "DeviceEntryFaceAuthRepository";
    private final MutableStateFlow _isAuthRunning;
    private final MutableStateFlow _isCurrentUserAuthenticated;
    private final MutableStateFlow _isDetectRunning;
    private final MutableStateFlow _isLockedOut;
    private final MutableStateFlow _isLockedOutPermanent;
    private final MutableStateFlow _oplusCanRunFaceAuth;
    private final AlternateBouncerInteractor alternateBouncerInteractor;
    private final CoroutineScope applicationScope;
    private CancellationSignal authCancellationSignal;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Executor backgroundExecutor;
    private final BiometricSettingsRepository biometricSettingsRepository;
    private final StateFlow canRunDetection;
    private final StateFlow canRunFaceAuth;
    private Job cancelNotReceivedHandlerJob;
    private MutableStateFlow cancellationInProgress;
    private CancellationSignal detectCancellationSignal;
    private final FaceManager.FaceDetectionCallback detectionCallback;
    private final DeviceEntryFingerprintAuthRepository deviceEntryFingerprintAuthRepository;
    private final DisplayStateInteractor displayStateInteractor;
    private final DeviceEntryFaceAuthRepositoryImpl$faceAuthCallback$1 faceAuthCallback;
    private final TableLogBuffer faceAuthLog;
    private final FaceAuthenticationLogger faceAuthLogger;
    private final TableLogBuffer faceDetectLog;
    private final DeviceEntryFaceAuthRepositoryImpl$faceLockoutResetCallback$1 faceLockoutResetCallback;
    private final FaceManager faceManager;
    private Job halErrorRetryJob;
    private final StateFlow isBypassEnabled;
    private final StateFlow isCurrentUserAuthenticated;
    private final StateFlow isDetectRunning;
    public final boolean isDetectionSupported;
    private final StateFlow isLockedOut;
    private final StateFlow isLockedOutPermanent;
    private final KeyguardBypassController keyguardBypassController;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardRepository keyguardRepository;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final Lazy keyguardUpdateMonitor;
    private final CoroutineDispatcher mainDispatcher;
    private final StateFlow oplusCanCancelFaceAuth;
    private final PowerInteractor powerInteractor;
    public int retryCount;
    private final Lazy sceneInteractor;
    private final SessionTracker sessionTracker;
    private final UiEventLogger uiEventsLogger;
    private final UserRepository userRepository;
    private Set<Integer> faceAcquiredInfoIgnoreList = SetsKt__SetsKt.emptySet();
    private MutableStateFlow pendingAuthenticateRequest = StateFlowKt.MutableStateFlow(null);
    private final MutableStateFlow _authenticationStatus = StateFlowKt.MutableStateFlow(null);
    private final MutableStateFlow _detectionStatus = StateFlowKt.MutableStateFlow(null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ DeviceEntryFaceAuthRepositoryImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            FaceManager faceManager = this.this$0.faceManager;
            if (faceManager != null) {
                faceManager.addLockoutResetCallback(this.this$0.faceLockoutResetCallback);
            }
            this.this$0.faceAuthLogger.addLockoutResetCallbackDone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$2, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(4, (Continuation) obj4);
            anonymousClass2.Z$0 = zBooleanValue;
            anonymousClass2.Z$1 = zBooleanValue2;
            anonymousClass2.Z$2 = zBooleanValue3;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!z || z2 || z3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(3, (Continuation) obj3);
            anonymousClass3.Z$0 = zBooleanValue;
            anonymousClass3.Z$1 = zBooleanValue2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean((z && z2) ? false : true);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$cancel$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13121 extends SuspendLambda implements Function2 {
        int label;

        public C13121(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DeviceEntryFaceAuthRepositoryImpl.this.new C13121(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13121) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(3000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            FaceAuthenticationLogger faceAuthenticationLogger = DeviceEntryFaceAuthRepositoryImpl.this.faceAuthLogger;
            boolean zBooleanValue = ((Boolean) DeviceEntryFaceAuthRepositoryImpl.this._isAuthRunning.getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) DeviceEntryFaceAuthRepositoryImpl.this._isLockedOut.getValue()).booleanValue();
            boolean zBooleanValue3 = ((Boolean) DeviceEntryFaceAuthRepositoryImpl.this.cancellationInProgress.getValue()).booleanValue();
            AuthenticationRequest authenticationRequest = (AuthenticationRequest) DeviceEntryFaceAuthRepositoryImpl.this.pendingAuthenticateRequest.getValue();
            faceAuthenticationLogger.cancelSignalNotReceived(zBooleanValue, zBooleanValue2, zBooleanValue3, authenticationRequest != null ? authenticationRequest.getUiEvent() : null);
            DeviceEntryFaceAuthRepositoryImpl.this._authenticationStatus.setValue(ErrorFaceAuthenticationStatus.Companion.cancelNotReceivedError());
            DeviceEntryFaceAuthRepositoryImpl.access$onFaceAuthRequestCompleted(DeviceEntryFaceAuthRepositoryImpl.this);
            KgdLogUtil.i(DeviceEntryFaceAuthRepositoryImpl.TAG, "FaceManager, reset state due to cancel signal timeout");
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$detect$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C13132 extends SuspendLambda implements Function2 {
        final /* synthetic */ FaceAuthUiEvent $uiEvent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13132(FaceAuthUiEvent faceAuthUiEvent, Continuation continuation) {
            super(2, continuation);
            this.$uiEvent = faceAuthUiEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DeviceEntryFaceAuthRepositoryImpl.this.new C13132(this.$uiEvent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13132) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            DeviceEntryFaceAuthRepositoryImpl.this._isDetectRunning.setValue(Boxing.boxBoolean(true));
            DeviceEntryFaceAuthRepositoryImpl.this.faceAuthLogger.faceDetectionStarted();
            CancellationSignal cancellationSignal = DeviceEntryFaceAuthRepositoryImpl.this.detectCancellationSignal;
            if (cancellationSignal != null) {
                cancellationSignal.cancel();
            }
            DeviceEntryFaceAuthRepositoryImpl.this.detectCancellationSignal = new CancellationSignal();
            CancellationSignal cancellationSignal2 = DeviceEntryFaceAuthRepositoryImpl.this.detectCancellationSignal;
            if (cancellationSignal2 != null) {
                DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl = DeviceEntryFaceAuthRepositoryImpl.this;
                FaceAuthUiEvent faceAuthUiEvent = this.$uiEvent;
                FaceManager faceManager = deviceEntryFaceAuthRepositoryImpl.faceManager;
                if (faceManager != null) {
                    faceManager.detectFace(cancellationSignal2, deviceEntryFaceAuthRepositoryImpl.detectionCallback, new SysUiFaceAuthenticateOptions(deviceEntryFaceAuthRepositoryImpl.getCurrentUserId(), faceAuthUiEvent, faceAuthUiEvent.getExtraInfo()).toFaceAuthenticateOptions());
                    return Unit.INSTANCE;
                }
            }
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final /* synthetic */ class C13141 extends FunctionReferenceImpl implements Function2 {
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(((KeyguardState.Companion) this.receiver).deviceIsAwakeInState((KeyguardState) obj, (ContentKey) obj2));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    final class C13152 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            C13152 c13152 = new C13152(4, (Continuation) obj4);
            c13152.Z$0 = zBooleanValue;
            c13152.Z$1 = zBooleanValue2;
            c13152.Z$2 = zBooleanValue3;
            return c13152.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            FeatureOption.INSTANCE.getClass();
            return Boxing.boxBoolean(((!FeatureOption.isDragonfly() || !z) && z2 && z3) ? false : true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$4, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass4 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(3, (Continuation) obj3);
            anonymousClass4.Z$0 = zBooleanValue;
            anonymousClass4.Z$1 = zBooleanValue2;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean((z || z2) ? false : true);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$5, reason: invalid class name */
    /* loaded from: classes3.dex */
    final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function2 {
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(((KeyguardState.Companion) this.receiver).deviceIsAsleepInState((KeyguardState) obj, (ContentKey) obj2));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$7, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass7 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(4, (Continuation) obj4);
            anonymousClass7.Z$0 = zBooleanValue;
            anonymousClass7.Z$1 = zBooleanValue2;
            anonymousClass7.Z$2 = zBooleanValue3;
            return anonymousClass7.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!z || z2 || z3);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r10v14, types: [com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$faceLockoutResetCallback$1] */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$faceAuthCallback$1] */
    public DeviceEntryFaceAuthRepositoryImpl(FaceManager faceManager, UserRepository userRepository, KeyguardBypassController keyguardBypassController, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, Executor executor, SessionTracker sessionTracker, UiEventLogger uiEventLogger, FaceAuthenticationLogger faceAuthenticationLogger, BiometricSettingsRepository biometricSettingsRepository, DeviceEntryFingerprintAuthRepository deviceEntryFingerprintAuthRepository, KeyguardRepository keyguardRepository, PowerInteractor powerInteractor, KeyguardInteractor keyguardInteractor, AlternateBouncerInteractor alternateBouncerInteractor, Lazy lazy, TableLogBuffer tableLogBuffer, TableLogBuffer tableLogBuffer2, KeyguardTransitionInteractor keyguardTransitionInteractor, DisplayStateInteractor displayStateInteractor, Lazy lazy2, DumpManager dumpManager) {
        List sensorPropertiesInternal;
        FaceSensorPropertiesInternal faceSensorPropertiesInternal;
        this.faceManager = faceManager;
        this.userRepository = userRepository;
        this.keyguardBypassController = keyguardBypassController;
        this.applicationScope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundDispatcher = coroutineDispatcher2;
        this.backgroundExecutor = executor;
        this.sessionTracker = sessionTracker;
        this.uiEventsLogger = uiEventLogger;
        this.faceAuthLogger = faceAuthenticationLogger;
        this.biometricSettingsRepository = biometricSettingsRepository;
        this.deviceEntryFingerprintAuthRepository = deviceEntryFingerprintAuthRepository;
        this.keyguardRepository = keyguardRepository;
        this.powerInteractor = powerInteractor;
        this.keyguardInteractor = keyguardInteractor;
        this.alternateBouncerInteractor = alternateBouncerInteractor;
        this.sceneInteractor = lazy;
        this.faceDetectLog = tableLogBuffer;
        this.faceAuthLog = tableLogBuffer2;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.displayStateInteractor = displayStateInteractor;
        this.keyguardUpdateMonitor = lazy2;
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isLockedOut = MutableStateFlow;
        this.isLockedOut = MutableStateFlow;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._isLockedOutPermanent = MutableStateFlow2;
        this.isLockedOutPermanent = MutableStateFlow2;
        this.isDetectionSupported = (faceManager == null || (sensorPropertiesInternal = faceManager.getSensorPropertiesInternal()) == null || (faceSensorPropertiesInternal = (FaceSensorPropertiesInternal) CollectionsKt___CollectionsKt.firstOrNull(sensorPropertiesInternal)) == null) ? false : faceSensorPropertiesInternal.supportsFaceDetection;
        this._isAuthRunning = StateFlowKt.MutableStateFlow(bool);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._isDetectRunning = MutableStateFlow3;
        this.isDetectRunning = MutableStateFlow3;
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._isCurrentUserAuthenticated = MutableStateFlow4;
        this.isCurrentUserAuthenticated = MutableStateFlow4;
        this.cancellationInProgress = StateFlowKt.MutableStateFlow(bool);
        this._oplusCanRunFaceAuth = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        Flow flowFlowOf = (keyguardBypassController == null || (flowFlowOf = FlowConflatedKt.conflatedCallbackFlow(new DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1(keyguardBypassController, null))) == null) ? FlowKt.flowOf(bool) : flowFlowOf;
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.isBypassEnabled = FlowKt.stateIn(flowFlowOf, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(keyguardBypassController != null ? keyguardBypassController.getBypassEnabled() : false));
        this.faceLockoutResetCallback = new FaceManager.LockoutResetCallback() { // from class: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$faceLockoutResetCallback$1
            public final void onLockoutReset(int i) {
                MutableStateFlow mutableStateFlow = this.this$0._isLockedOut;
                Boolean bool2 = Boolean.FALSE;
                mutableStateFlow.setValue(bool2);
                this.this$0._isLockedOutPermanent.setValue(bool2);
            }
        };
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
        dumpManager.registerCriticalDumpable("DeviceEntryFaceAuthRepositoryImpl", this);
        SpreadBuilder spreadBuilder = new SpreadBuilder(5);
        spreadBuilder.addSpread(gatingConditionsForAuthAndDetect());
        spreadBuilder.add(new Pair(DeviceEntryFaceAuthRepositoryKt.access$isFalse(isLockedOut()), "isNotInLockOutState"));
        spreadBuilder.add(new Pair(DeviceEntryFaceAuthRepositoryKt.access$isFalse(keyguardRepository.isKeyguardDismissible()), "keyguardIsNotDismissible"));
        spreadBuilder.add(new Pair(biometricSettingsRepository.isFaceAuthCurrentlyAllowed(), "isFaceAuthCurrentlyAllowed"));
        spreadBuilder.add(new Pair(DeviceEntryFaceAuthRepositoryKt.access$isFalse(isCurrentUserAuthenticated()), "faceNotAuthenticated"));
        this.canRunFaceAuth = FlowKt.stateIn(FlowKt.flowOn(DeviceEntryFaceAuthRepositoryKt.access$andAllFlows(CollectionsKt__CollectionsKt.listOf(spreadBuilder.list.toArray(new Pair[spreadBuilder.list.size()])), "canFaceAuthRun", tableLogBuffer2), coroutineDispatcher), coroutineScope, companion.getEagerly(), bool);
        StateFlow stateFlowStateIn = FlowKt.stateIn(FlowKt.flowOn(DeviceEntryFaceAuthRepositoryKt.access$andAllFlows(CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(DeviceEntryFaceAuthRepositoryKt.access$isFalse(isLockedOut()), "isInLockOutState"), new Pair(DeviceEntryFaceAuthRepositoryKt.access$isFalse(keyguardRepository.isKeyguardDismissible()), "keyguardIsDismissible"), new Pair(DeviceEntryFaceAuthRepositoryKt.access$isFalse(MutableStateFlow4), "faceAuthenticated")}), "oplusCanCancelFaceAuth", tableLogBuffer2), coroutineDispatcher2), coroutineScope, companion.getEagerly(), bool);
        this.oplusCanCancelFaceAuth = stateFlowStateIn;
        SpreadBuilder spreadBuilder2 = new SpreadBuilder(4);
        spreadBuilder2.addSpread(gatingConditionsForAuthAndDetect());
        spreadBuilder2.add(new Pair(isBypassEnabled(), "isBypassEnabled"));
        spreadBuilder2.add(new Pair(FlowKt.combine(biometricSettingsRepository.isFaceAuthCurrentlyAllowed(), isLockedOut(), keyguardRepository.isKeyguardDismissible(), new AnonymousClass2(4, null)), "faceAuthIsNotCurrentlyAllowedOrCurrentUserIsTrusted"));
        Flow availableFpSensorType = deviceEntryFingerprintAuthRepository.getAvailableFpSensorType();
        DeviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$1 deviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$1 = new DeviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$1(0);
        deviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$1.$this_unsafeTransform$inlined = availableFpSensorType;
        VarHandle.storeStoreFence();
        spreadBuilder2.add(new Pair(FlowKt.combine(deviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$1, deviceEntryFingerprintAuthRepository.isRunning(), new AnonymousClass3(3, null)), "udfpsAuthIsNotPossibleAnymore"));
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(FlowKt.flowOn(DeviceEntryFaceAuthRepositoryKt.access$andAllFlows(CollectionsKt__CollectionsKt.listOf(spreadBuilder2.list.toArray(new Pair[spreadBuilder2.list.size()])), "canFaceDetectRun", tableLogBuffer), coroutineDispatcher2), coroutineScope, companion.getEagerly(), bool);
        this.canRunDetection = stateFlowStateIn2;
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(getCanRunFaceAuth(), new DeviceEntryFaceAuthRepositoryImpl$observeFaceAuthGatingChecks$1(this, null)), coroutineDispatcher), coroutineScope);
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(stateFlowStateIn2, new DeviceEntryFaceAuthRepositoryImpl$observeFaceDetectGatingChecks$1(this, null)), coroutineDispatcher), coroutineScope);
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(stateFlowStateIn, new DeviceEntryFaceAuthRepositoryImpl$observeFaceAuthCancelChecks$1(this, null)), coroutineDispatcher), coroutineScope);
        Flow flowIsAsleep = powerInteractor.isAsleep();
        Flow flowIsFinishedIn = keyguardTransitionInteractor.isFinishedIn(Scenes.Dream, KeyguardState.DREAMING);
        SceneKey sceneKey = Scenes.Gone;
        KeyguardState keyguardState = KeyguardState.GONE;
        Flow flowCombine = FlowKt.combine(keyguardTransitionInteractor.isFinishedIn(sceneKey, keyguardState), keyguardInteractor.getStatusBarState(), new DeviceEntryFaceAuthRepositoryImpl$observeFaceAuthResettingConditions$1(3, null));
        StateFlow selectedUser = userRepository.getSelectedUser();
        DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3 deviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3 = new DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3(1);
        deviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3.$this_unsafeTransform$inlined = selectedUser;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.flowOn(FlowKt.merge(flowIsAsleep, flowIsFinishedIn, flowCombine, deviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3, biometricSettingsRepository.getRequiresStrongBiometricAuthForSecureLockDevice()), coroutineDispatcher), new DeviceEntryFaceAuthRepositoryImpl$observeFaceAuthResettingConditions$3(this, null)), coroutineScope);
        Edge.Companion companion2 = Edge.Companion;
        Flow flowTransition = keyguardTransitionInteractor.transition(companion2.create((KeyguardState) null, sceneKey), Edge.Companion.create$default(companion2, null, keyguardState, 1));
        DeviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$1 deviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$12 = new DeviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$1(1);
        deviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$12.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(deviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$12, new DeviceEntryFaceAuthRepositoryImpl$listenForSchedulingWatchdog$2(this, null)), coroutineScope);
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.combine(this.pendingAuthenticateRequest, getCanRunFaceAuth(), stateFlowStateIn2, this.cancellationInProgress, new DeviceEntryFaceAuthRepositoryImpl$processPendingAuthRequests$1(this, null)), new DeviceEntryFaceAuthRepositoryImpl$processPendingAuthRequests$2(this, null)), Dispatchers.getMain().getImmediate()), coroutineScope);
        this.faceAuthCallback = new FaceManager.AuthenticationCallback() { // from class: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$faceAuthCallback$1
            public final void onAuthenticationAcquired(int i) {
                OplusLockIconView$$ExternalSyntheticOutline0.m(i, "FaceManager, onAuthenticationAcquired acquireInfo = ", DeviceEntryFaceAuthRepositoryImpl.TAG);
                if (((Boolean) this.this$0._isCurrentUserAuthenticated.getValue()).booleanValue()) {
                    KgdLogUtil.i(DeviceEntryFaceAuthRepositoryImpl.TAG, "FaceManager, onAuthenticationAcquired after succeded return");
                } else {
                    this.this$0._authenticationStatus.setValue(new AcquiredFaceAuthenticationStatus(i, SystemClock.elapsedRealtime()));
                }
            }

            public final void onAuthenticationError(int i, CharSequence charSequence) {
                KgdLogUtil.i(DeviceEntryFaceAuthRepositoryImpl.TAG, "FaceManager, onAuthenticationError errorCode = " + i + " errString = " + ((Object) charSequence));
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().setNeedRetryFaceAuth(i == 17);
                ErrorFaceAuthenticationStatus errorFaceAuthenticationStatus = new ErrorFaceAuthenticationStatus(i, String.valueOf(charSequence));
                if (errorFaceAuthenticationStatus.isLockoutError()) {
                    this.this$0._isLockedOut.setValue(Boolean.TRUE);
                }
                int i2 = errorFaceAuthenticationStatus.msgId;
                if (i2 == 9) {
                    this.this$0._isLockedOutPermanent.setValue(Boolean.TRUE);
                }
                MutableStateFlow mutableStateFlow = this.this$0._isAuthRunning;
                Boolean bool2 = Boolean.FALSE;
                mutableStateFlow.setValue(bool2);
                this.this$0._isCurrentUserAuthenticated.setValue(bool2);
                this.this$0._authenticationStatus.setValue(errorFaceAuthenticationStatus);
                if (i2 == 1 || i2 == 2) {
                    this.this$0.faceAuthLogger.hardwareError(errorFaceAuthenticationStatus);
                    DeviceEntryFaceAuthRepositoryImpl.access$handleFaceHardwareError(this.this$0);
                }
                this.this$0.faceAuthLogger.authenticationError(i, charSequence, errorFaceAuthenticationStatus.isLockoutError(), i2 == 5);
                DeviceEntryFaceAuthRepositoryImpl.access$onFaceAuthRequestCompleted(this.this$0);
            }

            public final void onAuthenticationFailed() {
                MutableStateFlow mutableStateFlow = this.this$0._isCurrentUserAuthenticated;
                Boolean bool2 = Boolean.FALSE;
                mutableStateFlow.setValue(bool2);
                KgdLogUtil.i(DeviceEntryFaceAuthRepositoryImpl.TAG, "FaceManager, onAuthenticationFailed");
                this.this$0._isAuthRunning.setValue(bool2);
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().setNeedRetryFaceAuth(false);
                this.this$0.faceAuthLogger.authenticationFailed();
                this.this$0._authenticationStatus.setValue(new FailedFaceAuthenticationStatus(SystemClock.elapsedRealtime()));
                if (((Boolean) this.this$0._isLockedOut.getValue()).booleanValue()) {
                    return;
                }
                DeviceEntryFaceAuthRepositoryImpl.access$onFaceAuthRequestCompleted(this.this$0);
            }

            public final void onAuthenticationHelp(int i, CharSequence charSequence) {
                KgdLogUtil.i(DeviceEntryFaceAuthRepositoryImpl.TAG, "FaceManager, onAuthenticationHelp code = " + i + " helpStr = " + ((Object) charSequence));
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().setNeedRetryFaceAuth(false);
                if (this.this$0.faceAcquiredInfoIgnoreList.contains(Integer.valueOf(i))) {
                    KgdLogUtil.i(DeviceEntryFaceAuthRepositoryImpl.TAG, "FaceManager, onAuthenticationHelp is contain return");
                } else if (((Boolean) this.this$0._isCurrentUserAuthenticated.getValue()).booleanValue()) {
                    KgdLogUtil.i(DeviceEntryFaceAuthRepositoryImpl.TAG, "FaceManager, onAuthenticationHelp after succeded return");
                } else {
                    this.this$0._authenticationStatus.setValue(new HelpFaceAuthenticationStatus(i, charSequence != null ? charSequence.toString() : null, SystemClock.elapsedRealtime()));
                }
            }

            public final void onAuthenticationSucceeded(FaceManager.AuthenticationResult authenticationResult) {
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().setNeedRetryFaceAuth(false);
                if (((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitor.get()).mOplusKeyguardUpdateMonitor.onFaceAuthenticationCheck(authenticationResult)) {
                    onAuthenticationFailed();
                } else {
                    BuildersKt.launch$default(this.this$0.applicationScope, this.this$0.mainDispatcher, null, new DeviceEntryFaceAuthRepositoryImpl$faceAuthCallback$1$onAuthenticationSucceeded$1(this.this$0, authenticationResult, null), 2);
                }
            }
        };
        DeviceEntryFaceAuthRepositoryImpl$detectionCallback$1 deviceEntryFaceAuthRepositoryImpl$detectionCallback$1 = new DeviceEntryFaceAuthRepositoryImpl$detectionCallback$1();
        deviceEntryFaceAuthRepositoryImpl$detectionCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.detectionCallback = deviceEntryFaceAuthRepositoryImpl$detectionCallback$1;
    }

    public static final Object access$authenticate(DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl, FaceAuthUiEvent faceAuthUiEvent, boolean z, Continuation continuation) {
        if (((Boolean) deviceEntryFaceAuthRepositoryImpl._isAuthRunning.getValue()).booleanValue()) {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().faceAuthWhenRunning(faceAuthUiEvent, ((Boolean) deviceEntryFaceAuthRepositoryImpl.getCanRunFaceAuth().getValue()).booleanValue(), ((Boolean) deviceEntryFaceAuthRepositoryImpl.cancellationInProgress.getValue()).booleanValue());
            deviceEntryFaceAuthRepositoryImpl.faceAuthLogger.ignoredFaceAuthTrigger(faceAuthUiEvent, "face auth is currently running");
            return Unit.INSTANCE;
        }
        if (((Boolean) deviceEntryFaceAuthRepositoryImpl.cancellationInProgress.getValue()).booleanValue()) {
            deviceEntryFaceAuthRepositoryImpl.faceAuthLogger.ignoredFaceAuthTrigger(faceAuthUiEvent, "cancellation in progress");
            return Unit.INSTANCE;
        }
        if (((Boolean) deviceEntryFaceAuthRepositoryImpl.getCanRunFaceAuth().getValue()).booleanValue()) {
            return BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new DeviceEntryFaceAuthRepositoryImpl$authenticate$2(deviceEntryFaceAuthRepositoryImpl, faceAuthUiEvent, null), continuation);
        }
        boolean zBooleanValue = ((Boolean) deviceEntryFaceAuthRepositoryImpl.canRunDetection.getValue()).booleanValue();
        FaceAuthenticationLogger faceAuthenticationLogger = deviceEntryFaceAuthRepositoryImpl.faceAuthLogger;
        if (!zBooleanValue) {
            faceAuthenticationLogger.ignoredFaceAuthTrigger(faceAuthUiEvent, "face auth & detect gating check is false");
        } else {
            if (z) {
                faceAuthenticationLogger.ignoredFaceAuthTrigger(faceAuthUiEvent, "face auth gating check is false, falling back to detection.");
                Object objDetect = deviceEntryFaceAuthRepositoryImpl.detect(faceAuthUiEvent, continuation);
                return objDetect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetect : Unit.INSTANCE;
            }
            faceAuthenticationLogger.ignoredFaceAuthTrigger(faceAuthUiEvent, "face auth gating check is false and fallback to detection is not requested");
        }
        return Unit.INSTANCE;
    }

    public static final void access$cancelDetection(DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl) {
        deviceEntryFaceAuthRepositoryImpl._isDetectRunning.setValue(Boolean.FALSE);
        CancellationSignal cancellationSignal = deviceEntryFaceAuthRepositoryImpl.detectCancellationSignal;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
        }
        deviceEntryFaceAuthRepositoryImpl.detectCancellationSignal = null;
    }

    public static final void access$clearPendingAuthRequest(DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl, String str) {
        FaceAuthenticationLogger faceAuthenticationLogger = deviceEntryFaceAuthRepositoryImpl.faceAuthLogger;
        AuthenticationRequest authenticationRequest = (AuthenticationRequest) deviceEntryFaceAuthRepositoryImpl.pendingAuthenticateRequest.getValue();
        FaceAuthUiEvent uiEvent = authenticationRequest != null ? authenticationRequest.getUiEvent() : null;
        AuthenticationRequest authenticationRequest2 = (AuthenticationRequest) deviceEntryFaceAuthRepositoryImpl.pendingAuthenticateRequest.getValue();
        faceAuthenticationLogger.clearingPendingAuthRequest(str, uiEvent, authenticationRequest2 != null ? Boolean.valueOf(authenticationRequest2.getFallbackToDetection()) : null);
        deviceEntryFaceAuthRepositoryImpl.pendingAuthenticateRequest.setValue(null);
    }

    public static final void access$handleFaceHardwareError(DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl) {
        int i = deviceEntryFaceAuthRepositoryImpl.retryCount;
        if (i < 0) {
            deviceEntryFaceAuthRepositoryImpl.retryCount = i + 1;
            Job job = deviceEntryFaceAuthRepositoryImpl.halErrorRetryJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            deviceEntryFaceAuthRepositoryImpl.halErrorRetryJob = BuildersKt.launch$default(deviceEntryFaceAuthRepositoryImpl.applicationScope, null, null, new DeviceEntryFaceAuthRepositoryImpl$handleFaceHardwareError$1(deviceEntryFaceAuthRepositoryImpl, null), 3);
        }
    }

    public static final void access$onFaceAuthRequestCompleted(DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl) {
        Job job = deviceEntryFaceAuthRepositoryImpl.cancelNotReceivedHandlerJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        MutableStateFlow mutableStateFlow = deviceEntryFaceAuthRepositoryImpl._isAuthRunning;
        Boolean bool = Boolean.FALSE;
        mutableStateFlow.setValue(bool);
        deviceEntryFaceAuthRepositoryImpl.authCancellationSignal = null;
        deviceEntryFaceAuthRepositoryImpl.cancellationInProgress.setValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCurrentUserId() {
        return this.userRepository.getSelectedUserInfo().id;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InstanceId getKeyguardSessionId() {
        return this.sessionTracker.getSessionId(1);
    }

    private final StateFlow getOplusCanRunFaceAuth() {
        return this._oplusCanRunFaceAuth;
    }

    public final void cancel() {
        if (this.authCancellationSignal == null && this.detectCancellationSignal == null) {
            if (((Boolean) this.cancellationInProgress.getValue()).booleanValue()) {
                MutableStateFlow mutableStateFlow = this.cancellationInProgress;
                Boolean bool = Boolean.FALSE;
                mutableStateFlow.setValue(bool);
                this._isAuthRunning.setValue(bool);
                return;
            }
            return;
        }
        KgdLogUtil.i(TAG, "faceManager, cancel()");
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().faceAuthCancel();
        CancellationSignal cancellationSignal = this.authCancellationSignal;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
        }
        Job job = this.cancelNotReceivedHandlerJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.cancelNotReceivedHandlerJob = BuildersKt.launch$default(this.applicationScope, null, null, new C13121(null), 3);
        this.cancellationInProgress.setValue(Boolean.TRUE);
        MutableStateFlow mutableStateFlow2 = this._isAuthRunning;
        Boolean bool2 = Boolean.FALSE;
        mutableStateFlow2.setValue(bool2);
        this._isDetectRunning.setValue(bool2);
    }

    public final Object detect(FaceAuthUiEvent faceAuthUiEvent, Continuation continuation) {
        if (this.isDetectionSupported) {
            if (!((Boolean) this._isAuthRunning.getValue()).booleanValue()) {
                return BuildersKt.withContext(this.mainDispatcher, new C13132(faceAuthUiEvent, null), continuation);
            }
            this.faceAuthLogger.skippingDetection(((Boolean) this._isAuthRunning.getValue()).booleanValue(), this.detectCancellationSignal != null);
            return Unit.INSTANCE;
        }
        FaceAuthenticationLogger faceAuthenticationLogger = this.faceAuthLogger;
        FaceManager faceManager = this.faceManager;
        faceAuthenticationLogger.detectionNotSupported(faceManager, faceManager != null ? faceManager.getSensorPropertiesInternal() : null);
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        List sensorPropertiesInternal;
        FaceSensorPropertiesInternal faceSensorPropertiesInternal;
        printWriter.println("DeviceEntryFaceAuthRepositoryImpl state:");
        printWriter.println("  cancellationInProgress: " + this.cancellationInProgress);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  _isLockedOut.value: ", this._isLockedOut.getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  _isAuthRunning.value: ", this._isAuthRunning.getValue(), printWriter);
        printWriter.println("  isDetectionSupported: " + this.isDetectionSupported);
        printWriter.println("  FaceManager state:");
        printWriter.println("    faceManager: " + this.faceManager);
        FaceManager faceManager = this.faceManager;
        Boolean boolValueOf = null;
        printWriter.println("    sensorPropertiesInternal: " + (faceManager != null ? faceManager.getSensorPropertiesInternal() : null));
        FaceManager faceManager2 = this.faceManager;
        if (faceManager2 != null && (sensorPropertiesInternal = faceManager2.getSensorPropertiesInternal()) != null && (faceSensorPropertiesInternal = (FaceSensorPropertiesInternal) CollectionsKt___CollectionsKt.firstOrNull(sensorPropertiesInternal)) != null) {
            boolValueOf = Boolean.valueOf(faceSensorPropertiesInternal.supportsFaceDetection);
        }
        printWriter.println("    supportsFaceDetection: " + boolValueOf);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  _pendingAuthenticateRequest: ", this.pendingAuthenticateRequest.getValue(), printWriter);
        printWriter.println("  authCancellationSignal: " + this.authCancellationSignal);
        printWriter.println("  detectCancellationSignal: " + this.detectCancellationSignal);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  _authenticationStatus: ", this._authenticationStatus.getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  _detectionStatus: ", this._detectionStatus.getValue(), printWriter);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  currentUserId: ", getCurrentUserId(), printWriter);
        printWriter.println("  keyguardSessionId: " + getKeyguardSessionId());
        KeyguardBypassController keyguardBypassController = this.keyguardBypassController;
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  lockscreenBypassEnabled: ", keyguardBypassController != null ? keyguardBypassController.getBypassEnabled() : false);
    }

    public final Pair[] gatingConditionsForAuthAndDetect() {
        Flow flowIsFolded = this.displayStateInteractor.isFolded();
        StateFlow stateFlowIsDefaultDisplayOff = this.displayStateInteractor.isDefaultDisplayOff();
        KeyguardTransitionInteractor keyguardTransitionInteractor = this.keyguardTransitionInteractor;
        KeyguardState.Companion companion = KeyguardState.Companion;
        Pair pair = new Pair(FlowKt.combine(flowIsFolded, stateFlowIsDefaultDisplayOff, keyguardTransitionInteractor.isFinishedInStateWhereWithScene(new C13141(2, companion, KeyguardState.Companion.class, "deviceIsAwakeInState", "deviceIsAwakeInState(Lcom/android/systemui/keyguard/shared/model/KeyguardState;Lcom/android/compose/animation/scene/ContentKey;)Z", 0)), new C13152(4, null)), "displayIsNotOffWhileFullyTransitionedToAwake");
        Pair pair2 = new Pair(this.biometricSettingsRepository.isFaceAuthEnrolledAndEnabled(), "isFaceAuthEnrolledAndEnabled");
        KeyguardTransitionInteractor keyguardTransitionInteractor2 = this.keyguardTransitionInteractor;
        KeyguardState keyguardState = KeyguardState.GONE;
        Flow flowIsFinishedIn = keyguardTransitionInteractor2.isFinishedIn(keyguardState);
        KeyguardTransitionInteractor keyguardTransitionInteractor3 = this.keyguardTransitionInteractor;
        Edge.Companion companion2 = Edge.Companion;
        Pair pair3 = new Pair(FlowKt.combine(flowIsFinishedIn, keyguardTransitionInteractor3.isInTransition(companion2.create((KeyguardState) null, Scenes.Gone), Edge.Companion.create$default(companion2, null, keyguardState, 1)), new AnonymousClass4(3, null)), "keyguardNotGoneAndNotTransitioningToGone");
        Pair pair4 = new Pair(DeviceEntryFaceAuthRepositoryKt.access$isFalse(this.keyguardTransitionInteractor.isInTransitionWhere(new AnonymousClass5(2, companion, KeyguardState.Companion.class, "deviceIsAsleepInState", "deviceIsAsleepInState(Lcom/android/systemui/keyguard/shared/model/KeyguardState;Lcom/android/compose/animation/scene/ContentKey;)Z", 0))), "deviceNotTransitioningToAsleepState");
        Pair pair5 = new Pair(FlowKt.combine(this.keyguardInteractor.isSecureCameraActive(), this.alternateBouncerInteractor.isVisible(), this.keyguardInteractor.primaryBouncerShowing, new AnonymousClass7(4, null)), "secureCameraNotActiveOrAnyBouncerIsShowing");
        Pair pair6 = new Pair(this.biometricSettingsRepository.isFaceAuthSupportedInCurrentPosture(), "isFaceAuthSupportedInCurrentPosture");
        Pair pair7 = new Pair(DeviceEntryFaceAuthRepositoryKt.access$isFalse(this.biometricSettingsRepository.isCurrentUserInLockdown()), "userHasNotLockedDownDevice");
        Pair pair8 = new Pair(DeviceEntryFaceAuthRepositoryKt.access$isFalse(this.biometricSettingsRepository.getRequiresPrimaryAuthForSecureLockDevice()), "doesNotRequirePrimaryAuthOnBouncerForSecureLockDevice");
        Pair pair9 = new Pair(this.keyguardRepository.isKeyguardShowing(), "isKeyguardShowing");
        StateFlow selectedUser = this.userRepository.getSelectedUser();
        DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3 deviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3 = new DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3(0);
        deviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3.$this_unsafeTransform$inlined = selectedUser;
        VarHandle.storeStoreFence();
        return new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair(deviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3, "userSwitchingNotInProgress"), new Pair(getOplusCanRunFaceAuth(), "oplusCanRunFaceAuth")};
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository
    public boolean getAuthenticatedValue() {
        return ((Boolean) this._isCurrentUserAuthenticated.getValue()).booleanValue();
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository
    public int getAuthenticationStatus() {
        if (this._authenticationStatus.getValue() instanceof ErrorFaceAuthenticationStatus) {
            Object value = this._authenticationStatus.getValue();
            ErrorFaceAuthenticationStatus errorFaceAuthenticationStatus = value instanceof ErrorFaceAuthenticationStatus ? (ErrorFaceAuthenticationStatus) value : null;
            if (errorFaceAuthenticationStatus != null) {
                return errorFaceAuthenticationStatus.getMsgId();
            }
        }
        return -1;
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository
    public StateFlow getCanRunFaceAuth() {
        return this.canRunFaceAuth;
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository
    public Flow getDetectionStatus() {
        return FlowKt.filterNotNull(this._detectionStatus);
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository
    public StateFlow isAuthRunning() {
        return this._isAuthRunning;
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository
    public StateFlow isBypassEnabled() {
        return this.isBypassEnabled;
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository
    public StateFlow isCurrentUserAuthenticated() {
        return this.isCurrentUserAuthenticated;
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository
    public StateFlow isDetectRunning() {
        return this.isDetectRunning;
    }

    public final boolean isFaceAuthRunning() {
        return ((Boolean) this._isAuthRunning.getValue()).booleanValue();
    }

    public final boolean isFaceClass3() {
        return ((Boolean) this.biometricSettingsRepository.isFaceClass3().getValue()).booleanValue();
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository
    public StateFlow isLockedOut() {
        return this.isLockedOut;
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository
    public StateFlow isLockedOutPermanent() {
        return this.isLockedOutPermanent;
    }

    public final boolean isOplusFaceLockedOutPermanent() {
        return ((Boolean) this._isLockedOutPermanent.getValue()).booleanValue();
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository
    public void requestAuthenticate(FaceAuthUiEvent faceAuthUiEvent, boolean z) {
        if (this.pendingAuthenticateRequest.getValue() != null) {
            FaceAuthenticationLogger faceAuthenticationLogger = this.faceAuthLogger;
            AuthenticationRequest authenticationRequest = (AuthenticationRequest) this.pendingAuthenticateRequest.getValue();
            faceAuthenticationLogger.ignoredFaceAuthTrigger(authenticationRequest != null ? authenticationRequest.getUiEvent() : null, "Previously queued trigger skipped due to new request");
        }
        if (((Boolean) this._isAuthRunning.getValue()).booleanValue()) {
            ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mOplusKeyguardUpdateMonitor.updateFaceAuthStateWithRunning(faceAuthUiEvent);
            KgdLogUtil.i(TAG, "requestAuthenticate already running");
        } else {
            this.faceAuthLogger.queueingRequest(faceAuthUiEvent, z);
            this.pendingAuthenticateRequest.setValue(new AuthenticationRequest(faceAuthUiEvent, z));
        }
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository
    public void setCanFaceRun(boolean z) {
        this._oplusCanRunFaceAuth.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository
    public void setIsAuthenticated(boolean z) {
        this._isCurrentUserAuthenticated.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository
    public void setLockedOut(boolean z) {
        this._isLockedOut.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository
    public void setLockedOutPermanent(boolean z) {
        this._isLockedOutPermanent.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository
    /* renamed from: getAuthenticationStatus */
    public Flow mo5709getAuthenticationStatus() {
        return FlowKt.filterNotNull(this._authenticationStatus);
    }
}
