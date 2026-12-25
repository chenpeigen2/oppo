package com.android.systemui.globalactions;

import android.util.Log;
import android.view.View;
import com.android.systemui.globalactions.GlobalActionsDialogLite;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda2 implements View.OnLongClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                GlobalActionsDialogLite.MyAdapter myAdapter = (GlobalActionsDialogLite.MyAdapter) this.f$0;
                GlobalActionsDialogLite.Action item = myAdapter.this$0.mAdapter.getItem(this.f$1);
                if (!(item instanceof GlobalActionsDialogLite.LongPressAction)) {
                    return false;
                }
                GlobalActionsDialogLite.ActionsDialogLiteDelegate actionsDialogLiteDelegate = myAdapter.this$0.mDelegate;
                if (actionsDialogLiteDelegate != null) {
                    actionsDialogLiteDelegate.dismissWithoutAnimation();
                } else {
                    Log.w("GlobalActionsDialogLite", "Action long-clicked while mDialog is null.");
                }
                return ((GlobalActionsDialogLite.LongPressAction) item).onLongPress();
            default:
                GlobalActionsDialogLite.MyPowerOptionsAdapter myPowerOptionsAdapter = (GlobalActionsDialogLite.MyPowerOptionsAdapter) this.f$0;
                GlobalActionsDialogLite.Action action = myPowerOptionsAdapter.this$0.mPowerItems.get(this.f$1);
                if (!(action instanceof GlobalActionsDialogLite.LongPressAction)) {
                    return false;
                }
                GlobalActionsDialogLite.ActionsDialogLiteDelegate actionsDialogLiteDelegate2 = myPowerOptionsAdapter.this$0.mDelegate;
                if (actionsDialogLiteDelegate2 != null) {
                    actionsDialogLiteDelegate2.dismissWithoutAnimation();
                } else {
                    Log.w("GlobalActionsDialogLite", "Action long-clicked while mDialog is null.");
                }
                return ((GlobalActionsDialogLite.LongPressAction) action).onLongPress();
        }
    }
}
