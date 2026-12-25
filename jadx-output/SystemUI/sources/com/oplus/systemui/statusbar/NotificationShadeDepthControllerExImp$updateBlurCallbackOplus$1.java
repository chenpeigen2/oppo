package com.oplus.systemui.statusbar;

import android.view.Choreographer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationShadeDepthControllerExImp$updateBlurCallbackOplus$1 implements Choreographer.FrameCallback {
    public /* synthetic */ NotificationShadeDepthControllerExImp this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.this$0.getController().setUpdateScheduled(false);
        NotificationShadeDepthControllerExImp.access$updateWallpaperZoom(this.this$0);
    }
}
