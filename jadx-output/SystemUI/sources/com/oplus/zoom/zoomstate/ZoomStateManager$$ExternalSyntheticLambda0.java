package com.oplus.zoom.zoomstate;

import android.view.SurfaceControl;
import com.android.wm.shell.common.SyncTransactionQueue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomStateManager$$ExternalSyntheticLambda0 implements SyncTransactionQueue.TransactionRunnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZoomStateManager f$0;

    public /* synthetic */ ZoomStateManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
    public final void runWithTransaction(SurfaceControl.Transaction transaction) {
        int i = this.$r8$classId;
        ZoomStateManager zoomStateManager = this.f$0;
        switch (i) {
            case 0:
                zoomStateManager.lambda$setZoomLeashShowInEnd$3(transaction);
                break;
            case 1:
                zoomStateManager.lambda$resizeZoomBound$11(transaction);
                break;
            case 2:
                zoomStateManager.lambda$fullZoom$8(transaction);
                break;
            case 3:
                zoomStateManager.lambda$onChildTaskVisibilityChanged$5(transaction);
                break;
            case 4:
                zoomStateManager.lambda$onChildTaskVisibilityChanged$6(transaction);
                break;
            case 5:
                zoomStateManager.lambda$requestFullZoomFromOutside$9(transaction);
                break;
            case 6:
                zoomStateManager.lambda$setReadyForShadowsRadius$12(transaction);
                break;
            default:
                zoomStateManager.lambda$onChildTaskFocusChanged$7(transaction);
                break;
        }
    }
}
