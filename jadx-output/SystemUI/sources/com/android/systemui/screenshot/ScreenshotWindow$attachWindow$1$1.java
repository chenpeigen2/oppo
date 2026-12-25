package com.android.systemui.screenshot;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotWindow$attachWindow$1$1 implements View.OnApplyWindowInsetsListener {
    public static final ScreenshotWindow$attachWindow$1$1 INSTANCE = new ScreenshotWindow$attachWindow$1$1();

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        return WindowInsets.CONSUMED;
    }
}
