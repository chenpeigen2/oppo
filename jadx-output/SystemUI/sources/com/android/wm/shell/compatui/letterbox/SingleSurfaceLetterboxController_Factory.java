package com.android.wm.shell.compatui.letterbox;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SingleSurfaceLetterboxController_Factory implements Factory {
    private final Provider letterboxBuilderProvider;

    private SingleSurfaceLetterboxController_Factory(Provider provider) {
        this.letterboxBuilderProvider = provider;
    }

    public static SingleSurfaceLetterboxController_Factory create(Provider provider) {
        return new SingleSurfaceLetterboxController_Factory(provider);
    }

    public static SingleSurfaceLetterboxController newInstance(LetterboxSurfaceBuilder letterboxSurfaceBuilder) {
        return new SingleSurfaceLetterboxController(letterboxSurfaceBuilder);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SingleSurfaceLetterboxController get() {
        return newInstance((LetterboxSurfaceBuilder) this.letterboxBuilderProvider.get());
    }
}
