package com.android.systemui.keyguard.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1 implements Flow {
    public /* synthetic */ Ref$ObjectRef $startState$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ BouncerToGoneFlows this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ Ref$ObjectRef $startState$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ BouncerToGoneFlows this$0;

        /* renamed from: com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r10
                com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1$2$1 r0 = (com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1$2$1 r0 = new com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1$2$1
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L39
                if (r2 != r3) goto L32
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$1
                com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1$2$1 r8 = (com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lbf
            L32:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                r8 = 0
                return r8
            L39:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
                r2 = r9
                java.lang.Number r2 = (java.lang.Number) r2
                float r2 = r2.floatValue()
                kotlin.jvm.internal.Ref$ObjectRef r8 = r8.$startState$inlined
                T r8 = r8.element
                com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$StartState r8 = (com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows.StartState) r8
                r4 = 1065353216(0x3f800000, float:1.0)
                float r4 = r4 - r2
                boolean r2 = r8.getWillRunDismissFromKeyguard()
                boolean r5 = r8.isShadeExpanded
                r6 = 9
                if (r2 == 0) goto L6a
                if (r5 == 0) goto L6a
                com.android.systemui.keyguard.shared.model.ScrimAlpha r2 = new com.android.systemui.keyguard.shared.model.ScrimAlpha
                float r5 = r8.getShadeBehindAlpha()
                float r5 = r5 * r4
                float r8 = r8.getShadeNotifAlpha()
                float r8 = r8 * r4
                r2.<init>(r5, r8, r6)
                goto L9b
            L6a:
                boolean r2 = r8.getWillRunDismissFromKeyguard()
                r7 = 0
                if (r2 == 0) goto L7b
                if (r5 != 0) goto L7b
                com.android.systemui.keyguard.shared.model.ScrimAlpha r2 = new com.android.systemui.keyguard.shared.model.ScrimAlpha
                r8 = 15
                r2.<init>(r7, r7, r8)
                goto L9b
            L7b:
                boolean r2 = r8.getLeaveShadeOpen()
                if (r2 == 0) goto L8f
                com.android.systemui.keyguard.shared.model.ScrimAlpha r2 = new com.android.systemui.keyguard.shared.model.ScrimAlpha
                float r4 = r8.getShadeBehindAlpha()
                float r8 = r8.getShadeNotifAlpha()
                r2.<init>(r4, r8, r6)
                goto L9b
            L8f:
                com.android.systemui.keyguard.shared.model.ScrimAlpha r2 = new com.android.systemui.keyguard.shared.model.ScrimAlpha
                float r8 = r8.getBouncerBehindAlpha()
                float r8 = r8 * r4
                r4 = 13
                r2.<init>(r8, r7, r4)
            L9b:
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
                r0.label = r3
                java.lang.Object r8 = r10.emit(r2, r0)
                if (r8 != r1) goto Lbf
                return r1
            Lbf:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$10$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        BouncerToGoneFlows bouncerToGoneFlows = this.this$0;
        Ref$ObjectRef ref$ObjectRef = this.$startState$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = bouncerToGoneFlows;
        anonymousClass2.$startState$inlined = ref$ObjectRef;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
