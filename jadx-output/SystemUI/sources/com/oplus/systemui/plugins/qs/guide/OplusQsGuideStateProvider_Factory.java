package com.oplus.systemui.plugins.qs.guide;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsGuideStateProvider_Factory implements Factory {
    public InstanceFactory contextProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OplusQsGuideStateProvider get() {
        return new OplusQsGuideStateProvider((Context) this.contextProvider.get());
    }
}
