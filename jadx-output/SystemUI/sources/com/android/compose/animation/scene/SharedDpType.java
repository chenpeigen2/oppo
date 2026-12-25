package com.android.compose.animation.scene;

import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SharedDpType implements SharedValueType {
    public static final SharedDpType INSTANCE = new SharedDpType();
    public static final float unspecifiedValue = Dp.Companion.m4522getUnspecifiedD9Ej5fM();
    public static final float zeroDeltaValue = Dp.m4514constructorimpl(0.0f);

    @Override // com.android.compose.animation.scene.SharedValueType
    public final Object addWeighted(float f, Object obj, Object obj2) {
        return Dp.m4512boximpl(Dp.m4514constructorimpl(Dp.m4514constructorimpl(((Dp) obj2).value * f) + ((Dp) obj).value));
    }

    @Override // com.android.compose.animation.scene.SharedValueType
    public final Object diff(Object obj, Object obj2) {
        return Dp.m4512boximpl(Dp.m4514constructorimpl(((Dp) obj).value - ((Dp) obj2).value));
    }

    @Override // com.android.compose.animation.scene.SharedValueType
    public /* bridge */ /* synthetic */ Object getUnspecifiedValue() {
        return Dp.m4512boximpl(m4910getUnspecifiedValueD9Ej5fM());
    }

    /* renamed from: getUnspecifiedValue-D9Ej5fM, reason: not valid java name */
    public float m4910getUnspecifiedValueD9Ej5fM() {
        return unspecifiedValue;
    }

    @Override // com.android.compose.animation.scene.SharedValueType
    public /* bridge */ /* synthetic */ Object getZeroDeltaValue() {
        return Dp.m4512boximpl(m4911getZeroDeltaValueD9Ej5fM());
    }

    /* renamed from: getZeroDeltaValue-D9Ej5fM, reason: not valid java name */
    public float m4911getZeroDeltaValueD9Ej5fM() {
        return zeroDeltaValue;
    }

    @Override // com.android.compose.animation.scene.SharedValueType
    public final Object lerp(Object obj, Object obj2, float f) {
        return Dp.m4512boximpl(DpKt.m4524lerpMdfbLM(((Dp) obj).value, ((Dp) obj2).value, f));
    }
}
