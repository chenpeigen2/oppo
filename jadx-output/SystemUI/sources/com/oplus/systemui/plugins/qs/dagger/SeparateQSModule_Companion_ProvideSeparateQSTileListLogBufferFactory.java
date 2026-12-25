package com.oplus.systemui.plugins.qs.dagger;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SeparateQSModule_Companion_ProvideSeparateQSTileListLogBufferFactory implements Factory {
    public Provider stubProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LogBuffer get() {
        LogBuffer logBufferProvideSeparateQSTileListLogBuffer = SeparateQSModule.Companion.provideSeparateQSTileListLogBuffer((OplusSeparateQSPlugin.IStub) this.stubProvider.get());
        logBufferProvideSeparateQSTileListLogBuffer.getClass();
        return logBufferProvideSeparateQSTileListLogBuffer;
    }
}
