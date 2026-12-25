package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.TransformOrigin;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class TransformOriginKt {
    public static final long TransformOrigin(float f, float f2) {
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        TransformOrigin.Companion companion = TransformOrigin.Companion;
        return jFloatToRawIntBits;
    }
}
