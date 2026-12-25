package com.oplus.systemui.qs.res.domain.interactor;

import com.oplus.systemui.qs.base.res.drawable.GradientTileDrawable;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class StdQSTileResInteractor$startTileBackgroundCollection$getLightOSBackground$1 extends SuspendLambda implements Function3 {
    /* synthetic */ int I$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        StdQSTileResInteractor$startTileBackgroundCollection$getLightOSBackground$1 stdQSTileResInteractor$startTileBackgroundCollection$getLightOSBackground$1 = new StdQSTileResInteractor$startTileBackgroundCollection$getLightOSBackground$1(3, (Continuation) obj3);
        stdQSTileResInteractor$startTileBackgroundCollection$getLightOSBackground$1.Z$0 = zBooleanValue;
        stdQSTileResInteractor$startTileBackgroundCollection$getLightOSBackground$1.I$0 = iIntValue;
        return stdQSTileResInteractor$startTileBackgroundCollection$getLightOSBackground$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new GradientTileDrawable.TileTypeConfig(i, z ? QsColorUtil.LIGHT_OS_QS_TILE_BG_INACTIVE_DARK_COLOR : QsColorUtil.LIGHT_OS_QS_TILE_BG_INACTIVE_COLOR, 0, 0, 0, 60, 0);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
