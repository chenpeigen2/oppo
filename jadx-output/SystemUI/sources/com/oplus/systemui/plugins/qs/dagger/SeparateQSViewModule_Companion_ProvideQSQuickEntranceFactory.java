package com.oplus.systemui.plugins.qs.dagger;

import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.android.systemui.plugins.qs.QSQuickEntrance;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SeparateQSViewModule_Companion_ProvideQSQuickEntranceFactory implements Factory {
    public InstanceFactory stubProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public QSQuickEntrance get() {
        QSQuickEntrance qSQuickEntranceProvideQSQuickEntrance = SeparateQSViewModule.Companion.provideQSQuickEntrance((OplusSeparateQSPlugin.IStub) this.stubProvider.get());
        qSQuickEntranceProvideQSQuickEntrance.getClass();
        return qSQuickEntranceProvideQSQuickEntrance;
    }
}
