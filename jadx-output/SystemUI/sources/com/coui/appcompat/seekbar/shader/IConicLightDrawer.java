package com.coui.appcompat.seekbar.shader;

import android.graphics.Canvas;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IConicLightDrawer {
    void draw(Canvas canvas, float f, float f2, float f3, float f4);

    void setAlpha1(float f);

    void setAlpha2(float f);

    void setConeK(float f);

    void setConicLightColor(int i);

    void setHeight(float f);

    void setHeightFalloff(float f);

    void setRtl(float f);

    void setSecondConeK(float f);

    void setW0(float f);
}
