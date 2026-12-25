package com.android.wm.shell.dagger;

import com.android.wm.shell.taskview.TaskViewFactory;
import com.android.wm.shell.taskview.TaskViewFactoryController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideTaskViewFactoryFactory implements Factory {
    private final Provider taskViewFactoryControllerProvider;

    private WMShellBaseModule_ProvideTaskViewFactoryFactory(Provider provider) {
        this.taskViewFactoryControllerProvider = provider;
    }

    public static WMShellBaseModule_ProvideTaskViewFactoryFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideTaskViewFactoryFactory(provider);
    }

    public static Optional<TaskViewFactory> provideTaskViewFactory(TaskViewFactoryController taskViewFactoryController) {
        Optional<TaskViewFactory> optionalProvideTaskViewFactory = WMShellBaseModule.provideTaskViewFactory(taskViewFactoryController);
        optionalProvideTaskViewFactory.getClass();
        return optionalProvideTaskViewFactory;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<TaskViewFactory> get() {
        return provideTaskViewFactory((TaskViewFactoryController) this.taskViewFactoryControllerProvider.get());
    }
}
