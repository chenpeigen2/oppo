package com.android.systemui.globalactions;

import android.content.ComponentName;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlobalActionsDialogLite$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ GlobalActionsDialogLite f$0;
    public /* synthetic */ ComponentName f$1;

    @Override // java.lang.Runnable
    public final void run() {
        SystemUIDialog systemUIDialog;
        GlobalActionsDialogLite globalActionsDialogLite = this.f$0;
        ComponentName componentName = this.f$1;
        if (Objects.equals(globalActionsDialogLite.mFirstFeedbackReceiver, componentName)) {
            return;
        }
        globalActionsDialogLite.mFirstFeedbackReceiver = componentName;
        GlobalActionsDialogLite.ActionsDialogLiteDelegate actionsDialogLiteDelegate = globalActionsDialogLite.mDelegate;
        if (actionsDialogLiteDelegate == null || (systemUIDialog = actionsDialogLiteDelegate.mCurrentDialog) == null || !systemUIDialog.isShowing()) {
            return;
        }
        globalActionsDialogLite.mDelegate.refreshDialog();
    }
}
