package com.oplus.systemui.notification.row.material;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r10
                com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1$2$1
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L31
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$1
                com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1$2$1 r8 = (com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto L74
            L31:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                r8 = 0
                return r8
            L38:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r8 = r8.$this_unsafeFlow
                r10 = r9
                com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher$DarkChange r10 = (com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher.DarkChange) r10
                float r10 = r10.darkIntensity
                double r4 = (double) r10
                r6 = 4602678819172646912(0x3fe0000000000000, double:0.5)
                int r10 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                r2 = 0
                if (r10 < 0) goto L4c
                r10 = r3
                goto L4d
            L4c:
                r10 = r2
            L4d:
                java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r10)
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$0 = r4
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r4
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$2 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$3 = r9
                r0.I$0 = r2
                r0.label = r3
                java.lang.Object r8 = r8.emit(r10, r0)
                if (r8 != r1) goto L74
                return r1
            L74:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1 notificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1 = (NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1) this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = notificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$map$1.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$filter$1$2 notificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$filter$1$2 = new NotificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$filter$1$2();
                notificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = stateFlow.collect(notificationMaterialColorModeController$startStatusBarDarkCollection$1$invokeSuspend$$inlined$filter$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
