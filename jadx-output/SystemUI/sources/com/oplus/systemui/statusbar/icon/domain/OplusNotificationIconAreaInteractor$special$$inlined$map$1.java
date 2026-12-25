package com.oplus.systemui.statusbar.icon.domain;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusNotificationIconAreaInteractor$special$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.icon.domain.OplusNotificationIconAreaInteractor$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.oplus.systemui.statusbar.icon.domain.OplusNotificationIconAreaInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
        /* loaded from: classes.dex */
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

        /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                boolean r0 = r11 instanceof com.oplus.systemui.statusbar.icon.domain.OplusNotificationIconAreaInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r11
                com.oplus.systemui.statusbar.icon.domain.OplusNotificationIconAreaInteractor$special$$inlined$map$1$2$1 r0 = (com.oplus.systemui.statusbar.icon.domain.OplusNotificationIconAreaInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.oplus.systemui.statusbar.icon.domain.OplusNotificationIconAreaInteractor$special$$inlined$map$1$2$1 r0 = new com.oplus.systemui.statusbar.icon.domain.OplusNotificationIconAreaInteractor$special$$inlined$map$1$2$1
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
                com.oplus.systemui.statusbar.icon.domain.OplusNotificationIconAreaInteractor$special$$inlined$map$1$2$1 r9 = (com.oplus.systemui.statusbar.icon.domain.OplusNotificationIconAreaInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lb1
            L32:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                r9 = 0
                return r9
            L39:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r9 = r9.$this_unsafeFlow
                r11 = r10
                java.util.Set r11 = (java.util.Set) r11
                java.lang.Iterable r11 = (java.lang.Iterable) r11
                java.util.HashSet r2 = new java.util.HashSet
                r2.<init>()
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.Iterator r11 = r11.iterator()
            L51:
                boolean r5 = r11.hasNext()
                if (r5 == 0) goto L89
                java.lang.Object r5 = r11.next()
                r6 = r5
                com.android.systemui.statusbar.notification.icon.domain.interactor.ActiveNotificationIconModel r6 = (com.android.systemui.statusbar.notification.icon.domain.interactor.ActiveNotificationIconModel) r6
                java.lang.String r7 = r6.getPackageName()
                java.lang.String r8 = "android.systemui.cts"
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
                if (r7 != 0) goto L7b
                com.oplusos.systemui.common.feature.FeatureOption r7 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
                r7.getClass()
                boolean r7 = com.oplusos.systemui.common.feature.FeatureOption.isExpRegion()
                if (r7 == 0) goto L76
                goto L7b
            L76:
                java.lang.String r6 = r6.getPackageName()
                goto L7f
            L7b:
                java.lang.String r6 = r6.getNotifKey()
            L7f:
                boolean r6 = r2.add(r6)
                if (r6 == 0) goto L51
                r4.add(r5)
                goto L51
            L89:
                java.util.Set r11 = kotlin.collections.CollectionsKt___CollectionsKt.toSet(r4)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$2 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$3 = r10
                r10 = 0
                r0.I$0 = r10
                r0.label = r3
                java.lang.Object r9 = r9.emit(r11, r0)
                if (r9 != r1) goto Lb1
                return r1
            Lb1:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.icon.domain.OplusNotificationIconAreaInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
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
