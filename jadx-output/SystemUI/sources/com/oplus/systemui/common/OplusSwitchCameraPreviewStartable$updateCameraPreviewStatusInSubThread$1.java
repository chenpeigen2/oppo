package com.oplus.systemui.common;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSwitchCameraPreviewStartable$updateCameraPreviewStatusInSubThread$1 implements Runnable {
    public /* synthetic */ boolean $enable;
    public /* synthetic */ int $scene;
    public /* synthetic */ long $timestamp;
    public /* synthetic */ OplusSwitchCameraPreviewStartable this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.updateCameraPreviewStatus(this.$scene, this.$timestamp, this.$enable);
    }
}
