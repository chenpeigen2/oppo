package androidx.compose.material3;

import androidx.compose.material.ripple.RippleAlpha;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RippleDefaults {
    public static final RippleDefaults INSTANCE = new RippleDefaults();
    private static final RippleAlpha RippleAlpha = new RippleAlpha(0.16f, 0.1f, 0.08f, 0.1f);

    public final RippleAlpha getRippleAlpha() {
        return RippleAlpha;
    }
}
