package com.oplus.systemui.statusbar.phone;

import android.content.Context;
import com.android.internal.util.ContrastColorUtil;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OplusCentralSurfacesExImplKt {
    public static final int refactSplashscreenBgColor(Context context, int i) {
        boolean zIsColorLight = ContrastColorUtil.isColorLight(i);
        if (32 == (context.getResources().getConfiguration().uiMode & 48) && zIsColorLight) {
            i = context.getColor(R.color.start_notification_splash_window_color);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "refact Splash screen background Color-->retColor=", "CentralSurfaces-->", "SystemUi--Notification");
        }
        return i;
    }
}
