package com.android.systemui.statusbar.notification.headsup;

import android.os.SystemClock;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.headsup.RemainingDuration;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class HeadsUpManagerImpl$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ HeadsUpManagerImpl$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RemainingDuration duration;
        long jMax;
        long jElapsedRealtime;
        OplusNotificationEntryEx oplusNotificationEntryEx;
        switch (this.$r8$classId) {
            case 0:
                ((HeadsUpManagerImpl) this.f$0).updateNotificationInternal(this.f$1, (PinnedStatus) this.f$2);
                break;
            default:
                HeadsUpManagerImpl.HeadsUpEntry headsUpEntry = (HeadsUpManagerImpl.HeadsUpEntry) this.f$0;
                HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1 headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1 = (HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1) this.f$2;
                String str = this.f$1;
                int i = headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1.$r8$classId;
                HeadsUpManagerImpl.HeadsUpEntry headsUpEntry2 = headsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1.f$0;
                switch (i) {
                    case 0:
                        NotificationEntry notificationEntry = headsUpEntry2.mEntry;
                        if (notificationEntry == null || (oplusNotificationEntryEx = notificationEntry.mNotificationEntryEx) == null) {
                            HeadsUpManagerImpl headsUpManagerImpl = headsUpEntry2.this$0;
                            duration = headsUpManagerImpl.mAvalancheController.getDuration(headsUpEntry2, headsUpManagerImpl.mAutoDismissTime);
                        } else {
                            HeadsUpManagerImpl headsUpManagerImpl2 = headsUpEntry2.this$0;
                            int i2 = headsUpManagerImpl2.mAutoDismissTime;
                            OplusNotificationEntryExImpl oplusNotificationEntryExImpl = (OplusNotificationEntryExImpl) oplusNotificationEntryEx;
                            int i3 = oplusNotificationEntryExImpl.mcsHeadsUpStayTime;
                            if (i3 != -1) {
                                if (i3 > 60000 || i3 < i2) {
                                    oplusNotificationEntryExImpl.mcsHeadsUpStayTime = i2;
                                }
                                i2 = oplusNotificationEntryExImpl.mcsHeadsUpStayTime;
                            }
                            duration = headsUpManagerImpl2.mAvalancheController.getDuration(headsUpEntry2, i2);
                        }
                        if (duration instanceof RemainingDuration.HideImmediately) {
                            jMax = 0;
                        } else {
                            long recommendedTimeoutMillis = headsUpEntry2.mPostTime + headsUpEntry2.this$0.mAccessibilityMgr.mAccessibilityManager.getRecommendedTimeoutMillis(headsUpEntry2.mEntry.isStickyAndNotDemoted() ? headsUpEntry2.this$0.mStickyForSomeTimeAutoDismissTime : ((RemainingDuration.UpdatedDuration) duration).getDuration(), 7);
                            int i4 = headsUpEntry2.extended ? headsUpEntry2.this$0.mExtensionTime : 0;
                            ((SystemClockImpl) headsUpEntry2.this$0.mSystemClock).getClass();
                            jMax = Math.max(recommendedTimeoutMillis + i4, headsUpEntry2.mEarliestRemovalTime) - SystemClock.elapsedRealtime();
                        }
                        jElapsedRealtime = jMax;
                        break;
                    default:
                        long j = headsUpEntry2.mEarliestRemovalTime;
                        ((SystemClockImpl) headsUpEntry2.this$0.mSystemClock).getClass();
                        jElapsedRealtime = j - SystemClock.elapsedRealtime();
                        break;
                }
                ExecutorImpl.ExecutionToken executionToken = headsUpEntry.mCancelRemoveRunnable;
                boolean z = executionToken != null;
                if (z) {
                    executionToken.run();
                    headsUpEntry.mCancelRemoveRunnable = null;
                }
                headsUpEntry.mCancelRemoveRunnable = headsUpEntry.this$0.mExecutor.executeDelayed(headsUpEntry.mRemoveRunnable, jElapsedRealtime);
                HeadsUpManagerLogger headsUpManagerLogger = headsUpEntry.this$0.mLogger;
                if (!z) {
                    headsUpManagerLogger.logAutoRemoveScheduled(headsUpEntry.mEntry, jElapsedRealtime, str);
                    break;
                } else {
                    headsUpManagerLogger.logAutoRemoveRescheduled(headsUpEntry.mEntry, jElapsedRealtime, str);
                    break;
                }
                break;
        }
    }
}
