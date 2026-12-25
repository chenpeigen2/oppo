package com.oplus.systemui.qs.res.domain.interactor;

import com.oplus.systemui.qs.base.res.drawable.FluidGlassTileDrawable;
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
/* loaded from: classes8.dex */
final class SepQSTileResInteractor$getFluidGlassBackground$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $isHighlight;
    /* synthetic */ int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SepQSTileResInteractor$getFluidGlassBackground$1(boolean z, Continuation continuation) {
        super(2, continuation);
        this.$isHighlight = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SepQSTileResInteractor$getFluidGlassBackground$1 sepQSTileResInteractor$getFluidGlassBackground$1 = new SepQSTileResInteractor$getFluidGlassBackground$1(this.$isHighlight, continuation);
        sepQSTileResInteractor$getFluidGlassBackground$1.I$0 = ((Number) obj).intValue();
        return sepQSTileResInteractor$getFluidGlassBackground$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SepQSTileResInteractor$getFluidGlassBackground$1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (this.$isHighlight) {
            i = QsColorUtil.LIGHT_OS_QS_TILE_BG_INACTIVE_FLUID_GLASS_COLOR;
        }
        int i2 = QsColorUtil.LIGHT_OS_QS_TILE_BG_INACTIVE_FLUID_GLASS_COLOR;
        return new FluidGlassTileDrawable.TileTypeConfig(new GradientTileDrawable.TileTypeConfig(i, i2, 0, 0, i2, 44, 0), FluidGlassTileDrawable.Companion.getQS_TILE_STROKE_PARAMS());
    }
}
