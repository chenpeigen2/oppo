package com.android.systemui.screenrecord.data.repository;

import android.content.Context;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.screencapture.record.shared.ScreenRecordingLogger;
import com.android.systemui.screenrecord.ScreenRecordLegacyUxControllerImpl;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.screenrecord.service.IScreenRecordingService;
import com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback;
import com.android.systemui.screenrecord.shared.model.ScreenRecording;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingParameters;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenRecordingServiceRepository implements ScreenRecordingStartStopRepository, ScreenRecordRepository {
    public static final Companion Companion = new Companion();
    private final MutableStateFlow _screenRecording;
    private final MutableStateFlow isServiceBound;
    private final ScreenRecordingLogger logger;
    private final Flow screenRecordState;
    private final ScreenRecordUxController screenRecordUxController;
    private final Flow screenRecordings;
    private final Flow service;
    private final ServiceCallback serviceCallback;
    private final Flow serviceFlow;
    private final StateFlow status;
    private final MutableStateFlow statusUpdates;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenrecord.data.repository.ScreenRecordingServiceRepository$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = ScreenRecordingServiceRepository.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ScreenRecordingStatus) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ScreenRecordingStatus screenRecordingStatus = (ScreenRecordingStatus) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (screenRecordingStatus instanceof ScreenRecordingStatus.Started) {
                ScreenRecordingServiceRepository.this.isServiceBound.setValue(Boxing.boxBoolean(true));
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenrecord.data.repository.ScreenRecordingServiceRepository$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
            anonymousClass2.L$0 = (ScreenRecordingStatus) obj;
            anonymousClass2.L$1 = (RecordingService) obj2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ScreenRecordingStatus screenRecordingStatus = (ScreenRecordingStatus) this.L$0;
            RecordingService recordingService = (RecordingService) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return new RecordingContext(screenRecordingStatus, recordingService);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenrecord.data.repository.ScreenRecordingServiceRepository$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = ScreenRecordingServiceRepository.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((RecordingContext) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            RecordingContext recordingContext = (RecordingContext) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ScreenRecordingServiceRepository screenRecordingServiceRepository = ScreenRecordingServiceRepository.this;
            if (recordingContext.getService() != null) {
                ScreenRecordingStatus status = recordingContext.getStatus();
                if (status instanceof ScreenRecordingStatus.Started) {
                    ScreenRecordingParameters parameters = ((ScreenRecordingStatus.Started) recordingContext.getStatus()).getParameters();
                    if (recordingContext.getService().isRecording) {
                        recordingContext.getService().updateParameters(parameters);
                    } else {
                        recordingContext.getService().startRecording(parameters);
                        ((ScreenRecordLegacyUxControllerImpl) screenRecordingServiceRepository.screenRecordUxController).updateState(true);
                        screenRecordingServiceRepository.logger.startScreenRecording(parameters);
                    }
                } else if (status instanceof ScreenRecordingStatus.Stopped) {
                    recordingContext.getService().stopRecording(((ScreenRecordingStatus.Stopped) recordingContext.getStatus()).getReason());
                    ((ScreenRecordLegacyUxControllerImpl) screenRecordingServiceRepository.screenRecordUxController).updateState(false);
                    screenRecordingServiceRepository.logger.stopScreenRecording(((ScreenRecordingStatus.Stopped) recordingContext.getStatus()).getReason());
                } else if (!(status instanceof ScreenRecordingStatus.Starting)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenrecord.data.repository.ScreenRecordingServiceRepository$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(3, (Continuation) obj3);
            anonymousClass4.L$0 = (Throwable) obj2;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Log.e("ScreenRecordingServiceRepository", "Couldn't reach the service", th);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Flow bindServiceAsAFlow(Context context, UserRepository userRepository, Function2 function2) {
            return FlowConflatedKt.conflatedCallbackFlow(new ScreenRecordingServiceRepository$Companion$bindServiceAsAFlow$2(userRepository, context, function2, null));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RecordingContext {
        private final RecordingService service;
        private final ScreenRecordingStatus status;

        public RecordingContext(ScreenRecordingStatus screenRecordingStatus, RecordingService recordingService) {
            this.status = screenRecordingStatus;
            this.service = recordingService;
        }

        public final ScreenRecordingStatus component1() {
            return this.status;
        }

        public final RecordingService component2() {
            return this.service;
        }

        public final RecordingContext copy(ScreenRecordingStatus screenRecordingStatus, RecordingService recordingService) {
            return new RecordingContext(screenRecordingStatus, recordingService);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RecordingContext)) {
                return false;
            }
            RecordingContext recordingContext = (RecordingContext) obj;
            return Intrinsics.areEqual(this.status, recordingContext.status) && Intrinsics.areEqual(this.service, recordingContext.service);
        }

        public final RecordingService getService() {
            return this.service;
        }

        public final ScreenRecordingStatus getStatus() {
            return this.status;
        }

        public final int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            RecordingService recordingService = this.service;
            return iHashCode + (recordingService == null ? 0 : recordingService.hashCode());
        }

        public String toString() {
            return "RecordingContext(status=" + this.status + ", service=" + this.service + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RecordingService {
        public boolean isRecording;
        private final IScreenRecordingService service;

        public RecordingService(IScreenRecordingService iScreenRecordingService) {
            this.service = iScreenRecordingService;
        }

        public final RecordingService copy(IScreenRecordingService iScreenRecordingService) {
            return new RecordingService(iScreenRecordingService);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RecordingService) && Intrinsics.areEqual(this.service, ((RecordingService) obj).service);
        }

        public final int hashCode() {
            IScreenRecordingService iScreenRecordingService = this.service;
            if (iScreenRecordingService == null) {
                return 0;
            }
            return iScreenRecordingService.hashCode();
        }

        public final void startRecording(ScreenRecordingParameters screenRecordingParameters) {
            IScreenRecordingService iScreenRecordingService = this.service;
            if (iScreenRecordingService != null) {
                iScreenRecordingService.startRecording(screenRecordingParameters);
            }
            this.isRecording = true;
        }

        public final void stopRecording(int i) {
            IScreenRecordingService iScreenRecordingService = this.service;
            if (iScreenRecordingService != null) {
                iScreenRecordingService.stopRecording(i);
            }
            this.isRecording = false;
        }

        public String toString() {
            return "RecordingService(service=" + this.service + ")";
        }

        public final void updateParameters(ScreenRecordingParameters screenRecordingParameters) {
            if (!this.isRecording) {
                Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                return;
            }
            IScreenRecordingService iScreenRecordingService = this.service;
            if (iScreenRecordingService != null) {
                iScreenRecordingService.updateParameters(screenRecordingParameters);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ServiceCallback extends IScreenRecordingServiceCallback.Stub {
        public ServiceCallback() {
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
        public void onRecordingInterrupted(int i, int i2) {
            ScreenRecordingServiceRepository.this.stopRecording(i2);
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
        public void onRecordingSaveError(Uri uri, int i) {
            ScreenRecordingServiceRepository.this._screenRecording.setValue(new ScreenRecording.NotSaved(uri, i));
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
        public void onRecordingSaved(Uri uri, Icon icon, int i) {
            ScreenRecordingServiceRepository.this._screenRecording.setValue(new ScreenRecording.Saved(uri, icon, i));
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
        public void onRecordingStarted() {
        }

        @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
        public void onSavingRecording(Uri uri, int i) {
            ScreenRecordingServiceRepository.this._screenRecording.setValue(new ScreenRecording.Saving(uri, i));
        }
    }

    public ScreenRecordingServiceRepository(CoroutineScope coroutineScope, ScreenRecordUxController screenRecordUxController, Flow flow, ScreenRecordingLogger screenRecordingLogger) {
        this.screenRecordUxController = screenRecordUxController;
        this.serviceFlow = flow;
        this.logger = screenRecordingLogger;
        this.serviceCallback = new ServiceCallback();
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.isServiceBound = MutableStateFlow;
        Flow flowPairwiseBy = FlowKt.pairwiseBy(kotlinx.coroutines.flow.FlowKt.transformLatest(kotlinx.coroutines.flow.FlowKt.onEach(MutableStateFlow, new ScreenRecordingServiceRepository$service$1(this, null)), new ScreenRecordingServiceRepository$special$$inlined$flatMapLatest$1(this, null)), new ScreenRecordingServiceRepository$service$3(this, null));
        ScreenRecordingServiceRepository$special$$inlined$map$1 screenRecordingServiceRepository$special$$inlined$map$1 = new ScreenRecordingServiceRepository$special$$inlined$map$1(0);
        screenRecordingServiceRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowPairwiseBy;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateInTraced = FlowExtKt.stateInTraced(screenRecordingServiceRepository$special$$inlined$map$1, "ScreenRecordingServiceInteractor#service", coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.service = stateFlowStateInTraced;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(new ScreenRecordingStatus.Stopped(-1));
        this.statusUpdates = MutableStateFlow2;
        StateFlow stateFlowStateInTraced2 = FlowExtKt.stateInTraced(kotlinx.coroutines.flow.FlowKt.transformLatest(MutableStateFlow2, new ScreenRecordingServiceRepository$special$$inlined$flatMapLatest$2(this, null)), "ScreenRecordingServiceInteractor#status", coroutineScope, companion.getEagerly(), new ScreenRecordingStatus.Stopped(-1));
        this.status = stateFlowStateInTraced2;
        ScreenRecordingServiceRepository$special$$inlined$map$1 screenRecordingServiceRepository$special$$inlined$map$12 = new ScreenRecordingServiceRepository$special$$inlined$map$1(1);
        screenRecordingServiceRepository$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowStateInTraced2;
        VarHandle.storeStoreFence();
        this.screenRecordState = screenRecordingServiceRepository$special$$inlined$map$12;
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._screenRecording = MutableStateFlow3;
        this.screenRecordings = kotlinx.coroutines.flow.FlowKt.filterNotNull(MutableStateFlow3);
        CoroutineTracingKt.launchInTraced(kotlinx.coroutines.flow.FlowKt.m11148catch(kotlinx.coroutines.flow.FlowKt.onEach(kotlinx.coroutines.flow.FlowKt.combine(kotlinx.coroutines.flow.FlowKt.onEach(stateFlowStateInTraced2, new AnonymousClass1(null)), stateFlowStateInTraced, new AnonymousClass2(3, null)), new AnonymousClass3(null)), new AnonymousClass4(3, null)), "ScreenRecordingServiceInteractor#_status", coroutineScope);
    }

    @Deprecated
    public static /* synthetic */ void getScreenRecordState$annotations() {
    }

    @Override // com.android.systemui.screenrecord.data.repository.ScreenRecordRepository
    public Flow getScreenRecordState() {
        return this.screenRecordState;
    }

    public final Flow getScreenRecordings() {
        return this.screenRecordings;
    }

    public final StateFlow getStatus() {
        return this.status;
    }

    @Override // com.android.systemui.screenrecord.data.repository.ScreenRecordingStartStopRepository
    public void startRecording(ScreenRecordingParameters screenRecordingParameters) {
        Object value;
        ScreenRecordingStatus.Started started;
        if (screenRecordingParameters.getDisplayId() == -1) {
            Path$$ExternalSyntheticBUOutline0.m("Provide a valid displayId");
            return;
        }
        MutableStateFlow mutableStateFlow = this.statusUpdates;
        do {
            value = mutableStateFlow.getValue();
            ScreenRecordingStatus screenRecordingStatus = (ScreenRecordingStatus) value;
            started = screenRecordingStatus instanceof ScreenRecordingStatus.Started ? (ScreenRecordingStatus.Started) screenRecordingStatus : null;
            if (started == null) {
                started = new ScreenRecordingStatus.Started(screenRecordingParameters);
            }
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, started));
    }

    /* renamed from: startRecordingDelayed-HG0u8IE, reason: not valid java name */
    public final void m6628startRecordingDelayedHG0u8IE(ScreenRecordingParameters screenRecordingParameters, long j) {
        Object value;
        Object starting;
        MutableStateFlow mutableStateFlow = this.statusUpdates;
        do {
            value = mutableStateFlow.getValue();
            starting = (ScreenRecordingStatus) value;
            if (!(starting instanceof ScreenRecordingStatus.Starting) && !(starting instanceof ScreenRecordingStatus.Started)) {
                starting = new ScreenRecordingStatus.Starting(j, screenRecordingParameters);
            }
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, starting));
    }

    @Override // com.android.systemui.screenrecord.data.repository.ScreenRecordingStartStopRepository
    public final void stopRecording(int i) {
        Object value;
        ScreenRecordingStatus.Stopped stopped;
        MutableStateFlow mutableStateFlow = this.statusUpdates;
        do {
            value = mutableStateFlow.getValue();
            ScreenRecordingStatus screenRecordingStatus = (ScreenRecordingStatus) value;
            stopped = screenRecordingStatus instanceof ScreenRecordingStatus.Stopped ? (ScreenRecordingStatus.Stopped) screenRecordingStatus : null;
            if (stopped == null) {
                stopped = new ScreenRecordingStatus.Stopped(i);
            }
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, stopped));
    }

    public final void updateParameters(Function1 function1) {
        Object value;
        Object objCopy;
        MutableStateFlow mutableStateFlow = this.statusUpdates;
        do {
            value = mutableStateFlow.getValue();
            objCopy = (ScreenRecordingStatus) value;
            if (objCopy instanceof ScreenRecordingStatus.Started) {
                ScreenRecordingStatus.Started started = (ScreenRecordingStatus.Started) objCopy;
                objCopy = started.copy((ScreenRecordingParameters) function1.invoke(started.getParameters()));
            }
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, objCopy));
    }

    public ScreenRecordingServiceRepository(Context context, CoroutineScope coroutineScope, UserRepository userRepository, ScreenRecordUxController screenRecordUxController, ScreenRecordingLogger screenRecordingLogger) {
        this(coroutineScope, screenRecordUxController, Companion.bindServiceAsAFlow(context, userRepository, new ScreenRecordingServiceRepository$Companion$$ExternalSyntheticLambda0()), screenRecordingLogger);
    }
}
