package com.android.systemui.statusbar.notification.shelf.ui.viewbinder;

import android.view.View;
import com.android.systemui.statusbar.notification.shelf.ui.viewmodel.NotificationShelfViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class NotificationShelfViewBinder$registerViewListenersWhileAttached$2 implements View.OnClickListener {
    public /* synthetic */ NotificationShelfViewModel $viewModel;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.$viewModel.onShelfClicked();
    }
}
