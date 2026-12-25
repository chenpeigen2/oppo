package com.oplus.systemui.qs.pipeline.data.event;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CustomizeModifyQsTilesEvent$modifyTilesSignal$$inlined$mapNotNull$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.pipeline.data.event.CustomizeModifyQsTilesEvent$modifyTilesSignal$$inlined$mapNotNull$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.oplus.systemui.qs.pipeline.data.event.CustomizeModifyQsTilesEvent$modifyTilesSignal$$inlined$mapNotNull$1$2$1, reason: invalid class name */
        /* loaded from: classes8.dex */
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
                boolean r0 = r10 instanceof com.oplus.systemui.qs.pipeline.data.event.CustomizeModifyQsTilesEvent$modifyTilesSignal$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r10
                com.oplus.systemui.qs.pipeline.data.event.CustomizeModifyQsTilesEvent$modifyTilesSignal$$inlined$mapNotNull$1$2$1 r0 = (com.oplus.systemui.qs.pipeline.data.event.CustomizeModifyQsTilesEvent$modifyTilesSignal$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.oplus.systemui.qs.pipeline.data.event.CustomizeModifyQsTilesEvent$modifyTilesSignal$$inlined$mapNotNull$1$2$1 r0 = new com.oplus.systemui.qs.pipeline.data.event.CustomizeModifyQsTilesEvent$modifyTilesSignal$$inlined$mapNotNull$1$2$1
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L3d
                if (r2 != r4) goto L37
                java.lang.Object r8 = r0.L$4
                com.oplus.systemui.qs.pipeline.data.model.TileModifySignal r8 = (com.oplus.systemui.qs.pipeline.data.model.TileModifySignal) r8
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$1
                com.oplus.systemui.qs.pipeline.data.event.CustomizeModifyQsTilesEvent$modifyTilesSignal$$inlined$mapNotNull$1$2$1 r8 = (com.oplus.systemui.qs.pipeline.data.event.CustomizeModifyQsTilesEvent$modifyTilesSignal$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lc8
            L37:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                return r3
            L3d:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r8 = r8.$this_unsafeFlow
                r10 = r9
                java.lang.String r10 = (java.lang.String) r10
                java.lang.String r2 = "-"
                java.lang.String[] r2 = new java.lang.String[]{r2}
                r5 = 2
                java.util.List r2 = kotlin.text.StringsKt__StringsKt.split$default(r10, r2, r5, r5)
                int r6 = r2.size()
                r7 = 0
                if (r6 == r5) goto L65
                java.lang.String r2 = "Invalid element format: "
                java.lang.String r10 = android.support.v4.content.FileProvider$$ExternalSyntheticOutline0.m(r2, r10)
                r2 = 12
                java.lang.String r5 = "CustomizeModifyQsTilesEvent"
                com.oplusos.systemui.common.util.LogUtil.w$default(r5, r10, r3, r3, r2)
                goto L9d
            L65:
                java.lang.Object r10 = r2.get(r4)
                java.lang.String r10 = (java.lang.String) r10
                boolean r10 = java.lang.Boolean.parseBoolean(r10)
                if (r10 == 0) goto L8a
                com.oplus.systemui.qs.pipeline.data.model.TileModifySignal$Remove r10 = new com.oplus.systemui.qs.pipeline.data.model.TileModifySignal$Remove
                com.android.systemui.qs.pipeline.shared.TileSpec$Companion r3 = com.android.systemui.qs.pipeline.shared.TileSpec.Companion
                java.lang.Object r2 = r2.get(r7)
                java.lang.String r2 = (java.lang.String) r2
                com.android.systemui.qs.pipeline.shared.TileSpec r2 = r3.create(r2)
                java.util.Set r2 = kotlin.collections.SetsKt__SetsJVMKt.setOf(r2)
                java.util.Collection r2 = (java.util.Collection) r2
                r10.<init>(r2)
            L88:
                r3 = r10
                goto L9d
            L8a:
                com.oplus.systemui.qs.pipeline.data.model.TileModifySignal$Add r10 = new com.oplus.systemui.qs.pipeline.data.model.TileModifySignal$Add
                com.android.systemui.qs.pipeline.shared.TileSpec$Companion r3 = com.android.systemui.qs.pipeline.shared.TileSpec.Companion
                java.lang.Object r2 = r2.get(r7)
                java.lang.String r2 = (java.lang.String) r2
                com.android.systemui.qs.pipeline.shared.TileSpec r2 = r3.create(r2)
                r3 = -1
                r10.<init>(r2, r3)
                goto L88
            L9d:
                if (r3 == 0) goto Lc8
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$0 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r10
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$2 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$3 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)
                r0.L$4 = r9
                r0.I$0 = r7
                r0.label = r4
                java.lang.Object r8 = r8.emit(r3, r0)
                if (r8 != r1) goto Lc8
                return r1
            Lc8:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.pipeline.data.event.CustomizeModifyQsTilesEvent$modifyTilesSignal$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
