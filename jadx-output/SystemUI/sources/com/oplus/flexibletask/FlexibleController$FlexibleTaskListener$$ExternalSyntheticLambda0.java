package com.oplus.flexibletask;

import android.app.ActivityManager;
import com.oplus.flexibletask.FlexibleController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ FlexibleController.FlexibleTaskListener f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;
    public /* synthetic */ int f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.lambda$onFlexibleTaskVanished$2(this.f$1, this.f$2, (FlexibleTaskManager) obj);
    }
}
