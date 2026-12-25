package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HeadlineItemsAdapterImpl$special$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HeadlineItemsAdapterImpl$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HeadlineItemsAdapterImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                boolean r0 = r11 instanceof com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HeadlineItemsAdapterImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r11
                com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HeadlineItemsAdapterImpl$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HeadlineItemsAdapterImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HeadlineItemsAdapterImpl$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HeadlineItemsAdapterImpl$special$$inlined$map$1$2$1
                r0.<init>(r11)
            L18:
                java.lang.Object r11 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L39
                if (r2 != r3) goto L32
                java.lang.Object r9 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r0.L$1
                com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HeadlineItemsAdapterImpl$special$$inlined$map$1$2$1 r9 = (com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HeadlineItemsAdapterImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lbd
            L32:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                r9 = 0
                return r9
            L39:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r9 = r9.$this_unsafeFlow
                r11 = r10
                kotlin.Pair r11 = (kotlin.Pair) r11
                java.lang.Object r2 = r11.component1()
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                java.lang.Object r11 = r11.component2()
                com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel r11 = (com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel) r11
                if (r2 == 0) goto L95
                java.util.List r11 = r11.getActive()
                java.lang.Iterable r11 = (java.lang.Iterable) r11
                java.util.ArrayList r2 = new java.util.ArrayList
                r4 = 10
                int r4 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r11, r4)
                r2.<init>(r4)
                java.util.Iterator r11 = r11.iterator()
            L68:
                boolean r4 = r11.hasNext()
                if (r4 == 0) goto L99
                java.lang.Object r4 = r11.next()
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Active r4 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active) r4
                com.android.systemui.statusbar.pipeline.shared.ui.model.HeadlineItemImpl r5 = new com.android.systemui.statusbar.pipeline.shared.ui.model.HeadlineItemImpl
                java.lang.String r6 = r4.getKey()
                java.lang.Object r6 = com.android.systemui.headline.ui.viewmodel.HeadlineItemKey.m5800constructorimpl(r6)
                com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HeadlineItemsAdapterImpl$Companion r7 = com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HeadlineItemsAdapterImpl.access$getCompanion$p()
                java.util.List r7 = r7.startContents(r4)
                com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HeadlineItemsAdapterImpl$Companion r8 = com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HeadlineItemsAdapterImpl.access$getCompanion$p()
                java.util.List r4 = r8.endContents(r4)
                r5.<init>(r6, r7, r4)
                r2.add(r5)
                goto L68
            L95:
                java.util.List r2 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            L99:
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$0 = r11
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r11
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$2 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$3 = r10
                r10 = 0
                r0.I$0 = r10
                r0.label = r3
                java.lang.Object r9 = r9.emit(r2, r0)
                if (r9 != r1) goto Lbd
                return r1
            Lbd:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HeadlineItemsAdapterImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
