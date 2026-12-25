package com.coui.appcompat.spotlight;

import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ISpotLightEffect {
    ISpotLightEffect setAmbientStrength(float f);

    ISpotLightEffect setDiffuseStrength(float f);

    @Deprecated
    ISpotLightEffect setEnableHDR(boolean z);

    @Deprecated
    ISpotLightEffect setFalloffExponent(float f);

    @Deprecated
    ISpotLightEffect setFalloffType(float f);

    ISpotLightEffect setIntensity(float f);

    ISpotLightEffect setLightColor(float f, float f2, float f3);

    ISpotLightEffect setLightHeight(float f);

    @Deprecated
    ISpotLightEffect setLightIntensity(float f);

    ISpotLightEffect setLightPosition(float f, float f2);

    ISpotLightEffect setLightRadius(float f);

    ISpotLightEffect setResolution(float f, float f2);

    @Deprecated
    ISpotLightEffect setShininess(float f);

    @Deprecated
    ISpotLightEffect setSpecularStrength(float f);
}
