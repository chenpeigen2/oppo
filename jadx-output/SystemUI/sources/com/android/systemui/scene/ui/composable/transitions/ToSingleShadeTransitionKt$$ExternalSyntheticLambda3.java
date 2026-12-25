package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.ui.geometry.Offset;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ToSingleShadeTransitionKt$$ExternalSyntheticLambda3 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fMax = Math.max(Float.intBitsToFloat((int) (((Offset) obj2).packedValue & 4294967295L)), Float.intBitsToFloat((int) (((Offset) obj3).packedValue & 4294967295L)));
        return Offset.m2828boximpl((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(fMax) & 4294967295L));
    }
}
