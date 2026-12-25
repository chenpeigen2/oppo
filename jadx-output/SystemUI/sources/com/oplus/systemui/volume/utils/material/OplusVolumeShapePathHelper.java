package com.oplus.systemui.volume.utils.material;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.graphics.OplusPath;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusVolumeShapePathHelper {
    public static final OplusVolumeShapePathHelper INSTANCE = new OplusVolumeShapePathHelper();

    public static final void applyToOutline(Outline outline, Rect rect, float f, float f2, boolean z) {
        if (rect.isEmpty()) {
            return;
        }
        float fMin = Math.min(rect.width(), rect.height()) / 2.0f;
        float f3 = f > fMin ? fMin : f;
        if (!z || f2 <= 0.0f) {
            outline.setRoundRect(rect.left, rect.top, rect.right, rect.bottom, f3);
            return;
        }
        Path path = new Path();
        new OplusPath(path).addSmoothRoundRect(new RectF(rect), f3, f3, f2, Path.Direction.CCW);
        outline.setPath(path);
    }

    public static final void buildBlurClipPath(Path path, OplusVolumeShapeGeometry oplusVolumeShapeGeometry) {
        Rect rect = new Rect();
        oplusVolumeShapeGeometry.shapeRect(rect);
        buildClipPath(path, rect, oplusVolumeShapeGeometry.getCornerRadius(), oplusVolumeShapeGeometry.getCornerWeight(), oplusVolumeShapeGeometry.getSmoothCorner());
    }

    public static final void buildClipPath(Path path, Rect rect, float f, float f2, boolean z) {
        path.reset();
        if (rect.isEmpty()) {
            return;
        }
        RectF rectF = new RectF(rect);
        float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
        float f3 = f > fMin ? fMin : f;
        if (!z || f2 <= 0.0f) {
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            new OplusPath(path).addSmoothRoundRect(rectF, f3, f3, f2, Path.Direction.CW);
        }
    }

    public static final void applyToOutline(Outline outline, OplusVolumeShapeGeometry oplusVolumeShapeGeometry) {
        Rect rect = new Rect();
        oplusVolumeShapeGeometry.shapeRect(rect);
        applyToOutline(outline, rect, oplusVolumeShapeGeometry.getCornerRadius(), oplusVolumeShapeGeometry.getCornerWeight(), oplusVolumeShapeGeometry.getSmoothCorner());
    }
}
