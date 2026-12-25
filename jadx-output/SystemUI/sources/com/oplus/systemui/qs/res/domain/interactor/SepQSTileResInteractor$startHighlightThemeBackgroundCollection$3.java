package com.oplus.systemui.qs.res.domain.interactor;

import com.oplus.systemui.qs.base.res.SepQSResPool;
import com.oplus.systemui.qs.base.res.model.QSDrawableConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class SepQSTileResInteractor$startHighlightThemeBackgroundCollection$3 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SepQSTileResInteractor$startHighlightThemeBackgroundCollection$3 sepQSTileResInteractor$startHighlightThemeBackgroundCollection$3 = new SepQSTileResInteractor$startHighlightThemeBackgroundCollection$3(2, continuation);
        sepQSTileResInteractor$startHighlightThemeBackgroundCollection$3.L$0 = obj;
        return sepQSTileResInteractor$startHighlightThemeBackgroundCollection$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SepQSTileResInteractor$startHighlightThemeBackgroundCollection$3) create((QSDrawableConfig) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        QSDrawableConfig qSDrawableConfig = (QSDrawableConfig) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        SepQSResPool.updateHighLightTileThemeDrawable(qSDrawableConfig.getSepHighlightTypeBuilder());
        return Unit.INSTANCE;
    }
}
