package com.android.systemui.common.settings.others;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ThemeBundleUtils {
    public static final Companion Companion = new Companion();
    public static boolean sDarkMode;
    public static int sNavBarBackground;
    public static boolean sStatusBarWhite;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getNavBarBackground() {
            return ThemeBundleUtils.sNavBarBackground;
        }

        public final void init(Context context) throws Resources.NotFoundException {
            context.getResources().getBoolean(R.bool.is_immersive_theme);
            ThemeBundleUtils.sStatusBarWhite = context.getResources().getBoolean(R.bool.is_status_white);
            ThemeBundleUtils.sNavBarBackground = context.getResources().getColor(R.color.oplus_nav_bar_background);
        }

        public final void setDarkMode(boolean z) {
            ThemeBundleUtils.sDarkMode = z;
        }
    }
}
