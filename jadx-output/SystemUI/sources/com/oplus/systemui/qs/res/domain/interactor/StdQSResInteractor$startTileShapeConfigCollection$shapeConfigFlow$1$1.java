package com.oplus.systemui.qs.res.domain.interactor;

import com.android.systemui.R;
import com.oplus.systemui.qs.base.res.model.ShapeConfig;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class StdQSResInteractor$startTileShapeConfigCollection$shapeConfigFlow$1$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StdQSResInteractor$startTileShapeConfigCollection$shapeConfigFlow$1$1 stdQSResInteractor$startTileShapeConfigCollection$shapeConfigFlow$1$1 = new StdQSResInteractor$startTileShapeConfigCollection$shapeConfigFlow$1$1(2, continuation);
        stdQSResInteractor$startTileShapeConfigCollection$shapeConfigFlow$1$1.L$0 = obj;
        return stdQSResInteractor$startTileShapeConfigCollection$shapeConfigFlow$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StdQSResInteractor$startTileShapeConfigCollection$shapeConfigFlow$1$1) create((ShapeConfig) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ShapeConfig shapeConfig = (ShapeConfig) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        FlavorTwoFeatureOption.INSTANCE.getClass();
        return (FlavorTwoFeatureOption.isFlavorTwoDeviceExp() && shapeConfig.getCircleShape()) ? shapeConfig.copy(shapeConfig.path, R.dimen.qs_hl_tile_corner_radius_circle_oneplus, shapeConfig.stdWidth, shapeConfig.stdHeight, shapeConfig.circleShape, shapeConfig.supportSmoothRound) : shapeConfig;
    }
}
