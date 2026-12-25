package com.oplus.systemui.media.qsdetail;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.media.MediaSwitchingDialogEx;
import com.android.systemui.media.dialog.MediaSwitchingController;
import com.oplus.systemui.common.dialog.OplusQSDetailDialogProvider;
import com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog;
import com.oplus.systemui.media.output.OplusMediaOutputPageController;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor;
import com.oplus.systemui.volume.manager.VolumeManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaSwitchingDialog extends MediaSwitchingDialogEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusMediaSwitchingDialog";
    private final Executor backgroundExecutor;
    private final Context context;
    private final OplusMediaSwitchingDialog$enableVolumeDialogCallBack$1 enableVolumeDialogCallBack;
    public boolean isShowing$1;
    private DialogLifeCycleCallback lifecycleListener;
    private final OplusMediaOutputPageController mediaOutputPageController;
    private final OplusQSDetailInteractor.Factory qsDetailInteractorFactory;
    private final VolumeManager volumeManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void setShowing(boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DialogLifeCycleCallback implements OplusThemeSystemUiDialog.ILifeCycleCallback {
        public /* synthetic */ OplusMediaSwitchingDialog this$0;

        @Override // com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog.ILifeCycleCallback
        public final void onStart() {
            this.this$0.setShowing(true);
        }

        @Override // com.oplus.systemui.common.dialog.OplusThemeSystemUiDialog.ILifeCycleCallback
        public final void onStop() {
            this.this$0.setShowing(false);
        }
    }

    public OplusMediaSwitchingDialog(Context context, Executor executor, OplusQSDetailInteractor.Factory factory, OplusMediaOutputPageController oplusMediaOutputPageController, VolumeManager volumeManager) {
        this.context = context;
        this.backgroundExecutor = executor;
        this.qsDetailInteractorFactory = factory;
        this.mediaOutputPageController = oplusMediaOutputPageController;
        this.volumeManager = volumeManager;
        DialogLifeCycleCallback dialogLifeCycleCallback = new DialogLifeCycleCallback();
        dialogLifeCycleCallback.this$0 = this;
        VarHandle.storeStoreFence();
        this.lifecycleListener = dialogLifeCycleCallback;
        this.enableVolumeDialogCallBack = new OplusMediaSwitchingDialog$enableVolumeDialogCallBack$1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setShowing(boolean z) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("isShowing: ", z), null, 8);
        this.isShowing$1 = z;
        VolumeManager volumeManager = this.volumeManager;
        if (z) {
            volumeManager.addCallBack(VolumeManager.INTERCEPT_VOLUME_OUTPUT_TAG, this.enableVolumeDialogCallBack);
        } else {
            volumeManager.removeCallBack(VolumeManager.INTERCEPT_VOLUME_OUTPUT_TAG);
        }
    }

    @Override // com.android.systemui.media.MediaSwitchingDialogEx
    public View showSysUIDetailDialog(MediaSwitchingController mediaSwitchingController, View view, boolean z, boolean z2, boolean z3) throws Resources.NotFoundException {
        Window window;
        this.mediaOutputPageController.setMediaSwitchingController(mediaSwitchingController);
        if (z3 || (!z2 && z)) {
            OplusQSDetailInteractor oplusQSDetailInteractorCreate = this.qsDetailInteractorFactory.create(this.mediaOutputPageController);
            if (!oplusQSDetailInteractorCreate.isShowing()) {
                if (z3) {
                    return oplusQSDetailInteractorCreate.createDialogView(this.context);
                }
                if (!z2 && z) {
                    oplusQSDetailInteractorCreate.show(view);
                }
            }
            return null;
        }
        if (this.isShowing$1) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "showSysUIDetailDialog: isShowing = true", null, 8);
            return null;
        }
        OplusQSDetailDialogProvider oplusQSDetailDialogProvider = new OplusQSDetailDialogProvider(this.context, this.mediaOutputPageController, 0.7f, 8);
        this.mediaOutputPageController.setDialogProvider(oplusQSDetailDialogProvider);
        oplusQSDetailDialogProvider.create(null).addLifeCycleCallback(this.mediaOutputPageController);
        OplusThemeSystemUiDialog oplusThemeSystemUiDialog = oplusQSDetailDialogProvider.get();
        if (oplusThemeSystemUiDialog != null && (window = oplusThemeSystemUiDialog.getWindow()) != null) {
            window.setFlags(1024, 1024);
        }
        OplusThemeSystemUiDialog oplusThemeSystemUiDialog2 = oplusQSDetailDialogProvider.get();
        if (oplusThemeSystemUiDialog2 != null) {
            oplusThemeSystemUiDialog2.addLifeCycleCallback(this.lifecycleListener);
        }
        OplusQSDetailDialogProvider.showDetail$default(oplusQSDetailDialogProvider, view, OplusQSDetailDialogProvider.DialogHeight.CUSTOM, z2, 0, null, null, 120);
        return null;
    }

    @Override // com.android.systemui.media.MediaSwitchingDialogEx
    public View showSysUIExpOutputDialog(MediaSwitchingController mediaSwitchingController, View view, boolean z, boolean z2, boolean z3) throws Resources.NotFoundException {
        Window window;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sb = new StringBuilder("showSysUIExpOutputDialog, controller = ");
            sb.append(mediaSwitchingController);
            sb.append(", isLaunchable = ");
            sb.append(z);
            sb.append(", isFromOutside = ");
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusMediaSwitchingDialog-->", "SystemUi--QuickSettings", sb, z2);
        }
        boolean zIsNeedDarkThemeColor = QsColorUtil.isNeedDarkThemeColor(this.context, false);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("showSysUIExpOutputDialog,  isSeparateDarkThemeColor = ", "OplusMediaSwitchingDialog-->", "SystemUi--QuickSettings", zIsNeedDarkThemeColor);
        }
        Executor executor = (Executor) Dependency.sDependency.getDependencyInner(Dependency.MAIN_EXECUTOR);
        Context context = this.context;
        executor.getClass();
        OplusExpMediaOutputAdapter oplusExpMediaOutputAdapter = new OplusExpMediaOutputAdapter(mediaSwitchingController, context, executor, this.backgroundExecutor);
        OplusQSDetailInteractor oplusQSDetailInteractorCreate = this.qsDetailInteractorFactory.create(oplusExpMediaOutputAdapter);
        OplusQSDetailDialogProvider oplusQSDetailDialogProvider = new OplusQSDetailDialogProvider(this.context, oplusExpMediaOutputAdapter, 0.7f, 8);
        OplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1 oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1 = new OplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1();
        oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1.$mainExecutor = executor;
        oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1.$detailAdapter = oplusExpMediaOutputAdapter;
        oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1.$dialogProvider = oplusQSDetailDialogProvider;
        oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1.$controller = mediaSwitchingController;
        VarHandle.storeStoreFence();
        oplusExpMediaOutputAdapter.setDeviceCallback(oplusMediaSwitchingDialog$showSysUIExpOutputDialog$mDeviceCallback$1);
        if (z3) {
            oplusExpMediaOutputAdapter.onStop();
            oplusExpMediaOutputAdapter.onStart();
            return oplusQSDetailInteractorCreate.createDialogView(this.context);
        }
        if (!z2 && z) {
            oplusQSDetailInteractorCreate.show(view);
            return null;
        }
        if (this.isShowing$1) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, OplusLockIconView$$ExternalSyntheticOutline0.m("showSysUIExpOutputDialog: isFromOutside = ", ", isShowing = true", z2), null, 8);
            return null;
        }
        oplusQSDetailDialogProvider.create(null).addLifeCycleCallback(oplusExpMediaOutputAdapter);
        OplusThemeSystemUiDialog oplusThemeSystemUiDialog = oplusQSDetailDialogProvider.get();
        if (oplusThemeSystemUiDialog != null && (window = oplusThemeSystemUiDialog.getWindow()) != null) {
            window.setFlags(1024, 1024);
        }
        OplusThemeSystemUiDialog oplusThemeSystemUiDialog2 = oplusQSDetailDialogProvider.get();
        if (oplusThemeSystemUiDialog2 != null) {
            oplusThemeSystemUiDialog2.addLifeCycleCallback(this.lifecycleListener);
        }
        OplusQSDetailDialogProvider.showDetail$default(oplusQSDetailDialogProvider, view, OplusQSDetailDialogProvider.DialogHeight.IMMUTABLE_ONE, z2, 0, null, null, 120);
        return null;
    }
}
