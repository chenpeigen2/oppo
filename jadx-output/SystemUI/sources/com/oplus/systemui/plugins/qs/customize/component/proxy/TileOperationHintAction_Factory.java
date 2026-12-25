package com.oplus.systemui.plugins.qs.customize.component.proxy;

import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.oplus.systemui.plugins.qs.OplusQSRootView;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TileOperationHintAction_Factory implements Factory {
    public DoubleCheck editViewModelProvider;
    public InstanceFactory qsRootViewProvider;
    public InstanceFactory separateQsPluginStubProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TileOperationHintAction get() {
        return new TileOperationHintAction((OplusQSRootView) this.qsRootViewProvider.get(), (TileEditViewModel) this.editViewModelProvider.get(), (OplusSeparateQSPlugin.IStub) this.separateQsPluginStubProvider.get());
    }
}
