package com.android.systemui.shared.rotation;

import com.android.systemui.shared.rotation.RotationButtonController;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ RotationButtonController.TaskStackListenerImpl f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        RotationButtonController.TaskStackListenerImpl taskStackListenerImpl = this.f$0;
        int i = this.f$1;
        Optional map = Optional.ofNullable(ActivityManagerWrapper.getInstance()).map(new RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda4());
        RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda5 rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda5 = new RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda5();
        rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda5.f$0 = taskStackListenerImpl;
        rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda5.f$1 = i;
        VarHandle.storeStoreFence();
        map.ifPresent(rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda5);
    }
}
