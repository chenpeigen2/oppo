package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SensitiveNotificationProtectionControllerImpl$3$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SensitiveNotificationProtectionControllerImpl.AnonymousClass3 f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        SensitiveNotificationProtectionControllerImpl.this.mDisableScreenShareProtections = this.f$1;
    }
}
