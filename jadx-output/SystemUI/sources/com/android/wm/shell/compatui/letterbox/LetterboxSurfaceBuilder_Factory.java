package com.android.wm.shell.compatui.letterbox;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LetterboxSurfaceBuilder_Factory implements Factory {
    private final Provider letterboxConfigurationProvider;

    private LetterboxSurfaceBuilder_Factory(Provider provider) {
        this.letterboxConfigurationProvider = provider;
    }

    public static LetterboxSurfaceBuilder_Factory create(Provider provider) {
        return new LetterboxSurfaceBuilder_Factory(provider);
    }

    public static LetterboxSurfaceBuilder newInstance(LetterboxConfiguration letterboxConfiguration) {
        return new LetterboxSurfaceBuilder(letterboxConfiguration);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LetterboxSurfaceBuilder get() {
        return newInstance((LetterboxConfiguration) this.letterboxConfigurationProvider.get());
    }
}
