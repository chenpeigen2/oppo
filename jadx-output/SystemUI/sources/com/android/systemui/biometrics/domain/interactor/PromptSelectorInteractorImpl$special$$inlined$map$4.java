package com.android.systemui.biometrics.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.CombineKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptSelectorInteractorImpl$special$$inlined$map$4 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_unsafeTransform$inlined;
    public /* synthetic */ PromptSelectorInteractorImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl$special$$inlined$map$4$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ PromptSelectorInteractorImpl this$0;

        /* renamed from: com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl$special$$inlined$map$4$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl r0 = r5.this$0
                boolean r1 = r7 instanceof com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl$special$$inlined$map$4.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r7
                com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl$special$$inlined$map$4$2$1 r1 = (com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl$special$$inlined$map$4.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl$special$$inlined$map$4$2$1 r1 = new com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl$special$$inlined$map$4$2$1
                r1.<init>(r7)
            L1a:
                java.lang.Object r7 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L3a
                if (r3 != r4) goto L33
                java.lang.Object r5 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
                java.lang.Object r5 = r1.L$1
                com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl$special$$inlined$map$4$2$1 r5 = (com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl$special$$inlined$map$4.AnonymousClass2.AnonymousClass1) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L81
            L33:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L3a:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.flow.FlowCollector r5 = r5.$this_unsafeFlow
                r7 = r6
                java.lang.Integer r7 = (java.lang.Integer) r7
                if (r7 == 0) goto L5b
                com.android.systemui.biometrics.domain.interactor.CredentialInteractor r3 = com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl.access$getCredentialInteractor$p(r0)
                int r7 = r7.intValue()
                com.android.systemui.biometrics.domain.interactor.CredentialInteractorImpl r3 = (com.android.systemui.biometrics.domain.interactor.CredentialInteractorImpl) r3
                int r7 = r3.getCredentialOwnerOrSelfId(r7)
                com.android.internal.widget.LockPatternUtils r0 = com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl.access$getLockPatternUtils$p(r0)
                com.android.systemui.biometrics.shared.model.PromptKind r7 = com.android.systemui.biometrics.Utils.getCredentialType(r0, r7)
                goto L5d
            L5b:
                com.android.systemui.biometrics.shared.model.PromptKind$None r7 = com.android.systemui.biometrics.shared.model.PromptKind.None.INSTANCE
            L5d:
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r1.L$0 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r0
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r1.L$2 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r1.L$3 = r6
                r6 = 0
                r1.I$0 = r6
                r1.label = r4
                java.lang.Object r5 = r5.emit(r7, r1)
                if (r5 != r2) goto L81
                return r2
            L81:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl$special$$inlined$map$4.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ PromptSelectorInteractorImpl$special$$inlined$map$4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                PromptSelectorInteractorImpl promptSelectorInteractorImpl = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = promptSelectorInteractorImpl;
                VarHandle.storeStoreFence();
                Object objCollect = stateFlow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow[] flowArr = (Flow[]) this.$this_unsafeTransform$inlined;
                PromptSelectorInteractorImpl$special$$inlined$combine$1$2 promptSelectorInteractorImpl$special$$inlined$combine$1$2 = new PromptSelectorInteractorImpl$special$$inlined$combine$1$2();
                promptSelectorInteractorImpl$special$$inlined$combine$1$2.$flows = flowArr;
                VarHandle.storeStoreFence();
                Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr, promptSelectorInteractorImpl$special$$inlined$combine$1$2, new PromptSelectorInteractorImpl$special$$inlined$combine$1$3(this.this$0, null), continuation);
                if (objCombineInternal != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
