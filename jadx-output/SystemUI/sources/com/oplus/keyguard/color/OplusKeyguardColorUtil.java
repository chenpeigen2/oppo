package com.oplus.keyguard.color;

import android.graphics.Bitmap;
import com.oplus.launcher.graphic.GaussianBlur;
import com.oplus.wrapper.util.MathUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class OplusKeyguardColorUtil {
    public static final /* synthetic */ int $r8$clinit = 0;

    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList calculateAreaPercentageBySBCondition(android.graphics.Bitmap r22, android.graphics.Rect r23, android.graphics.Rect[] r24, java.util.function.BiFunction r25) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.color.OplusKeyguardColorUtil.calculateAreaPercentageBySBCondition(android.graphics.Bitmap, android.graphics.Rect, android.graphics.Rect[], java.util.function.BiFunction):java.util.ArrayList");
    }

    public static float ensureGradient(float f) {
        return 1.0f - MathUtils.constrain(f, 0.0f, 1.0f);
    }

    public static Bitmap getBlurBitmap(Bitmap bitmap, int i) {
        if (!bitmap.hasAlpha()) {
            return GaussianBlur.getInstance().generateGaussianBitmap(bitmap, i, 1.0f, false);
        }
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.RGB_565, false);
        Bitmap bitmapGenerateGaussianBitmap = GaussianBlur.getInstance().generateGaussianBitmap(bitmapCopy, i, 1.0f, false);
        if (bitmapCopy != bitmap && bitmapCopy != bitmapGenerateGaussianBitmap && !bitmapCopy.isRecycled()) {
            bitmapCopy.recycle();
        }
        return bitmapGenerateGaussianBitmap;
    }
}
