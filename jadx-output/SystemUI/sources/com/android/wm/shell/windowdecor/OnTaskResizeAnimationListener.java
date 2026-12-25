package com.android.wm.shell.windowdecor;

import android.graphics.Rect;
import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface OnTaskResizeAnimationListener {
    void onAnimationEnd(int i);

    boolean onAnimationStart(int i, SurfaceControl.Transaction transaction, Rect rect);

    boolean onBoundsChange(int i, SurfaceControl.Transaction transaction, Rect rect);
}
