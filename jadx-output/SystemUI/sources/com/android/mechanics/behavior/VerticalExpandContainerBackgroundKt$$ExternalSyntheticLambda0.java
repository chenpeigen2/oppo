package com.android.mechanics.behavior;

import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class VerticalExpandContainerBackgroundKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ VerticalExpandContainerSpec f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        VerticalExpandContainerSpec verticalExpandContainerSpec = this.f$0;
        long j = this.f$1;
        CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
        float density = cacheDrawScope.getDensity() * verticalExpandContainerSpec.m5163getRadiusD9Ej5fM();
        float fMin = Math.min(density, Math.min(Float.intBitsToFloat((int) (cacheDrawScope.m2744getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (cacheDrawScope.m2744getSizeNHjbRc() & 4294967295L))) / 2.0f);
        long jFloatToRawIntBits = (Float.floatToRawIntBits(r0) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (cacheDrawScope.m2744getSizeNHjbRc() >> 32)) - ((density - fMin) * 2.0f);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cacheDrawScope.m2744getSizeNHjbRc() & 4294967295L));
        long jFloatToRawIntBits2 = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
        GraphicsLayer graphicsLayerObtainGraphicsLayer = cacheDrawScope.obtainGraphicsLayer();
        graphicsLayerObtainGraphicsLayer.setClip(true);
        graphicsLayerObtainGraphicsLayer.m3280setRoundRectOutlineTNW_H78(jFloatToRawIntBits, jFloatToRawIntBits2, fMin);
        VerticalExpandContainerBackgroundKt$$ExternalSyntheticLambda1 verticalExpandContainerBackgroundKt$$ExternalSyntheticLambda1 = new VerticalExpandContainerBackgroundKt$$ExternalSyntheticLambda1();
        verticalExpandContainerBackgroundKt$$ExternalSyntheticLambda1.f$0 = graphicsLayerObtainGraphicsLayer;
        verticalExpandContainerBackgroundKt$$ExternalSyntheticLambda1.f$1 = j;
        verticalExpandContainerBackgroundKt$$ExternalSyntheticLambda1.f$2 = jFloatToRawIntBits;
        verticalExpandContainerBackgroundKt$$ExternalSyntheticLambda1.f$3 = jFloatToRawIntBits2;
        verticalExpandContainerBackgroundKt$$ExternalSyntheticLambda1.f$4 = fMin;
        VarHandle.storeStoreFence();
        return cacheDrawScope.onDrawWithContent(verticalExpandContainerBackgroundKt$$ExternalSyntheticLambda1);
    }
}
