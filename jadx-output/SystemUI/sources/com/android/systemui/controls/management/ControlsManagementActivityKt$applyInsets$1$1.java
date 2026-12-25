package com.android.systemui.controls.management;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsManagementActivityKt$applyInsets$1$1 implements View.OnApplyWindowInsetsListener {
    public static final ControlsManagementActivityKt$applyInsets$1$1 INSTANCE = new ControlsManagementActivityKt$applyInsets$1$1();

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return WindowInsets.CONSUMED;
    }
}
