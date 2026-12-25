package com.coui.appcompat.roundRect;

import android.graphics.Path;
import android.graphics.RectF;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import com.oplus.graphics.OplusPath;
import com.oplus.graphics.OplusPathAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class COUIShapePath {
    public static void getRoundRectPath(Path path, RectF rectF, float f, boolean z, boolean z2, boolean z3, boolean z4) {
        float f2;
        float f3;
        float f4;
        float f5;
        Path path2 = path;
        float f6 = f < 0.0f ? 0.0f : f;
        path2.reset();
        float f7 = rectF.left;
        float f8 = rectF.right;
        float f9 = rectF.bottom;
        float f10 = rectF.top;
        float f11 = f8 - f7;
        float f12 = f9 - f10;
        float f13 = f11 / 2.0f;
        float f14 = f12 / 2.0f;
        float fMin = ((double) (f6 / Math.min(f13, f14))) > 0.5d ? 1.0f - (Math.min(1.0f, ((f6 / Math.min(f13, f14)) - 0.5f) / 0.4f) * 0.13877845f) : 1.0f;
        float fMin2 = f6 / Math.min(f13, f14) > 0.6f ? 1.0f + (Math.min(1.0f, ((f6 / Math.min(f13, f14)) - 0.6f) / 0.3f) * 0.042454004f) : 1.0f;
        path2.moveTo(f7 + f13, f10);
        if (z2) {
            float f15 = f6 / 100.0f;
            float f16 = f15 * 128.19f * fMin;
            path2.lineTo(Math.max(f13, f11 - f16) + f7, f10);
            float f17 = f7 + f11;
            float f18 = f15 * 83.62f * fMin2;
            float f19 = f15 * 67.45f;
            float f20 = f15 * 4.64f;
            float f21 = f15 * 51.16f;
            float f22 = f15 * 13.36f;
            f2 = 22.07f;
            path2.cubicTo(f17 - f18, f10, f17 - f19, f10 + f20, f17 - f21, f10 + f22);
            float f23 = f15 * 34.86f;
            float f24 = f15 * 22.07f;
            f3 = f6;
            f4 = f10;
            path.cubicTo(f17 - f23, f10 + f24, f17 - f24, f23 + f10, f17 - f22, f10 + f21);
            path2 = path;
            path2.cubicTo(f17 - f20, f4 + f19, f17, f4 + f18, f17, Math.min(f14, f16) + f4);
        } else {
            path2.lineTo(f7 + f11, f10);
            f3 = f6;
            f2 = 22.07f;
            f4 = f10;
        }
        if (z4) {
            float f25 = f7 + f11;
            float f26 = f3 / 100.0f;
            float f27 = f26 * 128.19f * fMin;
            path2.lineTo(f25, Math.max(f14, f12 - f27) + f4);
            float f28 = f4 + f12;
            float f29 = f26 * 83.62f * fMin2;
            float f30 = f26 * 4.64f;
            float f31 = f26 * 67.45f;
            float f32 = f26 * 13.36f;
            float f33 = f26 * 51.16f;
            path2.cubicTo(f25, f28 - f29, f25 - f30, f28 - f31, f25 - f32, f28 - f33);
            float f34 = f26 * f2;
            float f35 = f26 * 34.86f;
            path.cubicTo(f25 - f34, f28 - f35, f25 - f35, f28 - f34, f25 - f33, f28 - f32);
            path2 = path;
            path2.cubicTo(f25 - f31, f28 - f30, f25 - f29, f28, Math.max(f13, f11 - f27) + f7, f28);
        } else {
            path2.lineTo(f11 + f7, f4 + f12);
        }
        if (z3) {
            float f36 = f3 / 100.0f;
            float f37 = f36 * 128.19f * fMin;
            float f38 = f4 + f12;
            path2.lineTo(Math.min(f13, f37) + f7, f38);
            float f39 = f36 * 83.62f * fMin2;
            float f40 = f36 * 67.45f;
            float f41 = f36 * 4.64f;
            float f42 = f36 * 51.16f;
            float f43 = f36 * 13.36f;
            path2.cubicTo(f7 + f39, f38, f7 + f40, f38 - f41, f7 + f42, f38 - f43);
            float f44 = f36 * 34.86f;
            float f45 = f36 * f2;
            path.cubicTo(f7 + f44, f38 - f45, f7 + f45, f38 - f44, f7 + f43, f38 - f42);
            path2 = path;
            path2.cubicTo(f7 + f41, f38 - f40, f7, f38 - f39, f7, Math.max(f14, f12 - f37) + f4);
            f5 = f7;
        } else {
            path2.lineTo(f7, f4 + f12);
            f5 = f7;
        }
        if (z) {
            float f46 = f3 / 100.0f;
            float f47 = 128.19f * f46 * fMin;
            path2.lineTo(f5, Math.min(f14, f47) + f4);
            float f48 = 83.62f * f46 * fMin2;
            float f49 = 4.64f * f46;
            float f50 = 67.45f * f46;
            float f51 = 13.36f * f46;
            float f52 = 51.16f * f46;
            path2.cubicTo(f5, f4 + f48, f5 + f49, f4 + f50, f5 + f51, f4 + f52);
            float f53 = f5;
            float f54 = f46 * f2;
            float f55 = f46 * 34.86f;
            path.cubicTo(f53 + f54, f4 + f55, f53 + f55, f4 + f54, f53 + f52, f4 + f51);
            path.cubicTo(f53 + f50, f4 + f49, f53 + f48, f4, Math.min(f13, f47) + f53, f4);
        } else {
            path2.lineTo(f5, f4);
        }
        path.close();
    }

    public static Path getSmoothRoundRectPath(Path path, RectF rectF, float f, float f2, boolean z, boolean z2) {
        if (path != null && rectF != null) {
            float[] fArr = new float[8];
            path.reset();
            float f3 = z ? f : 0.0f;
            float f4 = z2 ? f : 0.0f;
            fArr[1] = f;
            fArr[0] = f;
            fArr[3] = f;
            fArr[2] = f;
            fArr[5] = f3;
            fArr[4] = f3;
            fArr[7] = f4;
            fArr[6] = f4;
            if (RoundCornerUtil.isPathSupportSingleCorner() && RoundCornerUtil.isSmoothRoundRectOn()) {
                if (RoundCornerUtil.getSmoothStyleType() != 1) {
                    new OplusPath(path).addSmoothRoundRect(rectF, fArr, Path.Direction.CW, f2);
                    return path;
                }
                if (COUIVersionUtil.getOSVersionCode() > 37) {
                    new OplusPathAdapter(path, 1).addSmoothRoundRect(rectF, fArr, Path.Direction.CW, f2);
                    return path;
                }
                new OplusPathAdapter(path, 1).addSmoothRoundRect(rectF, fArr, Path.Direction.CW);
                return path;
            }
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
        }
        return path;
    }

    public static void getSmoothRoundRectPath(Path path, RectF rectF, float f, float f2) {
        getSmoothRoundRectPath(path, rectF, f, f2, true, true);
    }

    public static void getRoundRectPath(Path path, RectF rectF, float f) {
        getRoundRectPath(path, rectF, f, true, true, true, true);
    }
}
