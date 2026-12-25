package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SnapController$$ExternalSyntheticLambda7 implements Function0 {
    public /* synthetic */ SnapController f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(SnapController.moveTaskToFrontIfTiled$lambda$5(this.f$0, this.f$1));
    }
}
