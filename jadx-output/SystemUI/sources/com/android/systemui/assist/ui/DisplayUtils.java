package com.android.systemui.assist.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class DisplayUtils {
    public static int convertDpToPx(float f, Context context) {
        context.getDisplay().getRealMetrics(new DisplayMetrics());
        return (int) Math.ceil(f * r0.density);
    }

    public static int getCornerRadiusBottom(Context context) throws Resources.NotFoundException {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.config_rounded_mask_size_bottom);
        return dimensionPixelSize == 0 ? context.getResources().getDimensionPixelSize(R.dimen.config_rounded_mask_size) : dimensionPixelSize;
    }

    public static int getCornerRadiusTop(Context context) throws Resources.NotFoundException {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.config_rounded_mask_size_top);
        return dimensionPixelSize == 0 ? context.getResources().getDimensionPixelSize(R.dimen.config_rounded_mask_size) : dimensionPixelSize;
    }
}
