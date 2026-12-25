package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.Animatable;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda31 implements Function0 {
    public /* synthetic */ Animatable f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Animatable animatable = this.f$0;
        return Float.valueOf((1.0f - ((Number) animatable.getValue()).floatValue()) * this.f$1);
    }
}
