package com.oplus.systemui.notification.sort;

import android.util.Log;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.coordinator.Coordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPromoteCoordinator implements Coordinator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusPromoteCoordinator";
    private final Lazy oplusPromoteNotifSectioner$delegate = LazyKt__LazyJVMKt.lazy(new OplusPromoteCoordinator$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusPromoteCoordinator-->attach addFinalizeFilter");
        }
    }

    public final NotifSectioner getOplusPromoteNotifSectioner() {
        return (NotifSectioner) this.oplusPromoteNotifSectioner$delegate.getValue();
    }
}
