package com.android.systemui.globalactions;

import android.util.Log;
import android.view.View;
import com.android.systemui.globalactions.GlobalActionsDialogLite;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                GlobalActionsDialogLite.MyAdapter myAdapter = (GlobalActionsDialogLite.MyAdapter) this.f$0;
                GlobalActionsDialogLite.Action item = myAdapter.this$0.mAdapter.getItem(this.f$1);
                if (!(item instanceof GlobalActionsDialogLite.SilentModeTriStateAction)) {
                    GlobalActionsDialogLite.ActionsDialogLiteDelegate actionsDialogLiteDelegate = myAdapter.this$0.mDelegate;
                    if (actionsDialogLiteDelegate == null) {
                        Log.w("GlobalActionsDialogLite", "Action clicked while mDialog is null.");
                    } else if (!(item instanceof GlobalActionsDialogLite.PowerOptionsAction)) {
                        actionsDialogLiteDelegate.dismissWithoutAnimation();
                    }
                    item.onPress();
                    break;
                }
                break;
            default:
                GlobalActionsDialogLite.MyPowerOptionsAdapter myPowerOptionsAdapter = (GlobalActionsDialogLite.MyPowerOptionsAdapter) this.f$0;
                GlobalActionsDialogLite.Action action = myPowerOptionsAdapter.this$0.mPowerItems.get(this.f$1);
                if (!(action instanceof GlobalActionsDialogLite.SilentModeTriStateAction)) {
                    GlobalActionsDialogLite.ActionsDialogLiteDelegate actionsDialogLiteDelegate2 = myPowerOptionsAdapter.this$0.mDelegate;
                    if (actionsDialogLiteDelegate2 != null) {
                        actionsDialogLiteDelegate2.dismissWithoutAnimation();
                    } else {
                        Log.w("GlobalActionsDialogLite", "Action clicked while mDialog is null.");
                    }
                    action.onPress();
                    break;
                }
                break;
        }
    }
}
