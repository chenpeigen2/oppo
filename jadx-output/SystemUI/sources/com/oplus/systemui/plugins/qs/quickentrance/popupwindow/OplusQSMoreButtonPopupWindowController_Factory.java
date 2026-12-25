package com.oplus.systemui.plugins.qs.quickentrance.popupwindow;

import android.content.Context;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.android.systemui.plugins.qs.QSQuickEntrance;
import com.oplus.systemui.plugins.qs.OplusQSRootView;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel;
import com.oplus.systemui.plugins.qs.quickentrance.dialog.OplusQSFgsDialogController;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSMoreButtonPopupWindowController_Factory implements Factory {
    public DoubleCheck bgDispatcherProvider;
    public Provider contextProvider;
    public Provider editViewModelProvider;
    public DoubleCheck fgsDialogControllerProvider;
    public DoubleCheck mainScopeProvider;
    public Provider qsQSQuickEntranceProvider;
    public InstanceFactory rootViewProvider;
    public InstanceFactory stubProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OplusQSMoreButtonPopupWindowController get() {
        return new OplusQSMoreButtonPopupWindowController((Context) this.contextProvider.get(), (OplusQSFgsDialogController) this.fgsDialogControllerProvider.get(), (QSQuickEntrance) this.qsQSQuickEntranceProvider.get(), (OplusSeparateQSPlugin.IStub) this.stubProvider.get(), (TileEditViewModel) this.editViewModelProvider.get(), (OplusQSRootView) this.rootViewProvider.get(), (CoroutineScope) this.mainScopeProvider.get(), (CoroutineDispatcher) this.bgDispatcherProvider.get());
    }
}
