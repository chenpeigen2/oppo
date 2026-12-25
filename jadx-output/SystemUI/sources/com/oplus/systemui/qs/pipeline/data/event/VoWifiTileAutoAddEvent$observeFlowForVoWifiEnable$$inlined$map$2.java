package com.oplus.systemui.qs.pipeline.data.event;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class VoWifiTileAutoAddEvent$observeFlowForVoWifiEnable$$inlined$map$2 implements Flow {
    public /* synthetic */ Ref$BooleanRef $isAddVoWifi$inlined;
    public /* synthetic */ Ref$BooleanRef $isAddVoWifiOne$inlined;
    public /* synthetic */ Ref$BooleanRef $isAddVoWifiTwo$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ VoWifiTileAutoAddEvent this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent$observeFlowForVoWifiEnable$$inlined$map$2$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ Ref$BooleanRef $isAddVoWifi$inlined;
        public /* synthetic */ Ref$BooleanRef $isAddVoWifiOne$inlined;
        public /* synthetic */ Ref$BooleanRef $isAddVoWifiTwo$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ VoWifiTileAutoAddEvent this$0;

        /* renamed from: com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent$observeFlowForVoWifiEnable$$inlined$map$2$2$1, reason: invalid class name */
        /* loaded from: classes8.dex */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
            /*
                r11 = this;
                kotlin.jvm.internal.Ref$BooleanRef r0 = r11.$isAddVoWifiOne$inlined
                kotlin.jvm.internal.Ref$BooleanRef r1 = r11.$isAddVoWifiTwo$inlined
                kotlin.jvm.internal.Ref$BooleanRef r2 = r11.$isAddVoWifi$inlined
                com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent r3 = r11.this$0
                boolean r4 = r13 instanceof com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent$observeFlowForVoWifiEnable$$inlined$map$2.AnonymousClass2.AnonymousClass1
                if (r4 == 0) goto L1b
                r4 = r13
                com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent$observeFlowForVoWifiEnable$$inlined$map$2$2$1 r4 = (com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent$observeFlowForVoWifiEnable$$inlined$map$2.AnonymousClass2.AnonymousClass1) r4
                int r5 = r4.label
                r6 = -2147483648(0xffffffff80000000, float:-0.0)
                r7 = r5 & r6
                if (r7 == 0) goto L1b
                int r5 = r5 - r6
                r4.label = r5
                goto L20
            L1b:
                com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent$observeFlowForVoWifiEnable$$inlined$map$2$2$1 r4 = new com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent$observeFlowForVoWifiEnable$$inlined$map$2$2$1
                r4.<init>(r13)
            L20:
                java.lang.Object r13 = r4.result
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r6 = r4.label
                r7 = 1
                if (r6 == 0) goto L41
                if (r6 != r7) goto L3a
                java.lang.Object r11 = r4.L$3
                kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
                java.lang.Object r11 = r4.L$1
                com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent$observeFlowForVoWifiEnable$$inlined$map$2$2$1 r11 = (com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent$observeFlowForVoWifiEnable$$inlined$map$2.AnonymousClass2.AnonymousClass1) r11
                kotlin.ResultKt.throwOnFailure(r13)
                goto Le7
            L3a:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
                r11 = 0
                return r11
            L41:
                kotlin.ResultKt.throwOnFailure(r13)
                kotlinx.coroutines.flow.FlowCollector r11 = r11.$this_unsafeFlow
                r13 = r12
                java.util.Set r13 = (java.util.Set) r13
                java.util.List r6 = kotlin.collections.CollectionsKt__CollectionsJVMKt.createListBuilder()
                boolean r8 = r2.element
                r9 = 0
                if (r8 != 0) goto L74
                kotlin.Pair r8 = com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent.access$getTileVoWifiInfo$p(r3)
                java.lang.Object r8 = r8.getSecond()
                boolean r8 = r13.contains(r8)
                if (r8 == 0) goto L74
                com.oplus.systemui.qs.pipeline.data.model.TileModifySignal$Add r8 = new com.oplus.systemui.qs.pipeline.data.model.TileModifySignal$Add
                kotlin.Pair r10 = com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent.access$getTileVoWifiInfo$p(r3)
                java.lang.Object r10 = r10.getFirst()
                com.android.systemui.qs.pipeline.shared.TileSpec r10 = (com.android.systemui.qs.pipeline.shared.TileSpec) r10
                r8.<init>(r10, r9)
                r6.add(r8)
                r2.element = r7
            L74:
                boolean r2 = r1.element
                if (r2 != 0) goto L9a
                kotlin.Pair r2 = com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent.access$getTileVoWifeTwoInfo$p(r3)
                java.lang.Object r2 = r2.getSecond()
                boolean r2 = r13.contains(r2)
                if (r2 == 0) goto L9a
                com.oplus.systemui.qs.pipeline.data.model.TileModifySignal$Add r2 = new com.oplus.systemui.qs.pipeline.data.model.TileModifySignal$Add
                kotlin.Pair r8 = com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent.access$getTileVoWifeTwoInfo$p(r3)
                java.lang.Object r8 = r8.getFirst()
                com.android.systemui.qs.pipeline.shared.TileSpec r8 = (com.android.systemui.qs.pipeline.shared.TileSpec) r8
                r2.<init>(r8, r9)
                r6.add(r2)
                r1.element = r7
            L9a:
                boolean r1 = r0.element
                if (r1 != 0) goto Lc0
                kotlin.Pair r1 = com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent.access$getTileVoWifeOneInfo$p(r3)
                java.lang.Object r1 = r1.getSecond()
                boolean r13 = r13.contains(r1)
                if (r13 == 0) goto Lc0
                com.oplus.systemui.qs.pipeline.data.model.TileModifySignal$Add r13 = new com.oplus.systemui.qs.pipeline.data.model.TileModifySignal$Add
                kotlin.Pair r1 = com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent.access$getTileVoWifeOneInfo$p(r3)
                java.lang.Object r1 = r1.getFirst()
                com.android.systemui.qs.pipeline.shared.TileSpec r1 = (com.android.systemui.qs.pipeline.shared.TileSpec) r1
                r13.<init>(r1, r9)
                r6.add(r13)
                r0.element = r7
            Lc0:
                java.util.List r13 = kotlin.collections.CollectionsKt__CollectionsJVMKt.build(r6)
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r4.L$0 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r4.L$1 = r0
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r4.L$2 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r4.L$3 = r12
                r4.I$0 = r9
                r4.label = r7
                java.lang.Object r11 = r11.emit(r13, r4)
                if (r11 != r5) goto Le7
                return r5
            Le7:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.pipeline.data.event.VoWifiTileAutoAddEvent$observeFlowForVoWifiEnable$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        Ref$BooleanRef ref$BooleanRef = this.$isAddVoWifi$inlined;
        VoWifiTileAutoAddEvent voWifiTileAutoAddEvent = this.this$0;
        Ref$BooleanRef ref$BooleanRef2 = this.$isAddVoWifiTwo$inlined;
        Ref$BooleanRef ref$BooleanRef3 = this.$isAddVoWifiOne$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.$isAddVoWifi$inlined = ref$BooleanRef;
        anonymousClass2.this$0 = voWifiTileAutoAddEvent;
        anonymousClass2.$isAddVoWifiTwo$inlined = ref$BooleanRef2;
        anonymousClass2.$isAddVoWifiOne$inlined = ref$BooleanRef3;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
