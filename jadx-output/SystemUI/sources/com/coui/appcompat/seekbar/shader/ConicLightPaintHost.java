package com.coui.appcompat.seekbar.shader;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import com.coui.appcompat.seekbar.shader.BaseShaderInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ConicLightPaintHost implements BaseShaderInterface {
    private final Paint paint;
    private final ConicLightShaderParams params;

    public ConicLightPaintHost() {
        ConicLightShaderParams conicLightShaderParams = new ConicLightShaderParams();
        this.params = conicLightShaderParams;
        Paint paint = new Paint(1);
        paint.setShader(conicLightShaderParams.getRuntimeShader());
        paint.setBlendMode(BlendMode.SCREEN);
        this.paint = paint;
    }

    public final void draw(Canvas canvas, float f, float f2) {
        this.params.setResolution(f, f2);
        this.params.flushIfDirty(false);
        canvas.drawRect(0.0f, 0.0f, f, f2, this.paint);
    }

    public final Paint getPaint() {
        return this.paint;
    }

    public final ConicLightShaderParams getParams() {
        return this.params;
    }

    @Override // com.coui.appcompat.seekbar.shader.BaseShaderInterface
    public RuntimeShader getRuntimeShader() {
        return this.params.getRuntimeShader();
    }

    public final boolean isSupported() {
        ConicLightShaderParams conicLightShaderParams = this.params;
        conicLightShaderParams.getClass();
        return BaseShaderInterface.DefaultImpls.isSupported(conicLightShaderParams);
    }
}
