package com.oplus.uxicon.ui.util;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class UxIconLoaderHelper {
    public static final UxIconLoaderUtil sIconLoader;

    static {
        if (UxIconLoaderUtil.o == null) {
            synchronized (UxIconLoaderUtil.class) {
                try {
                    if (UxIconLoaderUtil.o == null) {
                        UxIconLoaderUtil.o = new UxIconLoaderUtil();
                    }
                } finally {
                }
            }
        }
        sIconLoader = UxIconLoaderUtil.o;
    }

    public static synchronized Drawable getUxDrawableWithMaxSizeIcon(Context context, Drawable drawable, int i) {
        sIconLoader.getClass();
        return UxIconLoaderUtil.getUxDrawableWithMaxSizeIcon(context, drawable, i);
    }

    public static synchronized void setEnableDarkMode(boolean z) {
        sIconLoader.setEnableDarkMode(z);
    }
}
