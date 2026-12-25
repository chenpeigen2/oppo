package com.android.systemui.brightness.domain.interactor;

import com.android.settingslib.display.BrightnessUtils;
import com.android.systemui.brightness.data.model.LinearBrightness;
import com.android.systemui.brightness.domain.model.GammaBrightness;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenBrightnessInteractorImpl$gammaBrightness$1$1 extends SuspendLambda implements Function4 {
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    /* synthetic */ float F$2;
    int label;
    final /* synthetic */ ScreenBrightnessInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenBrightnessInteractorImpl$gammaBrightness$1$1(ScreenBrightnessInteractorImpl screenBrightnessInteractorImpl, Continuation continuation) {
        super(4, continuation);
        this.this$0 = screenBrightnessInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        float f = ((LinearBrightness) obj).floatValue;
        float f2 = ((LinearBrightness) obj2).floatValue;
        float f3 = ((LinearBrightness) obj3).floatValue;
        ScreenBrightnessInteractorImpl$gammaBrightness$1$1 screenBrightnessInteractorImpl$gammaBrightness$1$1 = new ScreenBrightnessInteractorImpl$gammaBrightness$1$1(this.this$0, (Continuation) obj4);
        screenBrightnessInteractorImpl$gammaBrightness$1$1.F$0 = f;
        screenBrightnessInteractorImpl$gammaBrightness$1$1.F$1 = f2;
        screenBrightnessInteractorImpl$gammaBrightness$1$1.F$2 = f3;
        return screenBrightnessInteractorImpl$gammaBrightness$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f = this.F$0;
        float f2 = this.F$1;
        float f3 = this.F$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.getClass();
        int iConvertLinearToGammaFloat = BrightnessUtils.convertLinearToGammaFloat(f, f2, f3);
        GammaBrightness gammaBrightness = new GammaBrightness();
        gammaBrightness.value = iConvertLinearToGammaFloat;
        VarHandle.storeStoreFence();
        return gammaBrightness;
    }
}
