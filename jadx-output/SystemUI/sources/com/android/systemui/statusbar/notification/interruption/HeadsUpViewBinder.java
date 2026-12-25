package com.android.systemui.statusbar.notification.interruption;

import android.util.ArrayMap;
import androidx.core.os.CancellationSignal;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.RowContentBindParams;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;
import java.lang.invoke.VarHandle;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class HeadsUpViewBinder {
    public final HeadsUpViewBinderLogger mLogger;
    public final Map mOngoingBindCallbacks = new ArrayMap();
    public final RowContentBindStage mStage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface HeadsUpBindCallback {
        void onHeadsUpBindFinished(NotificationEntry notificationEntry, boolean z);
    }

    public HeadsUpViewBinder(RowContentBindStage rowContentBindStage, HeadsUpViewBinderLogger headsUpViewBinderLogger) {
        this.mStage = rowContentBindStage;
        this.mLogger = headsUpViewBinderLogger;
    }

    public final void abortBindCallback(NotificationEntry notificationEntry) {
        CancellationSignal cancellationSignal = (CancellationSignal) ((ArrayMap) this.mOngoingBindCallbacks).remove(notificationEntry);
        if (cancellationSignal != null) {
            this.mLogger.currentOngoingBindingAborted(notificationEntry);
            cancellationSignal.cancel();
            ((OplusNotificationEntryExImpl) notificationEntry.getEx()).setHeadsUpEnd();
        }
    }

    public final void bindHeadsUpView(NotificationEntry notificationEntry, boolean z, HeadsUpBindCallback headsUpBindCallback) {
        RowContentBindStage rowContentBindStage = this.mStage;
        ((RowContentBindParams) rowContentBindStage.getStageParams(notificationEntry)).requireContentViews(4);
        HeadsUpViewBinder$$ExternalSyntheticLambda0 headsUpViewBinder$$ExternalSyntheticLambda0 = new HeadsUpViewBinder$$ExternalSyntheticLambda0();
        headsUpViewBinder$$ExternalSyntheticLambda0.f$0 = this;
        headsUpViewBinder$$ExternalSyntheticLambda0.f$1 = notificationEntry;
        headsUpViewBinder$$ExternalSyntheticLambda0.f$2 = headsUpBindCallback;
        headsUpViewBinder$$ExternalSyntheticLambda0.f$3 = z;
        VarHandle.storeStoreFence();
        CancellationSignal cancellationSignalRequestRebind = rowContentBindStage.requestRebind(notificationEntry, headsUpViewBinder$$ExternalSyntheticLambda0);
        abortBindCallback(notificationEntry);
        this.mLogger.startBindingHun(notificationEntry, z);
        ((ArrayMap) this.mOngoingBindCallbacks).put(notificationEntry, cancellationSignalRequestRebind);
    }

    public final void unbindHeadsUpView(NotificationEntry notificationEntry) {
        abortBindCallback(notificationEntry);
        RowContentBindStage rowContentBindStage = this.mStage;
        RowContentBindParams rowContentBindParams = (RowContentBindParams) ((ArrayMap) rowContentBindStage.mContentParams).get(notificationEntry);
        HeadsUpViewBinderLogger headsUpViewBinderLogger = this.mLogger;
        if (rowContentBindParams == null) {
            headsUpViewBinderLogger.entryBindStageParamsNullOnUnbind(notificationEntry);
            return;
        }
        rowContentBindParams.markContentViewsFreeable(4);
        headsUpViewBinderLogger.entryContentViewMarkedFreeable(notificationEntry);
        HeadsUpViewBinder$$ExternalSyntheticLambda1 headsUpViewBinder$$ExternalSyntheticLambda1 = new HeadsUpViewBinder$$ExternalSyntheticLambda1();
        headsUpViewBinder$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        rowContentBindStage.requestRebind(notificationEntry, headsUpViewBinder$$ExternalSyntheticLambda1);
    }
}
