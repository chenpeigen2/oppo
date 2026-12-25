package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.shared.model.BurnInModel;
import com.android.systemui.keyguard.ui.StateToValue;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AodBurnInViewModel$movement$lambda$3$lambda$2$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AodBurnInViewModel$movement$lambda$3$lambda$2$$inlined$combine$1$3 aodBurnInViewModel$movement$lambda$3$lambda$2$$inlined$combine$1$3 = new AodBurnInViewModel$movement$lambda$3$lambda$2$$inlined$combine$1$3(3, (Continuation) obj3);
        aodBurnInViewModel$movement$lambda$3$lambda$2$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        aodBurnInViewModel$movement$lambda$3$lambda$2$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return aodBurnInViewModel$movement$lambda$3$lambda$2$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float translationY;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            float fFloatValue = ((Float) objArr[0]).floatValue();
            BurnInModel burnInModel = (BurnInModel) objArr[1];
            StateToValue stateToValue = (StateToValue) objArr[2];
            StateToValue stateToValue2 = (StateToValue) objArr[3];
            StateToValue stateToValue3 = (StateToValue) objArr[4];
            float fFloatValue2 = ((Float) objArr[5]).floatValue();
            StateToValue stateToValue4 = (StateToValue) objArr[6];
            StateToValue stateToValue5 = (StateToValue) objArr[7];
            if (stateToValue5.getTransitionState().isTransitioning()) {
                Float value = stateToValue5.getValue();
                translationY = value != null ? value.floatValue() : 0.0f;
            } else if (stateToValue.getTransitionState().isTransitioning()) {
                Float value2 = stateToValue.getValue();
                translationY = (value2 != null ? value2.floatValue() : 0.0f) + burnInModel.getTranslationY();
            } else {
                translationY = fFloatValue + burnInModel.getTranslationY() + fFloatValue2;
            }
            if (stateToValue4.getTransitionState().isTransitioning()) {
                Float value3 = stateToValue4.getValue();
                if (value3 != null) {
                    fFloatValue = value3.floatValue();
                }
            } else {
                float translationX = burnInModel.getTranslationX();
                Float value4 = stateToValue2.getValue();
                float fFloatValue3 = translationX + (value4 != null ? value4.floatValue() : 0.0f);
                Float value5 = stateToValue3.getValue();
                fFloatValue = (value5 != null ? value5.floatValue() : 0.0f) + fFloatValue3;
            }
            BurnInModel burnInModelCopy = burnInModel.copy((int) fFloatValue, (int) translationY, burnInModel.scale, burnInModel.scaleClockOnly);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
            this.label = 1;
            if (flowCollector.emit(burnInModelCopy, this) == coroutine_suspended) {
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
