package com.android.systemui;

import com.android.systemui.LauncherProxyService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LauncherProxyService$1$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LauncherProxyService.AnonymousClass1 f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ LauncherProxyService$1$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$startScreenPinning$0(this.f$1);
                break;
            case 1:
                this.f$0.lambda$notifyPrioritizedRotation$23(this.f$1);
                break;
            case 2:
                this.f$0.lambda$onOverviewHidden$16(this.f$1);
                break;
            case 3:
                this.f$0.lambda$notifyAccessibilityButtonClicked$21(this.f$1);
                break;
            default:
                this.f$0.lambda$onOverviewShown$15(this.f$1);
                break;
        }
    }
}
