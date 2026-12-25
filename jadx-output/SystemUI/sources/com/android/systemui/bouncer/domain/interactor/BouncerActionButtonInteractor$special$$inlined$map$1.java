package com.android.systemui.bouncer.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerActionButtonInteractor$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ BouncerActionButtonInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ BouncerActionButtonInteractor this$0;

        /* renamed from: com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor r0 = r6.this$0
                boolean r1 = r8 instanceof com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r8
                com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$1$2$1 r1 = (com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$1$2$1 r1 = new com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$1$2$1
                r1.<init>(r8)
            L1a:
                java.lang.Object r8 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 0
                r5 = 1
                if (r3 == 0) goto L3a
                if (r3 != r5) goto L34
                java.lang.Object r6 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r1.L$1
                com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$1$2$1 r6 = (com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L83
            L34:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                return r4
            L3a:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
                r8 = r7
                kotlin.Unit r8 = (kotlin.Unit) r8
                boolean r8 = r0.isReturnToCallButton()
                if (r8 == 0) goto L51
                com.android.systemui.bouncer.shared.model.BouncerActionButtonModel$ReturnToCallButtonModel r4 = new com.android.systemui.bouncer.shared.model.BouncerActionButtonModel$ReturnToCallButtonModel
                r8 = 17040982(0x1040656, float:2.4249117E-38)
                r4.<init>(r8)
                goto L5f
            L51:
                boolean r8 = r0.isEmergencyCallButton()
                if (r8 == 0) goto L5f
                com.android.systemui.bouncer.shared.model.BouncerActionButtonModel$EmergencyButtonModel r4 = new com.android.systemui.bouncer.shared.model.BouncerActionButtonModel$EmergencyButtonModel
                r8 = 17040953(0x1040639, float:2.4249036E-38)
                r4.<init>(r8)
            L5f:
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r1.L$0 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r8
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r1.L$2 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r1.L$3 = r7
                r7 = 0
                r1.I$0 = r7
                r1.label = r5
                java.lang.Object r6 = r6.emit(r4, r1)
                if (r6 != r2) goto L83
                return r2
            L83:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ BouncerActionButtonInteractor$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                BouncerActionButtonInteractor bouncerActionButtonInteractor = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = bouncerActionButtonInteractor;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                BouncerActionButtonInteractor bouncerActionButtonInteractor2 = this.this$0;
                BouncerActionButtonInteractor$special$$inlined$map$2$2 bouncerActionButtonInteractor$special$$inlined$map$2$2 = new BouncerActionButtonInteractor$special$$inlined$map$2$2();
                bouncerActionButtonInteractor$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                bouncerActionButtonInteractor$special$$inlined$map$2$2.this$0 = bouncerActionButtonInteractor2;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(bouncerActionButtonInteractor$special$$inlined$map$2$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
