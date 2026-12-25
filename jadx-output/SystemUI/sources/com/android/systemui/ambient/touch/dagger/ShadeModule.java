package com.android.systemui.ambient.touch.dagger;

import android.content.res.Resources;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShadeModule {
    public static int providesNotificationShadeGestureRegionHeight(Resources resources) {
        return resources.getDimensionPixelSize(R.dimen.dream_overlay_status_bar_height);
    }
}
