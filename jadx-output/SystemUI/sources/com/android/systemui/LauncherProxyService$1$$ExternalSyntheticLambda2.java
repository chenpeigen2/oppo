package com.android.systemui;

import android.graphics.Rect;
import android.os.Bundle;
import com.android.systemui.LauncherProxyService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LauncherProxyService$1$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LauncherProxyService.AnonymousClass1 f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ LauncherProxyService$1$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$startAssistant$19((Bundle) this.f$1);
                break;
            case 1:
                this.f$0.lambda$notifyRecentsButtonPositionChanged$13((Rect) this.f$1);
                break;
            default:
                this.f$0.lambda$setAssistantOverridesRequested$20((int[]) this.f$1);
                break;
        }
    }
}
