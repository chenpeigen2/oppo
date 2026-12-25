package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import com.android.systemui.keyguard.shared.model.BurnInModel;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class AodBurnInViewModel$burnIn$6 extends SuspendLambda implements Function3 {
    final /* synthetic */ BurnInParameters $params;
    /* synthetic */ float F$0;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AodBurnInViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AodBurnInViewModel$burnIn$6(AodBurnInViewModel aodBurnInViewModel, BurnInParameters burnInParameters, Continuation continuation) {
        super(3, continuation);
        this.this$0 = aodBurnInViewModel;
        this.$params = burnInParameters;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        AodBurnInViewModel$burnIn$6 aodBurnInViewModel$burnIn$6 = new AodBurnInViewModel$burnIn$6(this.this$0, this.$params, (Continuation) obj3);
        aodBurnInViewModel$burnIn$6.F$0 = fFloatValue;
        aodBurnInViewModel$burnIn$6.L$0 = (BurnInModel) obj2;
        return aodBurnInViewModel$burnIn$6.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ClockConfig config;
        float f = this.F$0;
        BurnInModel burnInModel = (BurnInModel) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ClockController clockController = (ClockController) this.this$0.keyguardClockViewModel.getCurrentClock().getValue();
        return new BurnInModel((int) MathUtils.lerp(0, burnInModel.getTranslationX(), f), Math.max(((Number) this.$params.getTopInset().invoke()).intValue() - ((Number) this.$params.getMinViewY().invoke()).intValue(), (int) MathUtils.lerp(0, burnInModel.getTranslationY(), f)), MathUtils.lerp(burnInModel.getScale(), 0.9f, 1.0f - f), (clockController == null || (config = clockController.getConfig()) == null || !config.getUseAlternateSmartspaceAODTransition()) && ((Boolean) this.this$0.keyguardClockViewModel.isLargeClockVisible().getValue()).booleanValue());
    }
}
