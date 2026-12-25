package com.android.wm.shell.compatui.letterbox.roundedcorners;

import android.content.Context;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.suppliers.SurfaceBuilderSupplier;
import com.android.wm.shell.compatui.letterbox.LetterboxConfiguration;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RoundedCornersSurfaceBuilder_Factory implements Factory {
    private final Provider ctxProvider;
    private final Provider letterboxConfigurationProvider;
    private final Provider roundedCornersFactoryProvider;
    private final Provider surfaceBuilderSupplierProvider;
    private final Provider syncQueueProvider;

    private RoundedCornersSurfaceBuilder_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.ctxProvider = provider;
        this.syncQueueProvider = provider2;
        this.surfaceBuilderSupplierProvider = provider3;
        this.roundedCornersFactoryProvider = provider4;
        this.letterboxConfigurationProvider = provider5;
    }

    public static RoundedCornersSurfaceBuilder_Factory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new RoundedCornersSurfaceBuilder_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static RoundedCornersSurfaceBuilder newInstance(Context context, SyncTransactionQueue syncTransactionQueue, SurfaceBuilderSupplier surfaceBuilderSupplier, LetterboxRoundedCornersDrawableFactory letterboxRoundedCornersDrawableFactory, LetterboxConfiguration letterboxConfiguration) {
        return new RoundedCornersSurfaceBuilder(context, syncTransactionQueue, surfaceBuilderSupplier, letterboxRoundedCornersDrawableFactory, letterboxConfiguration);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public RoundedCornersSurfaceBuilder get() {
        return newInstance((Context) this.ctxProvider.get(), (SyncTransactionQueue) this.syncQueueProvider.get(), (SurfaceBuilderSupplier) this.surfaceBuilderSupplierProvider.get(), (LetterboxRoundedCornersDrawableFactory) this.roundedCornersFactoryProvider.get(), (LetterboxConfiguration) this.letterboxConfigurationProvider.get());
    }
}
