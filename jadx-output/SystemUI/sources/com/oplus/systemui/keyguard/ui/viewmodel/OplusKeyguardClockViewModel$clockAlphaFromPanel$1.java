package com.oplus.systemui.keyguard.ui.viewmodel;

import android.util.Log;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.helper.OplusKeyguardBottomAreaColorHelper;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusKeyguardClockViewModel$clockAlphaFromPanel$1 extends SuspendLambda implements Function3 {
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    int label;
    final /* synthetic */ OplusKeyguardClockViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKeyguardClockViewModel$clockAlphaFromPanel$1(OplusKeyguardClockViewModel oplusKeyguardClockViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = oplusKeyguardClockViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        OplusKeyguardClockViewModel$clockAlphaFromPanel$1 oplusKeyguardClockViewModel$clockAlphaFromPanel$1 = new OplusKeyguardClockViewModel$clockAlphaFromPanel$1(this.this$0, (Continuation) obj3);
        oplusKeyguardClockViewModel$clockAlphaFromPanel$1.F$0 = fFloatValue;
        oplusKeyguardClockViewModel$clockAlphaFromPanel$1.F$1 = fFloatValue2;
        return oplusKeyguardClockViewModel$clockAlphaFromPanel$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f = this.F$0;
        float f2 = this.F$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        OplusKeyguardBottomAreaColorHelper oplusKeyguardBottomAreaColorHelper = (OplusKeyguardBottomAreaColorHelper) this.this$0.keyguardBottomAreaColorHelper.get();
        boolean zBooleanValue = ((Boolean) this.this$0.separateStateManager.getEnableSeparateNotificationAndQS().getValue()).booleanValue();
        oplusKeyguardBottomAreaColorHelper.getClass();
        float alphaAffectedByQS = OplusKeyguardBottomAreaColorHelper.getAlphaAffectedByQS(f, f2, zBooleanValue);
        if (alphaAffectedByQS == 0.0f) {
            OplusKeyguardClockViewModel oplusKeyguardClockViewModel = this.this$0;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Object value = oplusKeyguardClockViewModel.separateStateManager.getEnableSeparateNotificationAndQS().getValue();
                StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("clockAlphaFromPanel(", alphaAffectedByQS, "): ", f, ",  ");
                sbM.append(f2);
                sbM.append("，");
                sbM.append(value);
                Log.d("SystemUi--Keyguard", "OplusKeyguardClockViewModel-->".concat(sbM.toString()));
            }
        }
        return Boxing.boxFloat(alphaAffectedByQS);
    }
}
