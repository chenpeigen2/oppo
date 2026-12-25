package com.oplus.systemui.plugins.qs.customize.component;

import com.oplus.systemui.plugins.qs.OplusQSRootView;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSEmptyListTipComponent_Factory implements Factory {
    public Provider editViewModelProvider;
    public InstanceFactory qsRootViewProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public QSEmptyListTipComponent get() {
        return new QSEmptyListTipComponent((TileEditViewModel) this.editViewModelProvider.get(), (OplusQSRootView) this.qsRootViewProvider.get());
    }
}
