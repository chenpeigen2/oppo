package com.android.systemui.shared.rotation;

import android.app.ActivityManager;
import com.android.systemui.shared.rotation.RotationButtonController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ RotationButtonController.TaskStackListenerImpl f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        RotationButtonController.TaskStackListenerImpl taskStackListenerImpl = this.f$0;
        if (((ActivityManager.RunningTaskInfo) obj).id == this.f$1) {
            Executor executor = taskStackListenerImpl.this$0.mUiExecutor;
            RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0 rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0 = new RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0(3);
            rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0.f$0 = taskStackListenerImpl;
            VarHandle.storeStoreFence();
            executor.execute(rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0);
        }
    }
}
