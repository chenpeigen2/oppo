package com.oplus.systemui.plugins.qs.customize.viewmodel;

import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TileDataViewModelMapper_Factory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class InstanceHolder {
        public static final TileDataViewModelMapper_Factory INSTANCE = new TileDataViewModelMapper_Factory();
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TileDataViewModelMapper get() {
        return new TileDataViewModelMapper();
    }
}
