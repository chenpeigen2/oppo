package com.android.systemui.inputdevice.tutorial.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class TutorialSchedulerInteractor$touchpadScheduleFlow$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TutorialSchedulerInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TutorialSchedulerInteractor$touchpadScheduleFlow$1(TutorialSchedulerInteractor tutorialSchedulerInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = tutorialSchedulerInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TutorialSchedulerInteractor$touchpadScheduleFlow$1 tutorialSchedulerInteractor$touchpadScheduleFlow$1 = new TutorialSchedulerInteractor$touchpadScheduleFlow$1(this.this$0, continuation);
        tutorialSchedulerInteractor$touchpadScheduleFlow$1.L$0 = obj;
        return tutorialSchedulerInteractor$touchpadScheduleFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TutorialSchedulerInteractor$touchpadScheduleFlow$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
    
        if (r0.emit(r7, r6) != r1) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r6.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L28
            if (r2 == r5) goto L24
            if (r2 == r4) goto L20
            if (r2 != r3) goto L19
            kotlin.ResultKt.throwOnFailure(r7)
            goto L66
        L19:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L20:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L55
        L24:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3e
        L28:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor r7 = r6.this$0
            com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository r7 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.access$getRepo$p(r7)
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r2 = com.android.systemui.inputdevice.tutorial.data.repository.DeviceType.TOUCHPAD
            r6.L$0 = r0
            r6.label = r5
            java.lang.Object r7 = r7.isNotified(r2, r6)
            if (r7 != r1) goto L3e
            goto L65
        L3e:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L66
            com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor r7 = r6.this$0
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r2 = com.android.systemui.inputdevice.tutorial.data.repository.DeviceType.TOUCHPAD
            r6.L$0 = r0
            r6.label = r4
            java.lang.Object r7 = com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor.access$schedule(r7, r2, r6)
            if (r7 != r1) goto L55
            goto L65
        L55:
            com.android.systemui.inputdevice.tutorial.data.repository.DeviceType r7 = com.android.systemui.inputdevice.tutorial.data.repository.DeviceType.TOUCHPAD
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r6.L$0 = r2
            r6.label = r3
            java.lang.Object r6 = r0.emit(r7, r6)
            if (r6 != r1) goto L66
        L65:
            return r1
        L66:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$touchpadScheduleFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
