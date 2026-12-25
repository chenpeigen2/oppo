package com.android.compose.animation.scene;

import androidx.compose.ui.util.MathHelpersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SharedFloatType implements SharedValueType {
    public static final SharedFloatType INSTANCE = new SharedFloatType();

    @Override // com.android.compose.animation.scene.SharedValueType
    public final /* bridge */ /* synthetic */ Object addWeighted(float f, Object obj, Object obj2) {
        return addWeighted(((Number) obj).floatValue(), ((Number) obj2).floatValue(), f);
    }

    @Override // com.android.compose.animation.scene.SharedValueType
    public final /* bridge */ /* synthetic */ Object diff(Object obj, Object obj2) {
        return diff(((Number) obj).floatValue(), ((Number) obj2).floatValue());
    }

    @Override // com.android.compose.animation.scene.SharedValueType
    public Float getUnspecifiedValue() {
        return Float.valueOf(Float.MIN_VALUE);
    }

    @Override // com.android.compose.animation.scene.SharedValueType
    public Float getZeroDeltaValue() {
        return Float.valueOf(0.0f);
    }

    @Override // com.android.compose.animation.scene.SharedValueType
    public final /* bridge */ /* synthetic */ Object lerp(Object obj, Object obj2, float f) {
        return lerp(((Number) obj).floatValue(), ((Number) obj2).floatValue(), f);
    }

    public Float addWeighted(float f, float f2, float f3) {
        return Float.valueOf((f2 * f3) + f);
    }

    public Float diff(float f, float f2) {
        return Float.valueOf(f - f2);
    }

    public Float lerp(float f, float f2, float f3) {
        return Float.valueOf(MathHelpersKt.lerp(f, f2, f3));
    }
}
