package com.oplus.systemui.plugins.qs.customize;

import com.android.systemui.log.LogBuffer;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeparateQsTileListLogBuffer_Factory implements Factory {
    public DoubleCheck loggerProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SeparateQsTileListLogBuffer get() {
        return new SeparateQsTileListLogBuffer((LogBuffer) this.loggerProvider.get());
    }
}
