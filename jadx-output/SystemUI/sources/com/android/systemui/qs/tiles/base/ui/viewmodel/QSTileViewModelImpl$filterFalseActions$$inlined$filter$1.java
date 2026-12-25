package com.android.systemui.qs.tiles.base.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSTileViewModelImpl$filterFalseActions$$inlined$filter$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ QSTileViewModelImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ QSTileViewModelImpl this$0;

        /* renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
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
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl r0 = r6.this$0
                boolean r1 = r8 instanceof com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r8
                com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2$1 r1 = (com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2$1 r1 = new com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2$1
                r1.<init>(r8)
            L1a:
                java.lang.Object r8 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 0
                r5 = 1
                if (r3 == 0) goto L3a
                if (r3 != r5) goto L34
                java.lang.Object r6 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r1.L$1
                com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2$1 r6 = (com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L97
            L34:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                return r4
            L3a:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
                r8 = r7
                com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction r8 = (com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction) r8
                boolean r3 = r8 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.Click
                if (r3 != 0) goto L5c
                boolean r3 = r8 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.ToggleClick
                if (r3 == 0) goto L4b
                goto L5c
            L4b:
                boolean r3 = r8 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.LongClick
                if (r3 == 0) goto L58
                com.android.systemui.plugins.FalsingManager r3 = com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl.access$getFalsingManager$p(r0)
                boolean r3 = r3.isFalseLongTap(r5)
                goto L64
            L58:
                kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                return r4
            L5c:
                com.android.systemui.plugins.FalsingManager r3 = com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl.access$getFalsingManager$p(r0)
                boolean r3 = r3.isFalseTap(r5)
            L64:
                if (r3 == 0) goto L71
                com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger r4 = com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl.access$getQsTileLogger$p(r0)
                com.android.systemui.qs.pipeline.shared.TileSpec r0 = com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl.access$getSpec(r0)
                r4.logUserActionRejectedByFalsing(r8, r0)
            L71:
                if (r3 != 0) goto L97
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r1.L$0 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r1.L$2 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r1.L$3 = r8
                r8 = 0
                r1.I$0 = r8
                r1.label = r5
                java.lang.Object r6 = r6.emit(r7, r1)
                if (r6 != r2) goto L97
                return r2
            L97:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        QSTileViewModelImpl qSTileViewModelImpl = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = qSTileViewModelImpl;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
