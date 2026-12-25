package com.android.systemui.statusbar.policy;

import android.os.Trace;
import android.util.ArraySet;
import com.android.systemui.util.Assert;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ SensitiveNotificationProtectionControllerImpl f$0;
    public /* synthetic */ ArraySet f$1;
    public /* synthetic */ ArraySet f$2;

    @Override // java.lang.Runnable
    public final void run() {
        SensitiveNotificationProtectionControllerImpl sensitiveNotificationProtectionControllerImpl = this.f$0;
        ArraySet arraySet = this.f$1;
        ArraySet arraySet2 = this.f$2;
        List list = SensitiveNotificationProtectionControllerImpl.SENSITIVE_EXEMPT_PACKAGES;
        Trace.beginSection("SNPC.exemptPackagesUpdated");
        try {
            Assert.isMainThread();
            sensitiveNotificationProtectionControllerImpl.mSessionProtectionExemptPackages.addAll(arraySet);
            sensitiveNotificationProtectionControllerImpl.mNotificationProtectionExemptPackages.addAll(arraySet2);
            if (sensitiveNotificationProtectionControllerImpl.mProjection != null) {
                sensitiveNotificationProtectionControllerImpl.updateProjectionStateAndNotifyListeners(sensitiveNotificationProtectionControllerImpl.mProjection);
            }
        } finally {
            Trace.endSection();
        }
    }
}
