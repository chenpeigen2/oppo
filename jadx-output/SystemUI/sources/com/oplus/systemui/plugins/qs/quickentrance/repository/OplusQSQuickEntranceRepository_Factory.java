package com.oplus.systemui.plugins.qs.quickentrance.repository;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSQuickEntranceRepository_Factory implements Factory {
    public Provider contextProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OplusQSQuickEntranceRepository get() {
        return new OplusQSQuickEntranceRepository((Context) this.contextProvider.get());
    }
}
