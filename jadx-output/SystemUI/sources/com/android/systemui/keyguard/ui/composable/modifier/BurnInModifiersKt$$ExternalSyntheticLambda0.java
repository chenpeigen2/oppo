package com.android.systemui.keyguard.ui.composable.modifier;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BurnInModifiersKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ BurnInMovementState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        BurnInMovementState burnInMovementState = this.f$1;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
        reusableGraphicsLayerScope.setTranslationX(z ? 0.0f : Float.intBitsToFloat((int) (burnInMovementState.m6041getTranslationF1C5BW0() >> 32)));
        reusableGraphicsLayerScope.setTranslationY(Float.intBitsToFloat((int) (burnInMovementState.m6041getTranslationF1C5BW0() & 4294967295L)));
        float scale = !z ? 1.0f : burnInMovementState.getScale().getScaleClockOnly() ? burnInMovementState.getScale().getScale() : 0.9f;
        reusableGraphicsLayerScope.setScaleX(scale);
        reusableGraphicsLayerScope.setScaleY(scale);
        return Unit.INSTANCE;
    }
}
