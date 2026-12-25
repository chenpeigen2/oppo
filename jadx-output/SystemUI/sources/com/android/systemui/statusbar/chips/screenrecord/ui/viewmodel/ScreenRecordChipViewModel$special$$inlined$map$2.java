package com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenRecordChipViewModel$special$$inlined$map$2 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2$2$1, reason: invalid class name */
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
                boolean r0 = r8 instanceof com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2$2$1 r0 = (com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2$2$1 r0 = new com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2$2$1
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
                com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2$2$1 r6 = (com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L98
            L31:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L38:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
                r8 = r7
                com.android.systemui.util.kotlin.WithPrev r8 = (com.android.systemui.util.kotlin.WithPrev) r8
                java.lang.Object r2 = r8.previousValue
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r2 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel) r2
                java.lang.Object r8 = r8.newValue
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel r8 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel) r8
                boolean r4 = r2 instanceof com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active
                if (r4 == 0) goto L74
                boolean r4 = r8 instanceof com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active
                if (r4 == 0) goto L74
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Active r2 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active) r2
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Content r2 = r2.getContent()
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Active r8 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active) r8
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Content r4 = r8.getContent()
                boolean r5 = r2 instanceof com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content.Timer
                if (r5 == 0) goto L74
                boolean r5 = r4 instanceof com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content.Timer
                if (r5 == 0) goto L74
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Content$Timer r4 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content.Timer) r4
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Content$Timer r2 = (com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content.Timer) r2
                com.android.systemui.statusbar.chips.ui.model.Chronometer r2 = r2.getValue()
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Content$Timer r2 = com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content.Timer.copy$default(r4, r2)
                com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Active r8 = com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active.copy$default(r8, r2)
            L74:
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$2 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$3 = r7
                r7 = 0
                r0.I$0 = r7
                r0.label = r3
                java.lang.Object r6 = r6.emit(r8, r0)
                if (r6 != r1) goto L98
                return r1
            L98:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel.ScreenRecordChipViewModel$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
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
