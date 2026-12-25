package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.util.MathHelpersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ShadowKt {
    public static final Shadow lerp(Shadow shadow, Shadow shadow2, float f) {
        return new Shadow(ColorKt.m3038lerpjxsXWHM(shadow.m3147getColor0d7_KjU(), shadow2.m3147getColor0d7_KjU(), f), OffsetKt.m2844lerpWko1d7g(shadow.m3148getOffsetF1C5BW0(), shadow2.m3148getOffsetF1C5BW0(), f), MathHelpersKt.lerp(shadow.getBlurRadius(), shadow2.getBlurRadius(), f));
    }
}
