package com.android.systemui.screencapture.record.camera.domain.interactor;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Size;
import android.view.Surface;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.R;
import com.android.systemui.content.res.TypedArrayExtKt;
import com.android.systemui.screencapture.common.ScreenCaptureStartable;
import com.android.systemui.screencapture.record.camera.data.model.StreamConfiguration;
import com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository;
import com.android.systemui.screencapture.record.camera.shared.model.CameraState;
import com.android.systemui.screencapture.record.shared.ScreenRecordingLogger;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordCameraInteractor implements ScreenCaptureStartable {
    private final MutableStateFlow _cameraBackground;
    private final StateFlow cameraBackground;
    private final List<Integer> cameraBackgroundColors;
    private final StateFlow cameraSubjectBounds;
    private final StateFlow canChangeBackgroundColor;
    private final StateFlow canTap;
    private final CoroutineScope coroutineScope;
    private final MutableStateFlow displayParameters;
    private final Flow errors;
    private final Flow isCameraSupported;
    private final Flow isConnected;
    private final ScreenRecordingLogger logger;
    private final ScreenRecordCameraRepository repository;
    private final ScreenRecordingServiceInteractor screenRecordingServiceInteractor;
    private final StateFlow state;
    private final Flow statelessStreamConfiguration;
    private final StateFlow streamConfiguration;
    private final MutableStateFlow surfaceParameters;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$onTap$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenRecordCameraInteractor.this.onTap(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$start$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScreenRecordCameraInteractor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ScreenRecordCameraInteractor screenRecordCameraInteractor = ScreenRecordCameraInteractor.this;
                this.label = 1;
                if (ScreenRecordCameraInteractor.access$connect(screenRecordCameraInteractor, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$start$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ int I$0;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = ScreenRecordCameraInteractor.this.new AnonymousClass3(continuation);
            anonymousClass3.I$0 = ((Number) obj).intValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                ScreenRecordCameraRepository screenRecordCameraRepository = ScreenRecordCameraInteractor.this.repository;
                this.I$0 = i;
                this.label = 1;
                if (screenRecordCameraRepository.setBackgroundColor(i, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            ScreenRecordCameraInteractor.this.logger.cameraBackgroundChanged(i);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$start$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass4(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = ScreenRecordCameraInteractor.this.new AnonymousClass4(continuation);
            anonymousClass4.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass4) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (z) {
                    ScreenRecordCameraRepository screenRecordCameraRepository = ScreenRecordCameraInteractor.this.repository;
                    int iIntValue = ((Number) ScreenRecordCameraInteractor.this.getCameraBackground().getValue()).intValue();
                    this.Z$0 = z;
                    this.label = 1;
                    if (screenRecordCameraRepository.setBackgroundColor(iIntValue, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ScreenRecordCameraInteractor.this.logger.cameraBackgroundChanged(((Number) ScreenRecordCameraInteractor.this.getCameraBackground().getValue()).intValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$start$5, reason: invalid class name */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass5(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass5 anonymousClass5 = ScreenRecordCameraInteractor.this.new AnonymousClass5(continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((CameraState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CameraState cameraState = (CameraState) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ScreenRecordCameraInteractor.this.logger.cameraStateChanged(cameraState);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$start$6, reason: invalid class name */
    final class AnonymousClass6 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass6(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass6 anonymousClass6 = ScreenRecordCameraInteractor.this.new AnonymousClass6((Continuation) obj3);
            anonymousClass6.L$0 = (CameraSurfaceParameters) obj;
            anonymousClass6.L$1 = (StreamConfiguration) obj2;
            return anonymousClass6.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
        
            if (r7.startStream(r3, r5, r6) == r2) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                com.android.systemui.screencapture.record.camera.domain.interactor.CameraSurfaceParameters r0 = (com.android.systemui.screencapture.record.camera.domain.interactor.CameraSurfaceParameters) r0
                java.lang.Object r1 = r6.L$1
                com.android.systemui.screencapture.record.camera.data.model.StreamConfiguration r1 = (com.android.systemui.screencapture.record.camera.data.model.StreamConfiguration) r1
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r6.label
                r4 = 2
                r5 = 1
                if (r3 == 0) goto L25
                if (r3 == r5) goto L21
                if (r3 != r4) goto L1a
                kotlin.ResultKt.throwOnFailure(r7)
                goto L83
            L1a:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L21:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L68
            L25:
                kotlin.ResultKt.throwOnFailure(r7)
                android.view.Surface r7 = r0.getSurface()
                if (r7 == 0) goto L9f
                android.util.Size r7 = r0.getSize()
                android.util.Size r3 = r1.getCameraStreamSize()
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r3)
                if (r7 != 0) goto L3d
                goto L9f
            L3d:
                com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor r7 = com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor.this
                kotlinx.coroutines.flow.StateFlow r7 = r7.getState()
                java.lang.Object r7 = r7.getValue()
                com.android.systemui.screencapture.record.camera.shared.model.CameraState r3 = com.android.systemui.screencapture.record.camera.shared.model.CameraState.Started
                if (r7 == r3) goto L59
                com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor r7 = com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor.this
                kotlinx.coroutines.flow.StateFlow r7 = r7.getState()
                java.lang.Object r7 = r7.getValue()
                com.android.systemui.screencapture.record.camera.shared.model.CameraState r3 = com.android.systemui.screencapture.record.camera.shared.model.CameraState.Starting
                if (r7 != r3) goto L68
            L59:
                com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor r7 = com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor.this
                r6.L$0 = r0
                r6.L$1 = r1
                r6.label = r5
                java.lang.Object r7 = r7.stopStream(r6)
                if (r7 != r2) goto L68
                goto L82
            L68:
                com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor r7 = com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor.this
                com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository r7 = com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor.access$getRepository$p(r7)
                android.view.Surface r3 = r0.getSurface()
                android.util.Size r5 = r1.getCameraStreamSize()
                r6.L$0 = r0
                r6.L$1 = r1
                r6.label = r4
                java.lang.Object r7 = r7.startStream(r3, r5, r6)
                if (r7 != r2) goto L83
            L82:
                return r2
            L83:
                com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor r6 = com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor.this
                com.android.systemui.screencapture.record.shared.ScreenRecordingLogger r6 = com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor.access$getLogger$p(r6)
                android.view.Surface r7 = r0.getSurface()
                int r7 = r7.hashCode()
                java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
                android.util.Size r0 = r1.getCameraStreamSize()
                r6.startCameraStream(r7, r0)
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L9f:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor.AnonymousClass6.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$stopStream$1, reason: invalid class name and case insensitive filesystem */
    final class C15421 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C15421(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenRecordCameraInteractor.this.stopStream(this);
        }
    }

    public ScreenRecordCameraInteractor(Resources resources, CoroutineScope coroutineScope, ScreenRecordCameraRepository screenRecordCameraRepository, ScreenRecordingServiceInteractor screenRecordingServiceInteractor, ScreenRecordingLogger screenRecordingLogger) throws Resources.NotFoundException {
        this.coroutineScope = coroutineScope;
        this.repository = screenRecordCameraRepository;
        this.screenRecordingServiceInteractor = screenRecordingServiceInteractor;
        this.logger = screenRecordingLogger;
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(R.array.screen_record_color_palette);
        List<Integer> map = TypedArrayExtKt.map(typedArrayObtainTypedArray, new ScreenRecordCameraInteractor$$ExternalSyntheticLambda0());
        typedArrayObtainTypedArray.recycle();
        this.cameraBackgroundColors = map;
        this.errors = screenRecordCameraRepository.getErrors();
        this.state = screenRecordCameraRepository.getState();
        this.isConnected = screenRecordCameraRepository.isConnected();
        this.cameraSubjectBounds = screenRecordCameraRepository.getCameraSubjectBounds();
        int i = 0;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this._cameraBackground = MutableStateFlow;
        this.cameraBackground = MutableStateFlow;
        this.surfaceParameters = StateFlowKt.MutableStateFlow(null);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.displayParameters = MutableStateFlow2;
        StateFlow stateFlowIsConnected = screenRecordCameraRepository.isConnected();
        ScreenRecordCameraInteractor$special$$inlined$map$1 screenRecordCameraInteractor$special$$inlined$map$1 = new ScreenRecordCameraInteractor$special$$inlined$map$1(i);
        screenRecordCameraInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsConnected;
        screenRecordCameraInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        Flow flowFilterNotNull = FlowKt.filterNotNull(FlowExtKt.stateInTraced(screenRecordCameraInteractor$special$$inlined$map$1, "ScreenRecordCameraInteractor#isCameraSupported", coroutineScope, companion.getEagerly(), null));
        this.isCameraSupported = flowFilterNotNull;
        Flow flowCombine = FlowKt.combine(flowFilterNotNull, screenRecordingServiceInteractor.getStatus(), new ScreenRecordCameraInteractor$canTap$1(this, null));
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.FALSE;
        this.canTap = FlowExtKt.stateInTraced(flowCombine, "ScreenRecordCameraInteractor#isOnTapSupported", coroutineScope, eagerly, bool);
        Flow flowTransformLatest = FlowKt.transformLatest(flowFilterNotNull, new ScreenRecordCameraInteractor$special$$inlined$flatMapLatest$1(this, null));
        int i2 = 1;
        ScreenRecordCameraInteractor$special$$inlined$map$1 screenRecordCameraInteractor$special$$inlined$map$12 = new ScreenRecordCameraInteractor$special$$inlined$map$1(i2);
        screenRecordCameraInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowTransformLatest;
        screenRecordCameraInteractor$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.canChangeBackgroundColor = FlowExtKt.stateInTraced(screenRecordCameraInteractor$special$$inlined$map$12, "ScreenRecordCameraInteractor#isBackgroundColorSupported", coroutineScope, companion.getEagerly(), bool);
        StateFlow stateFlowIsConnected2 = screenRecordCameraRepository.isConnected();
        ScreenRecordCameraInteractor$special$$inlined$filter$1 screenRecordCameraInteractor$special$$inlined$filter$1 = new ScreenRecordCameraInteractor$special$$inlined$filter$1(i);
        screenRecordCameraInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = stateFlowIsConnected2;
        VarHandle.storeStoreFence();
        Flow flowCombine2 = FlowKt.combine(screenRecordCameraInteractor$special$$inlined$filter$1, FlowKt.filterNotNull(MutableStateFlow2), new ScreenRecordCameraInteractor$statelessStreamConfiguration$2(this, null));
        ScreenRecordCameraInteractor$special$$inlined$filter$1 screenRecordCameraInteractor$special$$inlined$filter$12 = new ScreenRecordCameraInteractor$special$$inlined$filter$1(i2);
        screenRecordCameraInteractor$special$$inlined$filter$12.$this_unsafeTransform$inlined = flowCombine2;
        VarHandle.storeStoreFence();
        this.statelessStreamConfiguration = screenRecordCameraInteractor$special$$inlined$filter$12;
        this.streamConfiguration = FlowExtKt.stateInTraced(screenRecordCameraInteractor$special$$inlined$filter$12, "ScreenRecordCameraInteractor#optimalCameraStreamSize", coroutineScope, companion.getEagerly(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$connect(com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$connect$1
            if (r0 == 0) goto L16
            r0 = r6
            com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$connect$1 r0 = (com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$connect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$connect$1 r0 = new com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$connect$1
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 == r4) goto L2f
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L69
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = 0
            r0.I$0 = r6
            r0.label = r4
            kotlinx.coroutines.CancellableContinuationImpl r6 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r0)
            r6.<init>(r2, r4)
            r6.initCancellability()
            com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository r2 = r5.repository
            r2.getClass()
            com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$connect$2$1 r2 = new com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$connect$2$1
            r2.<init>()
            r2.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.invokeOnCancellation(r2)
            java.lang.Object r5 = r6.getResult()
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L66
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L66:
            if (r5 != r1) goto L69
            return r1
        L69:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor.access$connect(com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final StateFlow getCameraBackground() {
        return this.cameraBackground;
    }

    public final List<Integer> getCameraBackgroundColors() {
        return this.cameraBackgroundColors;
    }

    public final StateFlow getCameraSubjectBounds() {
        return this.cameraSubjectBounds;
    }

    public final StateFlow getCanChangeBackgroundColor() {
        return this.canChangeBackgroundColor;
    }

    public final StateFlow getCanTap() {
        return this.canTap;
    }

    public final Flow getErrors() {
        return this.errors;
    }

    public final StateFlow getState() {
        return this.state;
    }

    public final StateFlow getStreamConfiguration() {
        return this.streamConfiguration;
    }

    public final Flow isCameraSupported() {
        return this.isCameraSupported;
    }

    public final Flow isConnected() {
        return this.isConnected;
    }

    public final void onDisplayReady(String str, int i) {
        this.displayParameters.setValue(new CameraDisplayParameters(str, i));
    }

    public final void onSurfaceReady(Surface surface, Size size) {
        this.logger.cameraSurfaceReady(Integer.valueOf(surface.hashCode()), size);
        this.surfaceParameters.setValue(new CameraSurfaceParameters(surface, size));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onTap(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$onTap$1 r0 = (com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$onTap$1 r0 = new com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$onTap$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4c
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.flow.StateFlow r5 = r4.canTap
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L4c
            com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository r5 = r4.repository
            r0.label = r3
            java.lang.Object r5 = r5.onTap(r0)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            com.android.systemui.screencapture.record.shared.ScreenRecordingLogger r5 = r4.logger
            kotlinx.coroutines.flow.StateFlow r4 = r4.canTap
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            r5.cameraTapped(r4)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor.onTap(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setBackgroundColor(int i) {
        if (this.cameraBackgroundColors.contains(Integer.valueOf(i)) || i == 0) {
            this._cameraBackground.setValue(Integer.valueOf(i));
        } else {
            Path$$ExternalSyntheticBUOutline0.m("color should be one of cameraBackgroundColors or transparent");
        }
    }

    @Override // com.android.systemui.screencapture.common.ScreenCaptureStartable
    public Object start(Continuation continuation) {
        BuildersKt.launch$default(this.coroutineScope, null, null, new AnonymousClass2(null), 3);
        FlowKt.launchIn(FlowKt.onEach(this.cameraBackground, new AnonymousClass3(null)), this.coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(this.repository.isConnected(), new AnonymousClass4(null)), this.coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(this.state, new AnonymousClass5(null)), this.coroutineScope);
        FlowKt.launchIn(FlowKt.combine(FlowKt.filterNotNull(this.surfaceParameters), FlowKt.filterNotNull(this.statelessStreamConfiguration), new AnonymousClass6(null)), this.coroutineScope);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object stopStream(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor.C15421
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$stopStream$1 r0 = (com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor.C15421) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$stopStream$1 r0 = new com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor$stopStream$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3e
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L30:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository r5 = r4.repository
            r0.label = r3
            java.lang.Object r5 = r5.stopStream(r0)
            if (r5 != r1) goto L3e
            return r1
        L3e:
            com.android.systemui.screencapture.record.shared.ScreenRecordingLogger r4 = r4.logger
            r4.stopCameraStream()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.camera.domain.interactor.ScreenRecordCameraInteractor.stopStream(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
