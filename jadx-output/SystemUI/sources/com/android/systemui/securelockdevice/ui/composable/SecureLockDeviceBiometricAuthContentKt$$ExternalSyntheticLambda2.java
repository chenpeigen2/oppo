package com.android.systemui.securelockdevice.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Animatable f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Animatable f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Animatable animatable = this.f$0;
        int i = this.f$1;
        Animatable animatable2 = this.f$2;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
        reusableGraphicsLayerScope.setTranslationY((1.0f - ((Number) animatable.getValue()).floatValue()) * i);
        reusableGraphicsLayerScope.setAlpha(((Number) animatable2.getValue()).floatValue());
        return Unit.INSTANCE;
    }
}
