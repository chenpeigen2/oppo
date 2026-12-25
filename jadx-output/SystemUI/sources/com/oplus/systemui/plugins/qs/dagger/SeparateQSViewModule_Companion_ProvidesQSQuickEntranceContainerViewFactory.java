package com.oplus.systemui.plugins.qs.dagger;

import com.oplus.systemui.plugins.qs.OplusQSRootView;
import com.oplus.systemui.plugins.qs.quickentrance.ui.view.OplusQSQuickEntranceContainerView;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SeparateQSViewModule_Companion_ProvidesQSQuickEntranceContainerViewFactory implements Factory {
    public InstanceFactory viewProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OplusQSQuickEntranceContainerView get() {
        OplusQSQuickEntranceContainerView oplusQSQuickEntranceContainerViewProvidesQSQuickEntranceContainerView = SeparateQSViewModule.Companion.providesQSQuickEntranceContainerView((OplusQSRootView) this.viewProvider.get());
        oplusQSQuickEntranceContainerViewProvidesQSQuickEntranceContainerView.getClass();
        return oplusQSQuickEntranceContainerViewProvidesQSQuickEntranceContainerView;
    }
}
