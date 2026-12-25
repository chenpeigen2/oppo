package com.android.systemui.keyguard.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SideFpsProgressBarViewModel$special$$inlined$map$2 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ SideFpsProgressBarViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ SideFpsProgressBarViewModel this$0;

        /* renamed from: com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2$2$1, reason: invalid class name */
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
                com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel r0 = r9.this$0
                boolean r1 = r11 instanceof com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r11
                com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2$2$1 r1 = (com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2$2$1 r1 = new com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2$2$1
                r1.<init>(r11)
            L1a:
                java.lang.Object r11 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L3b
                if (r3 != r4) goto L34
                java.lang.Object r9 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r1.L$1
                com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2$2$1 r9 = (com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lcf
            L34:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                r9 = 0
                return r9
            L3b:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r9 = r9.$this_unsafeFlow
                r11 = r10
                kotlin.Pair r11 = (kotlin.Pair) r11
                java.lang.Object r3 = r11.component1()
                com.android.systemui.display.shared.model.DisplayRotation r3 = (com.android.systemui.display.shared.model.DisplayRotation) r3
                java.lang.Object r11 = r11.component2()
                com.android.systemui.biometrics.domain.model.SideFpsSensorLocation r11 = (com.android.systemui.biometrics.domain.model.SideFpsSensorLocation) r11
                android.content.Context r5 = com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel.access$getContext$p(r0)
                android.content.res.Resources r5 = r5.getResources()
                r6 = 2131172617(0x7f071d09, float:1.7959654E38)
                float r5 = r5.getDimension(r6)
                int r5 = (int) r5
                android.graphics.Point r6 = new android.graphics.Point
                int r7 = r11.getLeft()
                int r8 = r11.getTop()
                r6.<init>(r7, r8)
                int r0 = r0.getProgressBarThickness()
                int r0 = r0 + r5
                boolean r7 = r11.isSensorVerticalInDefaultOrientation
                boolean r8 = com.android.systemui.display.shared.model.DisplayRotationKt.isDefaultOrientation(r3)
                if (r7 != r8) goto L97
                int r7 = r6.y
                int r11 = r11.getLength()
                int r11 = r11 + r7
                r6.y = r11
                com.android.systemui.display.shared.model.DisplayRotation r11 = com.android.systemui.display.shared.model.DisplayRotation.ROTATION_180
                if (r3 == r11) goto L91
                com.android.systemui.display.shared.model.DisplayRotation r11 = com.android.systemui.display.shared.model.DisplayRotation.ROTATION_90
                if (r3 != r11) goto L8b
                goto L91
            L8b:
                int r11 = r6.x
                int r11 = r11 - r0
                r6.x = r11
                goto Lab
            L91:
                int r11 = r6.x
                int r11 = r11 + r5
                r6.x = r11
                goto Lab
            L97:
                com.android.systemui.display.shared.model.DisplayRotation r11 = com.android.systemui.display.shared.model.DisplayRotation.ROTATION_0
                if (r3 == r11) goto La6
                com.android.systemui.display.shared.model.DisplayRotation r11 = com.android.systemui.display.shared.model.DisplayRotation.ROTATION_90
                if (r3 != r11) goto La0
                goto La6
            La0:
                int r11 = r6.y
                int r11 = r11 - r0
                r6.y = r11
                goto Lab
            La6:
                int r11 = r6.y
                int r11 = r11 + r5
                r6.y = r11
            Lab:
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r1.L$0 = r11
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r1.L$1 = r11
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r1.L$2 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r1.L$3 = r10
                r10 = 0
                r1.I$0 = r10
                r1.label = r4
                java.lang.Object r9 = r9.emit(r6, r1)
                if (r9 != r2) goto Lcf
                return r2
            Lcf:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        SideFpsProgressBarViewModel sideFpsProgressBarViewModel = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = sideFpsProgressBarViewModel;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
