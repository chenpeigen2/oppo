package com.android.systemui.shade.ui.composable;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.AnimatedState;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda33 implements Function1 {
    public /* synthetic */ LayoutDirection f$0;
    public /* synthetic */ AnimatedState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f;
        LayoutDirection layoutDirection = this.f$0;
        AnimatedState animatedState = this.f$1;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
        reusableGraphicsLayerScope.setScaleX(((Number) animatedState.getValue()).floatValue());
        reusableGraphicsLayerScope.setScaleY(((Number) animatedState.getValue()).floatValue());
        int iOrdinal = layoutDirection.ordinal();
        if (iOrdinal == 0) {
            f = 0.0f;
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            f = 1.0f;
        }
        reusableGraphicsLayerScope.mo3077setTransformOrigin__ExYCQ(TransformOriginKt.TransformOrigin(f, 0.5f));
        return Unit.INSTANCE;
    }
}
