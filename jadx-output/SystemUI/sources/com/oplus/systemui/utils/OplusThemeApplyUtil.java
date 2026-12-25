package com.oplus.systemui.utils;

import android.content.Context;
import android.view.ContextThemeWrapper;
import com.android.systemui.R;
import com.coui.appcompat.theme.COUIThemeOverlay;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusThemeApplyUtil {
    public static Context toAppContextTheme(Context context) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.Theme_SystemUI);
        COUIThemeOverlay.getInstance().applyThemeOverlays(contextThemeWrapper);
        return contextThemeWrapper;
    }
}
