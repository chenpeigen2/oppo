package com.android.systemui.qs.tiles.base.ui.viewmodel;

import android.os.UserHandle;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ UserHandle $user$inlined;
    public /* synthetic */ QSTileViewModelImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ UserHandle $user$inlined;
        public /* synthetic */ QSTileViewModelImpl this$0;

        /* renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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
                com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl r0 = r9.this$0
                boolean r1 = r11 instanceof com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r11
                com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1$2$1 r1 = (com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1$2$1 r1 = new com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1$2$1
                r1.<init>(r11)
            L1a:
                java.lang.Object r11 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 0
                r5 = 1
                if (r3 == 0) goto L3f
                if (r3 != r5) goto L39
                java.lang.Object r9 = r1.L$4
                com.android.systemui.qs.tiles.base.domain.model.DataUpdateTrigger$UserInput r9 = (com.android.systemui.qs.tiles.base.domain.model.DataUpdateTrigger.UserInput) r9
                java.lang.Object r9 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r1.L$1
                com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1$2$1 r9 = (com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lb5
            L39:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                return r4
            L3f:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r11 = r9.$this_unsafeFlow
                r3 = r10
                com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction r3 = (com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction) r3
                kotlinx.coroutines.flow.StateFlow r6 = r0.getState()
                java.util.List r6 = r6.getReplayCache()
                java.lang.Object r6 = kotlin.collections.CollectionsKt___CollectionsKt.lastOrNull(r6)
                com.android.systemui.qs.tiles.base.shared.model.QSTileState r6 = (com.android.systemui.qs.tiles.base.shared.model.QSTileState) r6
                if (r6 != 0) goto L58
                goto L89
            L58:
                kotlinx.coroutines.flow.SharedFlow r7 = com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl.access$getTileData$p(r0)
                java.util.List r7 = r7.getReplayCache()
                java.lang.Object r7 = kotlin.collections.CollectionsKt___CollectionsKt.lastOrNull(r7)
                if (r7 != 0) goto L67
                goto L89
            L67:
                com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger r4 = com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl.access$getQsTileLogger$p(r0)
                com.android.systemui.qs.pipeline.shared.TileSpec r8 = com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl.access$getSpec(r0)
                r4.logUserActionPipeline(r8, r3, r6, r7)
                com.android.systemui.qs.tiles.base.ui.analytics.QSTileAnalytics r4 = com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl.access$getQsTileAnalytics$p(r0)
                com.android.systemui.qs.tiles.base.shared.model.QSTileConfig r0 = r0.getConfig()
                r4.trackUserAction(r0, r3)
                com.android.systemui.qs.tiles.base.domain.model.DataUpdateTrigger$UserInput r4 = new com.android.systemui.qs.tiles.base.domain.model.DataUpdateTrigger$UserInput
                com.android.systemui.qs.tiles.base.domain.model.QSTileInput r0 = new com.android.systemui.qs.tiles.base.domain.model.QSTileInput
                android.os.UserHandle r9 = r9.$user$inlined
                r0.<init>(r9, r3, r7)
                r4.<init>(r0)
            L89:
                if (r4 == 0) goto Lb5
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r1.L$0 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r1.L$2 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r1.L$3 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r1.L$4 = r9
                r9 = 0
                r1.I$0 = r9
                r1.label = r5
                java.lang.Object r9 = r11.emit(r4, r1)
                if (r9 != r2) goto Lb5
                return r2
            Lb5:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$userInputFlow$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        QSTileViewModelImpl qSTileViewModelImpl = this.this$0;
        UserHandle userHandle = this.$user$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = qSTileViewModelImpl;
        anonymousClass2.$user$inlined = userHandle;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
