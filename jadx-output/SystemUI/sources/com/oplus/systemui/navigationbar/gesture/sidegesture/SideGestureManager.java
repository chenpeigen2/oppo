package com.oplus.systemui.navigationbar.gesture.sidegesture;

import android.content.Context;
import com.android.systemui.Dependency;
import com.android.systemui.LauncherProxyService;
import com.oplus.systemui.navigationbar.gesture.OplusInputInjector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SideGestureManager {
    public static volatile SideGestureManager sInstance;

    public SideGestureManager(Context context) {
        ((LauncherProxyService) Dependency.sDependency.getDependencyInner(LauncherProxyService.class)).addCallback((LauncherProxyService.LauncherProxyListener) OplusInputInjector.getInstance());
    }
}
