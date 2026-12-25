package com.android.systemui.keyguard.ui.viewmodel;

import android.graphics.PointF;
import com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel;
import com.android.systemui.surfaceeffects.core.dwellrippleeffect.AnimationConfig;
import com.android.systemui.surfaceeffects.core.dwellrippleeffect.DwellEffectConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class AuthRippleScrimViewModel$dwellEffectConfig$3 extends SuspendLambda implements Function4 {
    /* synthetic */ float F$0;
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        float fFloatValue = ((Number) obj2).floatValue();
        int iIntValue = ((Number) obj3).intValue();
        AuthRippleScrimViewModel$dwellEffectConfig$3 authRippleScrimViewModel$dwellEffectConfig$3 = new AuthRippleScrimViewModel$dwellEffectConfig$3(4, (Continuation) obj4);
        authRippleScrimViewModel$dwellEffectConfig$3.L$0 = (PointF) obj;
        authRippleScrimViewModel$dwellEffectConfig$3.F$0 = fFloatValue;
        authRippleScrimViewModel$dwellEffectConfig$3.I$0 = iIntValue;
        return authRippleScrimViewModel$dwellEffectConfig$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PointF pointF = (PointF) this.L$0;
        float f = this.F$0;
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        float f2 = pointF.x;
        float f3 = pointF.y;
        AuthRippleScrimViewModel.Companion companion = AuthRippleScrimViewModel.Companion;
        return new DwellEffectConfig(f2, f3, f, i, new AnimationConfig(2000.0f, companion.getDwellPulseExpandInterpolator()), new AnimationConfig(400.0f, companion.getDwellRetractInterpolator()), 0.4f);
    }
}
