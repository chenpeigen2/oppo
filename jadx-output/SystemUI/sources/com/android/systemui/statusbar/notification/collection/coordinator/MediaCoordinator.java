package com.android.systemui.statusbar.notification.collection.coordinator;

import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.util.MediaFeatureFlag;
import com.android.systemui.statusbar.notification.InflationException;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.icon.IconManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class MediaCoordinator implements Coordinator {
    public final AnonymousClass2 mCollectionListener;
    public final IconManager mIconManager;
    public final Boolean mIsMediaFeatureEnabled;
    public final IStatusBarService mStatusBarService;
    public final ArrayMap mIconsState = new ArrayMap();
    public final AnonymousClass1 mMediaFilter = new NotifFilter() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.MediaCoordinator.1
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
        public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j) {
            MediaCoordinator mediaCoordinator = MediaCoordinator.this;
            IconManager iconManager = mediaCoordinator.mIconManager;
            if (!mediaCoordinator.mIsMediaFeatureEnabled.booleanValue() || !MediaDataManager.isMediaNotification(notificationEntry.getSbn())) {
                return false;
            }
            int iIntValue = ((Integer) mediaCoordinator.mIconsState.getOrDefault(notificationEntry, 0)).intValue();
            if (iIntValue == 0) {
                try {
                    iconManager.createIcons(notificationEntry);
                    mediaCoordinator.mIconsState.put(notificationEntry, 1);
                    return true;
                } catch (InflationException e) {
                    MediaCoordinator.m6748$$Nest$mreportInflationError(mediaCoordinator, notificationEntry, e);
                    mediaCoordinator.mIconsState.put(notificationEntry, 2);
                }
            } else if (iIntValue == 1) {
                try {
                    iconManager.updateIcons(notificationEntry, false);
                    return true;
                } catch (InflationException e2) {
                    MediaCoordinator.m6748$$Nest$mreportInflationError(mediaCoordinator, notificationEntry, e2);
                    mediaCoordinator.mIconsState.put(notificationEntry, 2);
                }
            }
            return true;
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.MediaCoordinator$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements NotifCollectionListener {
        public /* synthetic */ MediaCoordinator this$0;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryCleanUp(NotificationEntry notificationEntry) {
            this.this$0.mIconsState.remove(notificationEntry);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryInit(NotificationEntry notificationEntry) {
            this.this$0.mIconsState.put(notificationEntry, 0);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryUpdated(NotificationEntry notificationEntry) {
            MediaCoordinator mediaCoordinator = this.this$0;
            if (((Integer) mediaCoordinator.mIconsState.getOrDefault(notificationEntry, 0)).intValue() == 2) {
                mediaCoordinator.mIconsState.put(notificationEntry, 0);
            }
        }
    }

    /* renamed from: -$$Nest$mreportInflationError, reason: not valid java name */
    public static void m6748$$Nest$mreportInflationError(MediaCoordinator mediaCoordinator, NotificationEntry notificationEntry, InflationException inflationException) {
        try {
            StatusBarNotification sbn = notificationEntry.getSbn();
            mediaCoordinator.mStatusBarService.onNotificationError(sbn.getPackageName(), sbn.getTag(), sbn.getId(), sbn.getUid(), sbn.getInitialPid(), inflationException.getMessage(), sbn.getUser().getIdentifier());
        } catch (RemoteException unused) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.systemui.statusbar.notification.collection.coordinator.MediaCoordinator$1] */
    public MediaCoordinator(MediaFeatureFlag mediaFeatureFlag, IStatusBarService iStatusBarService, IconManager iconManager) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCollectionListener = anonymousClass2;
        this.mIsMediaFeatureEnabled = Boolean.valueOf(mediaFeatureFlag.getEnabled());
        this.mStatusBarService = iStatusBarService;
        this.mIconManager = iconManager;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        notifPipeline.addPreGroupFilter(this.mMediaFilter);
        notifPipeline.addCollectionListener(this.mCollectionListener);
    }
}
