package com.oplus.systemui.separate;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSeparateQSManager$qSHostWrapper$1$_get_removeTiles_$lambda$6$$inlined$map$1 implements Flow {
    public /* synthetic */ OplusSeparateQSManager$qSHostWrapper$1$_get_removeTiles_$lambda$6$$inlined$filter$1 $this_unsafeTransform$inlined;
    public /* synthetic */ OplusSeparateQSManager this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.separate.OplusSeparateQSManager$qSHostWrapper$1$_get_removeTiles_$lambda$6$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ OplusSeparateQSManager this$0;

        /* renamed from: com.oplus.systemui.separate.OplusSeparateQSManager$qSHostWrapper$1$_get_removeTiles_$lambda$6$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof com.oplus.systemui.separate.OplusSeparateQSManager$qSHostWrapper$1$_get_removeTiles_$lambda$6$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r10
                com.oplus.systemui.separate.OplusSeparateQSManager$qSHostWrapper$1$_get_removeTiles_$lambda$6$$inlined$map$1$2$1 r0 = (com.oplus.systemui.separate.OplusSeparateQSManager$qSHostWrapper$1$_get_removeTiles_$lambda$6$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.oplus.systemui.separate.OplusSeparateQSManager$qSHostWrapper$1$_get_removeTiles_$lambda$6$$inlined$map$1$2$1 r0 = new com.oplus.systemui.separate.OplusSeparateQSManager$qSHostWrapper$1$_get_removeTiles_$lambda$6$$inlined$map$1$2$1
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L39
                if (r2 != r4) goto L33
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$1
                com.oplus.systemui.separate.OplusSeparateQSManager$qSHostWrapper$1$_get_removeTiles_$lambda$6$$inlined$map$1$2$1 r8 = (com.oplus.systemui.separate.OplusSeparateQSManager$qSHostWrapper$1$_get_removeTiles_$lambda$6$$inlined$map$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto Ld5
            L33:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                return r3
            L39:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
                r2 = r9
                com.oplus.systemui.qs.pipeline.data.repository.RemovedTilesEvent r2 = (com.oplus.systemui.qs.pipeline.data.repository.RemovedTilesEvent) r2
                com.oplus.systemui.separate.OplusSeparateQSManager r8 = r8.this$0
                com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor r8 = com.oplus.systemui.separate.OplusSeparateQSManager.access$getCurrentTilesInteractor$p(r8)
                kotlinx.coroutines.flow.StateFlow r8 = r8.getCurrentTiles()
                java.lang.Object r8 = r8.getValue()
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                r5 = 10
                int r5 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r8, r5)
                int r5 = kotlin.collections.MapsKt__MapsJVMKt.mapCapacity(r5)
                r6 = 16
                if (r5 >= r6) goto L60
                r5 = r6
            L60:
                java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
                r6.<init>(r5)
                java.util.Iterator r8 = r8.iterator()
            L69:
                boolean r5 = r8.hasNext()
                if (r5 == 0) goto L82
                java.lang.Object r5 = r8.next()
                r7 = r5
                com.android.systemui.qs.pipeline.domain.model.TileModel r7 = (com.android.systemui.qs.pipeline.domain.model.TileModel) r7
                com.android.systemui.plugins.qs.QSTile r7 = r7.getTile()
                java.lang.String r7 = r7.getTileSpec()
                r6.put(r7, r5)
                goto L69
            L82:
                java.util.List r8 = r2.getTileSpecs()
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                java.util.Iterator r8 = r8.iterator()
            L91:
                boolean r5 = r8.hasNext()
                if (r5 == 0) goto Lb1
                java.lang.Object r5 = r8.next()
                java.lang.String r5 = (java.lang.String) r5
                java.lang.Object r5 = r6.get(r5)
                com.android.systemui.qs.pipeline.domain.model.TileModel r5 = (com.android.systemui.qs.pipeline.domain.model.TileModel) r5
                if (r5 == 0) goto Laa
                com.android.systemui.plugins.qs.QSTile r5 = r5.getTile()
                goto Lab
            Laa:
                r5 = r3
            Lab:
                if (r5 == 0) goto L91
                r2.add(r5)
                goto L91
            Lb1:
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$0 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$2 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$3 = r8
                r8 = 0
                r0.I$0 = r8
                r0.label = r4
                java.lang.Object r8 = r10.emit(r2, r0)
                if (r8 != r1) goto Ld5
                return r1
            Ld5:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.separate.OplusSeparateQSManager$qSHostWrapper$1$_get_removeTiles_$lambda$6$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        OplusSeparateQSManager$qSHostWrapper$1$_get_removeTiles_$lambda$6$$inlined$filter$1 oplusSeparateQSManager$qSHostWrapper$1$_get_removeTiles_$lambda$6$$inlined$filter$1 = this.$this_unsafeTransform$inlined;
        OplusSeparateQSManager oplusSeparateQSManager = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = oplusSeparateQSManager;
        VarHandle.storeStoreFence();
        Object objCollect = oplusSeparateQSManager$qSHostWrapper$1$_get_removeTiles_$lambda$6$$inlined$filter$1.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
