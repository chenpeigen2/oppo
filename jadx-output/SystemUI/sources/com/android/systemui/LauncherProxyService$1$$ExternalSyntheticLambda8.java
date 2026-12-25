package com.android.systemui;

import com.android.systemui.LauncherProxyService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LauncherProxyService$1$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LauncherProxyService.AnonymousClass1 f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ String f$2;

    public /* synthetic */ LauncherProxyService$1$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$updateContextualEduStats$7(this.f$1, this.f$2);
                break;
            default:
                this.f$0.lambda$updateContextualEduStats$8(this.f$1, this.f$2);
                break;
        }
    }
}
