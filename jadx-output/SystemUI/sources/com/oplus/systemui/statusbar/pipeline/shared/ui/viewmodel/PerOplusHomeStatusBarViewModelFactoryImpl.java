package com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl;
import com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PerOplusHomeStatusBarViewModelFactoryImpl implements HomeStatusBarViewModel.HomeStatusBarViewModelFactory {
    private final HomeStatusBarViewModelImpl.HomeStatusBarViewModelFactoryImpl homeStatusBarViewModelFactory;
    private final OplusHomeStatusBarViewModel.OplusHomeStatusBarViewModelFactory oplusHomeStatusBarViewModelFactory;

    public PerOplusHomeStatusBarViewModelFactoryImpl(HomeStatusBarViewModelImpl.HomeStatusBarViewModelFactoryImpl homeStatusBarViewModelFactoryImpl, OplusHomeStatusBarViewModel.OplusHomeStatusBarViewModelFactory oplusHomeStatusBarViewModelFactory) {
        this.homeStatusBarViewModelFactory = homeStatusBarViewModelFactoryImpl;
        this.oplusHomeStatusBarViewModelFactory = oplusHomeStatusBarViewModelFactory;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel.HomeStatusBarViewModelFactory
    public HomeStatusBarViewModel create() {
        return this.oplusHomeStatusBarViewModelFactory.create(this.homeStatusBarViewModelFactory.create());
    }
}
