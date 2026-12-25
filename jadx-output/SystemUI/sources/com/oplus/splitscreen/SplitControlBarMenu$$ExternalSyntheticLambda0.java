package com.oplus.splitscreen;

import android.widget.PopupWindow;
import com.oplus.splitscreen.observer.CloseSystemDialogObserver;
import com.oplus.splitscreen.observer.DisplayConfigurationObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SplitControlBarMenu$$ExternalSyntheticLambda0 implements PopupWindow.OnDismissListener {
    public /* synthetic */ SplitControlBarMenu f$0;

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        SplitControlBarMenu splitControlBarMenu = this.f$0;
        splitControlBarMenu.getClass();
        DisplayConfigurationObserver.getInstance().removeListener(splitControlBarMenu);
        CloseSystemDialogObserver.getInstance().removeListener(splitControlBarMenu);
    }
}
