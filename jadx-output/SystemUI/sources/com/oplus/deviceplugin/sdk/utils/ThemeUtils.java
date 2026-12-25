package com.oplus.deviceplugin.sdk.utils;

import android.content.Context;
import android.view.ContextThemeWrapper;
import com.android.systemui.R;
import com.coui.appcompat.theme.COUIThemeOverlay;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ThemeUtils {
    public static final ThemeUtils INSTANCE = new ThemeUtils();

    public static final Context applyThemeOverlays(Context context) {
        if (context == null) {
            return null;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.DevicePluginSdkTheme);
        COUIThemeOverlay.getInstance().applyThemeOverlays(contextThemeWrapper);
        return contextThemeWrapper;
    }
}
