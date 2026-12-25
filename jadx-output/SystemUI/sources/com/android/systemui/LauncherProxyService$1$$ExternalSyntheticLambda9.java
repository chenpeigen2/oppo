package com.android.systemui;

import com.android.systemui.LauncherProxyService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class LauncherProxyService$1$$ExternalSyntheticLambda9 implements Runnable {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ LauncherProxyService$1$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                LauncherProxyService.AnonymousClass1.lambda$stopScreenPinning$1();
                break;
            default:
                LauncherProxyService.AnonymousClass1.lambda$notifySwipeToRecentFinished$27();
                break;
        }
    }
}
