package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import kotlin.Pair;
import kotlin.TuplesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BitmapUtils {
    public static final BitmapUtils INSTANCE = new BitmapUtils();
    private static final String TAG = "BitmapUtils";

    public static final Bitmap drawable2Bitmap(Drawable drawable) {
        Pair pair;
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth > 0 && intrinsicHeight > 0) {
            INSTANCE.getClass();
            if (intrinsicWidth > 240 || intrinsicHeight > 240) {
                float fMax = 240.0f / Math.max(intrinsicWidth, intrinsicHeight);
                int i = (int) (intrinsicWidth * fMax);
                if (i < 1) {
                    i = 1;
                }
                int i2 = (int) (intrinsicHeight * fMax);
                pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2 >= 1 ? i2 : 1));
            } else {
                pair = TuplesKt.to(Integer.valueOf(intrinsicWidth), Integer.valueOf(intrinsicHeight));
            }
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iIntValue, iIntValue2, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, iIntValue, iIntValue2);
                drawable.draw(canvas);
                return bitmapCreateBitmap;
            } catch (Exception e) {
                PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("drawable2Bitmap e ", TAG, e);
            }
        }
        return null;
    }

    public final String getTAG() {
        return TAG;
    }
}
