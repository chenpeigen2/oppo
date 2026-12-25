package com.android.systemui.screenshot.appclips;

import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class InternalBacklinksDataKt {
    public static final Drawable getAppIcon(ActivityInfo activityInfo, PackageManager packageManager) {
        return activityInfo.loadIcon(packageManager);
    }

    public static final String getAppName(ActivityInfo activityInfo, PackageManager packageManager) {
        return activityInfo.loadLabel(packageManager).toString();
    }
}
