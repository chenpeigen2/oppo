package com.oplus.systemui.navigationbar.utils;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplaySizeUtils {
    public static final DisplaySizeUtils INSTANCE = new DisplaySizeUtils();

    public static final int convertDpToPixel(Context context, float f) {
        return (int) (f * context.getResources().getDisplayMetrics().density);
    }

    public static final float convertPixelToDp(Context context, int i) {
        return i / context.getResources().getDisplayMetrics().density;
    }
}
