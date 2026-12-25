package com.android.systemui.biometrics.ui.viewmodel;

import android.graphics.Rect;
import android.util.RotationUtils;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.display.shared.model.DisplayRotation;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BiometricAuthIconViewModel$udfpsSensorBounds$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricAuthIconViewModel$udfpsSensorBounds$1 biometricAuthIconViewModel$udfpsSensorBounds$1 = new BiometricAuthIconViewModel$udfpsSensorBounds$1(3, (Continuation) obj3);
        biometricAuthIconViewModel$udfpsSensorBounds$1.L$0 = (UdfpsOverlayParams) obj;
        biometricAuthIconViewModel$udfpsSensorBounds$1.L$1 = (DisplayRotation) obj2;
        return biometricAuthIconViewModel$udfpsSensorBounds$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UdfpsOverlayParams udfpsOverlayParams = (UdfpsOverlayParams) this.L$0;
        DisplayRotation displayRotation = (DisplayRotation) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Rect rect = new Rect(udfpsOverlayParams.getSensorBounds());
        RotationUtils.rotateBounds(rect, udfpsOverlayParams.getNaturalDisplayWidth(), udfpsOverlayParams.getNaturalDisplayHeight(), displayRotation.ordinal());
        return new Rect(rect.left, rect.top, udfpsOverlayParams.getLogicalDisplayWidth() - rect.right, udfpsOverlayParams.getLogicalDisplayHeight() - rect.bottom);
    }
}
