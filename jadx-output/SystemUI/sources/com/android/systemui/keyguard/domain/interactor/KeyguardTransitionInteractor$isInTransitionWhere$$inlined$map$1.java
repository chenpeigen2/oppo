package com.android.systemui.keyguard.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Function;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1 implements Flow {
    public /* synthetic */ Function $fromStatePredicate$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ Object $toStatePredicate$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ Function1 $fromStatePredicate$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ Function1 $toStatePredicate$inlined;

        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1$2$1, reason: invalid class name */
        /* loaded from: classes.dex */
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
                boolean r0 = r9 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1$2$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1$2$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1$2$1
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
                com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1$2$1 r7 = (com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L97
            L31:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                r7 = 0
                return r7
            L38:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                r2 = r8
                com.android.systemui.keyguard.shared.model.TransitionStep r2 = (com.android.systemui.keyguard.shared.model.TransitionStep) r2
                com.android.systemui.keyguard.shared.model.TransitionState r4 = r2.getTransitionState()
                com.android.systemui.keyguard.shared.model.TransitionState r5 = com.android.systemui.keyguard.shared.model.TransitionState.FINISHED
                r6 = 0
                if (r4 == r5) goto L6f
                kotlin.jvm.functions.Function1 r4 = r7.$fromStatePredicate$inlined
                com.android.systemui.keyguard.shared.model.KeyguardState r5 = r2.getFrom()
                java.lang.Object r4 = r4.invoke(r5)
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                if (r4 == 0) goto L6f
                kotlin.jvm.functions.Function1 r7 = r7.$toStatePredicate$inlined
                com.android.systemui.keyguard.shared.model.KeyguardState r2 = r2.getTo()
                java.lang.Object r7 = r7.invoke(r2)
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L6f
                r7 = r3
                goto L70
            L6f:
                r7 = r6
            L70:
                java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$2 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$3 = r8
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r7 = r9.emit(r7, r0)
                if (r7 != r1) goto L97
                return r1
            L97:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ KeyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                KeyguardTransitionInteractor$special$$inlined$map$1 keyguardTransitionInteractor$special$$inlined$map$1 = (KeyguardTransitionInteractor$special$$inlined$map$1) this.$this_unsafeTransform$inlined;
                Function1 function1 = (Function1) this.$fromStatePredicate$inlined;
                Function1 function12 = (Function1) this.$toStatePredicate$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.$fromStatePredicate$inlined = function1;
                anonymousClass2.$toStatePredicate$inlined = function12;
                VarHandle.storeStoreFence();
                Object objCollect = keyguardTransitionInteractor$special$$inlined$map$1.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow = this.$this_unsafeTransform$inlined;
                Function2 function2 = (Function2) this.$fromStatePredicate$inlined;
                KeyguardTransitionInteractor keyguardTransitionInteractor = (KeyguardTransitionInteractor) this.$toStatePredicate$inlined;
                KeyguardTransitionInteractor$isFinishedInStateWhereWithScene$$inlined$map$1$2 keyguardTransitionInteractor$isFinishedInStateWhereWithScene$$inlined$map$1$2 = new KeyguardTransitionInteractor$isFinishedInStateWhereWithScene$$inlined$map$1$2();
                keyguardTransitionInteractor$isFinishedInStateWhereWithScene$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                keyguardTransitionInteractor$isFinishedInStateWhereWithScene$$inlined$map$1$2.$stateMatcher$inlined = function2;
                keyguardTransitionInteractor$isFinishedInStateWhereWithScene$$inlined$map$1$2.this$0 = keyguardTransitionInteractor;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow.collect(keyguardTransitionInteractor$isFinishedInStateWhereWithScene$$inlined$map$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
