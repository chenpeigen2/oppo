package com.oplus.systemui.oplusstatusbar.display;

import android.content.DialogInterface;
import com.android.app.displaylib.ExternalDisplayConnectionType;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor;
import com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel;
import com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel$connectingExCallback$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusConnectingDisplayExImpl$createDesktopDialogBuilder$builder$1$2 implements DialogInterface.OnClickListener {
    public /* synthetic */ ConnectedDisplayInteractor.PendingDisplay $pendingDisplay;
    public /* synthetic */ int[] $radioIndex;
    public /* synthetic */ OplusConnectingDisplayExImpl this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ExternalDisplayConnectionType externalDisplayConnectionType = this.$radioIndex[0] == 0 ? ExternalDisplayConnectionType.MIRROR : ExternalDisplayConnectionType.DESKTOP;
        this.this$0.reportLinked(externalDisplayConnectionType == ExternalDisplayConnectionType.MIRROR ? "1" : "2");
        ConnectingDisplayViewModel.ConnectingDisplayExActionCallback connectingDisplayExActionCallback = this.this$0.connectingExCallback;
        if (connectingDisplayExActionCallback != null) {
            ((ConnectingDisplayViewModel$connectingExCallback$1) connectingDisplayExActionCallback).startConnect(this.$pendingDisplay, externalDisplayConnectionType);
        }
    }
}
