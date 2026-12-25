package com.android.systemui.communal.data.repository;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ContextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ ContextualSetupRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.data.repository.ContextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ ContextualSetupRepositoryImpl this$0;

        /* renamed from: com.android.systemui.communal.data.repository.ContextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.systemui.communal.data.repository.ContextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.systemui.communal.data.repository.ContextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1$2$1 r0 = (com.android.systemui.communal.data.repository.ContextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.communal.data.repository.ContextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1$2$1 r0 = new com.android.systemui.communal.data.repository.ContextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.android.systemui.communal.data.repository.ContextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1$2$1 r7 = (com.android.systemui.communal.data.repository.ContextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L90
            L31:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L38:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                r2 = r8
                java.lang.String r2 = (java.lang.String) r2
                com.android.systemui.communal.data.repository.SetupState$Companion r4 = com.android.systemui.communal.data.repository.SetupState.Companion
                com.android.systemui.communal.data.repository.SetupState r2 = r4.deserialize(r2)
                boolean r4 = r2 instanceof com.android.systemui.communal.data.repository.SetupState.Snoozed
                if (r4 == 0) goto L6c
                r4 = r2
                com.android.systemui.communal.data.repository.SetupState$Snoozed r4 = (com.android.systemui.communal.data.repository.SetupState.Snoozed) r4
                java.time.Instant r4 = r4.getExpirationTime()
                com.android.systemui.communal.data.repository.ContextualSetupRepositoryImpl r7 = r7.this$0
                com.android.systemui.util.time.SystemClock r7 = com.android.systemui.communal.data.repository.ContextualSetupRepositoryImpl.access$getSystemClock$p(r7)
                com.android.systemui.util.time.SystemClockImpl r7 = (com.android.systemui.util.time.SystemClockImpl) r7
                r7.getClass()
                long r5 = java.lang.System.currentTimeMillis()
                java.time.Instant r7 = java.time.Instant.ofEpochMilli(r5)
                int r7 = r4.compareTo(r7)
                if (r7 > 0) goto L6c
                com.android.systemui.communal.data.repository.SetupState$NotStarted r2 = com.android.systemui.communal.data.repository.SetupState.NotStarted.INSTANCE
            L6c:
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$0 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$2 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$3 = r7
                r7 = 0
                r0.I$0 = r7
                r0.label = r3
                java.lang.Object r7 = r9.emit(r2, r0)
                if (r7 != r1) goto L90
                return r1
            L90:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.data.repository.ContextualSetupRepositoryImpl$setupState$lambda$1$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        ContextualSetupRepositoryImpl contextualSetupRepositoryImpl = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = contextualSetupRepositoryImpl;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
