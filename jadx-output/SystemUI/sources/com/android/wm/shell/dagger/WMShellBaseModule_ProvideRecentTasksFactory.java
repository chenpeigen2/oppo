package com.android.wm.shell.dagger;

import com.android.wm.shell.recents.RecentTasks;
import com.android.wm.shell.recents.RecentTasksController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideRecentTasksFactory implements Factory {
    private final Provider recentTasksControllerProvider;

    private WMShellBaseModule_ProvideRecentTasksFactory(Provider provider) {
        this.recentTasksControllerProvider = provider;
    }

    public static WMShellBaseModule_ProvideRecentTasksFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideRecentTasksFactory(provider);
    }

    public static Optional<RecentTasks> provideRecentTasks(Optional<RecentTasksController> optional) {
        Optional<RecentTasks> optionalProvideRecentTasks = WMShellBaseModule.provideRecentTasks(optional);
        optionalProvideRecentTasks.getClass();
        return optionalProvideRecentTasks;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<RecentTasks> get() {
        return provideRecentTasks((Optional) this.recentTasksControllerProvider.get());
    }
}
