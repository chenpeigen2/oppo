package com.android.systemui.globalactions;

import android.util.Log;
import android.view.View;
import com.android.systemui.globalactions.GlobalActionsDialogLite;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlobalActionsDialogLite$SinglePressAction$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ GlobalActionsDialogLite.SinglePressAction f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        GlobalActionsDialogLite.SinglePressAction singlePressAction = this.f$0;
        GlobalActionsDialogLite.ActionsDialogLiteDelegate actionsDialogLiteDelegate = GlobalActionsDialogLite.this.mDelegate;
        if (actionsDialogLiteDelegate == null) {
            Log.w("GlobalActionsDialogLite", "Action icon clicked while mDialog is null.");
        } else if (!(singlePressAction instanceof GlobalActionsDialogLite.PowerOptionsAction)) {
            actionsDialogLiteDelegate.dismissWithoutAnimation();
        }
        singlePressAction.onPress();
    }
}
