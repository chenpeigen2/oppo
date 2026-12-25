package com.android.wm.shell.common;

import android.graphics.Rect;
import android.view.InsetsSource;
import android.view.InsetsState;
import com.android.wm.shell.common.DisplayInsetsController;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ImeListener implements DisplayInsetsController.OnInsetsChangedListener {
    private final DisplayController displayController;
    private final int displayId;
    private final InsetsState mInsetsState = new InsetsState();
    private final Rect mTmpBounds = new Rect();

    public ImeListener(DisplayController displayController, int i) {
        this.displayController = displayController;
        this.displayId = i;
    }

    private final Pair<Boolean, Integer> getImeVisibilityAndHeight(InsetsState insetsState) {
        InsetsSource insetsSourcePeekSource = insetsState.peekSource(InsetsSource.ID_IME);
        Rect frame = (insetsSourcePeekSource == null || !insetsSourcePeekSource.isVisible()) ? null : insetsSourcePeekSource.getFrame();
        return new Pair<>(Boolean.valueOf(insetsSourcePeekSource != null ? insetsSourcePeekSource.isVisible() : false), Integer.valueOf(frame != null ? this.mTmpBounds.bottom - frame.top : 0));
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
    public void insetsChanged(InsetsState insetsState) {
        DisplayLayout displayLayout;
        if (Intrinsics.areEqual(this.mInsetsState, insetsState) || (displayLayout = this.displayController.getDisplayLayout(this.displayId)) == null) {
            return;
        }
        displayLayout.getStableBounds(this.mTmpBounds);
        Pair<Boolean, Integer> imeVisibilityAndHeight = getImeVisibilityAndHeight(this.mInsetsState);
        boolean zBooleanValue = ((Boolean) imeVisibilityAndHeight.component1()).booleanValue();
        int iIntValue = ((Number) imeVisibilityAndHeight.component2()).intValue();
        Pair<Boolean, Integer> imeVisibilityAndHeight2 = getImeVisibilityAndHeight(insetsState);
        boolean zBooleanValue2 = ((Boolean) imeVisibilityAndHeight2.component1()).booleanValue();
        int iIntValue2 = ((Number) imeVisibilityAndHeight2.component2()).intValue();
        this.mInsetsState.set(insetsState, true);
        if (zBooleanValue == zBooleanValue2 && iIntValue == iIntValue2) {
            return;
        }
        onImeVisibilityChanged(zBooleanValue2, iIntValue2);
    }

    public abstract void onImeVisibilityChanged(boolean z, int i);
}
