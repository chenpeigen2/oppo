package com.oplus.splitscreen;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import com.android.wm.shell.splitscreen.SplitScreenController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class StackDividerService$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitScreenController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Intent f$3;
    public /* synthetic */ Bundle f$4;
    public /* synthetic */ int f$5;

    public /* synthetic */ StackDividerService$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StackDividerService.lambda$moveToSplitScreen$5(this.f$0, this.f$1, (PendingIntent) this.f$2, this.f$3, this.f$4, this.f$5);
                break;
            default:
                StackDividerService.lambda$startPairIntent$2(this.f$4, this.f$0, this.f$3, (Intent) this.f$2, this.f$1, this.f$5);
                break;
        }
    }
}
