package com.android.systemui.surfaceeffects.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TurbulenceNoiseNode$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ TurbulenceNoiseNode$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
                GraphicsLayer graphicsLayerObtainGraphicsLayer = cacheDrawScope.obtainGraphicsLayer();
                TurbulenceNoiseNode$$ExternalSyntheticLambda1 turbulenceNoiseNode$$ExternalSyntheticLambda1 = new TurbulenceNoiseNode$$ExternalSyntheticLambda1();
                turbulenceNoiseNode$$ExternalSyntheticLambda1.f$0 = (TurbulenceNoiseNode) obj2;
                turbulenceNoiseNode$$ExternalSyntheticLambda1.f$1 = graphicsLayerObtainGraphicsLayer;
                VarHandle.storeStoreFence();
                break;
            case 1:
                ((TurbulenceNoiseNode) obj2).setFadingProgress(((Number) ((Animatable) obj).getValue()).floatValue());
                break;
            case 2:
                ((TurbulenceNoiseNode) obj2).setFadingProgress(((Number) ((Animatable) obj).getValue()).floatValue());
                break;
            case 3:
                TurbulenceNoiseNode turbulenceNoiseNode = (TurbulenceNoiseNode) obj2;
                turbulenceNoiseNode.setRawProgress(((Number) ((Animatable) obj).getValue()).floatValue());
                turbulenceNoiseNode.setAutoFadeOutProgress(Math.min(1.0f, (turbulenceNoiseNode.getShaderConfig().getMaxDuration() * (1.0f - turbulenceNoiseNode.getRawProgress())) / turbulenceNoiseNode.getShaderConfig().getFadeOutDuration()));
                break;
            default:
                ((LayoutNodeDrawScope) ((ContentDrawScope) obj2)).drawContent();
                break;
        }
        return Unit.INSTANCE;
    }
}
