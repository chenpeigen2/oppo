package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.phone.CentralSurfacesImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class CentralSurfacesImpl$10$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CentralSurfacesImpl.AnonymousClass10 f$0;

    public /* synthetic */ CentralSurfacesImpl$10$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        CentralSurfacesImpl.AnonymousClass10 anonymousClass10 = this.f$0;
        switch (i) {
            case 0:
                CentralSurfacesImpl centralSurfacesImpl = anonymousClass10.this$0;
                centralSurfacesImpl.mCommandQueueCallbacks.onCameraLaunchGestureDetected(centralSurfacesImpl.mLastCameraLaunchSource);
                break;
            case 1:
                anonymousClass10.this$0.mCommandQueueCallbacks.onWalletLaunchGestureDetected();
                break;
            default:
                anonymousClass10.this$0.mCommandQueueCallbacks.onEmergencyActionLaunchGestureDetected();
                break;
        }
    }
}
