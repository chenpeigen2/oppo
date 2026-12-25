package com.android.wm.shell.compatui.letterbox;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MultiSurfaceLetterboxController_Factory implements Factory {
    private final Provider letterboxBuilderProvider;

    private MultiSurfaceLetterboxController_Factory(Provider provider) {
        this.letterboxBuilderProvider = provider;
    }

    public static MultiSurfaceLetterboxController_Factory create(Provider provider) {
        return new MultiSurfaceLetterboxController_Factory(provider);
    }

    public static MultiSurfaceLetterboxController newInstance(LetterboxSurfaceBuilder letterboxSurfaceBuilder) {
        return new MultiSurfaceLetterboxController(letterboxSurfaceBuilder);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public MultiSurfaceLetterboxController get() {
        return newInstance((LetterboxSurfaceBuilder) this.letterboxBuilderProvider.get());
    }
}
