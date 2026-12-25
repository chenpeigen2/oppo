package com.oplus.effectengine.blur;

import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.oplus.effectengine.EffectRenderer;
import com.oplus.effectengine.annotation.Implementation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Implementation(impClass = "com.oplus.effectengine.blur.OplusBlurRendererImp")
/* loaded from: classes6.dex */
public interface OplusBlurRenderer extends EffectRenderer {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultImpls {
        public static /* synthetic */ void setParam$default(OplusBlurRenderer oplusBlurRenderer, float f, float f2, float f3, float f4, int i, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: setParam");
                return;
            }
            if ((i & 2) != 0) {
                f2 = 1.0f;
            }
            if ((i & 4) != 0) {
                f3 = 0.0f;
            }
            if ((i & 8) != 0) {
                f4 = 0.0f;
            }
            oplusBlurRenderer.setParam(f, f2, f3, f4);
        }
    }

    void setParam(float f, float f2, float f3, float f4);
}
