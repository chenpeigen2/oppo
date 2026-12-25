package com.oplus.systemui.statusbar.notification.collection.coordinator;

import android.util.Log;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.Coordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusMediaCoordinator implements Coordinator {
    public static final Companion Companion = new Companion();
    private static final String NFC_PACKAGE_NAME = "com.android.nfc";
    private static final String TAG = "OplusMediaCoordinator";
    private final Lazy mediaNotifSectioner$delegate;
    private final OplusMediaCoordinator$notifiFilter$1 notifiFilter = new NotifFilter() { // from class: com.oplus.systemui.statusbar.notification.collection.coordinator.OplusMediaCoordinator$notifiFilter$1
        {
            super("OplusMediaCoordinator");
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
        public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j) {
            return this.this$0.shouldFilterOutByOplusMediaCoordinator(notificationEntry);
        }
    };
    private final NotificationMediaManager notificationMediaManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.systemui.statusbar.notification.collection.coordinator.OplusMediaCoordinator$notifiFilter$1] */
    public OplusMediaCoordinator(NotificationMediaManager notificationMediaManager) {
        this.notificationMediaManager = notificationMediaManager;
        OplusMediaCoordinator$$ExternalSyntheticLambda0 oplusMediaCoordinator$$ExternalSyntheticLambda0 = new OplusMediaCoordinator$$ExternalSyntheticLambda0();
        oplusMediaCoordinator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mediaNotifSectioner$delegate = LazyKt__LazyJVMKt.lazy(oplusMediaCoordinator$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        notifPipeline.addFinalizeFilter(this.notifiFilter);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusMediaCoordinator-->attach addFinalizeFilter");
        }
    }

    public final NotifSectioner getMediaNotifSectioner() {
        return (NotifSectioner) this.mediaNotifSectioner$delegate.getValue();
    }

    public final boolean shouldFilterOutByOplusMediaCoordinator(NotificationEntry notificationEntry) {
        if (!CustomizeFeatureOption.sIsNotShowNfcNotification) {
            return false;
        }
        String packageName = notificationEntry.getSbn().getPackageName();
        if (packageName != null && !NFC_PACKAGE_NAME.equals(packageName)) {
            if (!this.notificationMediaManager.getOplusNotificationMediaManagerExt().isOplusCustomMediaNotification(notificationEntry)) {
                return false;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("shouldFilterOut：filter out the notification,entry=", notificationEntry.getEx().getEncryptionKey(), " ", "OplusMediaCoordinator-->", "SystemUi--Notification");
            }
        }
        return true;
    }
}
