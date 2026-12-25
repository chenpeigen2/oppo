package com.oplus.systemui.keyguard.ui.viewmodel;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusKeyguardClockViewModel$clockSizeStateFlow$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Flow $combinedFlow;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ OplusKeyguardClockViewModel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel$clockSizeStateFlow$2$1$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ FlowCollector $$this$flow;
        public /* synthetic */ Ref$BooleanRef $hasPendingSmallState;
        public /* synthetic */ Ref$ObjectRef $previousExtStateEvent;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0078  */
        /* JADX WARN: Type inference failed for: r3v1, types: [T, com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController$ExtStateEvent, java.lang.Object] */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                kotlin.Triple r9 = (kotlin.Triple) r9
                kotlin.jvm.internal.Ref$BooleanRef r0 = r8.$hasPendingSmallState
                kotlin.jvm.internal.Ref$ObjectRef r1 = r8.$previousExtStateEvent
                java.lang.Object r2 = r9.component1()
                com.android.systemui.keyguard.shared.model.ClockSize r2 = (com.android.systemui.keyguard.shared.model.ClockSize) r2
                java.lang.Object r3 = r9.component2()
                com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController$ExtStateEvent r3 = (com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController.ExtStateEvent) r3
                java.lang.Object r9 = r9.component3()
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r5 = "clockSizeStateFlow(), clockSizeValue = "
                r4.<init>(r5)
                r4.append(r2)
                java.lang.String r5 = ", extStateEvent = "
                r4.append(r5)
                r4.append(r3)
                java.lang.String r4 = r4.toString()
                java.lang.String r5 = "OplusKeyguardClockViewModel"
                com.oplusos.keyguard.utils.KgdLogUtil.i(r5, r4)
                int r4 = r3.getNewState()
                r5 = 0
                r6 = 1
                if (r4 == 0) goto L61
                if (r4 == r6) goto L59
                r7 = 2
                if (r4 == r7) goto L51
                com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel$ClockSizeState r4 = new com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel$ClockSizeState
                T r7 = r1.element
                boolean r7 = r3.equals(r7)
                r6 = r6 ^ r7
                r4.<init>(r2, r6, r3, r9)
                goto L90
            L51:
                com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel$ClockSizeState r4 = new com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel$ClockSizeState
                com.android.systemui.keyguard.shared.model.ClockSize r2 = com.android.systemui.keyguard.shared.model.ClockSize.IMMERSED
                r4.<init>(r2, r6, r3, r9)
                goto L90
            L59:
                com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel$ClockSizeState r4 = new com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel$ClockSizeState
                com.android.systemui.keyguard.shared.model.ClockSize r2 = com.android.systemui.keyguard.shared.model.ClockSize.LARGE
                r4.<init>(r2, r6, r3, r9)
                goto L90
            L61:
                com.android.systemui.keyguard.shared.model.ClockSize r4 = com.android.systemui.keyguard.shared.model.ClockSize.LARGE
                if (r2 != r4) goto L7a
                int r4 = r3.getReason()
                r7 = 111(0x6f, float:1.56E-43)
                if (r4 != r7) goto L7a
                r0.element = r6
                T r4 = r1.element
                boolean r4 = r3.equals(r4)
                if (r4 != 0) goto L78
                goto L8b
            L78:
                r6 = r5
                goto L8b
            L7a:
                boolean r4 = r0.element
                if (r4 == 0) goto L81
                r0.element = r5
                goto L8b
            L81:
                r0.element = r5
                T r4 = r1.element
                boolean r4 = r3.equals(r4)
                if (r4 != 0) goto L78
            L8b:
                com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel$ClockSizeState r4 = new com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel$ClockSizeState
                r4.<init>(r2, r6, r3, r9)
            L90:
                int r9 = r3.getNewState()
                if (r9 == 0) goto L98
                r0.element = r5
            L98:
                r1.element = r3
                kotlinx.coroutines.flow.FlowCollector r8 = r8.$$this$flow
                java.lang.Object r8 = r8.emit(r4, r10)
                java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r8 != r9) goto La7
                return r8
            La7:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel$clockSizeStateFlow$2$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKeyguardClockViewModel$clockSizeStateFlow$2$1(OplusKeyguardClockViewModel oplusKeyguardClockViewModel, Flow flow, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusKeyguardClockViewModel;
        this.$combinedFlow = flow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusKeyguardClockViewModel$clockSizeStateFlow$2$1 oplusKeyguardClockViewModel$clockSizeStateFlow$2$1 = new OplusKeyguardClockViewModel$clockSizeStateFlow$2$1(this.this$0, this.$combinedFlow, continuation);
        oplusKeyguardClockViewModel$clockSizeStateFlow$2$1.L$0 = obj;
        return oplusKeyguardClockViewModel$clockSizeStateFlow$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusKeyguardClockViewModel$clockSizeStateFlow$2$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
            ref$ObjectRefM.element = this.this$0.lockScreenNotificationExtStateManager.getExtStateEvent().getValue();
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            Flow flow = this.$combinedFlow;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$hasPendingSmallState = ref$BooleanRef;
            anonymousClass1.$previousExtStateEvent = ref$ObjectRefM;
            anonymousClass1.$$this$flow = flowCollector;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(ref$ObjectRefM);
            this.L$2 = SpillingKt.nullOutSpilledVariable(ref$BooleanRef);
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
