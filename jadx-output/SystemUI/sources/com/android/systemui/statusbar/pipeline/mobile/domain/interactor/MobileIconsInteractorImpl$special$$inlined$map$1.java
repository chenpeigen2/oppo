package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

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
public final class MobileIconsInteractorImpl$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ Object this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorImpl$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ MobileIconsInteractorImpl this$0;

        /* renamed from: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorImpl$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorImpl$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorImpl$special$$inlined$map$1$2$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$1
                com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorImpl$special$$inlined$map$1$2$1 r6 = (com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L8a
            L31:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L38:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                r2 = r7
                java.util.List r2 = (java.util.List) r2
                com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorImpl r6 = r6.this$0
                java.util.List r6 = com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorImpl.access$filterBasedOnProvisioning(r6, r2)
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                java.util.Iterator r6 = r6.iterator()
            L51:
                boolean r4 = r6.hasNext()
                if (r4 == 0) goto L66
                java.lang.Object r4 = r6.next()
                r5 = r4
                com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel r5 = (com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel) r5
                boolean r5 = r5.isExclusivelyNonTerrestrial
                if (r5 != 0) goto L51
                r2.add(r4)
                goto L51
            L66:
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$0 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$2 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$3 = r6
                r6 = 0
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r6 = r8.emit(r2, r0)
                if (r6 != r1) goto L8a
                return r1
            L8a:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ MobileIconsInteractorImpl$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                MobileIconsInteractorImpl mobileIconsInteractorImpl = (MobileIconsInteractorImpl) this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = mobileIconsInteractorImpl;
                VarHandle.storeStoreFence();
                Object objCollect = stateFlow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Flow flow = this.$this_unsafeTransform$inlined;
                MobileIconsInteractorImpl mobileIconsInteractorImpl2 = (MobileIconsInteractorImpl) this.this$0;
                MobileIconsInteractorImpl$special$$inlined$filter$1$2 mobileIconsInteractorImpl$special$$inlined$filter$1$2 = new MobileIconsInteractorImpl$special$$inlined$filter$1$2();
                mobileIconsInteractorImpl$special$$inlined$filter$1$2.$this_unsafeFlow = flowCollector;
                mobileIconsInteractorImpl$special$$inlined$filter$1$2.this$0 = mobileIconsInteractorImpl2;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow.collect(mobileIconsInteractorImpl$special$$inlined$filter$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                MobileIconsInteractorImpl$$ExternalSyntheticLambda0 mobileIconsInteractorImpl$$ExternalSyntheticLambda0 = (MobileIconsInteractorImpl$$ExternalSyntheticLambda0) this.this$0;
                MobileIconsInteractorImpl$special$$inlined$mapDirect$1$2 mobileIconsInteractorImpl$special$$inlined$mapDirect$1$2 = new MobileIconsInteractorImpl$special$$inlined$mapDirect$1$2();
                mobileIconsInteractorImpl$special$$inlined$mapDirect$1$2.$this_unsafeFlow = flowCollector;
                mobileIconsInteractorImpl$special$$inlined$mapDirect$1$2.$callee$inlined = mobileIconsInteractorImpl$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                Object objCollect3 = flow2.collect(mobileIconsInteractorImpl$special$$inlined$mapDirect$1$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 3:
                Flow flow3 = this.$this_unsafeTransform$inlined;
                MobileIconsInteractorImpl$$ExternalSyntheticLambda0 mobileIconsInteractorImpl$$ExternalSyntheticLambda02 = (MobileIconsInteractorImpl$$ExternalSyntheticLambda0) this.this$0;
                MobileIconsInteractorImpl$special$$inlined$mapDirect$3$2 mobileIconsInteractorImpl$special$$inlined$mapDirect$3$2 = new MobileIconsInteractorImpl$special$$inlined$mapDirect$3$2();
                mobileIconsInteractorImpl$special$$inlined$mapDirect$3$2.$this_unsafeFlow = flowCollector;
                mobileIconsInteractorImpl$special$$inlined$mapDirect$3$2.$callee$inlined = mobileIconsInteractorImpl$$ExternalSyntheticLambda02;
                VarHandle.storeStoreFence();
                Object objCollect4 = flow3.collect(mobileIconsInteractorImpl$special$$inlined$mapDirect$3$2, continuation);
                if (objCollect4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 4:
                Flow flow4 = this.$this_unsafeTransform$inlined;
                MobileIconsInteractorImpl$$ExternalSyntheticLambda0 mobileIconsInteractorImpl$$ExternalSyntheticLambda03 = (MobileIconsInteractorImpl$$ExternalSyntheticLambda0) this.this$0;
                MobileIconsInteractorImpl$special$$inlined$mapDirect$5$2 mobileIconsInteractorImpl$special$$inlined$mapDirect$5$2 = new MobileIconsInteractorImpl$special$$inlined$mapDirect$5$2();
                mobileIconsInteractorImpl$special$$inlined$mapDirect$5$2.$this_unsafeFlow = flowCollector;
                mobileIconsInteractorImpl$special$$inlined$mapDirect$5$2.$callee$inlined = mobileIconsInteractorImpl$$ExternalSyntheticLambda03;
                VarHandle.storeStoreFence();
                Object objCollect5 = flow4.collect(mobileIconsInteractorImpl$special$$inlined$mapDirect$5$2, continuation);
                if (objCollect5 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 5:
                Flow flow5 = this.$this_unsafeTransform$inlined;
                MobileIconsInteractorImpl$$ExternalSyntheticLambda3 mobileIconsInteractorImpl$$ExternalSyntheticLambda3 = (MobileIconsInteractorImpl$$ExternalSyntheticLambda3) this.this$0;
                MobileIconsInteractorImpl$special$$inlined$mapDirect$7$2 mobileIconsInteractorImpl$special$$inlined$mapDirect$7$2 = new MobileIconsInteractorImpl$special$$inlined$mapDirect$7$2();
                mobileIconsInteractorImpl$special$$inlined$mapDirect$7$2.$this_unsafeFlow = flowCollector;
                mobileIconsInteractorImpl$special$$inlined$mapDirect$7$2.$callee$inlined = mobileIconsInteractorImpl$$ExternalSyntheticLambda3;
                VarHandle.storeStoreFence();
                Object objCollect6 = flow5.collect(mobileIconsInteractorImpl$special$$inlined$mapDirect$7$2, continuation);
                if (objCollect6 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow6 = this.$this_unsafeTransform$inlined;
                MobileIconsInteractorImpl$$ExternalSyntheticLambda3 mobileIconsInteractorImpl$$ExternalSyntheticLambda32 = (MobileIconsInteractorImpl$$ExternalSyntheticLambda3) this.this$0;
                MobileIconsInteractorImpl$special$$inlined$mapDirect$9$2 mobileIconsInteractorImpl$special$$inlined$mapDirect$9$2 = new MobileIconsInteractorImpl$special$$inlined$mapDirect$9$2();
                mobileIconsInteractorImpl$special$$inlined$mapDirect$9$2.$this_unsafeFlow = flowCollector;
                mobileIconsInteractorImpl$special$$inlined$mapDirect$9$2.$callee$inlined = mobileIconsInteractorImpl$$ExternalSyntheticLambda32;
                VarHandle.storeStoreFence();
                Object objCollect7 = flow6.collect(mobileIconsInteractorImpl$special$$inlined$mapDirect$9$2, continuation);
                if (objCollect7 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
