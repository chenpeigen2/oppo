package com.android.wm.shell.back;

import android.content.Context;
import android.graphics.RectF;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CrossActivityBackAnimationKt {
    private static final String TAG = "CrossActivityBackAnimation";

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isDarkMode(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static final void scaleCentered(RectF rectF, float f, float f2, float f3) {
        rectF.offset(-f2, -f3);
        rectF.scale(f);
        rectF.offset(f2, f3);
    }

    public static /* synthetic */ void scaleCentered$default(RectF rectF, float f, float f2, float f3, int i, Object obj) {
        if ((i & 2) != 0) {
            f2 = rectF.left + (rectF.width() / 2.0f);
        }
        if ((i & 4) != 0) {
            f3 = rectF.top + (rectF.height() / 2.0f);
        }
        scaleCentered(rectF, f, f2, f3);
    }

    public static final void setInterpolatedRectF(RectF rectF, RectF rectF2, RectF rectF3, float f) {
        if (f < 0.0f || f > 1.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Progress value must be between 0 and 1");
            return;
        }
        float f2 = rectF2.left;
        rectF.left = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rectF3.left, f2, f, f2);
        float f3 = rectF2.top;
        rectF.top = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rectF3.top, f3, f, f3);
        float f4 = rectF2.right;
        rectF.right = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rectF3.right, f4, f, f4);
        float f5 = rectF2.bottom;
        rectF.bottom = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rectF3.bottom, f5, f, f5);
    }
}
