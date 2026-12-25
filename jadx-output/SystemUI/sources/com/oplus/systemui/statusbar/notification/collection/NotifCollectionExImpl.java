package com.oplus.systemui.statusbar.notification.collection;

import android.content.Context;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotifCollectionEx;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coalescer.GroupCoalescer;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.collection.progress.NotificationProgressOnlyUpdateHelper;
import com.oplus.systemui.notification.extend.OplusNotificationEx;
import com.oplus.systemui.notification.mcs.OplusNotificationCommercializeControl;
import com.oplus.systemui.statusbar.seeding.FluidReplaceNotificationManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotifCollectionExImpl extends NotifCollectionEx implements OplusNotificationEx {
    public static final Companion Companion = new Companion();
    private static final String EXTRA_OPLUS_FORCE_TOP = "oplus_force_top";
    private static final String MCS_PUSH_PACKAGE_NAME = "android";
    private static final String PREPARATION_COORDINATOR_INFLATING = "PreparationCoordinatorInflating";
    private static final String TAG = "NotifCollectionExImpl";
    private final Set<String> coalescedLocalDismissalKeys = new LinkedHashSet();
    private final Context context;
    private final FluidReplaceNotificationManager fluidReplaceNotificationManager;
    private GroupCoalescer groupCoalescer;
    private final NotificationBootSuppressor notificationBootSuppressor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public NotifCollectionExImpl(Context context, FluidReplaceNotificationManager fluidReplaceNotificationManager, NotificationBootSuppressor notificationBootSuppressor) {
        this.context = context;
        this.fluidReplaceNotificationManager = fluidReplaceNotificationManager;
        this.notificationBootSuppressor = notificationBootSuppressor;
    }

    @Override // com.android.systemui.statusbar.notification.collection.NotifCollectionEx
    public final void clearAllNotifications() {
        this.notificationBootSuppressor.clearAllNotifications();
    }

    @Override // com.android.systemui.statusbar.notification.collection.NotifCollectionEx
    public boolean consumeCoalescedDismissalMark(String str) {
        boolean zRemove = this.coalescedLocalDismissalKeys.remove(str);
        if (zRemove && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("coalescedLocalDismissalKeys, remove key=", str, "NotifCollectionExImpl-->", "SystemUi--Notification");
        }
        return zRemove;
    }

    @Override // com.android.systemui.statusbar.notification.collection.NotifCollectionEx
    public void handleEntryDataForCommercialization(NotificationEntry notificationEntry, StatusBarNotification statusBarNotification) {
        OplusNotificationCommercializeControl.handleEntryDataForCommercialization(notificationEntry, statusBarNotification);
    }

    @Override // com.android.systemui.statusbar.notification.collection.NotifCollectionEx
    public void markLocalDismissalIfCoalesced(String str) {
        Set<String> coalescedKeySet;
        GroupCoalescer groupCoalescer = this.groupCoalescer;
        if (groupCoalescer != null && (coalescedKeySet = groupCoalescer.getCoalescedKeySet()) != null && coalescedKeySet.contains(str) && this.coalescedLocalDismissalKeys.add(str) && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("coalescedLocalDismissalKeys, add key=", str, "NotifCollectionExImpl-->", "SystemUi--Notification");
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.NotifCollectionEx
    public void setGroupCoalescer(GroupCoalescer groupCoalescer) {
        this.groupCoalescer = groupCoalescer;
    }

    @Override // com.android.systemui.statusbar.notification.collection.NotifCollectionEx
    public boolean shouldKeepNotifcationWhenTopStyleNotShow(NotificationEntry notificationEntry, Bundle bundle) {
        if (notificationEntry != null && "android".equals(notificationEntry.getSbn().getOpPkg()) && bundle != null) {
            NotifFilter excludingFilter = notificationEntry.getExcludingFilter();
            String name = excludingFilter != null ? excludingFilter.getName() : null;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0.m("shouldKeepNotifcationWhenTopStyleNotShow isTop:", " filterName:", name, ((OplusNotificationEntryExImpl) notificationEntry.mNotificationEntryEx).isMcsTop == 0, "NotifCollectionExImpl-->"));
            }
            if (((OplusNotificationEntryExImpl) notificationEntry.mNotificationEntryEx).isMcsTop == 0 && PREPARATION_COORDINATOR_INFLATING.equals(name)) {
                LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, FileProvider$$ExternalSyntheticOutline0.m("shouldKeepNotifcationWhenTopStyleNotShow force top mcs not seen, can't clean-->key:", notificationEntry.getSbn().getKey()), null, 8);
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.NotifCollectionEx
    public boolean shouldSuppressPostBecauseFluidShowing(StatusBarNotification statusBarNotification) {
        return this.fluidReplaceNotificationManager.shouldSuppressNotificationPost(statusBarNotification);
    }

    @Override // com.android.systemui.statusbar.notification.collection.NotifCollectionEx
    public final boolean shouldSuppressPostInBootWindow() {
        return this.notificationBootSuppressor.shouldSuppressPostInBootWindow();
    }

    @Override // com.android.systemui.statusbar.notification.collection.NotifCollectionEx
    public boolean tryUpdateProgressOnly(NotificationEntry notificationEntry, StatusBarNotification statusBarNotification) {
        return NotificationProgressOnlyUpdateHelper.INSTANCE.tryUpdateProgressOnly(notificationEntry, statusBarNotification);
    }
}
