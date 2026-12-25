package com.android.systemui.globalactions;

import android.window.OnBackInvokedCallback;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import com.android.systemui.globalactions.shared.model.GlobalActionsEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda5 implements OnBackInvokedCallback {
    public /* synthetic */ GlobalActionsDialogLite.ActionsDialogLiteDelegate f$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        GlobalActionsDialogLite.ActionsDialogLiteDelegate actionsDialogLiteDelegate = this.f$0;
        actionsDialogLiteDelegate.mUiEventLogger.log(GlobalActionsEvent.GA_CLOSE_BACK);
        actionsDialogLiteDelegate.dismiss();
    }
}
