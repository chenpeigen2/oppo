package com.android.systemui.dagger;

import android.content.Context;
import android.util.DisplayMetrics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GlobalModule {
    public Context provideApplicationContext(Context context) {
        return context.getApplicationContext();
    }

    @Deprecated
    public DisplayMetrics provideDisplayMetrics(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        context.getDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    public Context provideMainContext(Context context) {
        return context;
    }
}
