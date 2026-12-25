package com.android.systemui.theme;

import android.content.res.Resources;
import com.android.systemui.CoreStartable;
import com.android.systemui.R;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ThemeModule {
    public static String provideLauncherPackage(Resources resources) {
        return resources.getString(R.string.launcher_overlayable_package);
    }

    public static String provideThemePickerPackage(Resources resources) {
        return resources.getString(R.string.themepicker_overlayable_package);
    }

    public CoreStartable provideThemeOverlayController(Provider provider) {
        return (CoreStartable) provider.get();
    }
}
