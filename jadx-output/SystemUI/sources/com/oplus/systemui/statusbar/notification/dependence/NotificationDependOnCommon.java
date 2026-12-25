package com.oplus.systemui.statusbar.notification.dependence;

import android.content.Context;
import com.android.systemui.statusbar.window.StatusBarWindowStateListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotificationDependOnCommon {
    void addListener(StatusBarWindowStateListener statusBarWindowStateListener);

    Context getApplicationContext();

    int getCurrentUser();

    int getWindowState();

    void removeListener(StatusBarWindowStateListener statusBarWindowStateListener);
}
