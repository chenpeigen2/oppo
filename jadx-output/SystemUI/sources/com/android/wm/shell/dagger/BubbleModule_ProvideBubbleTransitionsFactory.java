package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleData;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.bubbles.BubbleViewInfoTask;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.taskview.TaskViewRepository;
import com.android.wm.shell.taskview.TaskViewTransitions;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleModule_ProvideBubbleTransitionsFactory implements Factory {
    private final Provider bubbleDataProvider;
    private final Provider bubbleHelperProvider;
    private final Provider bubbleViewInfoTaskFactoryProvider;
    private final Provider contextProvider;
    private final Provider organizerProvider;
    private final Provider repositoryProvider;
    private final Provider taskViewTransitionsProvider;
    private final Provider transitionsProvider;

    private BubbleModule_ProvideBubbleTransitionsFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.contextProvider = provider;
        this.transitionsProvider = provider2;
        this.organizerProvider = provider3;
        this.repositoryProvider = provider4;
        this.bubbleDataProvider = provider5;
        this.taskViewTransitionsProvider = provider6;
        this.bubbleViewInfoTaskFactoryProvider = provider7;
        this.bubbleHelperProvider = provider8;
    }

    public static BubbleModule_ProvideBubbleTransitionsFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        return new BubbleModule_ProvideBubbleTransitionsFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static BubbleTransitions provideBubbleTransitions(Context context, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, TaskViewRepository taskViewRepository, BubbleData bubbleData, TaskViewTransitions taskViewTransitions, BubbleViewInfoTask.Factory factory, BubbleHelper bubbleHelper) {
        BubbleTransitions bubbleTransitionsProvideBubbleTransitions = BubbleModule.provideBubbleTransitions(context, transitions, shellTaskOrganizer, taskViewRepository, bubbleData, taskViewTransitions, factory, bubbleHelper);
        bubbleTransitionsProvideBubbleTransitions.getClass();
        return bubbleTransitionsProvideBubbleTransitions;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public BubbleTransitions get() {
        return provideBubbleTransitions((Context) this.contextProvider.get(), (Transitions) this.transitionsProvider.get(), (ShellTaskOrganizer) this.organizerProvider.get(), (TaskViewRepository) this.repositoryProvider.get(), (BubbleData) this.bubbleDataProvider.get(), (TaskViewTransitions) this.taskViewTransitionsProvider.get(), (BubbleViewInfoTask.Factory) this.bubbleViewInfoTaskFactoryProvider.get(), (BubbleHelper) this.bubbleHelperProvider.get());
    }
}
