package com.android.systemui.keyguard.ui.viewmodel;

import android.graphics.PointF;
import com.android.systemui.keyguard.ui.viewmodel.AuthRippleScrimViewModel;
import com.android.systemui.surfaceeffects.core.ripple.RippleAnimationConfig;
import com.android.systemui.surfaceeffects.core.ripple.RippleShader;
import com.heytap.accessory.constant.AFConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class AuthRippleScrimViewModel$unlockRippleConfig$2 extends SuspendLambda implements Function3 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        AuthRippleScrimViewModel$unlockRippleConfig$2 authRippleScrimViewModel$unlockRippleConfig$2 = new AuthRippleScrimViewModel$unlockRippleConfig$2(3, (Continuation) obj3);
        authRippleScrimViewModel$unlockRippleConfig$2.L$0 = (PointF) obj;
        authRippleScrimViewModel$unlockRippleConfig$2.I$0 = iIntValue;
        return authRippleScrimViewModel$unlockRippleConfig$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RippleShader.RippleShape rippleShape = RippleShader.RippleShape.CIRCLE;
        PointF pointF = (PointF) this.L$0;
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        float f = pointF.x;
        float f2 = pointF.y;
        AuthRippleScrimViewModel.Companion companion = AuthRippleScrimViewModel.Companion;
        return new RippleAnimationConfig(rippleShape, 800L, f, f2, 0.0f, 0.0f, 1.0f, i, AFConstants.ACTION_DEVICE_DETACHED, 0.3f, companion.getBaseRingFadeParams(), null, companion.getCenterFillFadeParams(), true, 1.25f, 0.5f);
    }
}
