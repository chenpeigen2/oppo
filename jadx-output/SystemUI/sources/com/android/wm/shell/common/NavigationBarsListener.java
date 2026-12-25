package com.android.wm.shell.common;

import android.graphics.Insets;
import android.graphics.Rect;
import android.view.InsetsState;
import android.view.WindowInsets;
import com.android.wm.shell.common.DisplayInsetsController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class NavigationBarsListener implements DisplayInsetsController.OnInsetsChangedListener {
    private final DisplayController displayController;
    private final int displayId;
    private Insets oldInsets = Insets.NONE;

    public NavigationBarsListener(DisplayController displayController, int i) {
        this.displayController = displayController;
        this.displayId = i;
    }

    private final Insets getNavigationBarsInsets(InsetsState insetsState) {
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(this.displayId);
        if (displayLayout == null) {
            return Insets.NONE;
        }
        Rect rect = new Rect(0, 0, displayLayout.width(), displayLayout.height());
        return insetsState.calculateInsets(rect, rect, WindowInsets.Type.navigationBars(), true);
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
    public void insetsChanged(InsetsState insetsState) {
        Insets navigationBarsInsets = getNavigationBarsInsets(insetsState);
        if (Intrinsics.areEqual(navigationBarsInsets, this.oldInsets)) {
            navigationBarsInsets = null;
        }
        if (navigationBarsInsets != null) {
            this.oldInsets = navigationBarsInsets;
            onNavigationBarsVisibilityChanged(navigationBarsInsets);
        }
    }

    public abstract void onNavigationBarsVisibilityChanged(Insets insets);
}
