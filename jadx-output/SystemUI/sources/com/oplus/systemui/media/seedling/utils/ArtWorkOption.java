package com.oplus.systemui.media.seedling.utils;

import android.graphics.Bitmap;
import android.graphics.Color;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.core.graphics.ColorUtils;
import androidx.palette.graphics.Palette;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ArtWorkOption {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ArtWorkOption";
    private static ArtWorkOption instance;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ArtWorkOption getInstance() {
            ArtWorkOption artWorkOption;
            ArtWorkOption artWorkOption2 = ArtWorkOption.instance;
            if (artWorkOption2 != null) {
                return artWorkOption2;
            }
            synchronized (this) {
                artWorkOption = ArtWorkOption.instance;
                if (artWorkOption == null) {
                    artWorkOption = new ArtWorkOption();
                    ArtWorkOption.instance = artWorkOption;
                }
            }
            return artWorkOption;
        }
    }

    public final String getBgColorFromBitmap(Bitmap bitmap) {
        String str = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(ColorUtils.setAlphaComponent(-1, 26))}, 1));
        if (bitmap.isRecycled()) {
            LogUtil.e$default(TAG, "getBgColorFromBitmap failed: bitmap recycled", null, null, 12);
            return str;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            LogUtil.e$default(TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(width, height, "getBgColorFromBitmap failed: originalWidth=", ", originalHeight="), null, null, 12);
            return str;
        }
        float fMin = (width > 36 || height > 36) ? Math.min(36.0f / width, 36.0f / height) : 1.0f;
        int i = (int) (width * fMin);
        if (i < 1) {
            i = 1;
        }
        int i2 = (int) (height * fMin);
        if (i2 < 1) {
            i2 = 1;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_SEEDLING)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("getBgColorFromBitmap: scaleFactor=", fMin, "ArtWorkOption-->", "SystemUi--SeedlingPlugin");
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        try {
            Palette.Swatch swatch = Palette.from(bitmapCreateScaledBitmap).generate().mDominantSwatch;
            int rgb = swatch != null ? swatch.getRgb() : -1;
            float[] fArr = new float[3];
            Color.RGBToHSV(Color.red(rgb), Color.green(rgb), Color.blue(rgb), fArr);
            fArr[1] = Math.max(fArr[1], 0.6f);
            fArr[2] = 0.8f;
            int alphaComponent = ColorUtils.setAlphaComponent(Color.HSVToColor(fArr), 26);
            OplusNotificationLogger.logMediaSeedling(TAG, "dominantColor=#" + Integer.toHexString(rgb) + " bgColor=#" + Integer.toHexString(alphaComponent) + " H=" + fArr[0] + " S=" + fArr[1] + " V=" + fArr[2]);
            return String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(alphaComponent)}, 1));
        } finally {
            if (bitmapCreateScaledBitmap != bitmap && !bitmapCreateScaledBitmap.isRecycled()) {
                bitmapCreateScaledBitmap.recycle();
            }
        }
    }
}
