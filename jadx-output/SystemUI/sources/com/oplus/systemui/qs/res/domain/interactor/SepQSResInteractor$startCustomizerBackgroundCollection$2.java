package com.oplus.systemui.qs.res.domain.interactor;

import com.oplus.systemui.qs.base.res.drawable.FluidGlassTileDrawable;
import com.oplus.systemui.qs.base.res.drawable.GradientTileDrawable;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.res.domain.util.ResourcesUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class SepQSResInteractor$startCustomizerBackgroundCollection$2 extends SuspendLambda implements Function4 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;
    final /* synthetic */ SepQSResInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SepQSResInteractor$startCustomizerBackgroundCollection$2(SepQSResInteractor sepQSResInteractor, Continuation continuation) {
        super(4, continuation);
        this.this$0 = sepQSResInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        SepQSResInteractor$startCustomizerBackgroundCollection$2 sepQSResInteractor$startCustomizerBackgroundCollection$2 = new SepQSResInteractor$startCustomizerBackgroundCollection$2(this.this$0, (Continuation) obj4);
        sepQSResInteractor$startCustomizerBackgroundCollection$2.Z$0 = zBooleanValue;
        sepQSResInteractor$startCustomizerBackgroundCollection$2.Z$1 = zBooleanValue2;
        sepQSResInteractor$startCustomizerBackgroundCollection$2.Z$2 = zBooleanValue3;
        return sepQSResInteractor$startCustomizerBackgroundCollection$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (z2) {
            return FlowKt.flowOf(new GradientTileDrawable.TileTypeConfig(ResourcesUtil.getCustomizerNormalBgColor(this.this$0.context), 0, 0, 0, 0, 62, 0));
        }
        if (z) {
            return z3 ? FlowKt.flowOf(new FluidGlassTileDrawable.TileTypeConfig(new GradientTileDrawable.TileTypeConfig(QsColorUtil.LIGHT_OS_QS_TILE_BG_INACTIVE_FLUID_GLASS_COLOR, 0, 0, 0, 0, 62, 0), FluidGlassTileDrawable.Companion.getQS_TILE_STROKE_PARAMS())) : FlowKt.flowOf(new GradientTileDrawable.TileTypeConfig(ResourcesUtil.getCustomizerNormalBgColor(this.this$0.context), 0, 0, 0, 0, 62, 0));
        }
        SepQSResInteractor sepQSResInteractor = this.this$0;
        return FlowKt.combine(sepQSResInteractor.isSupportStrokeCorner, sepQSResInteractor.isNightMode, sepQSResInteractor.mirrorScaleValue, new SepQSResInteractor$startCustomizerBackgroundCollection$getBlurBackground$1(4, null));
    }
}
