package com.oplus.systemui.qs.res.domain.interactor;

import com.oplus.systemui.qs.base.res.model.ShapeConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class StdQSResInteractor$startMediaPanelOutlineCollection$getCornerRadiusRes$1$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StdQSResInteractor$startMediaPanelOutlineCollection$getCornerRadiusRes$1$1 stdQSResInteractor$startMediaPanelOutlineCollection$getCornerRadiusRes$1$1 = new StdQSResInteractor$startMediaPanelOutlineCollection$getCornerRadiusRes$1$1(2, continuation);
        stdQSResInteractor$startMediaPanelOutlineCollection$getCornerRadiusRes$1$1.L$0 = obj;
        return stdQSResInteractor$startMediaPanelOutlineCollection$getCornerRadiusRes$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StdQSResInteractor$startMediaPanelOutlineCollection$getCornerRadiusRes$1$1) create((ShapeConfig) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ShapeConfig shapeConfig = (ShapeConfig) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxInt(shapeConfig.getRadiusRes());
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
