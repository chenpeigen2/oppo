package androidx.graphics.shapes;

import android.graphics.Matrix;
import android.graphics.Path;
import androidx.collection.FloatFloatPair;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Shapes_androidKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.graphics.shapes.Shapes_androidKt$transformed$1, reason: invalid class name */
    public final class AnonymousClass1 implements PointTransformer {
        public /* synthetic */ Matrix $matrix;
        public /* synthetic */ float[] $tempArray;

        @Override // androidx.graphics.shapes.PointTransformer
        /* renamed from: transform-XgqJiTY */
        public final long mo1937transformXgqJiTY(float f, float f2) {
            float[] fArr = this.$tempArray;
            fArr[0] = f;
            fArr[1] = f2;
            this.$matrix.mapPoints(fArr);
            return FloatFloatPair.m25constructorimpl(fArr[0], fArr[1]);
        }
    }

    public static final Path toPath(Morph morph, float f, Path path) {
        Path path2 = path;
        path2.rewind();
        MutableCubic mutableCubic = new MutableCubic();
        int size = morph.getMorphMatch().size();
        float control0X = 0.0f;
        float control1X = 0.0f;
        float control1Y = 0.0f;
        float anchor1X = 0.0f;
        float anchor1Y = 0.0f;
        float anchor0X = 0.0f;
        float anchor0Y = 0.0f;
        boolean z = true;
        int i = 0;
        float control0Y = 0.0f;
        while (i < size) {
            mutableCubic.interpolate(morph.getMorphMatch().get(i).getFirst(), morph.getMorphMatch().get(i).getSecond(), f);
            if (z) {
                path2.moveTo(mutableCubic.getAnchor0X(), mutableCubic.getAnchor0Y());
                anchor0X = mutableCubic.getAnchor0X();
                anchor0Y = mutableCubic.getAnchor0Y();
                z = false;
            } else {
                path2.cubicTo(control0X, control0Y, control1X, control1Y, anchor1X, anchor1Y);
            }
            control0X = mutableCubic.getControl0X();
            control0Y = mutableCubic.getControl0Y();
            control1X = mutableCubic.getControl1X();
            control1Y = mutableCubic.getControl1Y();
            anchor1X = mutableCubic.getAnchor1X();
            anchor1Y = mutableCubic.getAnchor1Y();
            i++;
            path2 = path;
        }
        if (!z) {
            path.cubicTo(control0X, control0Y, control1X, control1Y, anchor0X, anchor0Y);
        }
        path.close();
        return path;
    }

    public static final RoundedPolygon transformed(RoundedPolygon roundedPolygon, Matrix matrix) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tempArray = new float[2];
        anonymousClass1.$matrix = matrix;
        VarHandle.storeStoreFence();
        return roundedPolygon.transformed(anonymousClass1);
    }

    public static final Path toPath(RoundedPolygon roundedPolygon, Path path) {
        List<Cubic> cubics = roundedPolygon.getCubics();
        path.rewind();
        int size = cubics.size();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            Cubic cubic = cubics.get(i);
            if (z) {
                path.moveTo(cubic.getAnchor0X(), cubic.getAnchor0Y());
                z = false;
            }
            path.cubicTo(cubic.getControl0X(), cubic.getControl0Y(), cubic.getControl1X(), cubic.getControl1Y(), cubic.getAnchor1X(), cubic.getAnchor1Y());
        }
        path.close();
        return path;
    }

    public static final Path toPath(RoundedPolygon roundedPolygon) {
        return toPath(roundedPolygon, new Path());
    }
}
