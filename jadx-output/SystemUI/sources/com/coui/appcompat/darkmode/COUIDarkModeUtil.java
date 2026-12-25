package com.coui.appcompat.darkmode;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.ColorFilter;
import android.graphics.LightingColorFilter;
import com.support.appcompat.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class COUIDarkModeUtil {
    private static ColorFilter getDarkFilter() {
        return new LightingColorFilter(-2236963, 0);
    }

    public static boolean isCOUIDarkThemeOrNightMode(Context context) {
        if (context == null || context.getTheme() == null) {
            return false;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(R$styleable.COUITheme);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(2, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(3, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            return true;
        }
        if (z2) {
            return false;
        }
        return isNightMode(context);
    }

    public static boolean isNightMode(Context context) {
        return 32 == (context.getResources().getConfiguration().uiMode & 48);
    }
}
