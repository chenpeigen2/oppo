package com.oplusos.systemui.keyguard.attention;

import com.aiunit.aon.AON.FaceGaze;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AONAttentionService$initVisionUnitIfNeed$1$onServiceConnect$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AONAttentionService$initVisionUnitIfNeed$1 this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                AONAttentionService aONAttentionService = this.this$0.this$0;
                aONAttentionService.mIsServiceConnect = true;
                FaceGaze faceGaze = aONAttentionService.mFaceGaze;
                if (faceGaze != null) {
                    faceGaze.prepareService();
                }
                aONAttentionService.registerAndStartCamera();
                break;
            default:
                AONAttentionService aONAttentionService2 = this.this$0.this$0;
                aONAttentionService2.mIsServiceConnect = false;
                aONAttentionService2.unregisterAndStopCamera("onServiceDisconnect");
                aONAttentionService2.destroyFaceGaze();
                break;
        }
    }
}
