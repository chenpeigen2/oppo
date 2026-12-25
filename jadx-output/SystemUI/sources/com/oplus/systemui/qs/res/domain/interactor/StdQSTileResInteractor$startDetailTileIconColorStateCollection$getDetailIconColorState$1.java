package com.oplus.systemui.qs.res.domain.interactor;

import com.oplus.systemui.qs.base.res.model.TileIconColorState;
import com.oplus.systemui.qs.base.util.QsGlobalThemeResourceUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class StdQSTileResInteractor$startDetailTileIconColorStateCollection$getDetailIconColorState$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ StdQSTileResInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StdQSTileResInteractor$startDetailTileIconColorStateCollection$getDetailIconColorState$1(StdQSTileResInteractor stdQSTileResInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = stdQSTileResInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StdQSTileResInteractor$startDetailTileIconColorStateCollection$getDetailIconColorState$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StdQSTileResInteractor$startDetailTileIconColorStateCollection$getDetailIconColorState$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new TileIconColorState(QsGlobalThemeResourceUtil.getDetailTileIconActiveColor(this.this$0.context), QsGlobalThemeResourceUtil.getDetailTileIconInactiveColor(this.this$0.context), QsGlobalThemeResourceUtil.getDetailTileIconUnavailableColor(this.this$0.context), false);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
