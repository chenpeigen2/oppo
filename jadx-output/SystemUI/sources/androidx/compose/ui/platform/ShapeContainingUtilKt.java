package androidx.compose.ui.platform;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathOperation;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ShapeContainingUtilKt {
    public static final boolean isInOutline(Outline outline, float f, float f2, Path path, Path path2) {
        if (outline instanceof Outline.Rectangle) {
            Rect rect = ((Outline.Rectangle) outline).getRect();
            if (rect.getLeft() <= f && f < rect.getRight() && rect.getTop() <= f2 && f2 < rect.getBottom()) {
                return true;
            }
        } else {
            if (!(outline instanceof Outline.Rounded)) {
                if (outline instanceof Outline.Generic) {
                    return isInPath(((Outline.Generic) outline).getPath(), f, f2, path, path2);
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return false;
            }
            RoundRect roundRect = ((Outline.Rounded) outline).getRoundRect();
            if (f >= roundRect.getLeft() && f < roundRect.getRight() && f2 >= roundRect.getTop() && f2 < roundRect.getBottom()) {
                if (Float.intBitsToFloat((int) (roundRect.m2866getTopRightCornerRadiuskKHJgLs() >> 32)) + Float.intBitsToFloat((int) (roundRect.m2865getTopLeftCornerRadiuskKHJgLs() >> 32)) <= roundRect.getWidth()) {
                    if (Float.intBitsToFloat((int) (roundRect.m2864getBottomRightCornerRadiuskKHJgLs() >> 32)) + Float.intBitsToFloat((int) (roundRect.m2863getBottomLeftCornerRadiuskKHJgLs() >> 32)) <= roundRect.getWidth()) {
                        if (Float.intBitsToFloat((int) (roundRect.m2863getBottomLeftCornerRadiuskKHJgLs() & 4294967295L)) + Float.intBitsToFloat((int) (roundRect.m2865getTopLeftCornerRadiuskKHJgLs() & 4294967295L)) <= roundRect.getHeight()) {
                            if (Float.intBitsToFloat((int) (roundRect.m2864getBottomRightCornerRadiuskKHJgLs() & 4294967295L)) + Float.intBitsToFloat((int) (roundRect.m2866getTopRightCornerRadiuskKHJgLs() & 4294967295L)) <= roundRect.getHeight()) {
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (roundRect.m2865getTopLeftCornerRadiuskKHJgLs() >> 32)) + roundRect.getLeft();
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (roundRect.m2865getTopLeftCornerRadiuskKHJgLs() & 4294967295L)) + roundRect.getTop();
                                float right = roundRect.getRight() - Float.intBitsToFloat((int) (roundRect.m2866getTopRightCornerRadiuskKHJgLs() >> 32));
                                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (roundRect.m2866getTopRightCornerRadiuskKHJgLs() & 4294967295L)) + roundRect.getTop();
                                float right2 = roundRect.getRight() - Float.intBitsToFloat((int) (roundRect.m2864getBottomRightCornerRadiuskKHJgLs() >> 32));
                                float bottom = roundRect.getBottom() - Float.intBitsToFloat((int) (roundRect.m2864getBottomRightCornerRadiuskKHJgLs() & 4294967295L));
                                float bottom2 = roundRect.getBottom() - Float.intBitsToFloat((int) (4294967295L & roundRect.m2863getBottomLeftCornerRadiuskKHJgLs()));
                                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (roundRect.m2863getBottomLeftCornerRadiuskKHJgLs() >> 32)) + roundRect.getLeft();
                                if (f < fIntBitsToFloat && f2 < fIntBitsToFloat2) {
                                    return m4068isWithinEllipseVE1yxkc(f, f2, fIntBitsToFloat, fIntBitsToFloat2, roundRect.m2865getTopLeftCornerRadiuskKHJgLs());
                                }
                                if (f < fIntBitsToFloat4 && f2 > bottom2) {
                                    return m4068isWithinEllipseVE1yxkc(f, f2, fIntBitsToFloat4, bottom2, roundRect.m2863getBottomLeftCornerRadiuskKHJgLs());
                                }
                                if (f > right && f2 < fIntBitsToFloat3) {
                                    return m4068isWithinEllipseVE1yxkc(f, f2, right, fIntBitsToFloat3, roundRect.m2866getTopRightCornerRadiuskKHJgLs());
                                }
                                if (f <= right2 || f2 <= bottom) {
                                    return true;
                                }
                                return m4068isWithinEllipseVE1yxkc(f, f2, right2, bottom, roundRect.m2864getBottomRightCornerRadiuskKHJgLs());
                            }
                        }
                    }
                }
                Path Path = path2 == null ? AndroidPath_androidKt.Path() : path2;
                Path.addRoundRect(roundRect, Path.Direction.CounterClockwise);
                return isInPath(Path, f, f2, path, path2);
            }
        }
        return false;
    }

    public static final boolean isInPath(Path path, float f, float f2, Path path2, Path path3) {
        Rect rect = new Rect(f - 0.005f, f2 - 0.005f, f + 0.005f, f2 + 0.005f);
        if (path2 == null) {
            path2 = AndroidPath_androidKt.Path();
        }
        path2.addRect(rect, Path.Direction.CounterClockwise);
        if (path3 == null) {
            path3 = AndroidPath_androidKt.Path();
        }
        path3.mo2925opN5in7k0(path, path2, PathOperation.Companion.m3122getIntersectb3I0S0c());
        AndroidPath androidPath = (AndroidPath) path3;
        boolean zIsEmpty = androidPath.isEmpty();
        androidPath.reset();
        ((AndroidPath) path2).reset();
        return !zIsEmpty;
    }

    /* renamed from: isWithinEllipse-VE1yxkc, reason: not valid java name */
    public static final boolean m4068isWithinEllipseVE1yxkc(float f, float f2, float f3, float f4, long j) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return ((f6 * f6) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f5 * f5) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
    }
}
