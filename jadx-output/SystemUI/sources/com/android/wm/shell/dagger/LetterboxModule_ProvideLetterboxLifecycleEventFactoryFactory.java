package com.android.wm.shell.dagger;

import com.android.wm.shell.compatui.letterbox.config.LetterboxDependenciesHelper;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory;
import com.android.wm.shell.compatui.letterbox.lifecycle.SkipLetterboxLifecycleEventFactory;
import com.android.wm.shell.compatui.letterbox.lifecycle.TaskIdResolver;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LetterboxModule_ProvideLetterboxLifecycleEventFactoryFactory implements Factory {
    private final Provider letterboxDependenciesHelperProvider;
    private final Provider letterboxTaskInfoRepositoryProvider;
    private final Provider skipLetterboxLifecycleEventFactoryProvider;
    private final Provider taskIdResolverProvider;

    private LetterboxModule_ProvideLetterboxLifecycleEventFactoryFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.skipLetterboxLifecycleEventFactoryProvider = provider;
        this.letterboxTaskInfoRepositoryProvider = provider2;
        this.letterboxDependenciesHelperProvider = provider3;
        this.taskIdResolverProvider = provider4;
    }

    public static LetterboxModule_ProvideLetterboxLifecycleEventFactoryFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new LetterboxModule_ProvideLetterboxLifecycleEventFactoryFactory(provider, provider2, provider3, provider4);
    }

    public static LetterboxLifecycleEventFactory provideLetterboxLifecycleEventFactory(SkipLetterboxLifecycleEventFactory skipLetterboxLifecycleEventFactory, LetterboxTaskInfoRepository letterboxTaskInfoRepository, LetterboxDependenciesHelper letterboxDependenciesHelper, TaskIdResolver taskIdResolver) {
        LetterboxLifecycleEventFactory letterboxLifecycleEventFactoryProvideLetterboxLifecycleEventFactory = LetterboxModule.provideLetterboxLifecycleEventFactory(skipLetterboxLifecycleEventFactory, letterboxTaskInfoRepository, letterboxDependenciesHelper, taskIdResolver);
        letterboxLifecycleEventFactoryProvideLetterboxLifecycleEventFactory.getClass();
        return letterboxLifecycleEventFactoryProvideLetterboxLifecycleEventFactory;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LetterboxLifecycleEventFactory get() {
        return provideLetterboxLifecycleEventFactory((SkipLetterboxLifecycleEventFactory) this.skipLetterboxLifecycleEventFactoryProvider.get(), (LetterboxTaskInfoRepository) this.letterboxTaskInfoRepositoryProvider.get(), (LetterboxDependenciesHelper) this.letterboxDependenciesHelperProvider.get(), (TaskIdResolver) this.taskIdResolverProvider.get());
    }
}
