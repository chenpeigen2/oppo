package com.android.systemui.controls.controller;

import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ControlsControllerImpl$listingCallback$1 implements ControlsListingController.ControlsListingCallback {
    public /* synthetic */ ControlsControllerImpl this$0;

    @Override // com.android.systemui.controls.management.ControlsListingController.ControlsListingCallback
    public final void onServicesUpdated(List list) {
        ControlsControllerImpl controlsControllerImpl = this.this$0;
        DelayableExecutor delayableExecutor = controlsControllerImpl.executor;
        ControlsControllerImpl.RunnableC13011 runnableC13011 = new ControlsControllerImpl.RunnableC13011(2);
        runnableC13011.$componentName = list;
        runnableC13011.this$0 = controlsControllerImpl;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(runnableC13011);
    }
}
