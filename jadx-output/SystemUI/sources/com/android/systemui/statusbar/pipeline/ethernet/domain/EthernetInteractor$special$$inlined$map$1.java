package com.android.systemui.statusbar.pipeline.ethernet.domain;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class EthernetInteractor$special$$inlined$map$1 implements Flow {
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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
                boolean r0 = r8 instanceof com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor$special$$inlined$map$1$2$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L38
                if (r2 != r4) goto L32
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$1
                com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor$special$$inlined$map$1$2$1 r6 = (com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L9b
            L32:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                return r3
            L38:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
                r8 = r7
                com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel r8 = (com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel) r8
                com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel$Ethernet r2 = r8.getEthernet()
                boolean r2 = r2.isDefault
                r5 = 0
                if (r2 == 0) goto L78
                com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel$Ethernet r2 = r8.getEthernet()
                boolean r2 = r2.getDisableSlot()
                if (r2 != 0) goto L78
                boolean r8 = r8.isValidated
                int[] r2 = com.android.settingslib.AccessibilityContentDescriptions.ETHERNET_CONNECTION_VALUES
                if (r8 == 0) goto L69
                com.android.systemui.common.shared.model.Icon$Resource r3 = new com.android.systemui.common.shared.model.Icon$Resource
                com.android.systemui.common.shared.model.ContentDescription$Resource r8 = new com.android.systemui.common.shared.model.ContentDescription$Resource
                r2 = r2[r4]
                r8.<init>(r2)
                r2 = 2131236989(0x7f08187d, float:1.8090216E38)
                r3.<init>(r2, r8)
                goto L78
            L69:
                com.android.systemui.common.shared.model.Icon$Resource r3 = new com.android.systemui.common.shared.model.Icon$Resource
                com.android.systemui.common.shared.model.ContentDescription$Resource r8 = new com.android.systemui.common.shared.model.ContentDescription$Resource
                r2 = r2[r5]
                r8.<init>(r2)
                r2 = 2131236988(0x7f08187c, float:1.8090214E38)
                r3.<init>(r2, r8)
            L78:
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$0 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r8
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$2 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$3 = r7
                r0.I$0 = r5
                r0.label = r4
                java.lang.Object r6 = r6.emit(r3, r0)
                if (r6 != r1) goto L9b
                return r1
            L9b:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        StateFlow stateFlow = this.$this_unsafeTransform$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        VarHandle.storeStoreFence();
        Object objCollect = stateFlow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
