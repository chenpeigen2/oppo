package com.android.wm.shell.compatui.letterbox;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LetterboxControllerStrategy_Factory implements Factory {
    private final Provider letterboxConfigurationProvider;

    private LetterboxControllerStrategy_Factory(Provider provider) {
        this.letterboxConfigurationProvider = provider;
    }

    public static LetterboxControllerStrategy_Factory create(Provider provider) {
        return new LetterboxControllerStrategy_Factory(provider);
    }

    public static LetterboxControllerStrategy newInstance(LetterboxConfiguration letterboxConfiguration) {
        return new LetterboxControllerStrategy(letterboxConfiguration);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LetterboxControllerStrategy get() {
        return newInstance((LetterboxConfiguration) this.letterboxConfigurationProvider.get());
    }
}
