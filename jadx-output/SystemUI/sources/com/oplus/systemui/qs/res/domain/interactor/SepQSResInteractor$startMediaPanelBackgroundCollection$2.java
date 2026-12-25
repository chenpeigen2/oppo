package com.oplus.systemui.qs.res.domain.interactor;

import com.oplus.systemui.qs.base.res.drawable.FluidGlassTileDrawable;
import com.oplus.systemui.qs.base.res.drawable.GradientTileDrawable;
import com.oplus.systemui.qs.base.util.QsColorUtil;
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
final class SepQSResInteractor$startMediaPanelBackgroundCollection$2 extends SuspendLambda implements Function4 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;
    final /* synthetic */ SepQSResInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SepQSResInteractor$startMediaPanelBackgroundCollection$2(SepQSResInteractor sepQSResInteractor, Continuation continuation) {
        super(4, continuation);
        this.this$0 = sepQSResInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        SepQSResInteractor$startMediaPanelBackgroundCollection$2 sepQSResInteractor$startMediaPanelBackgroundCollection$2 = new SepQSResInteractor$startMediaPanelBackgroundCollection$2(this.this$0, (Continuation) obj4);
        sepQSResInteractor$startMediaPanelBackgroundCollection$2.Z$0 = zBooleanValue;
        sepQSResInteractor$startMediaPanelBackgroundCollection$2.Z$1 = zBooleanValue2;
        sepQSResInteractor$startMediaPanelBackgroundCollection$2.Z$2 = zBooleanValue3;
        return sepQSResInteractor$startMediaPanelBackgroundCollection$2.invokeSuspend(Unit.INSTANCE);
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
            SepQSResInteractor sepQSResInteractor = this.this$0;
            return FlowKt.combine(sepQSResInteractor.isLowGaussianLevel, sepQSResInteractor.isNightMode, new SepQSResInteractor$startMediaPanelBackgroundCollection$getSuperPowerBackground$1(sepQSResInteractor, null));
        }
        if (!z) {
            SepQSResInteractor sepQSResInteractor2 = this.this$0;
            return FlowKt.combine(sepQSResInteractor2.isSupportStrokeCorner, sepQSResInteractor2.isNightMode, sepQSResInteractor2.mirrorScaleValue, new SepQSResInteractor$startMediaPanelBackgroundCollection$getBlurBackground$1(4, null));
        }
        if (!z3) {
            return FlowKt.mapLatest(this.this$0.isNightMode, new SepQSResInteractor$startMediaPanelBackgroundCollection$getLightOSBackground$1(2, null));
        }
        int i = QsColorUtil.LIGHT_OS_QS_TILE_BG_INACTIVE_FLUID_GLASS_COLOR;
        return FlowKt.flowOf(new FluidGlassTileDrawable.TileTypeConfig(new GradientTileDrawable.TileTypeConfig(i, 0, 0, i, 0, 54, 0), FluidGlassTileDrawable.Companion.getQS_TILE_STROKE_PARAMS()));
    }
}
