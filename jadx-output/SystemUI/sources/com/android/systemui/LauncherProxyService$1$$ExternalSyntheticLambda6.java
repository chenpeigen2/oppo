package com.android.systemui;

import com.android.systemui.LauncherProxyService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LauncherProxyService$1$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LauncherProxyService.AnonymousClass1 f$0;

    public /* synthetic */ LauncherProxyService$1$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        LauncherProxyService.AnonymousClass1 anonymousClass1 = this.f$0;
        switch (i) {
            case 0:
                anonymousClass1.lambda$toggleNotificationPanel$25();
                break;
            case 1:
                anonymousClass1.lambda$toggleQuickSettingsPanel$26();
                break;
            case 2:
                anonymousClass1.lambda$expandNotificationPanel$24();
                break;
            default:
                anonymousClass1.lambda$notifyAccessibilityButtonLongClicked$22();
                break;
        }
    }
}
