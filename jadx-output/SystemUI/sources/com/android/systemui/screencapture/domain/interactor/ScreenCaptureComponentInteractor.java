package com.android.systemui.screencapture.domain.interactor;

import com.android.systemui.screencapture.common.ScreenCaptureComponent;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import com.android.systemui.screencapture.data.repository.ScreenCaptureComponentRepository;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenCaptureComponentInteractor {
    private final ScreenCaptureComponent.Builder componentBuilder;
    private final CoroutineContext dispatcherContext;
    private final Function0 getFrameDelay;
    private final ScreenCaptureComponentRepository repository;
    private final ScreenCaptureUiInteractor screenCaptureUiInteractor;
    private final ScreenRecordingServiceInteractor screenRecordingServiceInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CapturingContext {
        public final boolean isCapturing;
        private final ScreenCaptureUiState uiState;

        public CapturingContext(ScreenCaptureUiState screenCaptureUiState, boolean z) {
            this.uiState = screenCaptureUiState;
            this.isCapturing = z;
        }

        public final ScreenCaptureUiState component1() {
            return this.uiState;
        }

        public final CapturingContext copy(ScreenCaptureUiState screenCaptureUiState, boolean z) {
            return new CapturingContext(screenCaptureUiState, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CapturingContext)) {
                return false;
            }
            CapturingContext capturingContext = (CapturingContext) obj;
            return Intrinsics.areEqual(this.uiState, capturingContext.uiState) && this.isCapturing == capturingContext.isCapturing;
        }

        public final ScreenCaptureUiState getUiState() {
            return this.uiState;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isCapturing) + (this.uiState.hashCode() * 31);
        }

        public String toString() {
            return "CapturingContext(uiState=" + this.uiState + ", isCapturing=" + this.isCapturing + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.domain.interactor.ScreenCaptureComponentInteractor$initialize$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.domain.interactor.ScreenCaptureComponentInteractor$initialize$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ ScreenCaptureType $type;
            int label;
            final /* synthetic */ ScreenCaptureComponentInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ScreenCaptureComponentInteractor screenCaptureComponentInteractor, ScreenCaptureType screenCaptureType, Continuation continuation) {
                super(2, continuation);
                this.this$0 = screenCaptureComponentInteractor;
                this.$type = screenCaptureType;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$type, continuation);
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
                    ScreenCaptureComponentInteractor screenCaptureComponentInteractor = this.this$0;
                    ScreenCaptureType screenCaptureType = this.$type;
                    this.label = 1;
                    if (ScreenCaptureComponentInteractor.access$initializeForType(screenCaptureComponentInteractor, screenCaptureType, this) == coroutine_suspended) {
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
            AnonymousClass2 anonymousClass2 = ScreenCaptureComponentInteractor.this.new AnonymousClass2(continuation);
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
            Iterator it = ScreenCaptureType.getEntries().iterator();
            while (it.hasNext()) {
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(ScreenCaptureComponentInteractor.this, (ScreenCaptureType) it.next(), null), 3);
            }
            return Unit.INSTANCE;
        }
    }

    public ScreenCaptureComponentInteractor(CoroutineContext coroutineContext, ScreenCaptureComponentRepository screenCaptureComponentRepository, ScreenCaptureComponent.Builder builder, ScreenCaptureUiInteractor screenCaptureUiInteractor, ScreenRecordingServiceInteractor screenRecordingServiceInteractor, Function0 function0) {
        this.dispatcherContext = coroutineContext;
        this.repository = screenCaptureComponentRepository;
        this.componentBuilder = builder;
        this.screenCaptureUiInteractor = screenCaptureUiInteractor;
        this.screenRecordingServiceInteractor = screenRecordingServiceInteractor;
        this.getFrameDelay = function0;
    }

    public static final Object access$initializeForType(ScreenCaptureComponentInteractor screenCaptureComponentInteractor, ScreenCaptureType screenCaptureType, Continuation continuation) {
        Flow flowFlowOf;
        Flow flowOnEach = FlowKt.onEach(screenCaptureComponentInteractor.screenCaptureUiInteractor.uiState(screenCaptureType), new ScreenCaptureComponentInteractor$initializeForType$2(screenCaptureComponentInteractor, screenCaptureType, null));
        int iOrdinal = screenCaptureType.ordinal();
        if (iOrdinal == 0) {
            flowFlowOf = FlowKt.flowOf(Boolean.FALSE);
        } else if (iOrdinal == 1) {
            StateFlow status = screenCaptureComponentInteractor.screenRecordingServiceInteractor.getStatus();
            ScreenCaptureComponentInteractor$initializeForType$$inlined$map$1 screenCaptureComponentInteractor$initializeForType$$inlined$map$1 = new ScreenCaptureComponentInteractor$initializeForType$$inlined$map$1(1);
            screenCaptureComponentInteractor$initializeForType$$inlined$map$1.$this_unsafeTransform$inlined = status;
            VarHandle.storeStoreFence();
            flowFlowOf = screenCaptureComponentInteractor$initializeForType$$inlined$map$1;
        } else {
            if (iOrdinal != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            flowFlowOf = FlowKt.flowOf(Boolean.FALSE);
        }
        Flow flowCombine = FlowKt.combine(flowOnEach, flowFlowOf, new ScreenCaptureComponentInteractor$initializeForType$3(3, null));
        ScreenCaptureComponentInteractor$initializeForType$$inlined$map$1 screenCaptureComponentInteractor$initializeForType$$inlined$map$12 = new ScreenCaptureComponentInteractor$initializeForType$$inlined$map$1(0);
        screenCaptureComponentInteractor$initializeForType$$inlined$map$12.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        Flow flowDebounce = FlowKt.debounce(FlowKt.distinctUntilChanged(screenCaptureComponentInteractor$initializeForType$$inlined$map$12), ((Number) screenCaptureComponentInteractor.getFrameDelay.invoke()).longValue());
        ScreenCaptureComponentInteractor$initializeForType$5 screenCaptureComponentInteractor$initializeForType$5 = new ScreenCaptureComponentInteractor$initializeForType$5();
        screenCaptureComponentInteractor$initializeForType$5.this$0 = screenCaptureComponentInteractor;
        screenCaptureComponentInteractor$initializeForType$5.$type = screenCaptureType;
        VarHandle.storeStoreFence();
        Object objCollect = flowDebounce.collect(screenCaptureComponentInteractor$initializeForType$5, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final Object initialize(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final StateFlow screenCaptureComponent(ScreenCaptureType screenCaptureType) {
        return this.repository.screenCaptureComponent(screenCaptureType);
    }

    public ScreenCaptureComponentInteractor(CoroutineContext coroutineContext, ScreenCaptureComponentRepository screenCaptureComponentRepository, ScreenCaptureComponent.Builder builder, ScreenCaptureUiInteractor screenCaptureUiInteractor, ScreenRecordingServiceInteractor screenRecordingServiceInteractor) {
        this(coroutineContext, screenCaptureComponentRepository, builder, screenCaptureUiInteractor, screenRecordingServiceInteractor, new ScreenCaptureComponentInteractor$$ExternalSyntheticLambda0());
    }
}
