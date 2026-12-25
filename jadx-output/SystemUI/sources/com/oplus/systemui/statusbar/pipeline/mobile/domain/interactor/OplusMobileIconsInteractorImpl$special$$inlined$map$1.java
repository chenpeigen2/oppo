package com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusMobileIconsInteractorImpl$special$$inlined$map$1 implements Flow {
    public /* synthetic */ Object $mobileIconsInteractor$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractorImpl$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ MobileIconsInteractor $mobileIconsInteractor$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractorImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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
                boolean r0 = r10 instanceof com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractorImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r10
                com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractorImpl$special$$inlined$map$1$2$1 r0 = (com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractorImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractorImpl$special$$inlined$map$1$2$1 r0 = new com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractorImpl$special$$inlined$map$1$2$1
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$1
                com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractorImpl$special$$inlined$map$1$2$1 r8 = (com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractorImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto L9a
            L31:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                r8 = 0
                return r8
            L38:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
                r2 = r9
                java.util.List r2 = (java.util.List) r2
                r4 = 2
                com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractor[] r4 = new com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractor[r4]
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r2 = r2.iterator()
            L49:
                boolean r5 = r2.hasNext()
                if (r5 == 0) goto L76
                java.lang.Object r5 = r2.next()
                com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel r5 = (com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel) r5
                int r6 = r5.getPhoneId()
                if (r6 == 0) goto L61
                int r6 = r5.getPhoneId()
                if (r6 != r3) goto L49
            L61:
                com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor r6 = r8.$mobileIconsInteractor$inlined
                int r7 = r5.getSubscriptionId()
                com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor r6 = r6.getMobileConnectionInteractorForSubId(r7)
                boolean r7 = r6 instanceof com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractor
                if (r7 == 0) goto L49
                int r5 = r5.getPhoneId()
                r4[r5] = r6
                goto L49
            L76:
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
                java.lang.Object r8 = r10.emit(r4, r0)
                if (r8 != r1) goto L9a
                return r1
            L9a:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractorImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ OplusMobileIconsInteractorImpl$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                MobileIconsInteractor mobileIconsInteractor = (MobileIconsInteractor) this.$mobileIconsInteractor$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.$mobileIconsInteractor$inlined = mobileIconsInteractor;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                OplusMobileIconsInteractorImpl oplusMobileIconsInteractorImpl = (OplusMobileIconsInteractorImpl) this.$mobileIconsInteractor$inlined;
                OplusMobileIconsInteractorImpl$special$$inlined$map$4$2 oplusMobileIconsInteractorImpl$special$$inlined$map$4$2 = new OplusMobileIconsInteractorImpl$special$$inlined$map$4$2();
                oplusMobileIconsInteractorImpl$special$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                oplusMobileIconsInteractorImpl$special$$inlined$map$4$2.this$0 = oplusMobileIconsInteractorImpl;
                VarHandle.storeStoreFence();
                Object objCollect2 = stateFlow.collect(oplusMobileIconsInteractorImpl$special$$inlined$map$4$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
