package com.android.wm.shell.common.split;

import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SplitDecorManagerExt$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitDecorManagerExt f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ SplitDecorManagerExt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$showGaussianScreenshot$2((HardwareBuffer) this.f$1);
                break;
            default:
                this.f$0.lambda$takeScreenshotIfNeed$1((Bitmap) this.f$1);
                break;
        }
    }
}
