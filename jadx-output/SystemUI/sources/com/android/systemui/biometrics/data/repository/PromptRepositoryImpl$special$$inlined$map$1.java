package com.android.systemui.biometrics.data.repository;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptRepositoryImpl$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0088, code lost:
        
            r2.add(new com.android.systemui.biometrics.shared.model.FallbackOptionModel(r6, r8));
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
            /*
                r11 = this;
                boolean r0 = r13 instanceof com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r13
                com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1$2$1 r0 = (com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1$2$1 r0 = new com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1$2$1
                r0.<init>(r13)
            L18:
                java.lang.Object r13 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L39
                if (r2 != r4) goto L33
                java.lang.Object r11 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
                java.lang.Object r11 = r0.L$1
                com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1$2$1 r11 = (com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r11
                kotlin.ResultKt.throwOnFailure(r13)
                goto Lbf
            L33:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
                return r3
            L39:
                kotlin.ResultKt.throwOnFailure(r13)
                kotlinx.coroutines.flow.FlowCollector r11 = r11.$this_unsafeFlow
                r13 = r12
                android.hardware.biometrics.PromptInfo r13 = (android.hardware.biometrics.PromptInfo) r13
                if (r13 == 0) goto L97
                java.util.List r13 = r13.getFallbackOptions()
                if (r13 == 0) goto L97
                java.lang.Iterable r13 = (java.lang.Iterable) r13
                java.util.ArrayList r2 = new java.util.ArrayList
                r5 = 10
                int r5 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r13, r5)
                r2.<init>(r5)
                java.util.Iterator r13 = r13.iterator()
            L5a:
                boolean r5 = r13.hasNext()
                if (r5 == 0) goto L9b
                java.lang.Object r5 = r13.next()
                android.hardware.biometrics.FallbackOption r5 = (android.hardware.biometrics.FallbackOption) r5
                java.lang.CharSequence r6 = r5.getText()
                kotlin.enums.EnumEntries r7 = com.android.systemui.biometrics.shared.model.IconType.getEntries()
                java.util.Iterator r7 = r7.iterator()
            L72:
                boolean r8 = r7.hasNext()
                if (r8 == 0) goto L91
                java.lang.Object r8 = r7.next()
                com.android.systemui.biometrics.shared.model.IconType r8 = (com.android.systemui.biometrics.shared.model.IconType) r8
                int r9 = r8.ordinal()
                int r10 = r5.getIconType()
                if (r9 != r10) goto L72
                com.android.systemui.biometrics.shared.model.FallbackOptionModel r5 = new com.android.systemui.biometrics.shared.model.FallbackOptionModel
                r5.<init>(r6, r8)
                r2.add(r5)
                goto L5a
            L91:
                java.lang.String r11 = "Collection contains no element matching the predicate."
                kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m(r11)
                return r3
            L97:
                java.util.List r2 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            L9b:
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r0.L$0 = r13
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r13
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r0.L$2 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r0.L$3 = r12
                r12 = 0
                r0.I$0 = r12
                r0.label = r4
                java.lang.Object r11 = r11.emit(r2, r0)
                if (r11 != r1) goto Lbf
                return r1
            Lbf:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ PromptRepositoryImpl$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                StateFlow stateFlow = this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = stateFlow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                MutableStateFlow mutableStateFlow = (MutableStateFlow) this.$this_unsafeTransform$inlined;
                PromptRepositoryImpl$special$$inlined$map$3$2 promptRepositoryImpl$special$$inlined$map$3$2 = new PromptRepositoryImpl$special$$inlined$map$3$2();
                promptRepositoryImpl$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = mutableStateFlow.collect(promptRepositoryImpl$special$$inlined$map$3$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
