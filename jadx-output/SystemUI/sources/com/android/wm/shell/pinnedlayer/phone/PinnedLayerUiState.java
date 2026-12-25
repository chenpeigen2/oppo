package com.android.wm.shell.pinnedlayer.phone;

import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.windowdecor.OnTaskResizeAnimationListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PinnedLayerUiState {
    private OnTaskResizeAnimationListener resizeAnimationListener;

    public final void onResizeMoveEnded(int i) {
        OnTaskResizeAnimationListener onTaskResizeAnimationListener = this.resizeAnimationListener;
        if (onTaskResizeAnimationListener != null) {
            onTaskResizeAnimationListener.onAnimationEnd(i);
        }
    }

    public final boolean onResizeMoveStarted(int i, SurfaceControl.Transaction transaction, Rect rect) {
        OnTaskResizeAnimationListener onTaskResizeAnimationListener = this.resizeAnimationListener;
        if (onTaskResizeAnimationListener != null) {
            return onTaskResizeAnimationListener.onAnimationStart(i, transaction, rect);
        }
        return false;
    }

    public final boolean onResizeMoveUpdated(int i, SurfaceControl.Transaction transaction, Rect rect) {
        OnTaskResizeAnimationListener onTaskResizeAnimationListener = this.resizeAnimationListener;
        if (onTaskResizeAnimationListener != null) {
            return onTaskResizeAnimationListener.onBoundsChange(i, transaction, rect);
        }
        return false;
    }

    public final void setOnTaskResizeAnimationListener(OnTaskResizeAnimationListener onTaskResizeAnimationListener) {
        this.resizeAnimationListener = onTaskResizeAnimationListener;
    }
}
