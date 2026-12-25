package com.coui.appcompat.seekbar.shader;

import android.graphics.Canvas;
import android.text.TextUtils;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ConicLightPaintHostDrawer implements IConicLightDrawer {
    public static final Companion Companion = new Companion();
    private final ConicLightPaintHost paintHost;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ConicLightPaintHostDrawer() {
        ConicLightPaintHost conicLightPaintHost = new ConicLightPaintHost();
        this.paintHost = conicLightPaintHost;
        TextUtils.getLayoutDirectionFromLocale(Locale.getDefault());
        conicLightPaintHost.getParams().setAlpha(1.0f);
        conicLightPaintHost.getParams().setStartColor(248.0f, 119.0f, 96.0f);
        conicLightPaintHost.getParams().setEndColor(248.0f, 119.0f, 96.0f);
        conicLightPaintHost.getParams().setSpotRadius(500.0f);
        conicLightPaintHost.getParams().setW0(0.008f);
        conicLightPaintHost.getParams().setAxialFalloff(2.0f);
        conicLightPaintHost.getParams().setRadialFalloff(1.0f);
        conicLightPaintHost.getParams().setLightBlendMode(1);
        conicLightPaintHost.getParams().setThreshold(0.2f);
        conicLightPaintHost.getParams().setHeight(0.1f);
        conicLightPaintHost.getParams().setHeightFalloff(0.0f);
        conicLightPaintHost.getParams().setConeK(0.0f);
        conicLightPaintHost.getParams().setSecondConeK(0.0f);
        conicLightPaintHost.getParams().setAlpha1(0.0f);
        conicLightPaintHost.getParams().setAlpha2(0.0f);
    }

    @Override // com.coui.appcompat.seekbar.shader.IConicLightDrawer
    public void draw(Canvas canvas, float f, float f2, float f3, float f4) {
        this.paintHost.getParams().setProcess(f3);
        this.paintHost.getParams().setRectWidth(f4);
        this.paintHost.draw(canvas, f, f2);
    }

    public final boolean isSupported() {
        return this.paintHost.isSupported();
    }

    @Override // com.coui.appcompat.seekbar.shader.IConicLightDrawer
    public void setAlpha1(float f) {
        this.paintHost.getParams().setAlpha1(f);
    }

    @Override // com.coui.appcompat.seekbar.shader.IConicLightDrawer
    public void setAlpha2(float f) {
        this.paintHost.getParams().setAlpha2(f);
    }

    @Override // com.coui.appcompat.seekbar.shader.IConicLightDrawer
    public void setConeK(float f) {
        this.paintHost.getParams().setConeK(f);
    }

    @Override // com.coui.appcompat.seekbar.shader.IConicLightDrawer
    public void setConicLightColor(int i) {
        float f = (i >> 16) & 255;
        float f2 = (i >> 8) & 255;
        float f3 = i & 255;
        this.paintHost.getParams().setStartColor(f, f2, f3);
        this.paintHost.getParams().setEndColor(f, f2, f3);
    }

    @Override // com.coui.appcompat.seekbar.shader.IConicLightDrawer
    public void setHeight(float f) {
        this.paintHost.getParams().setHeight(f);
    }

    @Override // com.coui.appcompat.seekbar.shader.IConicLightDrawer
    public void setHeightFalloff(float f) {
        this.paintHost.getParams().setHeightFalloff(f);
    }

    @Override // com.coui.appcompat.seekbar.shader.IConicLightDrawer
    public void setRtl(float f) {
        this.paintHost.getParams().setRtl(f);
    }

    @Override // com.coui.appcompat.seekbar.shader.IConicLightDrawer
    public void setSecondConeK(float f) {
        this.paintHost.getParams().setSecondConeK(f);
    }

    @Override // com.coui.appcompat.seekbar.shader.IConicLightDrawer
    public void setW0(float f) {
        this.paintHost.getParams().setW0(f);
    }
}
