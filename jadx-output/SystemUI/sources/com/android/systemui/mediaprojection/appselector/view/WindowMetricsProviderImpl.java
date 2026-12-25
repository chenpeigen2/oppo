package com.android.systemui.mediaprojection.appselector.view;

import android.graphics.Insets;
import android.graphics.Rect;
import android.view.WindowInsets;
import android.view.WindowManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WindowMetricsProviderImpl implements WindowMetricsProvider {
    private final WindowManager windowManager;

    public WindowMetricsProviderImpl(WindowManager windowManager) {
        this.windowManager = windowManager;
    }

    @Override // com.android.systemui.mediaprojection.appselector.view.WindowMetricsProvider
    public Insets getCurrentWindowInsets() {
        return this.windowManager.getCurrentWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.tappableElement());
    }

    @Override // com.android.systemui.mediaprojection.appselector.view.WindowMetricsProvider
    public Rect getMaximumWindowBounds() {
        return this.windowManager.getMaximumWindowMetrics().getBounds();
    }
}
