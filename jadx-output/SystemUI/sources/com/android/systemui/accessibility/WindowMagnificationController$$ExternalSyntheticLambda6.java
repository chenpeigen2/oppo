package com.android.systemui.accessibility;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WindowMagnificationController$$ExternalSyntheticLambda6 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ WindowMagnificationController f$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        WindowMagnificationController windowMagnificationController = this.f$0;
        if (!windowMagnificationController.mHandler.hasCallbacks(windowMagnificationController.mWindowInsetChangeRunnable)) {
            windowMagnificationController.mHandler.post(windowMagnificationController.mWindowInsetChangeRunnable);
        }
        return view.onApplyWindowInsets(windowInsets);
    }
}
