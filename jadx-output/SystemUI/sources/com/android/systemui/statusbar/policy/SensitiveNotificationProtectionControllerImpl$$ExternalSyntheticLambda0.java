package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SensitiveNotificationProtectionControllerImpl.AnonymousClass3 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        SensitiveNotificationProtectionControllerImpl.AnonymousClass3 anonymousClass3 = this.f$0;
        List list = SensitiveNotificationProtectionControllerImpl.SENSITIVE_EXEMPT_PACKAGES;
        anonymousClass3.onChange(true);
    }
}
