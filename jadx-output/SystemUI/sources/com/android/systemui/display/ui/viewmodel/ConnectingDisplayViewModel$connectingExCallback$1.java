package com.android.systemui.display.ui.viewmodel;

import com.android.app.displaylib.ExternalDisplayConnectionType;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor;
import com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ConnectingDisplayViewModel$connectingExCallback$1 implements ConnectingDisplayViewModel.ConnectingDisplayExActionCallback {
    public /* synthetic */ ConnectingDisplayViewModel this$0;

    @Override // com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel.ConnectingDisplayExActionCallback
    public final void startConnect(ConnectedDisplayInteractor.PendingDisplay pendingDisplay, ExternalDisplayConnectionType externalDisplayConnectionType) {
        ConnectingDisplayViewModel connectingDisplayViewModel = this.this$0;
        if (pendingDisplay != null) {
            ExternalDisplayConnectionType externalDisplayConnectionType2 = ExternalDisplayConnectionType.MIRROR;
            if (externalDisplayConnectionType == externalDisplayConnectionType2) {
                ConnectingDisplayViewModel.access$enableFor(connectingDisplayViewModel, pendingDisplay, externalDisplayConnectionType2, false);
                return;
            }
            ExternalDisplayConnectionType externalDisplayConnectionType3 = ExternalDisplayConnectionType.DESKTOP;
            if (externalDisplayConnectionType == externalDisplayConnectionType3) {
                ConnectingDisplayViewModel.access$enableFor(connectingDisplayViewModel, pendingDisplay, externalDisplayConnectionType3, false);
                connectingDisplayViewModel.handleA11y(true);
            }
        }
    }
}
