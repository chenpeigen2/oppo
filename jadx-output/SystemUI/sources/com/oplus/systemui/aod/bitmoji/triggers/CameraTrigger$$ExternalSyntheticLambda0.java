package com.oplus.systemui.aod.bitmoji.triggers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class CameraTrigger$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ CameraTrigger f$0;

    @Override // java.lang.Runnable
    public final void run() {
        CameraTrigger cameraTrigger = this.f$0;
        cameraTrigger.mCameraManager.registerAvailabilityCallback(cameraTrigger.mCameraCallback, cameraTrigger.mBitmojiManager.getHandler());
    }
}
