package com.android.systemui.controls.management;

import com.android.systemui.controls.management.ControlsListingController;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppAdapter$callback$1 implements ControlsListingController.ControlsListingCallback {
    public /* synthetic */ Executor $backgroundExecutor;
    public /* synthetic */ Executor $uiExecutor;
    public /* synthetic */ AppAdapter this$0;

    @Override // com.android.systemui.controls.management.ControlsListingController.ControlsListingCallback
    public final void onServicesUpdated(List list) {
        Executor executor = this.$backgroundExecutor;
        AppAdapter appAdapter = this.this$0;
        Executor executor2 = this.$uiExecutor;
        AppAdapter$callback$1$onServicesUpdated$1 appAdapter$callback$1$onServicesUpdated$1 = new AppAdapter$callback$1$onServicesUpdated$1();
        appAdapter$callback$1$onServicesUpdated$1.this$0 = appAdapter;
        appAdapter$callback$1$onServicesUpdated$1.$serviceInfos = list;
        appAdapter$callback$1$onServicesUpdated$1.$uiExecutor = executor2;
        VarHandle.storeStoreFence();
        executor.execute(appAdapter$callback$1$onServicesUpdated$1);
    }
}
