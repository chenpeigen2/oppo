package com.oplus.systemui.qs.res.domain.interactor;

import com.android.systemui.R;
import com.oplus.systemui.qs.base.res.drawable.GradientTileDrawable;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class StdQSTileResInteractor$startTileBackgroundCollection$getSuperPowerBackground$1 extends SuspendLambda implements Function4 {
    /* synthetic */ int I$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ StdQSTileResInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StdQSTileResInteractor$startTileBackgroundCollection$getSuperPowerBackground$1(StdQSTileResInteractor stdQSTileResInteractor, Continuation continuation) {
        super(4, continuation);
        this.this$0 = stdQSTileResInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        StdQSTileResInteractor$startTileBackgroundCollection$getSuperPowerBackground$1 stdQSTileResInteractor$startTileBackgroundCollection$getSuperPowerBackground$1 = new StdQSTileResInteractor$startTileBackgroundCollection$getSuperPowerBackground$1(this.this$0, (Continuation) obj4);
        stdQSTileResInteractor$startTileBackgroundCollection$getSuperPowerBackground$1.I$0 = iIntValue;
        stdQSTileResInteractor$startTileBackgroundCollection$getSuperPowerBackground$1.Z$0 = zBooleanValue;
        stdQSTileResInteractor$startTileBackgroundCollection$getSuperPowerBackground$1.Z$1 = zBooleanValue2;
        return stdQSTileResInteractor$startTileBackgroundCollection$getSuperPowerBackground$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        return new GradientTileDrawable.TileTypeConfig(i, z ? this.this$0.context.getColor(R.color.status_bar_qs_tile_bg_color_inactive_default) : z2 ? QsColorUtil.QS_TILE_BG_INACTIVE_DARK_COLOR : QsColorUtil.QS_TILE_BG_INACTIVE_COLOR, QsColorUtil.QS_TILE_BG_UNAVAILABLE_DARK_COLOR, 0, 0, 56, 0);
    }
}
