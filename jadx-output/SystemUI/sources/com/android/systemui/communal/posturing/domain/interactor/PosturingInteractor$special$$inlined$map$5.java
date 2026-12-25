package com.android.systemui.communal.posturing.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PosturingInteractor$special$$inlined$map$5 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ PosturingInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$special$$inlined$map$5$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ PosturingInteractor this$0;

        /* renamed from: com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$special$$inlined$map$5$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor r0 = r7.this$0
                boolean r1 = r9 instanceof com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$special$$inlined$map$5.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r9
                com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$special$$inlined$map$5$2$1 r1 = (com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$special$$inlined$map$5.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$special$$inlined$map$5$2$1 r1 = new com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$special$$inlined$map$5$2$1
                r1.<init>(r9)
            L1a:
                java.lang.Object r9 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L3a
                if (r3 != r4) goto L33
                java.lang.Object r7 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r1.L$1
                com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$special$$inlined$map$5$2$1 r7 = (com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$special$$inlined$map$5.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L9f
            L33:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L3a:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
                r9 = r8
                kotlin.Pair r9 = (kotlin.Pair) r9
                java.lang.Object r3 = r9.component1()
                com.android.systemui.communal.posturing.domain.model.AggregatedConfidenceState r3 = (com.android.systemui.communal.posturing.domain.model.AggregatedConfidenceState) r3
                java.lang.Object r9 = r9.component2()
                com.android.systemui.communal.posturing.domain.model.AggregatedConfidenceState r9 = (com.android.systemui.communal.posturing.domain.model.AggregatedConfidenceState) r9
                boolean r5 = com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor.access$isStationary(r0, r3)
                boolean r0 = com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor.access$isInOrientation(r0, r9)
                if (r5 == 0) goto L5d
                if (r0 == 0) goto L5d
                com.android.systemui.communal.posturing.shared.model.PosturedState$Postured r9 = com.android.systemui.communal.posturing.shared.model.PosturedState.Postured.INSTANCE
                goto L7b
            L5d:
                float r3 = r3.getLatestConfidence()
                r6 = 1061997773(0x3f4ccccd, float:0.8)
                int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                if (r3 < 0) goto L76
                float r9 = r9.getLatestConfidence()
                int r9 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
                if (r9 < 0) goto L76
                com.android.systemui.communal.posturing.shared.model.PosturedState$MayBePostured r9 = new com.android.systemui.communal.posturing.shared.model.PosturedState$MayBePostured
                r9.<init>(r5, r0)
                goto L7b
            L76:
                com.android.systemui.communal.posturing.shared.model.PosturedState$NotPostured r9 = new com.android.systemui.communal.posturing.shared.model.PosturedState$NotPostured
                r9.<init>(r5, r0)
            L7b:
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r1.L$0 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r0
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r1.L$2 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r1.L$3 = r8
                r8 = 0
                r1.I$0 = r8
                r1.label = r4
                java.lang.Object r7 = r7.emit(r9, r1)
                if (r7 != r2) goto L9f
                return r2
            L9f:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$special$$inlined$map$5.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        PosturingInteractor posturingInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = posturingInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
