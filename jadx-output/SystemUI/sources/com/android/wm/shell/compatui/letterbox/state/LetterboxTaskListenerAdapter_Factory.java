package com.android.wm.shell.compatui.letterbox.state;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LetterboxTaskListenerAdapter_Factory implements Factory {
    private final Provider letterboxTaskInfoRepositoryProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;

    private LetterboxTaskListenerAdapter_Factory(Provider provider, Provider provider2, Provider provider3) {
        this.shellInitProvider = provider;
        this.shellTaskOrganizerProvider = provider2;
        this.letterboxTaskInfoRepositoryProvider = provider3;
    }

    public static LetterboxTaskListenerAdapter_Factory create(Provider provider, Provider provider2, Provider provider3) {
        return new LetterboxTaskListenerAdapter_Factory(provider, provider2, provider3);
    }

    public static LetterboxTaskListenerAdapter newInstance(ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, LetterboxTaskInfoRepository letterboxTaskInfoRepository) {
        return new LetterboxTaskListenerAdapter(shellInit, shellTaskOrganizer, letterboxTaskInfoRepository);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LetterboxTaskListenerAdapter get() {
        return newInstance((ShellInit) this.shellInitProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (LetterboxTaskInfoRepository) this.letterboxTaskInfoRepositoryProvider.get());
    }
}
