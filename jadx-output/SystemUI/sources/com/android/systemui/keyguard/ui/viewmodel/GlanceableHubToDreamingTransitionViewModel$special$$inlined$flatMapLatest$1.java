package com.android.systemui.keyguard.ui.viewmodel;

import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GlanceableHubToDreamingTransitionViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ GlanceableHubToDreamingTransitionViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlanceableHubToDreamingTransitionViewModel$special$$inlined$flatMapLatest$1(Continuation continuation, GlanceableHubToDreamingTransitionViewModel glanceableHubToDreamingTransitionViewModel) {
        super(3, continuation);
        this.this$0 = glanceableHubToDreamingTransitionViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        GlanceableHubToDreamingTransitionViewModel$special$$inlined$flatMapLatest$1 glanceableHubToDreamingTransitionViewModel$special$$inlined$flatMapLatest$1 = new GlanceableHubToDreamingTransitionViewModel$special$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0);
        glanceableHubToDreamingTransitionViewModel$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        glanceableHubToDreamingTransitionViewModel$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return glanceableHubToDreamingTransitionViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iIntValue = ((Number) obj2).intValue();
            KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.this$0.transitionAnimation;
            long j = GlanceableHubToDreamingTransitionViewModel.FROM_GLANCEABLE_HUB_DURATION;
            Interpolator interpolator = Interpolators.EMPHASIZED;
            GlanceableHubToDreamingTransitionViewModel$dreamOverlayTranslationX$1$1 glanceableHubToDreamingTransitionViewModel$dreamOverlayTranslationX$1$1 = new GlanceableHubToDreamingTransitionViewModel$dreamOverlayTranslationX$1$1();
            glanceableHubToDreamingTransitionViewModel$dreamOverlayTranslationX$1$1.$translatePx = iIntValue;
            VarHandle.storeStoreFence();
            GlanceableHubToDreamingTransitionViewModel$dreamOverlayTranslationX$1$2 glanceableHubToDreamingTransitionViewModel$dreamOverlayTranslationX$1$2 = new GlanceableHubToDreamingTransitionViewModel$dreamOverlayTranslationX$1$2();
            glanceableHubToDreamingTransitionViewModel$dreamOverlayTranslationX$1$2.$translatePx = iIntValue;
            VarHandle.storeStoreFence();
            Flow flowM6021sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, j, glanceableHubToDreamingTransitionViewModel$dreamOverlayTranslationX$1$1, 0L, null, glanceableHubToDreamingTransitionViewModel$dreamOverlayTranslationX$1$2, null, interpolator, "GLANCEABLE_HUB->LOCKSCREEN: dreamOverlayTranslationX", 44);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowM6021sharedFlow74qcysc$default, this) == coroutine_suspended) {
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
