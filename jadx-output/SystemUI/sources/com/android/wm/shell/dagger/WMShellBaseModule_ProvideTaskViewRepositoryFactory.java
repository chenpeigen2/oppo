package com.android.wm.shell.dagger;

import com.android.wm.shell.taskview.TaskViewRepository;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideTaskViewRepositoryFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class InstanceHolder {
        static final WMShellBaseModule_ProvideTaskViewRepositoryFactory INSTANCE = new WMShellBaseModule_ProvideTaskViewRepositoryFactory();

        private InstanceHolder() {
        }
    }

    public static WMShellBaseModule_ProvideTaskViewRepositoryFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TaskViewRepository provideTaskViewRepository() {
        TaskViewRepository taskViewRepositoryProvideTaskViewRepository = WMShellBaseModule.provideTaskViewRepository();
        taskViewRepositoryProvideTaskViewRepository.getClass();
        return taskViewRepositoryProvideTaskViewRepository;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TaskViewRepository get() {
        return provideTaskViewRepository();
    }
}
