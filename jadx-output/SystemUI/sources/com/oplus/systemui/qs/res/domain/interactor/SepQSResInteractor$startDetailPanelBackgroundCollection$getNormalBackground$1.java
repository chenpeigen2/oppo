package com.oplus.systemui.qs.res.domain.interactor;

import com.oplus.systemui.qs.base.res.drawable.GradientTileDrawable;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class SepQSResInteractor$startDetailPanelBackgroundCollection$getNormalBackground$1 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SepQSResInteractor$startDetailPanelBackgroundCollection$getNormalBackground$1 sepQSResInteractor$startDetailPanelBackgroundCollection$getNormalBackground$1 = new SepQSResInteractor$startDetailPanelBackgroundCollection$getNormalBackground$1(2, continuation);
        sepQSResInteractor$startDetailPanelBackgroundCollection$getNormalBackground$1.Z$0 = ((Boolean) obj).booleanValue();
        return sepQSResInteractor$startDetailPanelBackgroundCollection$getNormalBackground$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((SepQSResInteractor$startDetailPanelBackgroundCollection$getNormalBackground$1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        QsColorUtil qsColorUtil = QsColorUtil.INSTANCE;
        return new GradientTileDrawable.TileTypeConfig((qsColorUtil.getWallpaperBlurDisable() && z) ? QsColorUtil.QS_TILE_BG_INACTIVE_DARK_COLOR : qsColorUtil.getWallpaperBlurDisable() ? QsColorUtil.QS_TILE_BG_INACTIVE_COLOR : QsColorUtil.LIGHT_OS_QS_TILE_BG_INACTIVE_DARK_COLOR, 0, 0, 0, 0, 62, 0);
    }
}
