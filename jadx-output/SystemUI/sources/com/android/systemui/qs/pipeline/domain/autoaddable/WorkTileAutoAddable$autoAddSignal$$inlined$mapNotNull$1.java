package com.android.systemui.qs.pipeline.domain.autoaddable;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ int $userId$inlined;
    public /* synthetic */ WorkTileAutoAddable this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ int $userId$inlined;
        public /* synthetic */ WorkTileAutoAddable this$0;

        /* renamed from: com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1$2$1, reason: invalid class name */
        /* loaded from: classes6.dex */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
            /*
                r10 = this;
                com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable r0 = r10.this$0
                boolean r1 = r12 instanceof com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r12
                com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1$2$1 r1 = (com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1$2$1 r1 = new com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1$2$1
                r1.<init>(r12)
            L1a:
                java.lang.Object r12 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 0
                r5 = 1
                if (r3 == 0) goto L3f
                if (r3 != r5) goto L39
                java.lang.Object r10 = r1.L$4
                com.android.systemui.qs.pipeline.domain.model.AutoAddSignal$RemoveTracking r10 = (com.android.systemui.qs.pipeline.domain.model.AutoAddSignal.RemoveTracking) r10
                java.lang.Object r10 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                java.lang.Object r10 = r1.L$1
                com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1$2$1 r10 = (com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r10
                kotlin.ResultKt.throwOnFailure(r12)
                goto Lcd
            L39:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
                return r4
            L3f:
                kotlin.ResultKt.throwOnFailure(r12)
                kotlinx.coroutines.flow.FlowCollector r12 = r10.$this_unsafeFlow
                r3 = r11
                kotlin.Unit r3 = (kotlin.Unit) r3
                com.android.systemui.settings.UserTracker r3 = com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable.access$getUserTracker$p(r0)
                java.util.List r3 = r3.getUserProfiles()
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                boolean r6 = r3 instanceof java.util.Collection
                if (r6 == 0) goto L5f
                r7 = r3
                java.util.Collection r7 = (java.util.Collection) r7
                boolean r7 = r7.isEmpty()
                if (r7 == 0) goto L5f
                goto La1
            L5f:
                java.util.Iterator r7 = r3.iterator()
            L63:
                boolean r8 = r7.hasNext()
                if (r8 == 0) goto La1
                java.lang.Object r8 = r7.next()
                android.content.pm.UserInfo r8 = (android.content.pm.UserInfo) r8
                int r8 = r8.id
                int r9 = r10.$userId$inlined
                if (r8 != r9) goto L63
                if (r6 == 0) goto L81
                r10 = r3
                java.util.Collection r10 = (java.util.Collection) r10
                boolean r10 = r10.isEmpty()
                if (r10 == 0) goto L81
                goto L98
            L81:
                java.util.Iterator r10 = r3.iterator()
            L85:
                boolean r3 = r10.hasNext()
                if (r3 == 0) goto L98
                java.lang.Object r3 = r10.next()
                android.content.pm.UserInfo r3 = (android.content.pm.UserInfo) r3
                boolean r3 = r3.isManagedProfile()
                if (r3 == 0) goto L85
                goto La1
            L98:
                com.android.systemui.qs.pipeline.domain.model.AutoAddSignal$RemoveTracking r4 = new com.android.systemui.qs.pipeline.domain.model.AutoAddSignal$RemoveTracking
                com.android.systemui.qs.pipeline.shared.TileSpec r10 = com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable.access$getSpec$p(r0)
                r4.<init>(r10)
            La1:
                if (r4 == 0) goto Lcd
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r1.L$0 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r1.L$2 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r1.L$3 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r1.L$4 = r10
                r10 = 0
                r1.I$0 = r10
                r1.label = r5
                java.lang.Object r10 = r12.emit(r4, r1)
                if (r10 != r2) goto Lcd
                return r2
            Lcd:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.autoaddable.WorkTileAutoAddable$autoAddSignal$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        WorkTileAutoAddable workTileAutoAddable = this.this$0;
        int i = this.$userId$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = workTileAutoAddable;
        anonymousClass2.$userId$inlined = i;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
