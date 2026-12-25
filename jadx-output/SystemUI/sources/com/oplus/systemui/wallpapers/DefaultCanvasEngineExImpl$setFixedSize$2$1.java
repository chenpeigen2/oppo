package com.oplus.systemui.wallpapers;

import android.view.SurfaceHolder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DefaultCanvasEngineExImpl$setFixedSize$2$1 implements Runnable {
    public /* synthetic */ SurfaceHolder $surfaceHolder;
    public /* synthetic */ float $targetWidth;
    public /* synthetic */ DefaultCanvasEngineExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        DefaultCanvasEngineExImpl defaultCanvasEngineExImpl = this.this$0;
        defaultCanvasEngineExImpl.updateRequestSurfaceSize(this.$surfaceHolder, (int) this.$targetWidth, defaultCanvasEngineExImpl.mLastBounds.height());
    }
}
