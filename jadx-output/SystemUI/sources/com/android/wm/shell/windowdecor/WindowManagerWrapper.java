package com.android.wm.shell.windowdecor;

import android.view.View;
import android.view.WindowManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WindowManagerWrapper {
    private WindowManager windowManager;

    public WindowManagerWrapper(WindowManager windowManager) {
        this.windowManager = windowManager;
    }

    public final void addView(View view, WindowManager.LayoutParams layoutParams) {
        this.windowManager.addView(view, layoutParams);
    }

    public final void removeViewImmediate(View view) {
        this.windowManager.removeViewImmediate(view);
    }

    public final void updateViewLayout(View view, WindowManager.LayoutParams layoutParams) {
        this.windowManager.updateViewLayout(view, layoutParams);
    }

    public final void updateWindowManager(WindowManager windowManager) {
        this.windowManager = windowManager;
    }
}
