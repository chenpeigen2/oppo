package com.android.systemui.statusbar.policy.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ZenModeInteractor$special$$inlined$map$3 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ Object this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$special$$inlined$map$3$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ ZenModeInteractor this$0;

        /* renamed from: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$special$$inlined$map$3$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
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

        /* JADX WARN: Code restructure failed: missing block: B:21:0x00c5, code lost:
        
            if (r9.emit(r10, r0) == r1) goto L22;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$special$$inlined$map$3.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r10
                com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$special$$inlined$map$3$2$1 r0 = (com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$special$$inlined$map$3$2$1 r0 = new com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$special$$inlined$map$3$2$1
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L5a
                if (r2 == r4) goto L3c
                if (r2 != r3) goto L36
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$1
                com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$special$$inlined$map$3$2$1 r8 = (com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lc8
            L36:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                return r5
            L3c:
                int r8 = r0.I$0
                java.lang.Object r9 = r0.L$6
                java.util.List r9 = (java.util.List) r9
                java.lang.Object r9 = r0.L$5
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                java.lang.Object r9 = r0.L$4
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r2 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                java.lang.Object r4 = r0.L$2
                java.lang.Object r6 = r0.L$1
                com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$special$$inlined$map$3$2$1 r6 = (com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r6
                java.lang.Object r7 = r0.L$0
                kotlin.ResultKt.throwOnFailure(r10)
                goto L9f
            L5a:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
                r2 = r9
                java.util.List r2 = (java.util.List) r2
                com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor r8 = r8.this$0
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$0 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$2 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$3 = r6
                r0.L$4 = r10
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$5 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r0.L$6 = r6
                r6 = 0
                r0.I$0 = r6
                r0.I$1 = r6
                r0.label = r4
                java.lang.Object r8 = com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor.access$buildActiveZenModes(r8, r2, r0)
                if (r8 != r1) goto L98
                goto Lc7
            L98:
                r4 = r9
                r7 = r4
                r9 = r10
                r2 = r9
                r10 = r8
                r8 = r6
                r6 = r0
            L9f:
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$0 = r7
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$1 = r6
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r0.L$2 = r4
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r0.L$3 = r2
                r0.L$4 = r5
                r0.L$5 = r5
                r0.L$6 = r5
                r0.I$0 = r8
                r0.label = r3
                java.lang.Object r8 = r9.emit(r10, r0)
                if (r8 != r1) goto Lc8
            Lc7:
                return r1
            Lc8:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$special$$inlined$map$3.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ ZenModeInteractor$special$$inlined$map$3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                ZenModeInteractor zenModeInteractor = (ZenModeInteractor) this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = zenModeInteractor;
                VarHandle.storeStoreFence();
                Object objCollect = stateFlow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Flow flow = this.$this_unsafeTransform$inlined;
                Function1 function1 = (Function1) this.this$0;
                ZenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$1$2 zenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$1$2 = new ZenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$1$2();
                zenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                zenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$1$2.$isBlockingStream$inlined = function1;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow.collect(zenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                ZenModeInteractor$special$$inlined$map$3 zenModeInteractor$special$$inlined$map$3 = (ZenModeInteractor$special$$inlined$map$3) this.$this_unsafeTransform$inlined;
                ZenModeInteractor zenModeInteractor2 = (ZenModeInteractor) this.this$0;
                ZenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$2$2 zenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$2$2 = new ZenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$2$2();
                zenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                zenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$2$2.this$0 = zenModeInteractor2;
                VarHandle.storeStoreFence();
                Object objCollect3 = zenModeInteractor$special$$inlined$map$3.collect(zenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$2$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 3:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                ZenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$1$2 zenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$1$2 = new ZenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$1$2();
                zenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = flow2.collect(zenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$1$2, continuation);
                if (objCollect4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                ZenModeInteractor$special$$inlined$map$3 zenModeInteractor$special$$inlined$map$32 = (ZenModeInteractor$special$$inlined$map$3) this.$this_unsafeTransform$inlined;
                ZenModeInteractor zenModeInteractor3 = (ZenModeInteractor) this.this$0;
                ZenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$2$2 zenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$2$2 = new ZenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$2$2();
                zenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                zenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$2$2.this$0 = zenModeInteractor3;
                VarHandle.storeStoreFence();
                Object objCollect5 = zenModeInteractor$special$$inlined$map$32.collect(zenModeInteractor$modesHidingNotifications_delegate$lambda$20$$inlined$map$2$2, continuation);
                if (objCollect5 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
