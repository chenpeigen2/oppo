package com.android.systemui.statusbar.chips.notification.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotifChipsViewModel$special$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ NotifChipsViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ NotifChipsViewModel this$0;

        /* renamed from: com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel r0 = r9.this$0
                boolean r1 = r11 instanceof com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r11
                com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel$special$$inlined$map$1$2$1 r1 = (com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel$special$$inlined$map$1$2$1 r1 = new com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel$special$$inlined$map$1$2$1
                r1.<init>(r11)
            L1a:
                java.lang.Object r11 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L3b
                if (r3 != r4) goto L34
                java.lang.Object r9 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r1.L$1
                com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel$special$$inlined$map$1$2$1 r9 = (com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lee
            L34:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                r9 = 0
                return r9
            L3b:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r9 = r9.$this_unsafeFlow
                r11 = r10
                com.android.systemui.util.kotlin.WithPrev r11 = (com.android.systemui.util.kotlin.WithPrev) r11
                java.lang.Object r3 = r11.previousValue
                java.util.List r3 = (java.util.List) r3
                java.lang.Object r11 = r11.newValue
                java.util.List r11 = (java.util.List) r11
                java.lang.Iterable r11 = (java.lang.Iterable) r11
                java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
                r3.<init>()
                java.util.Iterator r11 = r11.iterator()
            L56:
                boolean r5 = r11.hasNext()
                if (r5 == 0) goto L7b
                java.lang.Object r5 = r11.next()
                r6 = r5
                com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel r6 = (com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel) r6
                java.lang.String r6 = r6.getPackageName()
                java.lang.Object r7 = r3.get(r6)
                if (r7 != 0) goto L75
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                r3.put(r6, r7)
            L75:
                java.util.List r7 = (java.util.List) r7
                r7.add(r5)
                goto L56
            L7b:
                java.util.ArrayList r11 = new java.util.ArrayList
                int r5 = r3.size()
                r11.<init>(r5)
                java.util.Set r3 = r3.entrySet()
                java.util.Iterator r3 = r3.iterator()
            L8c:
                boolean r5 = r3.hasNext()
                r6 = 0
                if (r5 == 0) goto La9
                java.lang.Object r5 = r3.next()
                java.util.Map$Entry r5 = (java.util.Map.Entry) r5
                java.lang.Object r5 = r5.getValue()
                java.util.List r5 = (java.util.List) r5
                java.lang.Object r5 = r5.get(r6)
                com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel r5 = (com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel) r5
                r11.add(r5)
                goto L8c
            La9:
                java.util.ArrayList r3 = new java.util.ArrayList
                r5 = 10
                int r5 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r11, r5)
                r3.<init>(r5)
                int r5 = r11.size()
                r7 = r6
            Lb9:
                if (r7 >= r5) goto Lcb
                java.lang.Object r8 = r11.get(r7)
                int r7 = r7 + 1
                com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel r8 = (com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel) r8
                com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel$PrunedNotificationChipModel r8 = com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel.access$toPrunedModel(r0, r8)
                r3.add(r8)
                goto Lb9
            Lcb:
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r1.L$0 = r11
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r11
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r1.L$2 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r1.L$3 = r10
                r1.I$0 = r6
                r1.label = r4
                java.lang.Object r9 = r9.emit(r3, r1)
                if (r9 != r2) goto Lee
                return r2
            Lee:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        NotifChipsViewModel notifChipsViewModel = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = notifChipsViewModel;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
