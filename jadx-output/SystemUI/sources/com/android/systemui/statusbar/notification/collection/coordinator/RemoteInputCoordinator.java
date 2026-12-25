package com.android.systemui.statusbar.notification.collection.coordinator;

import android.os.Bundle;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.RemoteInputNotificationRebuilder;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.InternalNotifUpdater;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.notifcollection.SelfTrackingLifetimeExtender;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RemoteInputCoordinator implements Coordinator, NotificationRemoteInputManager.RemoteInputListener, Dumpable {
    private final NotifCollectionListener mCollectionListener;
    private final Handler mMainHandler;
    public InternalNotifUpdater mNotifUpdater;
    private final NotificationRemoteInputManager mNotificationRemoteInputManager;
    private final RemoteInputNotificationRebuilder mRebuilder;
    private final SmartReplyController mSmartReplyController;
    private final String DISABLE_EXTENDER = "disable_remote_input_extender";
    private final RemoteInputActiveExtender mRemoteInputActiveExtender = new RemoteInputActiveExtender();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RemoteInputActiveExtender extends SelfTrackingLifetimeExtender {
        public RemoteInputActiveExtender() {
            super("RemoteInputCoordinator", "RemoteInputActive", RemoteInputCoordinatorKt.getDEBUG(), RemoteInputCoordinator.this.mMainHandler);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.SelfTrackingLifetimeExtender
        public boolean queryShouldExtendLifetime(NotificationEntry notificationEntry) {
            RemoteInputController remoteInputController;
            Bundle bundle = notificationEntry.getSbn().getNotification().extras;
            RemoteInputCoordinator remoteInputCoordinator = RemoteInputCoordinator.this;
            return (bundle.getBoolean(remoteInputCoordinator.DISABLE_EXTENDER) || (remoteInputController = remoteInputCoordinator.mNotificationRemoteInputManager.mRemoteInputController) == null || !remoteInputController.pruneWeakThenRemoveAndContains(notificationEntry, (NotificationEntry) null, (Object) null)) ? false : true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RemoteInputCoordinator$setRemoteInputController$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final /* synthetic */ class AnonymousClass1 implements SmartReplyController.Callback {
        public /* synthetic */ RemoteInputCoordinator $tmp0;
    }

    public RemoteInputCoordinator(DumpManager dumpManager, RemoteInputNotificationRebuilder remoteInputNotificationRebuilder, NotificationRemoteInputManager notificationRemoteInputManager, Handler handler, SmartReplyController smartReplyController) {
        this.mRebuilder = remoteInputNotificationRebuilder;
        this.mNotificationRemoteInputManager = notificationRemoteInputManager;
        this.mMainHandler = handler;
        this.mSmartReplyController = smartReplyController;
        dumpManager.registerDumpable(this);
        RemoteInputCoordinator$mCollectionListener$1 remoteInputCoordinator$mCollectionListener$1 = new RemoteInputCoordinator$mCollectionListener$1();
        remoteInputCoordinator$mCollectionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCollectionListener = remoteInputCoordinator$mCollectionListener$1;
    }

    public static final void access$onSmartReplySent(RemoteInputCoordinator remoteInputCoordinator, NotificationEntry notificationEntry, CharSequence charSequence) {
        if (RemoteInputCoordinatorKt.getDEBUG()) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("onSmartReplySent(entry=", notificationEntry.getKey(), ")", "RemoteInputCoordinator");
        }
        StatusBarNotification statusBarNotificationRebuildWithRemoteInputInserted = remoteInputCoordinator.mRebuilder.rebuildWithRemoteInputInserted(notificationEntry, charSequence, true, null, null);
        InternalNotifUpdater internalNotifUpdater = remoteInputCoordinator.mNotifUpdater;
        if (internalNotifUpdater == null) {
            internalNotifUpdater = null;
        }
        ((NotifCollection$$ExternalSyntheticLambda0) internalNotifUpdater).onInternalNotificationUpdate("Adding smart reply spinner for sent", statusBarNotificationRebuildWithRemoteInputInserted);
        remoteInputCoordinator.mRemoteInputActiveExtender.endLifetimeExtensionAfterDelay(notificationEntry.getKey(), 500L);
    }

    public static /* synthetic */ void getMRemoteInputActiveExtender$annotations() {
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        this.mNotificationRemoteInputManager.setRemoteInputListener(this);
        notifPipeline.addNotificationLifetimeExtender(this.mRemoteInputActiveExtender);
        this.mNotifUpdater = notifPipeline.getInternalNotifUpdater("RemoteInputCoordinator");
        notifPipeline.addCollectionListener(this.mCollectionListener);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        this.mRemoteInputActiveExtender.dump(printWriter, strArr);
    }

    public final NotifCollectionListener getMCollectionListener() {
        return this.mCollectionListener;
    }

    public final RemoteInputActiveExtender getMRemoteInputActiveExtender() {
        return this.mRemoteInputActiveExtender;
    }

    public final void onPanelCollapsed() {
        this.mRemoteInputActiveExtender.endAllLifetimeExtensions();
    }

    @Override // com.android.systemui.statusbar.NotificationRemoteInputManager.RemoteInputListener
    public void onRemoteInputSent(NotificationEntry notificationEntry) {
        if (RemoteInputCoordinatorKt.getDEBUG()) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("onRemoteInputSent(entry=", notificationEntry.getKey(), ")", "RemoteInputCoordinator");
        }
        this.mRemoteInputActiveExtender.endLifetimeExtensionAfterDelay(notificationEntry.getKey(), 500L);
    }

    @Override // com.android.systemui.statusbar.NotificationRemoteInputManager.RemoteInputListener
    public void releaseNotificationIfKeptForRemoteInputHistory(String str) {
        if (RemoteInputCoordinatorKt.getDEBUG()) {
            BluetoothUtils$$ExternalSyntheticOutline0.m("releaseNotificationIfKeptForRemoteInputHistory(entry=", str, ")", "RemoteInputCoordinator");
        }
        this.mRemoteInputActiveExtender.endLifetimeExtensionAfterDelay(str, 200L);
    }

    @Override // com.android.systemui.statusbar.NotificationRemoteInputManager.RemoteInputListener
    public void setRemoteInputController(RemoteInputController remoteInputController) {
        SmartReplyController smartReplyController = this.mSmartReplyController;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        smartReplyController.setCallback(anonymousClass1);
    }
}
