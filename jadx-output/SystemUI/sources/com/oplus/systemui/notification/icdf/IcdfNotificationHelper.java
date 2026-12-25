package com.oplus.systemui.notification.icdf;

import android.R;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import com.android.internal.widget.NotificationActionListLayout;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.StatusBarRemoteInputCallback;
import com.android.systemui.statusbar.policy.RemoteInputView;
import com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl;
import com.oplus.systemui.notification.icdf.helper.ICDFConnectionSwitchState;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfNotification;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class IcdfNotificationHelper {
    public static final Companion Companion = new Companion();
    public static final String TAG = "icdfSmartConnection";
    public HeadsUpManager headsUpManager;
    public IcdfBuilder icdfBuilder;
    public NotificationRemoteInputManager notificationRemoteInputManager;
    public Lazy stackScrollLayoutControllerLazy;
    public StatusBarRemoteInputCallback statusBarRemoteInputCallback;
    private final CopyOnWriteArraySet<IcdfNotificationManagerImpl.Invoker> addNotificationInvokers = new CopyOnWriteArraySet<>();
    private final HashSet<IcdfNotificationManagerImpl.Invoker> deleteNotificationInvokers = new HashSet<>();
    private final HashSet<IcdfNotificationManagerImpl.Invoker> updateRankingInvokers = new HashSet<>();
    private final HashSet<IcdfNotificationManagerImpl.Invoker> errorInvokers = new HashSet<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public final void alert(int i) {
        Iterator<IcdfNotificationManagerImpl.Invoker> it = this.errorInvokers.iterator();
        while (it.hasNext()) {
            it.next().error(i);
        }
    }

    public final boolean canSyncNotification() {
        ICDFConnectionSwitchState iCDFConnectionSwitchState = (ICDFConnectionSwitchState) DependencyEx.sDependency.getDependency(ICDFConnectionSwitchState.class);
        if (iCDFConnectionSwitchState.getConnectionPcSwitchOn() || iCDFConnectionSwitchState.getConnectionPadSwitchOn()) {
            return !this.addNotificationInvokers.isEmpty();
        }
        return false;
    }

    public final View getActionButton(NotificationContentView notificationContentView, int i) {
        NotificationActionListLayout notificationActionListLayoutFindViewById = notificationContentView.getExpandedChild().findViewById(R.id.auto_fit);
        if (notificationActionListLayoutFindViewById == null || i >= notificationActionListLayoutFindViewById.getChildCount()) {
            return null;
        }
        return notificationActionListLayoutFindViewById.getChildAt(i);
    }

    public final HeadsUpManager getHeadsUpManager() {
        HeadsUpManager headsUpManager = this.headsUpManager;
        if (headsUpManager != null) {
            return headsUpManager;
        }
        return null;
    }

    public final IcdfBuilder getIcdfBuilder() {
        IcdfBuilder icdfBuilder = this.icdfBuilder;
        if (icdfBuilder != null) {
            return icdfBuilder;
        }
        return null;
    }

    public final NotificationRemoteInputManager getNotificationRemoteInputManager() {
        NotificationRemoteInputManager notificationRemoteInputManager = this.notificationRemoteInputManager;
        if (notificationRemoteInputManager != null) {
            return notificationRemoteInputManager;
        }
        return null;
    }

    public final Lazy getStackScrollLayoutControllerLazy() {
        Lazy lazy = this.stackScrollLayoutControllerLazy;
        if (lazy != null) {
            return lazy;
        }
        return null;
    }

    public final StatusBarRemoteInputCallback getStatusBarRemoteInputCallback() {
        StatusBarRemoteInputCallback statusBarRemoteInputCallback = this.statusBarRemoteInputCallback;
        if (statusBarRemoteInputCallback != null) {
            return statusBarRemoteInputCallback;
        }
        return null;
    }

    public final boolean onActionClicked(NotificationEntry notificationEntry, int i) {
        View actionButton = getActionButton(notificationEntry.getRow().getPrivateLayout(), i);
        return actionButton != null && actionButton.performClick();
    }

    public final void onAddNotification(NotificationEntry notificationEntry, int i, boolean z, boolean z2, IcdfNotificationManagerImpl.Invoker invoker) {
        if (!((ICDFConnectionSwitchState) DependencyEx.sDependency.getDependency(ICDFConnectionSwitchState.class)).getConnectionPcSwitchOn() && !((ICDFConnectionSwitchState) DependencyEx.sDependency.getDependency(ICDFConnectionSwitchState.class)).getConnectionPadSwitchOn()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "icdfSmartConnection-->don't send notification to PC due to connection switch off.");
                return;
            }
            return;
        }
        if (invoker == null && this.addNotificationInvokers.isEmpty()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "icdfSmartConnection-->smart_connection_notification_sync is in off state");
                return;
            }
            return;
        }
        IcdfNotificationManagerOuterClass$IcdfNotification icdfNotificationManagerOuterClass$IcdfNotificationCreateIcdfNotification = getIcdfBuilder().createIcdfNotification(notificationEntry, i, z, z2);
        if (invoker != null) {
            invoker.addNotification(icdfNotificationManagerOuterClass$IcdfNotificationCreateIcdfNotification);
            return;
        }
        Iterator<IcdfNotificationManagerImpl.Invoker> it = this.addNotificationInvokers.iterator();
        while (it.hasNext()) {
            it.next().addNotification(icdfNotificationManagerOuterClass$IcdfNotificationCreateIcdfNotification);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "icdfSmartConnection-->send notification to PC.");
        }
    }

    public final void onConsumerDelete(NotificationEntry notificationEntry) {
        ((NotificationStackScrollLayoutController) getStackScrollLayoutControllerLazy().get()).getNotificationListContainer().getSwipeActionHelper().dismiss(notificationEntry.getRow(), 0.0f);
    }

    public final void onDeleteNotification(String str) {
        Iterator<IcdfNotificationManagerImpl.Invoker> it = this.deleteNotificationInvokers.iterator();
        while (it.hasNext()) {
            it.next().deleteNotification(str);
        }
    }

    public final void onHeadsUpUnpinned(String str) {
        getHeadsUpManager().removeNotification(str, true, "icdf onHeadsUpUnpinned");
    }

    public final void onNotificationClicked(NotificationEntry notificationEntry) {
        View.OnClickListener clickerListener;
        ExpandableNotificationRow row = notificationEntry.getRow();
        if (row == null || (clickerListener = row.getClickerListener()) == null) {
            return;
        }
        notificationEntry.getEx().setClickFromIcdf(true);
        clickerListener.onClick(row);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onReplyMessage(com.android.systemui.statusbar.notification.collection.NotificationEntry r11, java.lang.String r12, int r13) {
        /*
            r10 = this;
            android.service.notification.StatusBarNotification r13 = r11.getSbn()
            android.app.Notification r13 = r13.getNotification()
            android.app.Notification$Action[] r13 = r13.actions
            r0 = 0
            if (r13 == 0) goto L8e
            int r1 = r13.length
            r2 = r0
        Lf:
            if (r2 >= r1) goto L8e
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r3 = r11.getRow()
            com.android.systemui.statusbar.notification.row.NotificationContentView r3 = r3.getPrivateLayout()
            android.view.View r5 = r10.getActionButton(r3, r2)
            r3 = r13[r2]
            android.app.PendingIntent r8 = r3.actionIntent
            com.android.systemui.statusbar.phone.StatusBarRemoteInputCallback r3 = r10.getStatusBarRemoteInputCallback()
            int r3 = r3.mDisabled2
            r3 = r3 & 4
            if (r3 == 0) goto L2d
            if (r5 != 0) goto L2f
        L2d:
            r3 = r0
            goto L78
        L2f:
            r3 = 16909557(0x10204f5, float:2.3880785E-38)
            java.lang.Object r3 = r5.getTag(r3)
            boolean r4 = r3 instanceof java.lang.Object[]
            r6 = 0
            if (r4 == 0) goto L4f
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r4 = r3.length
            r7 = r0
        L3f:
            if (r7 >= r4) goto L4c
            r9 = r3[r7]
            boolean r9 = r9 instanceof android.app.RemoteInput
            if (r9 != 0) goto L49
            r3 = r6
            goto L4c
        L49:
            int r7 = r7 + 1
            goto L3f
        L4c:
            android.app.RemoteInput[] r3 = (android.app.RemoteInput[]) r3
            goto L50
        L4f:
            r3 = r6
        L50:
            if (r3 != 0) goto L53
            goto L2d
        L53:
            java.util.Iterator r4 = kotlin.jvm.internal.ArrayIteratorKt.iterator(r3)
        L57:
            r7 = r6
        L58:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L6b
            java.lang.Object r6 = r4.next()
            android.app.RemoteInput r6 = (android.app.RemoteInput) r6
            boolean r9 = r6.getAllowFreeFormInput()
            if (r9 == 0) goto L58
            goto L57
        L6b:
            if (r7 != 0) goto L6e
            goto L2d
        L6e:
            com.android.systemui.statusbar.NotificationRemoteInputManager r4 = r10.getNotificationRemoteInputManager()
            r9 = 0
            r6 = r3
            boolean r3 = r4.activateRemoteInput(r5, r6, r7, r8, r9)
        L78:
            if (r3 == 0) goto L8b
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r11 = r11.getRow()
            com.android.systemui.statusbar.notification.row.NotificationContentView r11 = r11.getPrivateLayout()
            com.android.systemui.statusbar.policy.RemoteInputView r11 = r11.getExpandedRemoteInput()
            r10.replyMessage(r11, r12)
            r10 = 1
            return r10
        L8b:
            int r2 = r2 + 1
            goto Lf
        L8e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.icdf.IcdfNotificationHelper.onReplyMessage(com.android.systemui.statusbar.notification.collection.NotificationEntry, java.lang.String, int):boolean");
    }

    public final void removeInvoker(int i, IcdfNotificationManagerImpl.Invoker invoker) {
        if (i == 0) {
            this.addNotificationInvokers.remove(invoker);
            return;
        }
        if (i == 1) {
            this.deleteNotificationInvokers.remove(invoker);
        } else if (i == 2) {
            this.updateRankingInvokers.remove(invoker);
        } else {
            if (i != 3) {
                return;
            }
            this.errorInvokers.remove(invoker);
        }
    }

    public final void replyMessage(RemoteInputView remoteInputView, String str) {
        ((EditText) remoteInputView.getChildAt(0)).setText(str);
        View viewFindViewById = remoteInputView.findViewById(com.android.systemui.R.id.remote_input_send);
        if (viewFindViewById != null) {
            viewFindViewById.performClick();
        }
    }

    public final void setHeadsUpManager(HeadsUpManager headsUpManager) {
        this.headsUpManager = headsUpManager;
    }

    public final void setIcdfBuilder(IcdfBuilder icdfBuilder) {
        this.icdfBuilder = icdfBuilder;
    }

    public final void setInvoker(int i, IcdfNotificationManagerImpl.Invoker invoker) {
        if (i == 0) {
            this.addNotificationInvokers.add(invoker);
            return;
        }
        if (i == 1) {
            this.deleteNotificationInvokers.add(invoker);
        } else if (i == 2) {
            this.updateRankingInvokers.add(invoker);
        } else {
            if (i != 3) {
                return;
            }
            this.errorInvokers.add(invoker);
        }
    }

    public final void setNotificationRemoteInputManager(NotificationRemoteInputManager notificationRemoteInputManager) {
        this.notificationRemoteInputManager = notificationRemoteInputManager;
    }

    public final void setStackScrollLayoutControllerLazy(Lazy lazy) {
        this.stackScrollLayoutControllerLazy = lazy;
    }

    public final void setStatusBarRemoteInputCallback(StatusBarRemoteInputCallback statusBarRemoteInputCallback) {
        this.statusBarRemoteInputCallback = statusBarRemoteInputCallback;
    }

    public final void updateRanking(Map<String, Integer> map) {
        Iterator<IcdfNotificationManagerImpl.Invoker> it = this.updateRankingInvokers.iterator();
        while (it.hasNext()) {
            it.next().updateRanking(map);
        }
    }
}
