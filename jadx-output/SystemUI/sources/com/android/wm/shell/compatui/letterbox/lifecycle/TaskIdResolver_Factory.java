package com.android.wm.shell.compatui.letterbox.lifecycle;

import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TaskIdResolver_Factory implements Factory {
    private final Provider letterboxTaskInfoRepositoryProvider;

    private TaskIdResolver_Factory(Provider provider) {
        this.letterboxTaskInfoRepositoryProvider = provider;
    }

    public static TaskIdResolver_Factory create(Provider provider) {
        return new TaskIdResolver_Factory(provider);
    }

    public static TaskIdResolver newInstance(LetterboxTaskInfoRepository letterboxTaskInfoRepository) {
        return new TaskIdResolver(letterboxTaskInfoRepository);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TaskIdResolver get() {
        return newInstance((LetterboxTaskInfoRepository) this.letterboxTaskInfoRepositoryProvider.get());
    }
}
