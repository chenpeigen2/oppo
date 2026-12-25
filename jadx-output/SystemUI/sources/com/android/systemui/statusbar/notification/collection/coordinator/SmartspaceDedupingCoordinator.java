package com.android.systemui.statusbar.notification.collection.coordinator;

import android.app.smartspace.SmartspaceTarget;
import android.os.Parcelable;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SmartspaceDedupingCoordinator implements Coordinator {
    private final SystemClock clock;
    private final SmartspaceDedupingCoordinator$collectionListener$1 collectionListener;
    private final DelayableExecutor executor;
    public boolean isOnLockscreen;
    private final NotifPipeline notifPipeline;
    private final LockscreenSmartspaceController smartspaceController;
    private final SysuiStatusBarStateController statusBarStateController;
    private final SmartspaceDedupingCoordinator$statusBarStateListener$1 statusBarStateListener;
    private Map<String, TrackedSmartspaceTarget> trackedSmartspaceTargets = new LinkedHashMap();
    private final SmartspaceDedupingCoordinator$filter$1 filter = new NotifFilter() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.SmartspaceDedupingCoordinator$filter$1
        {
            super("SmartspaceDedupingFilter");
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
        public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j) {
            SmartspaceDedupingCoordinator smartspaceDedupingCoordinator = this.this$0;
            return smartspaceDedupingCoordinator.isOnLockscreen && SmartspaceDedupingCoordinator.access$isDupedWithSmartspaceContent(smartspaceDedupingCoordinator, notificationEntry);
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.SmartspaceDedupingCoordinator$attach$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final /* synthetic */ class AnonymousClass1 implements BcSmartspaceDataPlugin.SmartspaceTargetListener {
        public /* synthetic */ SmartspaceDedupingCoordinator $tmp0;

        @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.SmartspaceTargetListener
        public final void onSmartspaceTargetsUpdated(List list) {
            SmartspaceDedupingCoordinator.access$onNewSmartspaceTargets(this.$tmp0, list);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.statusbar.notification.collection.coordinator.SmartspaceDedupingCoordinator$filter$1] */
    public SmartspaceDedupingCoordinator(SysuiStatusBarStateController sysuiStatusBarStateController, LockscreenSmartspaceController lockscreenSmartspaceController, NotifPipeline notifPipeline, DelayableExecutor delayableExecutor, SystemClock systemClock) {
        this.statusBarStateController = sysuiStatusBarStateController;
        this.smartspaceController = lockscreenSmartspaceController;
        this.notifPipeline = notifPipeline;
        this.executor = delayableExecutor;
        this.clock = systemClock;
        SmartspaceDedupingCoordinator$collectionListener$1 smartspaceDedupingCoordinator$collectionListener$1 = new SmartspaceDedupingCoordinator$collectionListener$1();
        smartspaceDedupingCoordinator$collectionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.collectionListener = smartspaceDedupingCoordinator$collectionListener$1;
        SmartspaceDedupingCoordinator$statusBarStateListener$1 smartspaceDedupingCoordinator$statusBarStateListener$1 = new SmartspaceDedupingCoordinator$statusBarStateListener$1();
        smartspaceDedupingCoordinator$statusBarStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarStateListener = smartspaceDedupingCoordinator$statusBarStateListener$1;
    }

    public static final boolean access$isDupedWithSmartspaceContent(SmartspaceDedupingCoordinator smartspaceDedupingCoordinator, NotificationEntry notificationEntry) {
        TrackedSmartspaceTarget trackedSmartspaceTarget = smartspaceDedupingCoordinator.trackedSmartspaceTargets.get(notificationEntry.getKey());
        if (trackedSmartspaceTarget != null) {
            return trackedSmartspaceTarget.getShouldFilter();
        }
        return false;
    }

    public static final void access$onNewSmartspaceTargets(SmartspaceDedupingCoordinator smartspaceDedupingCoordinator, List list) {
        Runnable cancelTimeoutRunnable;
        String sourceNotificationKey;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, TrackedSmartspaceTarget> map = smartspaceDedupingCoordinator.trackedSmartspaceTargets;
        Iterator it = list.iterator();
        boolean zUpdateFilterStatus = false;
        if (it.hasNext()) {
            SmartspaceTarget smartspaceTarget = (Parcelable) it.next();
            SmartspaceTarget smartspaceTarget2 = smartspaceTarget instanceof SmartspaceTarget ? smartspaceTarget : null;
            if (smartspaceTarget2 != null && (sourceNotificationKey = smartspaceTarget2.getSourceNotificationKey()) != null) {
                TrackedSmartspaceTarget trackedSmartspaceTarget = map.get(sourceNotificationKey);
                if (trackedSmartspaceTarget == null) {
                    trackedSmartspaceTarget = new TrackedSmartspaceTarget(sourceNotificationKey);
                }
                TrackedSmartspaceTarget trackedSmartspaceTarget2 = trackedSmartspaceTarget;
                linkedHashMap.put(sourceNotificationKey, trackedSmartspaceTarget2);
                zUpdateFilterStatus = smartspaceDedupingCoordinator.updateFilterStatus(trackedSmartspaceTarget2);
            }
        }
        for (String str : map.keySet()) {
            if (!linkedHashMap.containsKey(str)) {
                TrackedSmartspaceTarget trackedSmartspaceTarget3 = map.get(str);
                if (trackedSmartspaceTarget3 != null && (cancelTimeoutRunnable = trackedSmartspaceTarget3.getCancelTimeoutRunnable()) != null) {
                    cancelTimeoutRunnable.run();
                }
                zUpdateFilterStatus = true;
            }
        }
        if (zUpdateFilterStatus) {
            smartspaceDedupingCoordinator.filter.invalidateList("onNewSmartspaceTargets");
        }
        smartspaceDedupingCoordinator.trackedSmartspaceTargets = linkedHashMap;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        notifPipeline.addPreGroupFilter(this.filter);
        notifPipeline.addCollectionListener(this.collectionListener);
        this.statusBarStateController.addCallback(this.statusBarStateListener);
        LockscreenSmartspaceController lockscreenSmartspaceController = this.smartspaceController;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        lockscreenSmartspaceController.addListener(anonymousClass1);
        recordStatusBarState(this.statusBarStateController.getState());
    }

    public final void recordStatusBarState(int i) {
        boolean z = this.isOnLockscreen;
        boolean z2 = i == 1;
        this.isOnLockscreen = z2;
        if (z2 != z) {
            invalidateList("recordStatusBarState: ".concat(StatusBarState.toString(i)));
        }
    }

    public final boolean updateFilterStatus(TrackedSmartspaceTarget trackedSmartspaceTarget) {
        boolean shouldFilter = trackedSmartspaceTarget.getShouldFilter();
        NotificationEntry entry = this.notifPipeline.getEntry(trackedSmartspaceTarget.getKey());
        if (entry != null) {
            ((SystemClockImpl) this.clock).getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long lastAudiblyAlertedMillis = entry.getRanking().getLastAudiblyAlertedMillis() + 30000;
            if (lastAudiblyAlertedMillis != trackedSmartspaceTarget.getAlertExceptionExpires() && lastAudiblyAlertedMillis > jCurrentTimeMillis) {
                Runnable cancelTimeoutRunnable = trackedSmartspaceTarget.getCancelTimeoutRunnable();
                if (cancelTimeoutRunnable != null) {
                    cancelTimeoutRunnable.run();
                }
                trackedSmartspaceTarget.setAlertExceptionExpires(lastAudiblyAlertedMillis);
                DelayableExecutor delayableExecutor = this.executor;
                SmartspaceDedupingCoordinator$updateAlertException$1 smartspaceDedupingCoordinator$updateAlertException$1 = new SmartspaceDedupingCoordinator$updateAlertException$1();
                smartspaceDedupingCoordinator$updateAlertException$1.$target = trackedSmartspaceTarget;
                smartspaceDedupingCoordinator$updateAlertException$1.this$0 = this;
                smartspaceDedupingCoordinator$updateAlertException$1.$entry = entry;
                VarHandle.storeStoreFence();
                trackedSmartspaceTarget.setCancelTimeoutRunnable(delayableExecutor.executeDelayed(smartspaceDedupingCoordinator$updateAlertException$1, lastAudiblyAlertedMillis - jCurrentTimeMillis));
            }
            ((SystemClockImpl) this.clock).getClass();
            trackedSmartspaceTarget.setShouldFilter(!(System.currentTimeMillis() - entry.getRanking().getLastAudiblyAlertedMillis() <= 30000));
        }
        return trackedSmartspaceTarget.getShouldFilter() != shouldFilter && this.isOnLockscreen;
    }
}
