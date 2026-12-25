package com.android.systemui.statusbar.phone;

import android.view.View;
import android.view.ViewParent;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StatusBarRemoteInputCallback$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StatusBarRemoteInputCallback$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((View) obj).callOnClick();
                break;
            default:
                StatusBarRemoteInputCallback statusBarRemoteInputCallback = (StatusBarRemoteInputCallback) obj;
                View view = statusBarRemoteInputCallback.mPendingWorkRemoteInputView;
                if (view != null) {
                    ViewParent parent = view.getParent();
                    while (!(parent instanceof ExpandableNotificationRow)) {
                        if (parent == null) {
                            break;
                        } else {
                            parent = parent.getParent();
                        }
                    }
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) parent;
                    ViewParent parent2 = expandableNotificationRow.getParent();
                    if (parent2 instanceof NotificationStackScrollLayout) {
                        expandableNotificationRow.setUserExpanded(true, true);
                        expandableNotificationRow.notifyHeightChanged("ENR.makeActionsVisible", false);
                        StatusBarRemoteInputCallback$$ExternalSyntheticLambda4 statusBarRemoteInputCallback$$ExternalSyntheticLambda4 = new StatusBarRemoteInputCallback$$ExternalSyntheticLambda4();
                        statusBarRemoteInputCallback$$ExternalSyntheticLambda4.f$0 = statusBarRemoteInputCallback;
                        statusBarRemoteInputCallback$$ExternalSyntheticLambda4.f$1 = (NotificationStackScrollLayout) parent2;
                        statusBarRemoteInputCallback$$ExternalSyntheticLambda4.f$2 = expandableNotificationRow;
                        VarHandle.storeStoreFence();
                        expandableNotificationRow.post(statusBarRemoteInputCallback$$ExternalSyntheticLambda4);
                        break;
                    }
                }
                break;
        }
    }
}
