package com.android.systemui.qs.panels.ui.viewmodel.toolbar;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PowerMenuViewModel$special$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ PowerMenuViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ PowerMenuViewModel this$0;

        /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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
                boolean r0 = r11 instanceof com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r11
                com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel$special$$inlined$map$1$2$1 r0 = (com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel$special$$inlined$map$1$2$1 r0 = new com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel$special$$inlined$map$1$2$1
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
                com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel$special$$inlined$map$1$2$1 r9 = (com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lcd
            L32:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                r9 = 0
                return r9
            L39:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r11 = r9.$this_unsafeFlow
                r2 = r10
                java.util.List r2 = (java.util.List) r2
                com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel r9 = r9.this$0
                java.util.List r9 = com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel.access$getActions$p(r9)
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.Iterator r9 = r9.iterator()
            L52:
                boolean r5 = r9.hasNext()
                if (r5 == 0) goto L6d
                java.lang.Object r5 = r9.next()
                r6 = r5
                com.android.systemui.globalactions.ui.viewmodel.GlobalActionViewModel r6 = (com.android.systemui.globalactions.ui.viewmodel.GlobalActionViewModel) r6
                com.android.systemui.globalactions.shared.model.GlobalActionType r6 = r6.getKey()
                boolean r6 = r2.contains(r6)
                if (r6 == 0) goto L52
                r4.add(r5)
                goto L52
            L6d:
                java.util.ArrayList r9 = new java.util.ArrayList
                r2 = 10
                int r2 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r4, r2)
                r9.<init>(r2)
                int r2 = r4.size()
                r5 = 0
                r6 = r5
            L7e:
                if (r6 >= r2) goto L90
                java.lang.Object r7 = r4.get(r6)
                int r6 = r6 + 1
                com.android.systemui.globalactions.ui.viewmodel.GlobalActionViewModel r7 = (com.android.systemui.globalactions.ui.viewmodel.GlobalActionViewModel) r7
                com.android.systemui.globalactions.ui.viewmodel.GlobalActionUiState r7 = r7.getState()
                r9.add(r7)
                goto L7e
            L90:
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                int r4 = r9.size()
                r6 = r5
            L9a:
                if (r6 >= r4) goto Laa
                java.lang.Object r7 = r9.get(r6)
                int r6 = r6 + 1
                boolean r8 = r7 instanceof com.android.systemui.globalactions.ui.viewmodel.GlobalActionUiState.Visible
                if (r8 == 0) goto L9a
                r2.add(r7)
                goto L9a
            Laa:
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$0 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$2 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r0.L$3 = r9
                r0.I$0 = r5
                r0.label = r3
                java.lang.Object r9 = r11.emit(r2, r0)
                if (r9 != r1) goto Lcd
                return r1
            Lcd:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        PowerMenuViewModel powerMenuViewModel = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = powerMenuViewModel;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
