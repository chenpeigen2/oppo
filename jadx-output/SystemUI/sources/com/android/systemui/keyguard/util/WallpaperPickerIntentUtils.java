package com.android.systemui.keyguard.util;

import android.content.Context;
import android.content.Intent;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WallpaperPickerIntentUtils {
    public static final WallpaperPickerIntentUtils INSTANCE = new WallpaperPickerIntentUtils();
    public static final String LAUNCH_SOURCE_KEYGUARD = "app_launched_keyguard";
    private static final String WALLPAPER_LAUNCH_SOURCE = "com.android.wallpaper.LAUNCH_SOURCE";

    public final Intent getIntent(Context context, String str) {
        Intent intent = new Intent("android.intent.action.SET_WALLPAPER");
        intent.setFlags(268435456);
        String string = context.getString(R.string.config_wallpaperPickerPackage);
        string.getClass();
        if (string.length() <= 0) {
            string = null;
        }
        if (string != null) {
            intent.setPackage(string);
        }
        intent.putExtra(WALLPAPER_LAUNCH_SOURCE, str);
        return intent;
    }
}
