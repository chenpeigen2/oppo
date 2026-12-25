package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.taskview.TaskViewRepository;
import com.android.wm.shell.taskview.TaskViewRootTask;
import com.android.wm.shell.taskview.TaskViewTransitions;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleModule_ProvideBubblesTaskViewTransitionsFactory implements Factory {
    private final Provider bubbleHelperProvider;
    private final Provider organizerProvider;
    private final Provider repositoryProvider;
    private final Provider taskViewRootTaskProvider;
    private final Provider transitionsProvider;

    private BubbleModule_ProvideBubblesTaskViewTransitionsFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.transitionsProvider = provider;
        this.repositoryProvider = provider2;
        this.organizerProvider = provider3;
        this.bubbleHelperProvider = provider4;
        this.taskViewRootTaskProvider = provider5;
    }

    public static BubbleModule_ProvideBubblesTaskViewTransitionsFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new BubbleModule_ProvideBubblesTaskViewTransitionsFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static TaskViewTransitions provideBubblesTaskViewTransitions(Transitions transitions, TaskViewRepository taskViewRepository, ShellTaskOrganizer shellTaskOrganizer, Optional<BubbleHelper> optional, Optional<TaskViewRootTask> optional2) {
        TaskViewTransitions taskViewTransitionsProvideBubblesTaskViewTransitions = BubbleModule.provideBubblesTaskViewTransitions(transitions, taskViewRepository, shellTaskOrganizer, optional, optional2);
        taskViewTransitionsProvideBubblesTaskViewTransitions.getClass();
        return taskViewTransitionsProvideBubblesTaskViewTransitions;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TaskViewTransitions get() {
        return provideBubblesTaskViewTransitions((Transitions) this.transitionsProvider.get(), (TaskViewRepository) this.repositoryProvider.get(), (ShellTaskOrganizer) this.organizerProvider.get(), (Optional) this.bubbleHelperProvider.get(), (Optional) this.taskViewRootTaskProvider.get());
    }
}
