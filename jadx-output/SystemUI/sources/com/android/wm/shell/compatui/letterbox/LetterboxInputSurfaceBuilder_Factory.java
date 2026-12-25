package com.android.wm.shell.compatui.letterbox;

import com.android.wm.shell.common.suppliers.SurfaceBuilderSupplier;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LetterboxInputSurfaceBuilder_Factory implements Factory {
    private final Provider surfaceBuilderSupplierProvider;

    private LetterboxInputSurfaceBuilder_Factory(Provider provider) {
        this.surfaceBuilderSupplierProvider = provider;
    }

    public static LetterboxInputSurfaceBuilder_Factory create(Provider provider) {
        return new LetterboxInputSurfaceBuilder_Factory(provider);
    }

    public static LetterboxInputSurfaceBuilder newInstance(SurfaceBuilderSupplier surfaceBuilderSupplier) {
        return new LetterboxInputSurfaceBuilder(surfaceBuilderSupplier);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LetterboxInputSurfaceBuilder get() {
        return newInstance((SurfaceBuilderSupplier) this.surfaceBuilderSupplierProvider.get());
    }
}
