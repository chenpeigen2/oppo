package com.android.systemui.globalactions;

import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import com.android.systemui.globalactions.GlobalActionsDialogLite;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda9 implements AdapterView.OnItemLongClickListener {
    public /* synthetic */ GlobalActionsDialogLite.ActionsDialogLiteDelegate f$0;

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public final boolean onItemLongClick(AdapterView adapterView, View view, int i, long j) {
        GlobalActionsDialogLite.MyOverflowAdapter myOverflowAdapter = this.f$0.mOverflowAdapter;
        GlobalActionsDialogLite.Action action = GlobalActionsDialogLite.this.mOverflowItems.get(i);
        if (!(action instanceof GlobalActionsDialogLite.LongPressAction)) {
            return false;
        }
        GlobalActionsDialogLite.ActionsDialogLiteDelegate actionsDialogLiteDelegate = GlobalActionsDialogLite.this.mDelegate;
        if (actionsDialogLiteDelegate != null) {
            actionsDialogLiteDelegate.dismissWithoutAnimation();
        } else {
            Log.w("GlobalActionsDialogLite", "Action long-clicked while mDialog is null.");
        }
        return ((GlobalActionsDialogLite.LongPressAction) action).onLongPress();
    }
}
