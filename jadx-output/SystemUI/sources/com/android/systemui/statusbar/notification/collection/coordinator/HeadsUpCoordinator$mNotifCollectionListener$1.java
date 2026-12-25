package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.notifcollection.UpdateSource;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class HeadsUpCoordinator$mNotifCollectionListener$1 implements NotifCollectionListener {
    public /* synthetic */ HeadsUpCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryAdded(NotificationEntry notificationEntry) {
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        HeadsUpCoordinator.access$evaluateNewFullScreenIntent(headsUpCoordinator, notificationEntry);
        boolean shouldInterrupt = headsUpCoordinator.mVisualInterruptionDecisionProvider.makeAndLogHeadsUpDecision(notificationEntry).getShouldInterrupt();
        headsUpCoordinator.getMPostedEntries().put(notificationEntry.getKey(), new HeadsUpCoordinator.PostedEntry(notificationEntry, true, null, shouldInterrupt, true, false, false, false, false));
        ((SystemClockImpl) headsUpCoordinator.mSystemClock).getClass();
        headsUpCoordinator.setUpdateTime(notificationEntry, System.currentTimeMillis());
        headsUpCoordinator.postNotificationAdd(shouldInterrupt, notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryCleanUp(NotificationEntry notificationEntry) {
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        headsUpCoordinator.getMNotifsExtendingLifetime().remove(notificationEntry);
        headsUpCoordinator.mHeadsUpViewBinder.abortBindCallback(notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        HeadsUpCoordinator.access$checkForMismatchedEntry(headsUpCoordinator, "onEntryRemoved", notificationEntry);
        headsUpCoordinator.getMPostedEntries().remove(notificationEntry.getKey());
        headsUpCoordinator.mEntriesUpdateTimes.remove(notificationEntry.getKey());
        headsUpCoordinator.cancelHeadsUpBind(notificationEntry);
        String key = notificationEntry.getKey();
        if (headsUpCoordinator.mHeadsUpManager.isHeadsUpEntry(key)) {
            RemoteInputController remoteInputController = headsUpCoordinator.mRemoteInputManager.mRemoteInputController;
            boolean z = (remoteInputController == null || !remoteInputController.mSpinning.containsKey(key) || NotificationRemoteInputManager.FORCE_REMOTE_INPUT_HISTORY) ? false : true;
            headsUpCoordinator.mHeadsUpManager.removeNotification(notificationEntry.getKey(), z, "onEntryRemoved, reason: " + i);
        }
        headsUpCoordinator.postNotificationRemove(notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryUpdated(NotificationEntry notificationEntry, UpdateSource updateSource) {
        boolean z;
        boolean z2;
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        HeadsUpCoordinator.PostedEntry postedEntry = headsUpCoordinator.getMPostedEntries().get(notificationEntry.getKey());
        Boolean boolValueOf = postedEntry != null ? Boolean.valueOf(postedEntry.getShouldHeadsUpEver()) : null;
        if (notificationEntry.mIsFullScreenIntentNewlyAdded) {
            HeadsUpCoordinator.access$evaluateNewFullScreenIntent(headsUpCoordinator, notificationEntry);
        }
        boolean zIsHeadsUpEntry = headsUpCoordinator.mHeadsUpManager.isHeadsUpEntry(notificationEntry.getKey());
        boolean zIsPinnedByUser = headsUpCoordinator.mHeadsUpManager.isPinnedByUser(notificationEntry.getKey());
        boolean zIsEntryBinding = headsUpCoordinator.isEntryBinding(notificationEntry);
        boolean z3 = true;
        boolean z4 = zIsHeadsUpEntry || zIsEntryBinding;
        UpdateSource updateSource2 = UpdateSource.SystemServer;
        boolean z5 = updateSource == updateSource2 && notificationEntry.getSbn().getNotification().isSilent() && z4;
        if (z5) {
            headsUpCoordinator.mInterruptLogger.logSilentSystemServerUpdateDuringHeadsUp(notificationEntry);
        }
        if (z5 || headsUpCoordinator.mVisualInterruptionDecisionProvider.makeAndLogHeadsUpDecision(notificationEntry).getShouldInterrupt()) {
            z = zIsEntryBinding;
            z2 = true;
        } else {
            z = zIsEntryBinding;
            z2 = false;
        }
        if (z5 || (notificationEntry.interruption && (notificationEntry.getSbn().getNotification().flags & 8) != 0)) {
            z3 = false;
        }
        LinkedHashMap<String, HeadsUpCoordinator.PostedEntry> mPostedEntries = headsUpCoordinator.getMPostedEntries();
        String key = notificationEntry.getKey();
        HeadsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1 headsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1 = new HeadsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1();
        headsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1.$entry = notificationEntry;
        headsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1.$source = updateSource;
        headsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1.$shouldHeadsUpEver = z2;
        headsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1.$shouldHeadsUpAgain = z3;
        headsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1.$isHeadsUpEntry = zIsHeadsUpEntry;
        headsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1.$isPinnedByUser = zIsPinnedByUser;
        headsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1.$isBinding = z;
        VarHandle.storeStoreFence();
        HeadsUpCoordinator.PostedEntry postedEntryCompute = mPostedEntries.compute(key, headsUpCoordinator$mNotifCollectionListener$1$onEntryUpdated$posted$1);
        if (postedEntryCompute != null && !postedEntryCompute.getShouldHeadsUpEver() && !postedEntryCompute.isHeadsUpEntry && postedEntryCompute.isBinding) {
            headsUpCoordinator.cancelHeadsUpBind(postedEntryCompute.getEntry());
        }
        if (updateSource != updateSource2) {
            ((SystemClockImpl) headsUpCoordinator.mSystemClock).getClass();
            headsUpCoordinator.setUpdateTime(notificationEntry, System.currentTimeMillis());
        }
        headsUpCoordinator.postNotificationUpdated(boolValueOf, z2, z3, zIsHeadsUpEntry, notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onRankingApplied() {
        UpdateSource wasUpdatedBy;
        HeadsUpCoordinator headsUpCoordinator = this.this$0;
        NotifPipeline notifPipeline = headsUpCoordinator.mNotifPipeline;
        if (notifPipeline == null) {
            notifPipeline = null;
        }
        for (NotificationEntry notificationEntry : notifPipeline.getAllNotifs()) {
            if (HeadsUpCoordinator.access$isNewEnoughForRankingUpdate(headsUpCoordinator, notificationEntry) && !notificationEntry.interruption) {
                if (headsUpCoordinator.isCandidateForFSIReconsideration(notificationEntry)) {
                    VisualInterruptionDecisionProvider.FullScreenIntentDecision fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision = headsUpCoordinator.mVisualInterruptionDecisionProvider.makeUnloggedFullScreenIntentDecision(notificationEntry);
                    if (fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision.getShouldInterrupt()) {
                        headsUpCoordinator.mLogger.logEntryUpdatedToFullScreen(notificationEntry.getKey(), fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision.getLogReason());
                        headsUpCoordinator.mVisualInterruptionDecisionProvider.logFullScreenIntentDecision(fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision);
                        headsUpCoordinator.mLaunchFullScreenIntentProvider.launchFullScreenIntent(notificationEntry);
                        headsUpCoordinator.mFSIUpdateCandidates.remove(notificationEntry.getKey());
                    } else if (!fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision.getWouldInterruptWithoutDnd()) {
                        headsUpCoordinator.mLogger.logEntryDisqualifiedFromFullScreen(notificationEntry.getKey(), fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision.getLogReason());
                        headsUpCoordinator.mVisualInterruptionDecisionProvider.logFullScreenIntentDecision(fullScreenIntentDecisionMakeUnloggedFullScreenIntentDecision);
                        headsUpCoordinator.mFSIUpdateCandidates.remove(notificationEntry.getKey());
                    }
                }
                VisualInterruptionDecisionProvider.Decision decisionMakeUnloggedHeadsUpDecision = headsUpCoordinator.mVisualInterruptionDecisionProvider.makeUnloggedHeadsUpDecision(notificationEntry);
                boolean shouldInterrupt = decisionMakeUnloggedHeadsUpDecision.getShouldInterrupt();
                HeadsUpCoordinator.PostedEntry postedEntry = headsUpCoordinator.getMPostedEntries().get(notificationEntry.getKey());
                boolean shouldHeadsUpEver = postedEntry != null ? postedEntry.getShouldHeadsUpEver() : false;
                if (postedEntry == null || (wasUpdatedBy = postedEntry.getWasUpdatedBy()) == null) {
                    wasUpdatedBy = UpdateSource.SystemServer;
                }
                if (shouldHeadsUpEver != shouldInterrupt) {
                    headsUpCoordinator.mLogger.logEntryUpdatedByRanking(notificationEntry.getKey(), shouldInterrupt, decisionMakeUnloggedHeadsUpDecision.getLogReason());
                    onEntryUpdated(notificationEntry, wasUpdatedBy);
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryUpdated(NotificationEntry notificationEntry) {
        onEntryUpdated(notificationEntry, UpdateSource.App);
    }
}
