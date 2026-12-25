package com.oplus.systemui.qs.res.data.repository;

import com.oplus.systemui.qs.base.res.model.ShapeConfig;
import com.oplusos.systemui.common.util.ScrimUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class QSPersonalityRepository$stdSupportFluidGlass$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        QSPersonalityRepository$stdSupportFluidGlass$1 qSPersonalityRepository$stdSupportFluidGlass$1 = new QSPersonalityRepository$stdSupportFluidGlass$1(3, (Continuation) obj3);
        qSPersonalityRepository$stdSupportFluidGlass$1.Z$0 = zBooleanValue;
        qSPersonalityRepository$stdSupportFluidGlass$1.L$0 = (ShapeConfig) obj2;
        return qSPersonalityRepository$stdSupportFluidGlass$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        ShapeConfig shapeConfig = (ShapeConfig) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(z && shapeConfig.getCircleShape() && !ScrimUtil.isWallpaperBlurDisable());
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
