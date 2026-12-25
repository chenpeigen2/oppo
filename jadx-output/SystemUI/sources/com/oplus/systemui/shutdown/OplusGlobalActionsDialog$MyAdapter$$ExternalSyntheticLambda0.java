package com.oplus.systemui.shutdown;

import android.util.Log;
import android.view.View;
import com.oplus.systemui.shutdown.OplusGlobalActionsDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusGlobalActionsDialog$MyAdapter$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                OplusGlobalActionsDialog.MyAdapter myAdapter = (OplusGlobalActionsDialog.MyAdapter) this.f$0;
                OplusGlobalActionsDialog.Action item = myAdapter.this$0.mAdapter.getItem(this.f$1);
                if (!(item instanceof OplusGlobalActionsDialog.SilentModeTriStateAction)) {
                    OplusGlobalActionsDialog.ActionsDialog actionsDialog = myAdapter.this$0.mDialog;
                    if (actionsDialog == null) {
                        Log.w("GlobalActionsDialog", "Action clicked while mDialog is null.");
                    } else if (!(item instanceof OplusGlobalActionsDialog.PowerOptionsAction)) {
                        actionsDialog.dismiss();
                    }
                    item.onPress();
                    break;
                }
                break;
            default:
                OplusGlobalActionsDialog.MyPowerOptionsAdapter myPowerOptionsAdapter = (OplusGlobalActionsDialog.MyPowerOptionsAdapter) this.f$0;
                OplusGlobalActionsDialog.Action action = myPowerOptionsAdapter.this$0.mPowerItems.get(this.f$1);
                if (!(action instanceof OplusGlobalActionsDialog.SilentModeTriStateAction)) {
                    OplusGlobalActionsDialog.ActionsDialog actionsDialog2 = myPowerOptionsAdapter.this$0.mDialog;
                    if (actionsDialog2 != null) {
                        actionsDialog2.dismiss();
                    } else {
                        Log.w("GlobalActionsDialog", "Action clicked while mDialog is null.");
                    }
                    action.onPress();
                    break;
                }
                break;
        }
    }
}
