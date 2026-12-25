package androidx.compose.ui.graphics.shadow;

import android.graphics.BlurMaskFilter;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.PaintingStyle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BlurKt {
    /* renamed from: configureShadow-FoewPVk, reason: not valid java name */
    public static final Paint m3309configureShadowFoewPVk(Paint paint, long j, int i, BlurMaskFilter blurMaskFilter, int i2) {
        paint.mo2912setColor8_81llA(j);
        paint.mo2911setBlendModes9anfk8(i);
        paint.mo2916setStylek9PVt8s(i2);
        Blur_androidKt.setBlurFilter(paint, blurMaskFilter);
        return paint;
    }

    /* renamed from: configureShadow-FoewPVk$default, reason: not valid java name */
    public static /* synthetic */ Paint m3310configureShadowFoewPVk$default(Paint paint, int i, BlurMaskFilter blurMaskFilter, int i2, int i3) {
        long jM3018getBlack0d7_KjU = Color.Companion.m3018getBlack0d7_KjU();
        if ((i3 & 2) != 0) {
            i = BlendMode.Companion.m2966getSrcOver0nO6VwU();
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            blurMaskFilter = null;
        }
        BlurMaskFilter blurMaskFilter2 = blurMaskFilter;
        if ((i3 & 8) != 0) {
            i2 = PaintingStyle.Companion.m3112getFillTiuSbCo();
        }
        return m3309configureShadowFoewPVk(paint, jM3018getBlack0d7_KjU, i4, blurMaskFilter2, i2);
    }
}
