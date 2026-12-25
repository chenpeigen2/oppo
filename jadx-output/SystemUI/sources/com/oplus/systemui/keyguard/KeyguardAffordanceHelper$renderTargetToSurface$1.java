package com.oplus.systemui.keyguard;

import android.graphics.Canvas;
import android.view.SurfaceHolder;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardAffordanceHelper$renderTargetToSurface$1 implements Runnable {
    public /* synthetic */ SurfaceHolder $holder;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ long $sessionId;
    public /* synthetic */ View $target;
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceHolder surfaceHolder;
        Canvas canvasLockCanvas;
        switch (this.$r8$classId) {
            case 0:
                if (this.this$0.isActiveQuickAffordanceSession(this.$sessionId, this.$target)) {
                    KeyguardAffordanceHelper keyguardAffordanceHelper = this.this$0;
                    View view = this.$target;
                    surfaceHolder = this.$holder;
                    if (keyguardAffordanceHelper.hasRedrawnForSnapBack || (canvasLockCanvas = surfaceHolder.lockCanvas()) == null) {
                        return;
                    }
                    try {
                        keyguardAffordanceHelper.drawIconForTransaction(view, canvasLockCanvas);
                        surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
                        keyguardAffordanceHelper.hasRedrawnForSnapBack = true;
                        return;
                    } finally {
                    }
                }
                return;
            default:
                if (this.this$0.isActiveQuickAffordanceSession(this.$sessionId, this.$target)) {
                    KeyguardAffordanceHelper keyguardAffordanceHelper2 = this.this$0;
                    View view2 = this.$target;
                    surfaceHolder = this.$holder;
                    canvasLockCanvas = surfaceHolder.lockCanvas();
                    if (canvasLockCanvas == null) {
                        return;
                    }
                    try {
                        keyguardAffordanceHelper2.drawIconForTransaction(view2, canvasLockCanvas);
                        surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
                        keyguardAffordanceHelper2.hasRedrawnForSnapBack = true;
                        return;
                    } finally {
                    }
                }
                return;
        }
    }
}
