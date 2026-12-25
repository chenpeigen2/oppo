package com.android.systemui.keyboard.shortcut.data.repository;

import android.content.pm.LauncherApps;
import android.os.Handler;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.util.concurrent.Executor;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UserVisibleAppsRepository {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String INITIAL_VALUE = "InitialValue";

    @Deprecated
    public static final String ON_PACKAGES_AVAILABLE = "onPackagesAvailable";

    @Deprecated
    public static final String ON_PACKAGES_UNAVAILABLE = "onPackagesUnavailable";

    @Deprecated
    public static final String ON_PACKAGE_ADDED = "onPackageAdded";

    @Deprecated
    public static final String ON_PACKAGE_CHANGED = "onPackageChanged";

    @Deprecated
    public static final String ON_PACKAGE_REMOVED = "onPackageRemoved";

    @Deprecated
    public static final String ON_USER_CHANGED = "onUserChanged";

    @Deprecated
    public static final String TAG = "UserVisibleAppsRepository";
    private final Executor bgExecutor;
    private final Handler bgHandler;
    private final LauncherApps launcherApps;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public UserVisibleAppsRepository(UserTracker userTracker, Executor executor, Handler handler, LauncherApps launcherApps) {
        this.userTracker = userTracker;
        this.bgExecutor = executor;
        this.bgHandler = handler;
        this.launcherApps = launcherApps;
    }

    public final Flow getUserVisibleApps() {
        return FlowConflatedKt.conflatedCallbackFlow(new UserVisibleAppsRepository$userVisibleApps$1(this, null));
    }
}
