package com.android.compose.animation.scene;

import androidx.compose.ui.util.MathHelpersKt;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SharedIntType implements SharedValueType {
    public static final SharedIntType INSTANCE = new SharedIntType();

    @Override // com.android.compose.animation.scene.SharedValueType
    public final /* bridge */ /* synthetic */ Object addWeighted(float f, Object obj, Object obj2) {
        return addWeighted(((Number) obj).intValue(), ((Number) obj2).intValue(), f);
    }

    @Override // com.android.compose.animation.scene.SharedValueType
    public final /* bridge */ /* synthetic */ Object diff(Object obj, Object obj2) {
        return diff(((Number) obj).intValue(), ((Number) obj2).intValue());
    }

    @Override // com.android.compose.animation.scene.SharedValueType
    public Integer getUnspecifiedValue() {
        return Integer.MIN_VALUE;
    }

    @Override // com.android.compose.animation.scene.SharedValueType
    public Integer getZeroDeltaValue() {
        return 0;
    }

    @Override // com.android.compose.animation.scene.SharedValueType
    public final /* bridge */ /* synthetic */ Object lerp(Object obj, Object obj2, float f) {
        return lerp(((Number) obj).intValue(), ((Number) obj2).intValue(), f);
    }

    public Integer addWeighted(int i, int i2, float f) {
        return Integer.valueOf(MathKt.roundToInt((i2 * f) + i));
    }

    public Integer diff(int i, int i2) {
        return Integer.valueOf(i - i2);
    }

    public Integer lerp(int i, int i2, float f) {
        return Integer.valueOf(MathHelpersKt.lerp(f, i, i2));
    }
}
