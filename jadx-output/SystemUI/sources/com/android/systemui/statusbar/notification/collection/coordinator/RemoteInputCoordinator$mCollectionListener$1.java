package com.android.systemui.statusbar.notification.collection.coordinator;

import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Log;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.RemoteInputNotificationRebuilder;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.InternalNotifUpdater;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.notifcollection.UpdateSource;
import com.oplus.transition.OplusAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RemoteInputCoordinator$mCollectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ RemoteInputCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        NotificationRemoteInputManager notificationRemoteInputManager;
        RemoteInputController remoteInputController;
        RemoteInputCoordinator remoteInputCoordinator = this.this$0;
        if (RemoteInputCoordinatorKt.getDEBUG()) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("mCollectionListener.onEntryRemoved(entry=", notificationEntry.getKey(), ")", "RemoteInputCoordinator");
        }
        SmartReplyController smartReplyController = remoteInputCoordinator.mSmartReplyController;
        if (notificationEntry != null) {
            ((ArraySet) smartReplyController.mSendingKeys).remove(notificationEntry.getSbn().getKey());
        } else {
            smartReplyController.getClass();
        }
        if ((i == 1 || i == 2) && (remoteInputController = (notificationRemoteInputManager = remoteInputCoordinator.mNotificationRemoteInputManager).mRemoteInputController) != null && remoteInputController.pruneWeakThenRemoveAndContains(notificationEntry, (NotificationEntry) null, (Object) null)) {
            notificationEntry.mRemoteEditImeVisible = false;
            notificationRemoteInputManager.mRemoteInputController.removeRemoteInput(notificationEntry, (Object) null, "RemoteInputManager#cleanUpRemoteInputForUserRemoval");
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryUpdated(NotificationEntry notificationEntry, UpdateSource updateSource) {
        boolean zContains;
        RemoteInputCoordinator remoteInputCoordinator = this.this$0;
        if (RemoteInputCoordinatorKt.getDEBUG()) {
            Log.d("RemoteInputCoordinator", "mCollectionListener.onEntryUpdated(entry=" + notificationEntry.getKey() + ", source=" + updateSource + ")");
        }
        if (updateSource != UpdateSource.SystemUi) {
            if ((notificationEntry.getSbn().getNotification().flags & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) <= 0) {
                notificationEntry.remoteInputs = null;
                return;
            }
            NotificationRemoteInputManager notificationRemoteInputManager = remoteInputCoordinator.mNotificationRemoteInputManager;
            if (NotificationRemoteInputManager.FORCE_REMOTE_INPUT_HISTORY) {
                zContains = ((ArraySet) notificationRemoteInputManager.mSmartReplyController.mSendingKeys).contains(notificationEntry.getKey());
            } else {
                notificationRemoteInputManager.getClass();
                zContains = false;
            }
            if (zContains) {
                StatusBarNotification statusBarNotificationRebuildWithRemoteInputInserted = remoteInputCoordinator.mRebuilder.rebuildWithRemoteInputInserted(notificationEntry, null, false, null, null);
                ((ArraySet) remoteInputCoordinator.mSmartReplyController.mSendingKeys).remove(notificationEntry.getSbn().getKey());
                InternalNotifUpdater internalNotifUpdater = remoteInputCoordinator.mNotifUpdater;
                ((NotifCollection$$ExternalSyntheticLambda0) (internalNotifUpdater != null ? internalNotifUpdater : null)).onInternalNotificationUpdate("Extending lifetime of notification with smart reply", statusBarNotificationRebuildWithRemoteInputInserted);
                return;
            }
            RemoteInputNotificationRebuilder remoteInputNotificationRebuilder = remoteInputCoordinator.mRebuilder;
            remoteInputNotificationRebuilder.getClass();
            CharSequence charSequence = notificationEntry.remoteInputText;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notificationEntry.remoteInputTextWhenReset;
            }
            StatusBarNotification statusBarNotificationRebuildWithRemoteInputInserted2 = remoteInputNotificationRebuilder.rebuildWithRemoteInputInserted(notificationEntry, charSequence, false, notificationEntry.remoteInputMimeType, notificationEntry.remoteInputUri);
            notificationEntry.remoteInputTextWhenReset = null;
            InternalNotifUpdater internalNotifUpdater2 = remoteInputCoordinator.mNotifUpdater;
            ((NotifCollection$$ExternalSyntheticLambda0) (internalNotifUpdater2 != null ? internalNotifUpdater2 : null)).onInternalNotificationUpdate("Extending lifetime of notification with remote input", statusBarNotificationRebuildWithRemoteInputInserted2);
        }
    }
}
