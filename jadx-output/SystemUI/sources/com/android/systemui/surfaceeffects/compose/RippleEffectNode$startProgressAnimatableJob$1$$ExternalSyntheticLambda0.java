package com.android.systemui.surfaceeffects.compose;

import androidx.compose.animation.core.Animatable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RippleEffectNode$startProgressAnimatableJob$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ RippleEffectNode f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.setRawProgress(((Number) ((Animatable) obj).getValue()).floatValue());
        return Unit.INSTANCE;
    }
}
