package com.android.wm.shell.dagger;

import com.android.wm.shell.bubbles.BubbleRootTask;
import com.android.wm.shell.taskview.TaskViewRootTask;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleModule_ProvideBubblesTaskViewRootTaskFactory implements Factory {
    private final Provider bubbleRootTaskProvider;

    private BubbleModule_ProvideBubblesTaskViewRootTaskFactory(Provider provider) {
        this.bubbleRootTaskProvider = provider;
    }

    public static BubbleModule_ProvideBubblesTaskViewRootTaskFactory create(Provider provider) {
        return new BubbleModule_ProvideBubblesTaskViewRootTaskFactory(provider);
    }

    public static Optional<TaskViewRootTask> provideBubblesTaskViewRootTask(BubbleRootTask bubbleRootTask) {
        Optional<TaskViewRootTask> optionalProvideBubblesTaskViewRootTask = BubbleModule.provideBubblesTaskViewRootTask(bubbleRootTask);
        optionalProvideBubblesTaskViewRootTask.getClass();
        return optionalProvideBubblesTaskViewRootTask;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<TaskViewRootTask> get() {
        return provideBubblesTaskViewRootTask((BubbleRootTask) this.bubbleRootTaskProvider.get());
    }
}
