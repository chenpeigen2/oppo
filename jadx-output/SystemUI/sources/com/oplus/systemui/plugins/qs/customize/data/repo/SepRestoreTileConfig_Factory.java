package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.oplus.systemui.plugins.qs.ContextInstance;
import com.oplus.systemui.plugins.qs.customize.SeparateQsTileListLogBuffer;
import com.oplus.systemui.plugins.qs.customize.SeparateQsTileListLogBuffer_Factory;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepRestoreTileConfig_Factory implements Factory {
    public Provider contextInstanceProvider;
    public SeparateQsTileListLogBuffer_Factory separateQsTileLoggerProvider;
    public Provider staticTileConfigRepositoryProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SepRestoreTileConfig get() {
        return new SepRestoreTileConfig((ContextInstance) this.contextInstanceProvider.get(), (SepStaticTileConfigRepository) this.staticTileConfigRepositoryProvider.get(), (SeparateQsTileListLogBuffer) this.separateQsTileLoggerProvider.get());
    }
}
