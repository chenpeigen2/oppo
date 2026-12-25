package com.oplus.systemui.plugins.qs.animator;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.oplus.systemui.plugins.qs.OplusQSRootView;
import com.oplus.systemui.plugins.qs.dagger.SeparateQSViewModule_Companion_ProvidesQSQuickEntranceContainerViewFactory;
import com.oplus.systemui.plugins.qs.dagger.SeparateQSViewModule_Companion_ProvidesSeparaQsFakeViewFactory;
import com.oplus.systemui.plugins.qs.dagger.SeparateQSViewModule_Companion_ProvidesStatusBarContainerFactory;
import com.oplus.systemui.plugins.qs.quickentrance.ui.view.OplusQSQuickEntranceContainerView;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSPanelAnimatorManager_Factory implements Factory {
    public SeparateQSViewModule_Companion_ProvidesQSQuickEntranceContainerViewFactory oplusQSQuickEntranceContainerViewProvider;
    public InstanceFactory qsRootViewProvider;
    public SeparateQSViewModule_Companion_ProvidesSeparaQsFakeViewFactory separateQsFakeLayoutProvider;
    public SeparateQSViewModule_Companion_ProvidesStatusBarContainerFactory statusBarContainerProvider;
    public InstanceFactory stubProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public QSPanelAnimatorManager get() {
        return new QSPanelAnimatorManager((OplusQSRootView) this.qsRootViewProvider.get(), (OplusQSQuickEntranceContainerView) this.oplusQSQuickEntranceContainerViewProvider.get(), (OplusSeparateQSPlugin.IStub) this.stubProvider.get(), (ViewGroup) this.statusBarContainerProvider.get(), (FrameLayout) this.separateQsFakeLayoutProvider.get());
    }
}
