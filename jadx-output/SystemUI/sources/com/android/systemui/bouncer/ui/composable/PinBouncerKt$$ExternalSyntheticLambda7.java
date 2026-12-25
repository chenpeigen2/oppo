package com.android.systemui.bouncer.ui.composable;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinBouncerKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
        float fFloatValue = this.f$0 ? ((Number) this.f$1.invoke()).floatValue() : 1.0f;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) graphicsLayerScope;
        reusableGraphicsLayerScope.setScaleX(fFloatValue);
        reusableGraphicsLayerScope.setScaleY(fFloatValue);
        return Unit.INSTANCE;
    }
}
