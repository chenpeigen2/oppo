package com.oplus.systemui.statusbar.notification.collection;

import android.util.Log;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.PreparationCoordinatorEx;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PreparationCoordinatorExImpl extends PreparationCoordinatorEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PreparationCoordinatorEx";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    @Override // com.android.systemui.statusbar.notification.PreparationCoordinatorEx
    public Integer applyInflationStateIfNull(Integer num, int i, NotificationEntry notificationEntry) {
        if (num != null) {
            return num;
        }
        Log.w(TAG, "stateObj is null, so return errorState, entry is" + (notificationEntry != null ? notificationEntry.getKey() : null));
        return Integer.valueOf(i);
    }

    @Override // com.android.systemui.statusbar.notification.PreparationCoordinatorEx
    public boolean shouldBypassUninflatedSummaryWait(GroupEntry groupEntry, boolean z) {
        if (z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("shouldBypassUninflatedSummaryWait: attached+inflated child in group ", groupEntry.getKey(), "PreparationCoordinatorEx-->", "SystemUi--Notification");
            }
            return true;
        }
        for (NotificationEntry notificationEntry : groupEntry.getChildren()) {
            if (notificationEntry.wasAttachedInPreviousPass()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("shouldBypassUninflatedSummaryWait: attached child ", notificationEntry.getKey(), " during re-inflate, group ", groupEntry.getKey(), "PreparationCoordinatorEx-->"));
                }
                return true;
            }
        }
        return false;
    }
}
