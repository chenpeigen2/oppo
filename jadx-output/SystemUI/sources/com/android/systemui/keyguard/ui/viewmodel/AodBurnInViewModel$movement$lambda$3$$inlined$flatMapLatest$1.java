package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AodBurnInViewModel$movement$lambda$3$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ BurnInParameters $params$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AodBurnInViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AodBurnInViewModel$movement$lambda$3$$inlined$flatMapLatest$1(AodBurnInViewModel aodBurnInViewModel, BurnInParameters burnInParameters, Continuation continuation) {
        super(3, continuation);
        this.this$0 = aodBurnInViewModel;
        this.$params$inlined = burnInParameters;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AodBurnInViewModel$movement$lambda$3$$inlined$flatMapLatest$1 aodBurnInViewModel$movement$lambda$3$$inlined$flatMapLatest$1 = new AodBurnInViewModel$movement$lambda$3$$inlined$flatMapLatest$1(this.this$0, this.$params$inlined, (Continuation) obj3);
        aodBurnInViewModel$movement$lambda$3$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        aodBurnInViewModel$movement$lambda$3$$inlined$flatMapLatest$1.L$1 = obj2;
        return aodBurnInViewModel$movement$lambda$3$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Map map = (Map) obj2;
            Flow flowOnStart = FlowKt.onStart(this.this$0.keyguardInteractor.getKeyguardTranslationY(), new AodBurnInViewModel$movement$1$1$1(2, null));
            Flow flowAccess$burnIn = AodBurnInViewModel.access$burnIn(this.this$0, this.$params$inlined);
            GoneToAodTransitionViewModel goneToAodTransitionViewModel = this.this$0.goneToAodTransitionViewModel;
            Object obj3 = map.get(Boxing.boxInt(R.dimen.keyguard_enter_from_top_translation_y));
            obj3.getClass();
            Flow flowOnStart2 = FlowKt.onStart(goneToAodTransitionViewModel.enterFromTopTranslationY(((Number) obj3).intValue()), new AodBurnInViewModel$movement$1$1$2(2, null));
            GoneToAodTransitionViewModel goneToAodTransitionViewModel2 = this.this$0.goneToAodTransitionViewModel;
            Object obj4 = map.get(Boxing.boxInt(R.dimen.keyguard_enter_from_side_translation_x));
            obj4.getClass();
            Flow flowOnStart3 = FlowKt.onStart(goneToAodTransitionViewModel2.enterFromSideTranslationX(((Number) obj4).intValue()), new AodBurnInViewModel$movement$1$1$3(2, null));
            LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel = this.this$0.lockscreenToAodTransitionViewModel;
            Object obj5 = map.get(Boxing.boxInt(R.dimen.keyguard_enter_from_side_translation_x));
            obj5.getClass();
            Flow[] flowArr = {flowOnStart, flowAccess$burnIn, flowOnStart2, flowOnStart3, FlowKt.onStart(lockscreenToAodTransitionViewModel.enterFromSideTranslationX(((Number) obj5).intValue()), new AodBurnInViewModel$movement$1$1$4(2, null)), FlowKt.onStart(this.this$0.occludedToLockscreenTransitionViewModel.getLockscreenTranslationY(), new AodBurnInViewModel$movement$1$1$5(2, null)), FlowKt.onStart(this.this$0.aodToLockscreenTransitionViewModel.translationX(this.$params$inlined.getTranslationX()), new AodBurnInViewModel$movement$1$1$6(2, null)), FlowKt.onStart(this.this$0.aodToLockscreenTransitionViewModel.translationY(this.$params$inlined.getTranslationY()), new AodBurnInViewModel$movement$1$1$7(2, null))};
            AodBurnInViewModel$burnIn$$inlined$map$2 aodBurnInViewModel$burnIn$$inlined$map$2 = new AodBurnInViewModel$burnIn$$inlined$map$2(1);
            aodBurnInViewModel$burnIn$$inlined$map$2.$this_unsafeTransform$inlined = flowArr;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, aodBurnInViewModel$burnIn$$inlined$map$2, this) == coroutine_suspended) {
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
