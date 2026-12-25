package com.android.systemui.privacy;

import android.content.pm.UserInfo;
import android.os.UserHandle;
import com.android.systemui.appops.AppOpsController;
import com.android.systemui.privacy.AppOpsPrivacyItemMonitor;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AppOpsPrivacyItemMonitor$appOpsCallback$1 implements AppOpsController.Callback {
    public /* synthetic */ AppOpsPrivacyItemMonitor this$0;

    @Override // com.android.systemui.appops.AppOpsController.Callback
    public final void onActiveStateChanged(int i, int i2, String str, boolean z) {
        Object obj = this.this$0.lock;
        AppOpsPrivacyItemMonitor appOpsPrivacyItemMonitor = this.this$0;
        synchronized (obj) {
            AppOpsPrivacyItemMonitor.Companion companion = AppOpsPrivacyItemMonitor.Companion;
            if (!ArraysKt___ArraysKt.contains(companion.getOPS_MIC_CAMERA(), i) || appOpsPrivacyItemMonitor.micCameraAvailable) {
                if (!ArraysKt___ArraysKt.contains(companion.getOPS_LOCATION(), i) || appOpsPrivacyItemMonitor.locationAvailable) {
                    List<UserInfo> userProfiles = appOpsPrivacyItemMonitor.userTracker.getUserProfiles();
                    if (!(userProfiles instanceof Collection) || !userProfiles.isEmpty()) {
                        Iterator<T> it = userProfiles.iterator();
                        while (it.hasNext()) {
                            if (((UserInfo) it.next()).id == UserHandle.getUserId(i2)) {
                                break;
                            }
                        }
                    }
                    if (ArraysKt___ArraysKt.contains(AppOpsPrivacyItemMonitor.Companion.getUSER_INDEPENDENT_OPS(), i)) {
                        appOpsPrivacyItemMonitor.logger.logUpdatedItemFromAppOps(i, i2, str, z);
                        if (ArraysKt___ArraysKt.contains(AppOpsPrivacyItemMonitor.Companion.getOPS_LOCATION(), i)) {
                            appOpsPrivacyItemMonitor.logger.logLocationAppOps(i2, str, appOpsPrivacyItemMonitor.getUidImportance(i2), !(appOpsPrivacyItemMonitor.getUidImportance(i2) > 125), appOpsPrivacyItemMonitor.isSystemApp(i, i2, str));
                        }
                        appOpsPrivacyItemMonitor.dispatchOnPrivacyItemsChanged();
                    }
                }
            }
        }
    }
}
