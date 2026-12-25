package com.coui.component.responsiveui.unit;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DpKt {
    public static final Dp getDp(int i) {
        return new Dp(i);
    }

    public static final Dp pixel2Dp(int i, Context context) {
        return new Dp(i / context.getResources().getDisplayMetrics().density);
    }
}
