package com.oplus.systemui.plugins.qs.quickentrance.viewmodel;

import com.oplus.systemui.plugins.qs.quickentrance.domain.interactor.OplusSeparateSettingsEntranceInteractor;
import com.oplus.systemui.plugins.qs.quickentrance.repository.OplusQSQuickEntranceRepository;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSQuickEntranceViewModel_Factory implements Factory {
    public DoubleCheck interactorProvider;
    public Provider quickEntranceRepositoryProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OplusQSQuickEntranceViewModel get() {
        return new OplusQSQuickEntranceViewModel((OplusQSQuickEntranceRepository) this.quickEntranceRepositoryProvider.get(), (OplusSeparateSettingsEntranceInteractor) this.interactorProvider.get());
    }
}
