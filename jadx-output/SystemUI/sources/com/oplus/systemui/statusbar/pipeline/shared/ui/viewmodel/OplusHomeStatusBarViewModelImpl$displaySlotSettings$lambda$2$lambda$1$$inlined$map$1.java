package com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ int $user$inlined;
    public /* synthetic */ Object this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ int $user$inlined;
        public /* synthetic */ OplusHomeStatusBarViewModelImpl this$0;

        /* renamed from: com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1$2$1, reason: invalid class name */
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
                int r0 = r9.$user$inlined
                boolean r1 = r11 instanceof com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r11
                com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1$2$1 r1 = (com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1$2$1 r1 = new com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1$2$1
                r1.<init>(r11)
            L1a:
                java.lang.Object r11 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 0
                r5 = 1
                if (r3 == 0) goto L3a
                if (r3 != r5) goto L34
                java.lang.Object r9 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r1.L$1
                com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1$2$1 r9 = (com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto L89
            L34:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                return r4
            L3a:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r11 = r9.$this_unsafeFlow
                r3 = r10
                kotlin.Unit r3 = (kotlin.Unit) r3
                com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl r9 = r9.this$0
                com.android.systemui.util.settings.SecureSettings r9 = com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl.access$getSecureSettings$p(r9)
                java.lang.String r3 = "carrier_info_settings_show"
                r6 = 0
                int r9 = r9.getIntForUser(r3, r6, r0)
                java.lang.String r3 = " (user="
                java.lang.String r7 = ")"
                java.lang.String r8 = "displaySlot flow emit: "
                java.lang.String r0 = androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0.m(r8, r9, r0, r3, r7)
                r3 = 8
                java.lang.String r7 = "QuickSettings"
                java.lang.String r8 = "OplusHomeStatusBarViewModel"
                com.oplusos.systemui.common.util.LogUtil.i$default(r7, r8, r0, r4, r3)
                java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r9)
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r1.L$0 = r0
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r0
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r1.L$2 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r1.L$3 = r10
                r1.I$0 = r6
                r1.label = r5
                java.lang.Object r9 = r11.emit(r9, r1)
                if (r9 != r2) goto L89
                return r2
            L89:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                OplusHomeStatusBarViewModelImpl oplusHomeStatusBarViewModelImpl = (OplusHomeStatusBarViewModelImpl) this.this$0;
                int i = this.$user$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = oplusHomeStatusBarViewModelImpl;
                anonymousClass2.$user$inlined = i;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                int i2 = this.$user$inlined;
                Integer num = (Integer) this.this$0;
                OplusHomeStatusBarViewModelImpl$operatorNameForDisplaySlot$lambda$7$lambda$6$$inlined$map$1$2 oplusHomeStatusBarViewModelImpl$operatorNameForDisplaySlot$lambda$7$lambda$6$$inlined$map$1$2 = new OplusHomeStatusBarViewModelImpl$operatorNameForDisplaySlot$lambda$7$lambda$6$$inlined$map$1$2();
                oplusHomeStatusBarViewModelImpl$operatorNameForDisplaySlot$lambda$7$lambda$6$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                oplusHomeStatusBarViewModelImpl$operatorNameForDisplaySlot$lambda$7$lambda$6$$inlined$map$1$2.$slot$inlined = i2;
                oplusHomeStatusBarViewModelImpl$operatorNameForDisplaySlot$lambda$7$lambda$6$$inlined$map$1$2.$subId$inlined = num;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(oplusHomeStatusBarViewModelImpl$operatorNameForDisplaySlot$lambda$7$lambda$6$$inlined$map$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
