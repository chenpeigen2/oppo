package com.oplus.systemui.media.qsdetail;

import com.android.systemui.media.dialog.MediaSwitchingController;
import com.oplus.systemui.common.dialog.OplusQSDetailDialogProvider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1 implements MediaSwitchingController.Callback {
    public /* synthetic */ MediaSwitchingController $controller;
    public /* synthetic */ OplusExpMediaOutputAdapter $detailAdapter;
    public /* synthetic */ OplusQSDetailDialogProvider $dialogProvider;
    public /* synthetic */ Executor $mainExecutor;

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void dismissDialog() {
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void onDeviceListChanged() {
        Executor executor = this.$mainExecutor;
        MediaSwitchingController mediaSwitchingController = this.$controller;
        OplusExpMediaOutputAdapter oplusExpMediaOutputAdapter = this.$detailAdapter;
        OplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onDeviceListChanged$1 oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onDeviceListChanged$1 = new OplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onDeviceListChanged$1();
        oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onDeviceListChanged$1.$controller = mediaSwitchingController;
        oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onDeviceListChanged$1.$detailAdapter = oplusExpMediaOutputAdapter;
        VarHandle.storeStoreFence();
        executor.execute(oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onDeviceListChanged$1);
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void onMediaChanged() {
        Executor executor = this.$mainExecutor;
        OplusExpMediaOutputAdapter oplusExpMediaOutputAdapter = this.$detailAdapter;
        OplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onMediaChanged$1 oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onMediaChanged$1 = new OplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onMediaChanged$1(0);
        oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onMediaChanged$1.$detailAdapter = oplusExpMediaOutputAdapter;
        VarHandle.storeStoreFence();
        executor.execute(oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onMediaChanged$1);
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void onMediaStoppedOrPaused() {
        Executor executor = this.$mainExecutor;
        OplusQSDetailDialogProvider oplusQSDetailDialogProvider = this.$dialogProvider;
        OplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onMediaChanged$1 oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onMediaChanged$1 = new OplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onMediaChanged$1(2);
        oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onMediaChanged$1.$detailAdapter = oplusQSDetailDialogProvider;
        VarHandle.storeStoreFence();
        executor.execute(oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onMediaChanged$1);
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void onQuickAccessButtonsChanged() {
    }

    @Override // com.android.systemui.media.dialog.MediaSwitchingController.Callback
    public final void onRouteChanged() {
        Executor executor = this.$mainExecutor;
        OplusExpMediaOutputAdapter oplusExpMediaOutputAdapter = this.$detailAdapter;
        OplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onMediaChanged$1 oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onMediaChanged$1 = new OplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onMediaChanged$1(1);
        oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onMediaChanged$1.$detailAdapter = oplusExpMediaOutputAdapter;
        VarHandle.storeStoreFence();
        executor.execute(oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1$onMediaChanged$1);
    }
}
