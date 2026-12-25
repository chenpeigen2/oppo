package com.android.systemui.qs.pipeline.domain.autoaddable;

import com.android.systemui.qs.pipeline.data.repository.TileSpecRepository;
import com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor;
import com.android.systemui.qs.pipeline.domain.model.AutoAddSignal;
import com.android.systemui.qs.pipeline.domain.model.AutoAddTracking;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CellAutoAddable implements AutoAddable {
    public static final Companion Companion = new Companion();
    private static final TileSpec cellTileSpec = TileSpec.Companion.create("cell");
    private final CoroutineDispatcher backgroundDispatcher;
    private final ConnectivityConstants connectivityConstants;
    private final CellTileRestoreProcessor restoreProcessor;
    private final TileSpecRepository tileSpecRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.domain.autoaddable.CellAutoAddable$autoAddSignal$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $userId;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.pipeline.domain.autoaddable.CellAutoAddable$autoAddSignal$1$1, reason: invalid class name and collision with other inner class name */
        public final class C03531 implements FlowCollector {
            public /* synthetic */ FlowCollector $$this$flow;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.$$this$flow.emit(new AutoAddSignal.Remove(CellAutoAddable.cellTileSpec), continuation);
                return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = CellAutoAddable.this.new AnonymousClass1(this.$userId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
        
            if (((kotlinx.coroutines.flow.Flow) r6).collect(r2, r5) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = r5.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r5.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L21
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r6)
                goto L52
            L16:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L1d:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L37
            L21:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.qs.pipeline.domain.autoaddable.CellAutoAddable r6 = com.android.systemui.qs.pipeline.domain.autoaddable.CellAutoAddable.this
                com.android.systemui.qs.pipeline.data.restoreprocessors.CellTileRestoreProcessor r6 = com.android.systemui.qs.pipeline.domain.autoaddable.CellAutoAddable.access$getRestoreProcessor$p(r6)
                int r2 = r5.$userId
                r5.L$0 = r0
                r5.label = r4
                java.lang.Object r6 = r6.restoredWithoutAutoAddedCell(r2, r5)
                if (r6 != r1) goto L37
                goto L51
            L37:
                kotlinx.coroutines.flow.Flow r6 = (kotlinx.coroutines.flow.Flow) r6
                com.android.systemui.qs.pipeline.domain.autoaddable.CellAutoAddable$autoAddSignal$1$1 r2 = new com.android.systemui.qs.pipeline.domain.autoaddable.CellAutoAddable$autoAddSignal$1$1
                r2.<init>()
                r2.$$this$flow = r0
                java.lang.invoke.VarHandle.storeStoreFence()
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r5.L$0 = r0
                r5.label = r3
                java.lang.Object r5 = r6.collect(r2, r5)
                if (r5 != r1) goto L52
            L51:
                return r1
            L52:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.autoaddable.CellAutoAddable.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public CellAutoAddable(ConnectivityConstants connectivityConstants, TileSpecRepository tileSpecRepository, CellTileRestoreProcessor cellTileRestoreProcessor, CoroutineDispatcher coroutineDispatcher) {
        this.connectivityConstants = connectivityConstants;
        this.tileSpecRepository = tileSpecRepository;
        this.restoreProcessor = cellTileRestoreProcessor;
        this.backgroundDispatcher = coroutineDispatcher;
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public Flow autoAddSignal(int i) {
        return FlowKt.flowOn(FlowKt.merge(FlowKt.flowOf(new AutoAddSignal.AddTracking(cellTileSpec)), FlowKt.flow(new AnonymousClass1(i, null))), this.backgroundDispatcher);
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public AutoAddTracking getAutoAddTracking() {
        return AutoAddTracking.Always.INSTANCE;
    }

    @Override // com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public String getDescription() {
        return "CellAutoAddable (" + getAutoAddTracking() + ")";
    }
}
