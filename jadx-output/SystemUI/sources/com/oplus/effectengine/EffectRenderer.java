package com.oplus.effectengine;

import android.graphics.Color;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.oplus.glcomponent.gl.texture.Texture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface EffectRenderer {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        public static /* synthetic */ void setBlendMode$default(EffectRenderer effectRenderer, int i, Color color, Color color2, int i2, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: setBlendMode");
                return;
            }
            if ((i2 & 1) != 0) {
                i = 0;
            }
            effectRenderer.setBlendMode(i, color, color2);
        }
    }

    boolean isPrepared();

    void onSizeChange(int i, int i2);

    boolean prepare(int i);

    void release();

    void render(boolean z);

    void setBlendMode(int i, Color color, Color color2);

    void setMirroredScale(float f);

    void setRenderTarget(Texture texture);
}
