package com.android.systemui.education.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ContextualEduViewModel$special$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ ContextualEduViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.education.ui.viewmodel.ContextualEduViewModel$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ ContextualEduViewModel this$0;

        /* renamed from: com.android.systemui.education.ui.viewmodel.ContextualEduViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
        /* loaded from: classes6.dex */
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
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                com.android.systemui.education.ui.viewmodel.ContextualEduViewModel r0 = r8.this$0
                boolean r1 = r10 instanceof com.android.systemui.education.ui.viewmodel.ContextualEduViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r10
                com.android.systemui.education.ui.viewmodel.ContextualEduViewModel$special$$inlined$map$1$2$1 r1 = (com.android.systemui.education.ui.viewmodel.ContextualEduViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.education.ui.viewmodel.ContextualEduViewModel$special$$inlined$map$1$2$1 r1 = new com.android.systemui.education.ui.viewmodel.ContextualEduViewModel$special$$inlined$map$1$2$1
                r1.<init>(r10)
            L1a:
                java.lang.Object r10 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 0
                r5 = 1
                if (r3 == 0) goto L3b
                if (r3 != r5) goto L35
                java.lang.Object r8 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r1.L$1
                com.android.systemui.education.ui.viewmodel.ContextualEduViewModel$special$$inlined$map$1$2$1 r8 = (com.android.systemui.education.ui.viewmodel.ContextualEduViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lb3
            L35:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                return r4
            L3b:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r8 = r8.$this_unsafeFlow
                r10 = r9
                com.android.systemui.education.shared.model.EducationInfo r10 = (com.android.systemui.education.shared.model.EducationInfo) r10
                com.android.systemui.education.shared.model.EducationUiType r3 = r10.getEducationUiType()
                com.android.systemui.education.shared.model.EducationUiType r6 = com.android.systemui.education.shared.model.EducationUiType.Notification
                if (r3 != r6) goto L61
                com.android.systemui.education.ui.viewmodel.ContextualEduNotificationViewModel r3 = new com.android.systemui.education.ui.viewmodel.ContextualEduNotificationViewModel
                java.lang.String r4 = com.android.systemui.education.ui.viewmodel.ContextualEduViewModel.access$getEduTitle(r0, r10)
                java.lang.String r0 = com.android.systemui.education.ui.viewmodel.ContextualEduViewModel.access$getEduContent(r0, r10)
                com.android.systemui.contextualeducation.GestureType r6 = r10.getGestureType()
                int r10 = r10.getUserId()
                r3.<init>(r4, r0, r6, r10)
                goto L8f
            L61:
                com.android.systemui.education.ui.viewmodel.ContextualEduToastViewModel r3 = new com.android.systemui.education.ui.viewmodel.ContextualEduToastViewModel
                java.lang.String r0 = com.android.systemui.education.ui.viewmodel.ContextualEduViewModel.access$getEduContent(r0, r10)
                com.android.systemui.contextualeducation.GestureType r6 = r10.getGestureType()
                int r6 = r6.ordinal()
                if (r6 == 0) goto L85
                if (r6 == r5) goto L81
                r7 = 2
                if (r6 == r7) goto L81
                r7 = 3
                if (r6 != r7) goto L7d
                r4 = 2131232937(0x7f0808a9, float:1.8081997E38)
                goto L88
            L7d:
                kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                return r4
            L81:
                r4 = 2131232940(0x7f0808ac, float:1.8082003E38)
                goto L88
            L85:
                r4 = 2131232939(0x7f0808ab, float:1.8082001E38)
            L88:
                int r10 = r10.getUserId()
                r3.<init>(r0, r4, r10)
            L8f:
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r1.L$0 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r10
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r1.L$2 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r1.L$3 = r9
                r9 = 0
                r1.I$0 = r9
                r1.label = r5
                java.lang.Object r8 = r8.emit(r3, r1)
                if (r8 != r2) goto Lb3
                return r2
            Lb3:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.ui.viewmodel.ContextualEduViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        ContextualEduViewModel contextualEduViewModel = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = contextualEduViewModel;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
