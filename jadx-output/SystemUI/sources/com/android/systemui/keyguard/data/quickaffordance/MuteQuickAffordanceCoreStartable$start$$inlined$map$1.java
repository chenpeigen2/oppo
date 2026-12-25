package com.android.systemui.keyguard.data.quickaffordance;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MuteQuickAffordanceCoreStartable$start$$inlined$map$1 implements Flow {
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ MuteQuickAffordanceCoreStartable this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ MuteQuickAffordanceCoreStartable this$0;

        /* renamed from: com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:36:0x00d7 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable r0 = r7.this$0
                boolean r1 = r9 instanceof com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r9
                com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1$2$1 r1 = (com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1$2$1 r1 = new com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1$2$1
                r1.<init>(r9)
            L1a:
                java.lang.Object r9 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L3b
                if (r3 != r4) goto L34
                java.lang.Object r7 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r1.L$1
                com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1$2$1 r7 = (com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto Ld8
            L34:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L3b:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
                r9 = r8
                java.util.Map r9 = (java.util.Map) r9
                java.util.Collection r9 = r9.values()
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                boolean r3 = r9 instanceof java.util.Collection
                if (r3 == 0) goto L57
                r3 = r9
                java.util.Collection r3 = (java.util.Collection) r3
                boolean r3 = r3.isEmpty()
                if (r3 == 0) goto L57
                goto La3
            L57:
                java.util.Iterator r9 = r9.iterator()
            L5b:
                boolean r3 = r9.hasNext()
                if (r3 == 0) goto La3
                java.lang.Object r3 = r9.next()
                java.util.List r3 = (java.util.List) r3
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                boolean r5 = r3 instanceof java.util.Collection
                if (r5 == 0) goto L77
                r5 = r3
                java.util.Collection r5 = (java.util.Collection) r5
                boolean r5 = r5.isEmpty()
                if (r5 == 0) goto L77
                goto L5b
            L77:
                java.util.Iterator r3 = r3.iterator()
            L7b:
                boolean r5 = r3.hasNext()
                if (r5 == 0) goto L5b
                java.lang.Object r5 = r3.next()
                com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig r5 = (com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig) r5
                java.lang.String r5 = r5.getKey()
                java.lang.String r6 = "mute"
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
                if (r5 == 0) goto L7b
                com.android.systemui.util.RingerModeTracker r9 = com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable.access$getRingerModeTracker$p(r0)
                androidx.lifecycle.LiveData r9 = r9.getRingerModeInternal()
                androidx.lifecycle.Observer r0 = com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable.access$getObserver$p(r0)
                r9.observeForever(r0)
                goto Lb2
            La3:
                com.android.systemui.util.RingerModeTracker r9 = com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable.access$getRingerModeTracker$p(r0)
                androidx.lifecycle.LiveData r9 = r9.getRingerModeInternal()
                androidx.lifecycle.Observer r0 = com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable.access$getObserver$p(r0)
                r9.removeObserver(r0)
            Lb2:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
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
                if (r7 != r2) goto Ld8
                return r2
            Ld8:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.quickaffordance.MuteQuickAffordanceCoreStartable$start$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        StateFlow stateFlow = this.$this_unsafeTransform$inlined;
        MuteQuickAffordanceCoreStartable muteQuickAffordanceCoreStartable = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = muteQuickAffordanceCoreStartable;
        VarHandle.storeStoreFence();
        Object objCollect = stateFlow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
