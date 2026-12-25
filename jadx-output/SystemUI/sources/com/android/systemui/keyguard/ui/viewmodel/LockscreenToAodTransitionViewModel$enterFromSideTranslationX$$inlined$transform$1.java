package com.android.systemui.keyguard.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Flow $this_transform;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LockscreenToAodTransitionViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ FlowCollector $$this$flow;
        public /* synthetic */ LockscreenToAodTransitionViewModel this$0;

        /* renamed from: com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes6.dex */
        public final class C03111 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public C03111(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass1.this.emit(null, this);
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
                boolean r0 = r8 instanceof com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1.AnonymousClass1.C03111
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1$1$1 r0 = (com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1.AnonymousClass1.C03111) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1$1$1 r0 = new com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1$1$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L40
                if (r2 != r3) goto L39
                java.lang.Object r6 = r0.L$4
                com.android.systemui.power.shared.model.WakefulnessModel r6 = (com.android.systemui.power.shared.model.WakefulnessModel) r6
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$2
                com.android.systemui.keyguard.ui.StateToValue r6 = (com.android.systemui.keyguard.ui.StateToValue) r6
                java.lang.Object r6 = r0.L$1
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L8a
            L39:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L40:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r8 = r6.$$this$flow
                r2 = r7
                com.android.systemui.keyguard.ui.StateToValue r2 = (com.android.systemui.keyguard.ui.StateToValue) r2
                com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel r6 = r6.this$0
                com.android.systemui.power.domain.interactor.PowerInteractor r6 = com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel.access$getPowerInteractor$p(r6)
                kotlinx.coroutines.flow.StateFlow r6 = r6.getDetailedWakefulness()
                java.lang.Object r6 = r6.getValue()
                com.android.systemui.power.shared.model.WakefulnessModel r6 = (com.android.systemui.power.shared.model.WakefulnessModel) r6
                com.android.systemui.power.shared.model.WakeSleepReason r4 = r6.getLastSleepReason()
                com.android.systemui.power.shared.model.WakeSleepReason r5 = com.android.systemui.power.shared.model.WakeSleepReason.FOLD
                if (r4 != r5) goto L8a
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$0 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r0.L$2 = r7
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$3 = r7
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$4 = r6
                r6 = 0
                r0.I$0 = r6
                r0.label = r3
                java.lang.Object r6 = r8.emit(r2, r0)
                if (r6 != r1) goto L8a
                return r1
            L8a:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1(Flow flow, Continuation continuation, LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel) {
        super(2, continuation);
        this.$this_transform = flow;
        this.this$0 = lockscreenToAodTransitionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1 lockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1 = new LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1(this.$this_transform, continuation, this.this$0);
        lockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1.L$0 = obj;
        return lockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flow = this.$this_transform;
            LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = lockscreenToAodTransitionViewModel;
            anonymousClass1.$$this$flow = flowCollector;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
