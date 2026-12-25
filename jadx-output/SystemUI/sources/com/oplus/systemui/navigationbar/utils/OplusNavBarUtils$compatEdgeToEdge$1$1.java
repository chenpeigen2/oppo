package com.oplus.systemui.navigationbar.utils;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNavBarUtils$compatEdgeToEdge$1$1 implements View.OnApplyWindowInsetsListener {
    public static final OplusNavBarUtils$compatEdgeToEdge$1$1 INSTANCE = new OplusNavBarUtils$compatEdgeToEdge$1$1();

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Insets insets = windowInsets.getInsets(647);
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return WindowInsets.CONSUMED;
    }
}
