package com.android.systemui.keyguard.ui;

import android.view.animation.Interpolator;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState-74qcysc$$inlined$mapNotNull$1, reason: invalid class name */
/* loaded from: classes.dex */
public final class KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1 implements Flow {
    public /* synthetic */ float $chunks$inlined;
    public /* synthetic */ Interpolator $interpolator$inlined;
    public /* synthetic */ Function0 $onCancel$inlined;
    public /* synthetic */ Function0 $onFinish$inlined;
    public /* synthetic */ Function0 $onStart$inlined;
    public /* synthetic */ Function1 $onStep$inlined;
    public /* synthetic */ float $start$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState-74qcysc$$inlined$mapNotNull$1$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ float $chunks$inlined;
        public /* synthetic */ Interpolator $interpolator$inlined;
        public /* synthetic */ Function0 $onCancel$inlined;
        public /* synthetic */ Function0 $onFinish$inlined;
        public /* synthetic */ Function0 $onStart$inlined;
        public /* synthetic */ Function1 $onStep$inlined;
        public /* synthetic */ float $start$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState-74qcysc$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Type inference failed for: r4v3, types: [com.android.systemui.keyguard.ui.StateToValue] */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r17, kotlin.coroutines.Continuation r18) {
            /*
                Method dump skipped, instructions count: 239
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        Function0 function0 = this.$onCancel$inlined;
        Function0 function02 = this.$onFinish$inlined;
        float f = this.$start$inlined;
        float f2 = this.$chunks$inlined;
        Function0 function03 = this.$onStart$inlined;
        Function1 function1 = this.$onStep$inlined;
        Interpolator interpolator = this.$interpolator$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.$onCancel$inlined = function0;
        anonymousClass2.$onFinish$inlined = function02;
        anonymousClass2.$start$inlined = f;
        anonymousClass2.$chunks$inlined = f2;
        anonymousClass2.$onStart$inlined = function03;
        anonymousClass2.$onStep$inlined = function1;
        anonymousClass2.$interpolator$inlined = interpolator;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
