package com.oplus.systemui.statusbar.notification.dependence;

import android.content.Context;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotificationDependOnKeyguard {
    Flow getClockAlpha();

    Flow getShortcutButtonAlpha();

    int getWallpaperType();

    boolean isDefaultKeyguardInSettings(Context context);
}
