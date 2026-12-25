package com.android.systemui.qs.tiles.impl.night.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NightDisplayTileDataInteractor$tileData$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ NightDisplayTileDataInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ NightDisplayTileDataInteractor this$0;

        /* renamed from: com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
            /*
                r11 = this;
                boolean r0 = r13 instanceof com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r13
                com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1$2$1 r0 = (com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1$2$1 r0 = new com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1$2$1
                r0.<init>(r13)
            L18:
                java.lang.Object r13 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r11 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
                java.lang.Object r11 = r0.L$1
                com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1$2$1 r11 = (com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1.AnonymousClass2.AnonymousClass1) r11
                kotlin.ResultKt.throwOnFailure(r13)
                goto L80
            L31:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
                r11 = 0
                return r11
            L38:
                kotlin.ResultKt.throwOnFailure(r13)
                kotlinx.coroutines.flow.FlowCollector r13 = r11.$this_unsafeFlow
                r2 = r12
                com.android.systemui.accessibility.data.model.NightDisplayState r2 = (com.android.systemui.accessibility.data.model.NightDisplayState) r2
                com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor r4 = r11.this$0
                int r5 = r2.getAutoMode()
                boolean r6 = r2.isActivated
                java.time.LocalTime r7 = r2.getStartTime()
                java.time.LocalTime r8 = r2.getEndTime()
                boolean r9 = r2.getShouldForceAutoMode()
                boolean r10 = r2.getLocationEnabled()
                com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel r11 = com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor.access$generateModel(r4, r5, r6, r7, r8, r9, r10)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r0.L$2 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
                r0.L$3 = r12
                r12 = 0
                r0.I$0 = r12
                r0.label = r3
                java.lang.Object r11 = r13.emit(r11, r0)
                if (r11 != r1) goto L80
                return r1
            L80:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.night.domain.interactor.NightDisplayTileDataInteractor$tileData$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        NightDisplayTileDataInteractor nightDisplayTileDataInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = nightDisplayTileDataInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
