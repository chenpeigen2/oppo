package com.android.mechanics.effects;

import com.android.mechanics.spec.Guarantee;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.builder.DirectionalBuilderScope;
import com.android.mechanics.spec.builder.DirectionalEffectBuilderScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class VerticalTactileSurfaceRevealEffect$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Guarantee.InputDelta f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ VerticalTactileSurfaceRevealEffect f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Guarantee.InputDelta inputDelta = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        VerticalTactileSurfaceRevealEffect verticalTactileSurfaceRevealEffect = this.f$3;
        float f3 = this.f$4;
        float f4 = this.f$5;
        DirectionalEffectBuilderScope directionalEffectBuilderScope = (DirectionalEffectBuilderScope) obj;
        DirectionalEffectBuilderScope.m5232before7qD2yd0$default(directionalEffectBuilderScope, null, inputDelta, null, Mapping.Companion.getZero(), 21);
        DirectionalBuilderScope.m5228fractionalInputAc4XoU$default(directionalEffectBuilderScope, f + f2, f2, verticalTactileSurfaceRevealEffect.phase1FractionalInput, null, 248);
        DirectionalBuilderScope.m5228fractionalInputAc4XoU$default(directionalEffectBuilderScope, f + f3, f3, verticalTactileSurfaceRevealEffect.phase2FractionalInput, inputDelta, 216);
        DirectionalEffectBuilderScope.m5231after7qD2yd0$default(directionalEffectBuilderScope, null, inputDelta, null, new Mapping.Fixed(f4), null, 21);
        return Unit.INSTANCE;
    }
}
