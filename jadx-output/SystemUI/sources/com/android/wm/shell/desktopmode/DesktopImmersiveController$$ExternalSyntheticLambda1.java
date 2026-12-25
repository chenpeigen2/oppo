package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.os.IBinder;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopImmersiveController$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ DesktopImmersiveController f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return DesktopImmersiveController.exitImmersiveIfApplicable$lambda$6(this.f$0, this.f$1, (IBinder) obj);
    }
}
