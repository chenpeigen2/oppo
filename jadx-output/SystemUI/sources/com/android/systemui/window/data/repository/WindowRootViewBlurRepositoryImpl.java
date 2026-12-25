package com.android.systemui.window.data.repository;

import android.view.CrossWindowBlurListeners;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WindowRootViewBlurRepositoryImpl implements WindowRootViewBlurRepository {
    public static final Companion Companion = new Companion();
    public static final String TAG = "WindowRootViewBlurRepository";
    private Consumer<Integer> blurAppliedListener;
    private final MutableStateFlow blurRequestedByShade;
    private final Executor executor;
    private final StateFlow isBlurSupported;
    private final MutableStateFlow scaleRequestedByShade;
    private final CoroutineScope scope;
    private final MutableStateFlow trackingShadeMotion;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.window.data.repository.WindowRootViewBlurRepositoryImpl$isBlurSupported$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CrossWindowBlurListeners $crossWindowBlurListeners;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ WindowRootViewBlurRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CrossWindowBlurListeners crossWindowBlurListeners, WindowRootViewBlurRepositoryImpl windowRootViewBlurRepositoryImpl, Continuation continuation) {
            super(2, continuation);
            this.$crossWindowBlurListeners = crossWindowBlurListeners;
            this.this$0 = windowRootViewBlurRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$crossWindowBlurListeners, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WindowRootViewBlurRepositoryImpl windowRootViewBlurRepositoryImpl = this.this$0;
                WindowRootViewBlurRepositoryImpl$isBlurSupported$1$sendUpdate$1 windowRootViewBlurRepositoryImpl$isBlurSupported$1$sendUpdate$1 = new WindowRootViewBlurRepositoryImpl$isBlurSupported$1$sendUpdate$1();
                windowRootViewBlurRepositoryImpl$isBlurSupported$1$sendUpdate$1.$$this$conflatedCallbackFlow = producerScope;
                windowRootViewBlurRepositoryImpl$isBlurSupported$1$sendUpdate$1.this$0 = windowRootViewBlurRepositoryImpl;
                VarHandle.storeStoreFence();
                this.$crossWindowBlurListeners.addListener(windowRootViewBlurRepositoryImpl.executor, windowRootViewBlurRepositoryImpl$isBlurSupported$1$sendUpdate$1);
                windowRootViewBlurRepositoryImpl$isBlurSupported$1$sendUpdate$1.accept(Boxing.boxBoolean(this.$crossWindowBlurListeners.isCrossWindowBlurEnabled()));
                CrossWindowBlurListeners crossWindowBlurListeners = this.$crossWindowBlurListeners;
                WindowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda0 windowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda0 = new WindowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda0();
                windowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda0.f$0 = crossWindowBlurListeners;
                windowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda0.f$1 = windowRootViewBlurRepositoryImpl$isBlurSupported$1$sendUpdate$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(windowRootViewBlurRepositoryImpl$isBlurSupported$1$sendUpdate$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, windowRootViewBlurRepositoryImpl$isBlurSupported$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public WindowRootViewBlurRepositoryImpl(CrossWindowBlurListeners crossWindowBlurListeners, Executor executor, CoroutineScope coroutineScope) {
        this.executor = executor;
        this.scope = coroutineScope;
        Boolean bool = Boolean.FALSE;
        this.trackingShadeMotion = StateFlowKt.MutableStateFlow(bool);
        this.blurRequestedByShade = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));
        this.scaleRequestedByShade = StateFlowKt.MutableStateFlow(Float.valueOf(1.0f));
        this.isBlurSupported = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(crossWindowBlurListeners, this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), bool);
    }

    @Override // com.android.systemui.window.data.repository.WindowRootViewBlurRepository
    public Consumer<Integer> getBlurAppliedListener() {
        return this.blurAppliedListener;
    }

    @Override // com.android.systemui.window.data.repository.WindowRootViewBlurRepository
    public MutableStateFlow getBlurRequestedByShade() {
        return this.blurRequestedByShade;
    }

    @Override // com.android.systemui.window.data.repository.WindowRootViewBlurRepository
    public MutableStateFlow getScaleRequestedByShade() {
        return this.scaleRequestedByShade;
    }

    @Override // com.android.systemui.window.data.repository.WindowRootViewBlurRepository
    public MutableStateFlow getTrackingShadeMotion() {
        return this.trackingShadeMotion;
    }

    @Override // com.android.systemui.window.data.repository.WindowRootViewBlurRepository
    public StateFlow isBlurSupported() {
        return this.isBlurSupported;
    }

    @Override // com.android.systemui.window.data.repository.WindowRootViewBlurRepository
    public void setBlurAppliedListener(Consumer<Integer> consumer) {
        this.blurAppliedListener = consumer;
    }
}
