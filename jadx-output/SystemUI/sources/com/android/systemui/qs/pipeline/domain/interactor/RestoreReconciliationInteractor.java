package com.android.systemui.qs.pipeline.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.data.model.RestoreProcessor;
import com.android.systemui.qs.pipeline.data.repository.AutoAddRepository;
import com.android.systemui.qs.pipeline.data.repository.QSSettingsRestoredRepository;
import com.android.systemui.qs.pipeline.data.repository.TileSpecRepository;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RestoreReconciliationInteractor {
    private final CoroutineScope applicationScope;
    private final AutoAddRepository autoAddRepository;
    private final CoroutineDispatcher backgroundDispatcher;
    private final QSPipelineLogger qsPipelineLogger;
    private final QSSettingsRestoredRepository qsSettingsRestoredRepository;
    private final Set<RestoreProcessor> restoreProcessors;
    private final TileSpecRepository tileSpecRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.domain.interactor.RestoreReconciliationInteractor$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.pipeline.domain.interactor.RestoreReconciliationInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        final class C03581 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ RestoreReconciliationInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03581(RestoreReconciliationInteractor restoreReconciliationInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = restoreReconciliationInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03581 c03581 = new C03581(this.this$0, continuation);
                c03581.L$0 = obj;
                return c03581;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03581) create((RestoreData) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                RestoreData restoreData = (RestoreData) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AutoAddRepository autoAddRepository = this.this$0.autoAddRepository;
                    int userId = restoreData.getUserId();
                    this.L$0 = restoreData;
                    this.label = 1;
                    obj = autoAddRepository.autoAddedTiles(userId, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Flow flowTake = FlowKt.take((Flow) obj, 1);
                RestoreReconciliationInteractor$start$1$1$invokeSuspend$$inlined$map$1 restoreReconciliationInteractor$start$1$1$invokeSuspend$$inlined$map$1 = new RestoreReconciliationInteractor$start$1$1$invokeSuspend$$inlined$map$1();
                restoreReconciliationInteractor$start$1$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowTake;
                restoreReconciliationInteractor$start$1$1$invokeSuspend$$inlined$map$1.$data$inlined = restoreData;
                VarHandle.storeStoreFence();
                return restoreReconciliationInteractor$start$1$1$invokeSuspend$$inlined$map$1;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.pipeline.domain.interactor.RestoreReconciliationInteractor$start$1$2, reason: invalid class name */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ RestoreReconciliationInteractor this$0;

            /* JADX WARN: Code restructure failed: missing block: B:24:0x00e5, code lost:
            
                if (r11.preProcessRestore(r5, r3) == r1) goto L39;
             */
            /* JADX WARN: Code restructure failed: missing block: B:32:0x0134, code lost:
            
                if (r0.reconcileRestore(r6, r3) != r1) goto L34;
             */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x0178, code lost:
            
                if (r5.postProcessRestore(r11, r3) == r1) goto L39;
             */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00be  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0100  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x014c  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x0191  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00e5 -> B:26:0x00e9). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0178 -> B:40:0x017b). Please report as a decompilation issue!!! */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(kotlin.Pair r17, kotlin.coroutines.Continuation r18) {
                /*
                    Method dump skipped, instructions count: 404
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.interactor.RestoreReconciliationInteractor.AnonymousClass1.AnonymousClass2.emit(kotlin.Pair, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RestoreReconciliationInteractor.this.new AnonymousClass1(continuation);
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
                Flow flowFlatMapConcat = FlowKt.flatMapConcat(RestoreReconciliationInteractor.this.qsSettingsRestoredRepository.getRestoreData(), new C03581(RestoreReconciliationInteractor.this, null));
                RestoreReconciliationInteractor restoreReconciliationInteractor = RestoreReconciliationInteractor.this;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = restoreReconciliationInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowFlatMapConcat.collect(anonymousClass2, this) == coroutine_suspended) {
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

    public RestoreReconciliationInteractor(TileSpecRepository tileSpecRepository, AutoAddRepository autoAddRepository, QSSettingsRestoredRepository qSSettingsRestoredRepository, Set<RestoreProcessor> set, QSPipelineLogger qSPipelineLogger, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.tileSpecRepository = tileSpecRepository;
        this.autoAddRepository = autoAddRepository;
        this.qsSettingsRestoredRepository = qSSettingsRestoredRepository;
        this.restoreProcessors = set;
        this.qsPipelineLogger = qSPipelineLogger;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
    }

    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.backgroundDispatcher, null, new AnonymousClass1(null), 5);
    }
}
