package com.android.systemui.shade;

import android.content.Context;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LargeScreenHeaderHelper {
    public static final Companion Companion = new Companion();
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getLargeScreenHeaderHeight(Context context) {
            return Math.max(context.getResources().getDimensionPixelSize(R.dimen.large_screen_shade_header_height), SystemBarUtils.getStatusBarHeight(context));
        }
    }

    public LargeScreenHeaderHelper(Context context) {
        this.context = context;
    }

    public final int getLargeScreenHeaderHeight() {
        return Companion.getLargeScreenHeaderHeight(this.context);
    }

    public static final int getLargeScreenHeaderHeight(Context context) {
        return Companion.getLargeScreenHeaderHeight(context);
    }
}
