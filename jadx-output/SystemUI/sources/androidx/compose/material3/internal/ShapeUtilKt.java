package androidx.compose.material3.internal;

import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Path;
import androidx.graphics.shapes.Cubic;
import androidx.graphics.shapes.Morph;
import androidx.graphics.shapes.RoundedPolygon;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ShapeUtilKt {
    public static final void pathFromCubics(Path path, int i, boolean z, boolean z2, List list, float f, float f2) {
        Cubic cubic;
        boolean z3;
        AndroidPath androidPath = (AndroidPath) path;
        androidPath.rewind();
        List list2 = list;
        int size = list2.size();
        boolean z4 = true;
        Cubic cubic2 = null;
        boolean z5 = true;
        int i2 = 0;
        while (i2 < size) {
            Cubic cubic3 = (Cubic) list.get(i2);
            if (z5) {
                androidPath.moveTo(cubic3.getAnchor0X(), cubic3.getAnchor0Y());
                if (i != 0) {
                    cubic2 = cubic3;
                }
                cubic = cubic2;
                z3 = false;
            } else {
                cubic = cubic2;
                z3 = z5;
            }
            androidPath.cubicTo(cubic3.getControl0X(), cubic3.getControl0Y(), cubic3.getControl1X(), cubic3.getControl1Y(), cubic3.getAnchor1X(), cubic3.getAnchor1Y());
            i2++;
            z5 = z3;
            cubic2 = cubic;
        }
        if (z) {
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                Cubic cubic4 = (Cubic) list.get(i3);
                if (z4) {
                    androidPath.lineTo(cubic4.getAnchor0X(), cubic4.getAnchor0Y());
                    z4 = false;
                }
                androidPath.cubicTo(cubic4.getControl0X(), cubic4.getControl0Y(), cubic4.getControl1X(), cubic4.getControl1Y(), cubic4.getAnchor1X(), cubic4.getAnchor1Y());
            }
        }
        if (z2) {
            androidPath.close();
        }
        if (i == 0 || cubic2 == null) {
            return;
        }
        float[] fArrM3091constructorimpl = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
        Matrix.m3099rotateZimpl((-((float) ((((float) Math.atan2(((Cubic) list.get(0)).getAnchor0Y() - f2, ((Cubic) list.get(0)).getAnchor0X() - f)) * 180.0d) / 3.141592653589793d))) + i, fArrM3091constructorimpl);
        androidPath.mo2927transform58bKbWc(fArrM3091constructorimpl);
    }

    public static final Path toPath(RoundedPolygon roundedPolygon, Path path, int i, boolean z, boolean z2) {
        pathFromCubics(path, i, z, z2, roundedPolygon.getCubics(), roundedPolygon.getCenterX(), roundedPolygon.getCenterY());
        return path;
    }

    /* renamed from: transformed-EL8BTi8, reason: not valid java name */
    public static final RoundedPolygon m1936transformedEL8BTi8(RoundedPolygon roundedPolygon, float[] fArr) {
        ShapeUtilKt$transformed$1 shapeUtilKt$transformed$1 = new ShapeUtilKt$transformed$1();
        shapeUtilKt$transformed$1.$matrix = fArr;
        VarHandle.storeStoreFence();
        return roundedPolygon.transformed(shapeUtilKt$transformed$1);
    }

    public static final Path toPath(Morph morph, float f, Path path, int i, boolean z, boolean z2, float f2, float f3) {
        pathFromCubics(path, i, z, z2, morph.asCubics(f), f2, f3);
        return path;
    }
}
