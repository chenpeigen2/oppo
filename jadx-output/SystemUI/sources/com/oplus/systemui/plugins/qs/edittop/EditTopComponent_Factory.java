package com.oplus.systemui.plugins.qs.edittop;

import com.android.systemui.plugins.qs.QSQuickEntrance;
import com.oplus.systemui.plugins.qs.CellAreaProvider;
import com.oplus.systemui.plugins.qs.OplusQSRootView;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EditTopComponent_Factory implements Factory {
    public Provider cellAreaProvider;
    public Provider qsQSQuickEntranceProvider;
    public InstanceFactory qsRootViewProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public EditTopComponent get() {
        return new EditTopComponent((OplusQSRootView) this.qsRootViewProvider.get(), (CellAreaProvider) this.cellAreaProvider.get(), (QSQuickEntrance) this.qsQSQuickEntranceProvider.get());
    }
}
