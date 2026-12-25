package com.android.systemui.haptics.msdl.qs;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileHapticsViewModel$special$$inlined$transform$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Flow $this_transform;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TileHapticsViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$special$$inlined$transform$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ FlowCollector $$this$flow;
        public /* synthetic */ TileHapticsViewModel this$0;

        /* renamed from: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$special$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01911 extends ContinuationImpl {
            int I$0;
            int I$1;
            int I$2;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            public C01911(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$special$$inlined$transform$1.AnonymousClass1.C01911
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$special$$inlined$transform$1$1$1 r0 = (com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$special$$inlined$transform$1.AnonymousClass1.C01911) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$special$$inlined$transform$1$1$1 r0 = new com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$special$$inlined$transform$1$1$1
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L3c
                if (r2 != r3) goto L35
                java.lang.Object r5 = r0.L$3
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$TileHapticsState r5 = (com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.TileHapticsState) r5
                java.lang.Object r5 = r0.L$2
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r0.L$1
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L98
            L35:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L3c:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r7 = r5.$$this$flow
                r2 = r6
                com.android.systemui.util.kotlin.WithPrev r2 = (com.android.systemui.util.kotlin.WithPrev) r2
                java.lang.Object r4 = r2.previousValue
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                java.lang.Object r2 = r2.newValue
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel r5 = r5.this$0
                boolean r5 = com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.access$getCanPlayToggleHaptics(r5)
                if (r5 != 0) goto L5f
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$TileHapticsState r5 = com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.TileHapticsState.NO_HAPTICS
                goto L70
            L5f:
                r5 = 2
                if (r4 != r3) goto L67
                if (r2 != r5) goto L67
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$TileHapticsState r5 = com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.TileHapticsState.TOGGLE_ON
                goto L70
            L67:
                if (r4 != r5) goto L6e
                if (r2 != r3) goto L6e
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$TileHapticsState r5 = com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.TileHapticsState.TOGGLE_OFF
                goto L70
            L6e:
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$TileHapticsState r5 = com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.TileHapticsState.NO_HAPTICS
            L70:
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$0 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$2 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$3 = r6
                r6 = 0
                r0.I$0 = r6
                r0.I$1 = r4
                r0.I$2 = r2
                r0.label = r3
                java.lang.Object r5 = r7.emit(r5, r0)
                if (r5 != r1) goto L98
                return r1
            L98:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$special$$inlined$transform$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TileHapticsViewModel$special$$inlined$transform$1(Flow flow, Continuation continuation, TileHapticsViewModel tileHapticsViewModel) {
        super(2, continuation);
        this.$this_transform = flow;
        this.this$0 = tileHapticsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TileHapticsViewModel$special$$inlined$transform$1 tileHapticsViewModel$special$$inlined$transform$1 = new TileHapticsViewModel$special$$inlined$transform$1(this.$this_transform, continuation, this.this$0);
        tileHapticsViewModel$special$$inlined$transform$1.L$0 = obj;
        return tileHapticsViewModel$special$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TileHapticsViewModel$special$$inlined$transform$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flow = this.$this_transform;
            TileHapticsViewModel tileHapticsViewModel = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = tileHapticsViewModel;
            anonymousClass1.$$this$flow = flowCollector;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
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
