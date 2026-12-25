package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Animatable f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Animatable animatable = this.f$0;
        GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
        switch (i) {
            case 0:
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) graphicsLayerScope;
                reusableGraphicsLayerScope.mo3075setCompositingStrategyaDBOjCE(CompositingStrategy.Companion.m3052getModulateAlphaNrFUSI());
                reusableGraphicsLayerScope.setAlpha(1.0f - ((Number) animatable.getValue()).floatValue());
                break;
            default:
                ReusableGraphicsLayerScope reusableGraphicsLayerScope2 = (ReusableGraphicsLayerScope) graphicsLayerScope;
                reusableGraphicsLayerScope2.mo3075setCompositingStrategyaDBOjCE(CompositingStrategy.Companion.m3052getModulateAlphaNrFUSI());
                reusableGraphicsLayerScope2.setAlpha(((Number) animatable.getValue()).floatValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
