package com.android.systemui;

import com.android.systemui.LauncherProxyService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LauncherProxyService$5$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ LauncherProxyService$5$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((LauncherProxyService.AnonymousClass5) this.f$0).lambda$onVoiceSessionWindowVisibilityChanged$0(this.f$1);
                break;
            case 1:
                ((LauncherProxyService.AnonymousClass1) this.f$0).lambda$notifyTaskbarAutohideSuspend$12(this.f$1);
                break;
            case 2:
                ((LauncherProxyService.AnonymousClass1) this.f$0).lambda$setHomeRotationEnabled$9(this.f$1);
                break;
            default:
                ((LauncherProxyService.AnonymousClass1) this.f$0).lambda$setHomeRotationEnabled$10(this.f$1);
                break;
        }
    }
}
