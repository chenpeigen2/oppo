package androidx.interpolator.view.animation;

import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.compose.material3.carousel.KeylinesKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LookupTableInterpolator {
    public static float interpolate(float[] fArr, float f, float f2) {
        if (f2 >= 1.0f) {
            return 1.0f;
        }
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        int iMin = Math.min((int) ((fArr.length - 1) * f2), fArr.length - 2);
        float fM = KeylinesKt$$ExternalSyntheticOutline0.m(iMin, f, f2, f);
        float f3 = fArr[iMin];
        return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(fArr[iMin + 1], f3, fM, f3);
    }
}
