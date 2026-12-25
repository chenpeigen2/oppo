package com.oplus.systemui.qs.res.domain.interactor;

import com.oplus.systemui.qs.base.res.drawable.FluidGlassTileDrawable;
import com.oplus.systemui.qs.base.res.drawable.GradientTileDrawable;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class StdQSResInteractor$startMediaPanelBackgroundCollection$2 extends SuspendLambda implements Function5 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    /* synthetic */ boolean Z$3;
    int label;
    final /* synthetic */ StdQSResInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StdQSResInteractor$startMediaPanelBackgroundCollection$2(StdQSResInteractor stdQSResInteractor, Continuation continuation) {
        super(5, continuation);
        this.this$0 = stdQSResInteractor;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
        StdQSResInteractor$startMediaPanelBackgroundCollection$2 stdQSResInteractor$startMediaPanelBackgroundCollection$2 = new StdQSResInteractor$startMediaPanelBackgroundCollection$2(this.this$0, (Continuation) obj5);
        stdQSResInteractor$startMediaPanelBackgroundCollection$2.Z$0 = zBooleanValue;
        stdQSResInteractor$startMediaPanelBackgroundCollection$2.Z$1 = zBooleanValue2;
        stdQSResInteractor$startMediaPanelBackgroundCollection$2.Z$2 = zBooleanValue3;
        stdQSResInteractor$startMediaPanelBackgroundCollection$2.Z$3 = zBooleanValue4;
        return stdQSResInteractor$startMediaPanelBackgroundCollection$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        boolean z4 = this.Z$3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (z3) {
            return FlowKt.mapLatest(this.this$0.themeChangeFlow, new StdQSResInteractor$startMediaPanelBackgroundCollection$getGlobalThemeBackground$1(2, null));
        }
        if (z2) {
            StdQSResInteractor stdQSResInteractor = this.this$0;
            return FlowKt.combine(stdQSResInteractor.isLowGaussianLevel, stdQSResInteractor.isNightMode, new StdQSResInteractor$startMediaPanelBackgroundCollection$getSuperPowerBackground$1(stdQSResInteractor, null));
        }
        if (z) {
            return z4 ? FlowKt.flowOf(new FluidGlassTileDrawable.TileTypeConfig(new GradientTileDrawable.TileTypeConfig(QsColorUtil.LIGHT_OS_QS_TILE_BG_INACTIVE_FLUID_GLASS_COLOR, 0, 0, 0, 0, 62, 0), FluidGlassTileDrawable.Companion.getQS_TILE_STROKE_PARAMS())) : FlowKt.mapLatest(this.this$0.isNightMode, new StdQSResInteractor$startMediaPanelBackgroundCollection$getLightOSBackground$1(2, null));
        }
        StdQSResInteractor stdQSResInteractor2 = this.this$0;
        return FlowKt.combine(stdQSResInteractor2.isSupportStrokeCorner, stdQSResInteractor2.isNightMode, stdQSResInteractor2.mirrorScaleValue, new StdQSResInteractor$startMediaPanelBackgroundCollection$getBlurBackground$1(4, null));
    }
}
