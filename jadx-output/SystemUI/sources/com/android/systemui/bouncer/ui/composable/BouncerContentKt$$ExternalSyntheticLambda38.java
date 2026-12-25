package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda38 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        State state = this.f$1;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
        reusableGraphicsLayerScope.setTranslationX(((Number) state.getValue()).floatValue() * Float.intBitsToFloat((int) (reusableGraphicsLayerScope.mo3070getSizeNHjbRc() >> 32)) * (z ? -1 : 1));
        reusableGraphicsLayerScope.setAlpha(BouncerContentKt.animatedAlpha(((Number) state.getValue()).floatValue()));
        return Unit.INSTANCE;
    }
}
