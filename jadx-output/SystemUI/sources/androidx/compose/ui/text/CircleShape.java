package androidx.compose.ui.text;

import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CircleShape implements Shape {
    public static final CircleShape INSTANCE = new CircleShape();

    @Override // androidx.compose.ui.graphics.Shape
    /* renamed from: createOutline-Pq9zytI */
    public Outline mo170createOutlinePq9zytI(long j, LayoutDirection layoutDirection, Density density) {
        float fM2873getMinDimensionimpl = Size.m2873getMinDimensionimpl(j) / 2.0f;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fM2873getMinDimensionimpl) << 32) | (Float.floatToRawIntBits(fM2873getMinDimensionimpl) & 4294967295L);
        return new Outline.Rounded(RoundRectKt.m2867RoundRectZAM2FJo(SizeKt.m2882toRectuvyYCjk(j), jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits));
    }
}
