package com.android.systemui.touchpad.tutorial.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class GestureTutorialScreenKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ Animatable f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj)).setRotationZ(((Number) this.f$0.getValue()).floatValue());
        return Unit.INSTANCE;
    }
}
