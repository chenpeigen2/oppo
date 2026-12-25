package com.oplus.materialsdk.uxcolor;

import android.app.WallpaperColors;
import android.graphics.Color;
import android.util.Pair;
import androidx.core.graphics.ColorUtils;
import com.android.wm.shell.back.CrossBackAnimationExt;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class UxWallpaperColors {
    public static final int COLOR_MIDDLE_GRAY = Color.parseColor("#808080");
    public static final int PURE_BLACK_COLOR = Color.parseColor(CrossBackAnimationExt.BACKGROUND_COLOR_NIGHT);
    public static final int PURE_WHITE_COLOR = Color.parseColor("#FFFFFFFF");
    public static final int DEFAULT_COLOR_BRAND_O = Color.parseColor("#FF39Bf56");
    public static final int DEFAULT_COLOR_BRAND_R = Color.parseColor("#FF347CFF");
    public static final int DEFAULT_COLOR_BRAND_P = Color.parseColor("#FF2144BF");

    public static int checkWithBrandColor(int i, float[] fArr, int i2, boolean z) {
        int i3 = z ? i2 != 1 ? i2 != 2 ? DEFAULT_COLOR_BRAND_O : DEFAULT_COLOR_BRAND_P : DEFAULT_COLOR_BRAND_R : COLOR_MIDDLE_GRAY;
        if (i == PURE_BLACK_COLOR || i == PURE_WHITE_COLOR || Color.alpha(i) <= 40) {
            ColorUtils.colorToHSL(i3, fArr);
            return i3;
        }
        ColorUtils.colorToHSL(i, fArr);
        if (fArr[2] > 0.05f && (fArr[1] != 0.0f || !z)) {
            return isHSLModified(fArr) ? ColorUtils.HSLToColor(fArr) : i;
        }
        ColorUtils.colorToHSL(i3, fArr);
        return i3;
    }

    public static ArrayList getTargetColors(WallpaperColors wallpaperColors, int i) {
        ArrayList arrayList = new ArrayList();
        float[] fArr = new float[3];
        if (wallpaperColors.getSecondaryColor() == null) {
            arrayList.add(Integer.valueOf(checkWithBrandColor(wallpaperColors.getPrimaryColor().toArgb(), fArr, i, true)));
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(wallpaperColors.getPrimaryColor().toArgb()));
        arrayList2.add(Integer.valueOf(wallpaperColors.getSecondaryColor().toArgb()));
        if (wallpaperColors.getTertiaryColor() != null) {
            arrayList2.add(Integer.valueOf(wallpaperColors.getTertiaryColor().toArgb()));
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            Integer num = (Integer) obj;
            int iIntValue = num.intValue();
            ColorUtils.colorToHSL(iIntValue, fArr);
            if (fArr[1] < 0.8f) {
                arrayList3.add(new Pair(Float.valueOf(fArr[1]), Integer.valueOf(checkWithBrandColor(iIntValue, fArr, i, false))));
            } else if (isHSLModified(fArr)) {
                arrayList.add(Integer.valueOf(ColorUtils.HSLToColor(fArr)));
            } else {
                arrayList.add(num);
            }
        }
        arrayList3.sort(new UxWallpaperColors$$ExternalSyntheticLambda0());
        int size2 = arrayList3.size();
        while (i2 < size2) {
            Object obj2 = arrayList3.get(i2);
            i2++;
            arrayList.add((Integer) ((Pair) obj2).second);
        }
        return arrayList;
    }

    public static boolean isHSLModified(float[] fArr) {
        if (fArr[1] < 0.1f) {
            float f = fArr[2];
            if (f >= 0.3f && f <= 0.9f) {
                return false;
            }
            fArr[2] = 0.6f;
            return true;
        }
        float f2 = fArr[2];
        if (f2 < 0.3f) {
            fArr[2] = 0.3f;
            return true;
        }
        if (f2 <= 0.9f) {
            return false;
        }
        fArr[2] = f2 - 0.1f;
        return true;
    }
}
