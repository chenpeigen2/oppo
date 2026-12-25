package com.android.compose.animation.scene;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DurationBasedAnimationSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FloatCompanionObject;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TransitionBuilderImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TransitionBuilderImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AnimationSpec spec = this.f$0.getSpec();
        if (spec instanceof DurationBasedAnimationSpec) {
            return Integer.valueOf(((DurationBasedAnimationSpec) spec).vectorize(VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE)).getDurationMillis());
        }
        Path$$ExternalSyntheticBUOutline0.m$1("timestampRange {} can only be used with a DurationBasedAnimationSpec");
        return null;
    }
}
