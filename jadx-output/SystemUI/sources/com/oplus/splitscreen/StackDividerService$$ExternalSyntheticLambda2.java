package com.oplus.splitscreen;

import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.hardware.HardwareBuffer;
import android.os.Bundle;
import com.android.wm.shell.splitscreen.SplitScreenController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class StackDividerService$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ SplitScreenController f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;
    public /* synthetic */ HardwareBuffer f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ PendingIntent f$6;
    public /* synthetic */ Intent f$7;
    public /* synthetic */ Bundle f$8;
    public /* synthetic */ int f$9;

    @Override // java.lang.Runnable
    public final void run() {
        StackDividerService.lambda$moveTaskAndIntentActivityToSplitScreen$6(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9);
    }
}
