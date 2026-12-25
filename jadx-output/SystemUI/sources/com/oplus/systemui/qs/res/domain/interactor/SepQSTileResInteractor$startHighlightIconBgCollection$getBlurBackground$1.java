package com.oplus.systemui.qs.res.domain.interactor;

import com.oplus.systemui.qs.base.res.drawable.MixColorTileDrawable;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplusos.systemui.common.util.GradientStrokeLineAdapter;
import com.oplusos.systemui.common.util.QSBlurConfigProvider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class SepQSTileResInteractor$startHighlightIconBgCollection$getBlurBackground$1 extends SuspendLambda implements Function4 {
    final /* synthetic */ boolean $isScenario;
    /* synthetic */ float F$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SepQSTileResInteractor$startHighlightIconBgCollection$getBlurBackground$1(boolean z, Continuation continuation) {
        super(4, continuation);
        this.$isScenario = z;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        float fFloatValue = ((Number) obj3).floatValue();
        SepQSTileResInteractor$startHighlightIconBgCollection$getBlurBackground$1 sepQSTileResInteractor$startHighlightIconBgCollection$getBlurBackground$1 = new SepQSTileResInteractor$startHighlightIconBgCollection$getBlurBackground$1(this.$isScenario, (Continuation) obj4);
        sepQSTileResInteractor$startHighlightIconBgCollection$getBlurBackground$1.Z$0 = zBooleanValue;
        sepQSTileResInteractor$startHighlightIconBgCollection$getBlurBackground$1.Z$1 = zBooleanValue2;
        sepQSTileResInteractor$startHighlightIconBgCollection$getBlurBackground$1.F$0 = fFloatValue;
        return sepQSTileResInteractor$startHighlightIconBgCollection$getBlurBackground$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        float f = this.F$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean z3 = !this.$isScenario && z;
        return new MixColorTileDrawable.TileTypeConfig(QSBlurConfigProvider.getSepActiveBlurConfig(z2, f), QSBlurConfigProvider.getSepInactiveBlurConfig(z2, z, f), 0, QsColorUtil.QS_VIEW_INACTIVE_BACKGROUND_COLOR, GradientStrokeLineAdapter.getQsSepHighlightIconActiveBlurLightConfig(z2, z3), GradientStrokeLineAdapter.getQsSepHighlightIconInactiveBlurLightConfig(z2, z3));
    }
}
