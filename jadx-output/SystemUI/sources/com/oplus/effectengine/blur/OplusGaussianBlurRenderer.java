package com.oplus.effectengine.blur;

import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.oplus.effectengine.EffectRenderer;
import com.oplus.effectengine.annotation.Implementation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Implementation(impClass = "com.oplus.effectengine.blur.OplusGaussianBlurRendererImpl")
/* loaded from: classes4.dex */
public interface OplusGaussianBlurRenderer extends EffectRenderer {
    void setParam(int i, int i2, int i3, boolean z);

    void setParam(int i, int i2, int i3, boolean z, float f, float f2, float f3);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DefaultImpls {
        public static /* synthetic */ void setParam$default(OplusGaussianBlurRenderer oplusGaussianBlurRenderer, int i, int i2, int i3, boolean z, float f, float f2, float f3, int i4, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: setParam");
                return;
            }
            if ((i4 & 2) != 0) {
                i2 = 1;
            }
            if ((i4 & 4) != 0) {
                i3 = 1;
            }
            if ((i4 & 8) != 0) {
                z = false;
            }
            if ((i4 & 16) != 0) {
                f = 1.0f;
            }
            if ((i4 & 32) != 0) {
                f2 = 0.0f;
            }
            if ((i4 & 64) != 0) {
                f3 = 0.0f;
            }
            oplusGaussianBlurRenderer.setParam(i, i2, i3, z, f, f2, f3);
        }

        public static /* synthetic */ void setParam$default(OplusGaussianBlurRenderer oplusGaussianBlurRenderer, int i, int i2, int i3, boolean z, int i4, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: setParam");
                return;
            }
            if ((i4 & 2) != 0) {
                i2 = 1;
            }
            if ((i4 & 4) != 0) {
                i3 = 1;
            }
            if ((i4 & 8) != 0) {
                z = false;
            }
            oplusGaussianBlurRenderer.setParam(i, i2, i3, z);
        }
    }
}
