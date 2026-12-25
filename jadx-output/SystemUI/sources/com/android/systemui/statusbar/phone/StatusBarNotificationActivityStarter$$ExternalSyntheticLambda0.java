package com.android.systemui.statusbar.phone;

import android.app.PendingIntent;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$$ExternalSyntheticLambda0 implements StatusBarNotificationActivityStarter.OnKeyguardDismissedAction {
    public /* synthetic */ StatusBarNotificationActivityStarter f$0;
    public /* synthetic */ NotificationEntry f$1;
    public /* synthetic */ ExpandableNotificationRow f$2;

    @Override // com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter.OnKeyguardDismissedAction
    public final boolean onDismiss(PendingIntent pendingIntent, boolean z, boolean z2, boolean z3) {
        StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = this.f$0;
        NotificationEntry notificationEntry = this.f$1;
        ExpandableNotificationRow expandableNotificationRow = this.f$2;
        ShadeController shadeController = statusBarNotificationActivityStarter.mShadeController;
        statusBarNotificationActivityStarter.mLogger.logHandleClickAfterKeyguardDismissed(notificationEntry);
        StatusBarNotificationActivityStarter$$ExternalSyntheticLambda7 statusBarNotificationActivityStarter$$ExternalSyntheticLambda7 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda7();
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda7.f$0 = statusBarNotificationActivityStarter;
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda7.f$1 = notificationEntry;
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda7.f$2 = expandableNotificationRow;
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda7.f$3 = pendingIntent;
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda7.f$4 = z;
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda7.f$5 = z2;
        VarHandle.storeStoreFence();
        if (z3) {
            shadeController.addPostCollapseAction(statusBarNotificationActivityStarter$$ExternalSyntheticLambda7);
            shadeController.collapseShade(true);
        } else {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) statusBarNotificationActivityStarter.mKeyguardStateController;
            if (keyguardStateControllerImpl.mShowing && keyguardStateControllerImpl.mOccluded) {
                statusBarNotificationActivityStarter.mStatusBarKeyguardViewManager.mAfterKeyguardGoneRunnables.add(statusBarNotificationActivityStarter$$ExternalSyntheticLambda7);
                shadeController.collapseShade();
            } else {
                statusBarNotificationActivityStarter$$ExternalSyntheticLambda7.run();
            }
        }
        return z2 || !statusBarNotificationActivityStarter.mPanelExpansionInteractor.isFullyCollapsed();
    }
}
