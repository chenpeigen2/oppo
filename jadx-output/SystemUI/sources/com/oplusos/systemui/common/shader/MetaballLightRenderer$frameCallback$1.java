package com.oplusos.systemui.common.shader;

import android.view.Choreographer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MetaballLightRenderer$frameCallback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ MetaballLightRenderer this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        MetaballLightRenderer metaballLightRenderer = this.this$0;
        if (metaballLightRenderer.isAnimating && metaballLightRenderer.isVisible && metaballLightRenderer.hostView.isAttachedToWindow()) {
            this.this$0.hostView.invalidate();
            this.this$0.scheduleNextFrame();
        }
    }
}
