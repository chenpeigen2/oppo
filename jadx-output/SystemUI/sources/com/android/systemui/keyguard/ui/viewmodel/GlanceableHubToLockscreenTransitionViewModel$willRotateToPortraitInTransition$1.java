package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class GlanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1 extends SuspendLambda implements Function4 {
    private /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        GlanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1 glanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1 = new GlanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1(4, (Continuation) obj4);
        glanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1.L$0 = (FlowCollector) obj;
        glanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1.Z$0 = zBooleanValue;
        glanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1.Z$1 = zBooleanValue2;
        return glanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (z) {
                Boolean boolBoxBoolean = Boxing.boxBoolean(z2);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.Z$0 = z;
                this.Z$1 = z2;
                this.label = 1;
                if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
