package com.android.systemui.statusbar.notification.stack.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SummarizationOnboardingInteractor$special$$inlined$map$1 implements Flow {
    public /* synthetic */ MutableStateFlow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.domain.interactor.SummarizationOnboardingInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.statusbar.notification.stack.domain.interactor.SummarizationOnboardingInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:25:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00a4 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.android.systemui.statusbar.notification.stack.domain.interactor.SummarizationOnboardingInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r7
                com.android.systemui.statusbar.notification.stack.domain.interactor.SummarizationOnboardingInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.notification.stack.domain.interactor.SummarizationOnboardingInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.notification.stack.domain.interactor.SummarizationOnboardingInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.notification.stack.domain.interactor.SummarizationOnboardingInteractor$special$$inlined$map$1$2$1
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L39
                if (r2 != r3) goto L32
                java.lang.Object r5 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r0.L$1
                com.android.systemui.statusbar.notification.stack.domain.interactor.SummarizationOnboardingInteractor$special$$inlined$map$1$2$1 r5 = (com.android.systemui.statusbar.notification.stack.domain.interactor.SummarizationOnboardingInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto La5
            L32:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L39:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r5 = r5.$this_unsafeFlow
                r7 = r6
                com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore r7 = (com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore) r7
                java.util.List r2 = r7.getRenderList()
                java.util.Collection r2 = (java.util.Collection) r2
                boolean r2 = r2.isEmpty()
                r4 = 0
                if (r2 != 0) goto L7d
                java.util.Map r7 = r7.getIndividuals()
                boolean r2 = r7.isEmpty()
                if (r2 == 0) goto L59
                goto L7d
            L59:
                java.util.Set r7 = r7.entrySet()
                java.util.Iterator r7 = r7.iterator()
            L61:
                boolean r2 = r7.hasNext()
                if (r2 == 0) goto L7d
                java.lang.Object r2 = r7.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r2 = r2.getValue()
                com.android.systemui.statusbar.notification.shared.ActiveNotificationModel r2 = (com.android.systemui.statusbar.notification.shared.ActiveNotificationModel) r2
                com.android.systemui.statusbar.notification.shared.NotifStyle r2 = r2.getStyle()
                boolean r2 = r2 instanceof com.android.systemui.statusbar.notification.shared.NotifStyle.Messaging
                if (r2 == 0) goto L61
                r7 = r3
                goto L7e
            L7d:
                r7 = r4
            L7e:
                java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$2 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$3 = r6
                r0.I$0 = r4
                r0.label = r3
                java.lang.Object r5 = r5.emit(r7, r0)
                if (r5 != r1) goto La5
                return r1
            La5:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.domain.interactor.SummarizationOnboardingInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        MutableStateFlow mutableStateFlow = this.$this_unsafeTransform$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        VarHandle.storeStoreFence();
        Object objCollect = mutableStateFlow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
