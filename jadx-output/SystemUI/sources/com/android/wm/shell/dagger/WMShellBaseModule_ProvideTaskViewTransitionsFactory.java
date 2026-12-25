package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.taskview.TaskViewRepository;
import com.android.wm.shell.taskview.TaskViewTransitions;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideTaskViewTransitionsFactory implements Factory {
    private final Provider bubbleHelperProvider;
    private final Provider organizerProvider;
    private final Provider repositoryProvider;
    private final Provider transitionsProvider;

    private WMShellBaseModule_ProvideTaskViewTransitionsFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.transitionsProvider = provider;
        this.repositoryProvider = provider2;
        this.organizerProvider = provider3;
        this.bubbleHelperProvider = provider4;
    }

    public static WMShellBaseModule_ProvideTaskViewTransitionsFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new WMShellBaseModule_ProvideTaskViewTransitionsFactory(provider, provider2, provider3, provider4);
    }

    public static TaskViewTransitions provideTaskViewTransitions(Transitions transitions, TaskViewRepository taskViewRepository, ShellTaskOrganizer shellTaskOrganizer, Optional<BubbleHelper> optional) {
        TaskViewTransitions taskViewTransitionsProvideTaskViewTransitions = WMShellBaseModule.provideTaskViewTransitions(transitions, taskViewRepository, shellTaskOrganizer, optional);
        taskViewTransitionsProvideTaskViewTransitions.getClass();
        return taskViewTransitionsProvideTaskViewTransitions;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TaskViewTransitions get() {
        return provideTaskViewTransitions((Transitions) this.transitionsProvider.get(), (TaskViewRepository) this.repositoryProvider.get(), (ShellTaskOrganizer) this.organizerProvider.get(), (Optional) this.bubbleHelperProvider.get());
    }
}
