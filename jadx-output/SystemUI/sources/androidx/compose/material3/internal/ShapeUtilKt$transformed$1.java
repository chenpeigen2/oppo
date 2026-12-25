package androidx.compose.material3.internal;

import androidx.collection.FloatFloatPair;
import androidx.compose.ui.graphics.Matrix;
import androidx.graphics.shapes.PointTransformer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ShapeUtilKt$transformed$1 implements PointTransformer {
    public /* synthetic */ float[] $matrix;

    @Override // androidx.graphics.shapes.PointTransformer
    /* renamed from: transform-XgqJiTY, reason: not valid java name */
    public final long mo1937transformXgqJiTY(float f, float f2) {
        long jM3093mapMKHz9U = Matrix.m3093mapMKHz9U(this.$matrix, (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
        return FloatFloatPair.m25constructorimpl(Float.intBitsToFloat((int) (jM3093mapMKHz9U >> 32)), Float.intBitsToFloat((int) (jM3093mapMKHz9U & 4294967295L)));
    }
}
