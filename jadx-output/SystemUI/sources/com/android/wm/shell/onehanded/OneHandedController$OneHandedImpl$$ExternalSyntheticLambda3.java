package com.android.wm.shell.onehanded;

import android.content.res.Configuration;
import com.android.wm.shell.onehanded.OneHandedController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OneHandedController$OneHandedImpl$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OneHandedController.OneHandedImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ OneHandedController$OneHandedImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$registerTransitionCallback$5((OneHandedTransitionCallback) this.f$1);
                break;
            case 1:
                this.f$0.lambda$onConfigChanged$6((Configuration) this.f$1);
                break;
            default:
                this.f$0.lambda$registerEventCallback$4((OneHandedEventCallback) this.f$1);
                break;
        }
    }
}
