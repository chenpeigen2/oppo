package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import com.android.compose.animation.scene.TransitionBuilder;
import kotlin.jvm.functions.Function5;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda1 implements Function5 {
    public /* synthetic */ TransitionBuilder f$0;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        long jM2844lerpWko1d7g = OffsetKt.m2844lerpWko1d7g(((Offset) obj4).packedValue, ((Offset) obj3).packedValue, this.f$0.getTransition().getProgress());
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jM2844lerpWko1d7g >> 32));
        float fMin = Math.min(Float.intBitsToFloat((int) (((Offset) obj2).packedValue & 4294967295L)), Float.intBitsToFloat((int) (jM2844lerpWko1d7g & 4294967295L)));
        return Offset.m2828boximpl((Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fMin) & 4294967295L));
    }
}
