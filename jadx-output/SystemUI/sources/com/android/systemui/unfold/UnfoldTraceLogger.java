package com.android.systemui.unfold;

import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import com.android.app.tracing.TraceStateLogger;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.systemui.CoreStartable;
import com.android.systemui.unfold.data.repository.FoldStateRepository;
import com.android.systemui.unfold.system.DeviceStateRepository;
import com.android.systemui.util.Utils;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UnfoldTraceLogger implements CoreStartable {
    private final CoroutineScope bgScope;
    private final Context context;
    private final CoroutineContext coroutineContext;
    private final DeviceStateManager deviceStateManager;
    private final DeviceStateRepository deviceStateRepository;
    private final FoldStateRepository foldStateRepository;
    public final boolean isFoldable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.UnfoldTraceLogger$start$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.unfold.UnfoldTraceLogger$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C05851 implements FlowCollector {
            public /* synthetic */ TraceStateLogger $foldUpdateLogger;
            public final /* synthetic */ int $r8$classId;

            public /* synthetic */ C05851(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        this.$foldUpdateLogger.log(((FoldStateRepository.FoldUpdate) obj).name());
                        break;
                    default:
                        this.$foldUpdateLogger.log(((Boolean) obj).booleanValue() ? "folded" : "unfolded");
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UnfoldTraceLogger.this.new AnonymousClass1(continuation);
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
                TraceStateLogger traceStateLogger = new TraceStateLogger("FoldUpdate", false, false, false, 14);
                Flow foldUpdate = UnfoldTraceLogger.this.foldStateRepository.getFoldUpdate();
                C05851 c05851 = new C05851(0);
                c05851.$foldUpdateLogger = traceStateLogger;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(traceStateLogger);
                this.label = 1;
                if (foldUpdate.collect(c05851, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.unfold.UnfoldTraceLogger$start$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.unfold.UnfoldTraceLogger$start$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements FlowCollector {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                TrackTracer.Companion.instantForGroup("unfold", "hingeAngle", (int) ((Number) obj).floatValue());
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UnfoldTraceLogger.this.new AnonymousClass2(continuation);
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
                Flow hingeAngle = UnfoldTraceLogger.this.foldStateRepository.getHingeAngle();
                this.label = 1;
                if (hingeAngle.collect(AnonymousClass1.INSTANCE, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.unfold.UnfoldTraceLogger$start$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UnfoldTraceLogger.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TraceStateLogger traceStateLogger = new TraceStateLogger("FoldedState", false, false, false, 14);
                Flow flowIsFolded = UnfoldTraceLogger.this.deviceStateRepository.isFolded();
                AnonymousClass1.C05851 c05851 = new AnonymousClass1.C05851(i2);
                c05851.$foldUpdateLogger = traceStateLogger;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(traceStateLogger);
                this.label = 1;
                if (flowIsFolded.collect(c05851, this) == coroutine_suspended) {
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

    public UnfoldTraceLogger(Context context, FoldStateRepository foldStateRepository, CoroutineScope coroutineScope, CoroutineContext coroutineContext, DeviceStateRepository deviceStateRepository, DeviceStateManager deviceStateManager) {
        this.context = context;
        this.foldStateRepository = foldStateRepository;
        this.coroutineContext = coroutineContext;
        this.deviceStateRepository = deviceStateRepository;
        this.deviceStateManager = deviceStateManager;
        context.getResources();
        this.isFoldable = Utils.isDeviceFoldable(deviceStateManager);
        this.bgScope = CoroutineScopeKt.plus(coroutineScope, coroutineContext);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (this.isFoldable) {
            CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new AnonymousClass1(null), 7);
            CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new AnonymousClass2(null), 7);
            CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new AnonymousClass3(null), 7);
        }
    }
}
