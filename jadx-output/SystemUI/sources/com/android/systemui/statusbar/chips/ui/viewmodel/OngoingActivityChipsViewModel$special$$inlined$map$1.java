package com.android.systemui.statusbar.chips.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OngoingActivityChipsViewModel$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ OngoingActivityChipsViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ OngoingActivityChipsViewModel this$0;

        /* renamed from: com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
            /*
                r12 = this;
                boolean r0 = r14 instanceof com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r14
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$1$2$1
                r0.<init>(r14)
            L18:
                java.lang.Object r14 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L39
                if (r2 != r4) goto L33
                java.lang.Object r12 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r12 = (kotlinx.coroutines.flow.FlowCollector) r12
                java.lang.Object r12 = r0.L$1
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$1$2$1 r12 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r12
                kotlin.ResultKt.throwOnFailure(r14)
                goto Le7
            L33:
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
                return r3
            L39:
                kotlin.ResultKt.throwOnFailure(r14)
                kotlinx.coroutines.flow.FlowCollector r12 = r12.$this_unsafeFlow
                r14 = r13
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$ChipBundle r14 = (com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.ChipBundle) r14
                com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$Companion r2 = com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel.Companion
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r7 = r14.getScreenRecord()
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r8 = r14.getShareToApp()
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r9 = r14.getCastToOtherDevice()
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r10 = r14.getCall()
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel[] r7 = new com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel[]{r7, r8, r9, r10}
                java.util.List r7 = kotlin.collections.CollectionsKt__CollectionsKt.listOf(r7)
                java.util.Collection r7 = (java.util.Collection) r7
                java.util.List r8 = r14.getNotifs()
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                java.util.List r7 = kotlin.collections.CollectionsKt___CollectionsKt.plus(r7, r8)
                java.util.Iterator r7 = r7.iterator()
                r8 = 3
            L7b:
                boolean r9 = r7.hasNext()
                r10 = 0
                if (r9 == 0) goto Lbf
                java.lang.Object r9 = r7.next()
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r9 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel) r9
                boolean r11 = r9 instanceof com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active
                if (r11 == 0) goto Lb3
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r11 = r14.getShareToApp()
                boolean r11 = r9.equals(r11)
                if (r11 == 0) goto L9f
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r11 = r14.getScreenRecord()
                boolean r11 = r11 instanceof com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active
                if (r11 == 0) goto L9f
                r10 = r4
            L9f:
                if (r8 <= 0) goto Laf
                if (r10 != 0) goto Laf
                r2.add(r9)
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Active r9 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active) r9
                boolean r9 = r9.isHidden
                if (r9 != 0) goto L7b
                int r8 = r8 + (-1)
                goto L7b
            Laf:
                r5.add(r9)
                goto L7b
            Lb3:
                boolean r10 = r9 instanceof com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Inactive
                if (r10 == 0) goto Lbb
                r6.add(r9)
                goto L7b
            Lbb:
                kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                return r3
            Lbf:
                com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel r14 = new com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel
                r14.<init>(r2, r5, r6)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
                r0.L$2 = r13
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r0.L$3 = r13
                r0.I$0 = r10
                r0.label = r4
                java.lang.Object r12 = r12.emit(r14, r0)
                if (r12 != r1) goto Le7
                return r1
            Le7:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ OngoingActivityChipsViewModel$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = stateFlow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Flow flow = this.$this_unsafeTransform$inlined;
                OngoingActivityChipsViewModel ongoingActivityChipsViewModel = this.this$0;
                OngoingActivityChipsViewModel$special$$inlined$map$2$2 ongoingActivityChipsViewModel$special$$inlined$map$2$2 = new OngoingActivityChipsViewModel$special$$inlined$map$2$2();
                ongoingActivityChipsViewModel$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                ongoingActivityChipsViewModel$special$$inlined$map$2$2.this$0 = ongoingActivityChipsViewModel;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow.collect(ongoingActivityChipsViewModel$special$$inlined$map$2$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                OngoingActivityChipsViewModel$special$$inlined$map$3 ongoingActivityChipsViewModel$special$$inlined$map$3 = (OngoingActivityChipsViewModel$special$$inlined$map$3) this.$this_unsafeTransform$inlined;
                OngoingActivityChipsViewModel ongoingActivityChipsViewModel2 = this.this$0;
                OngoingActivityChipsViewModel$special$$inlined$map$5$2 ongoingActivityChipsViewModel$special$$inlined$map$5$2 = new OngoingActivityChipsViewModel$special$$inlined$map$5$2();
                ongoingActivityChipsViewModel$special$$inlined$map$5$2.$this_unsafeFlow = flowCollector;
                ongoingActivityChipsViewModel$special$$inlined$map$5$2.this$0 = ongoingActivityChipsViewModel2;
                VarHandle.storeStoreFence();
                Object objCollect3 = ongoingActivityChipsViewModel$special$$inlined$map$3.collect(ongoingActivityChipsViewModel$special$$inlined$map$5$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
