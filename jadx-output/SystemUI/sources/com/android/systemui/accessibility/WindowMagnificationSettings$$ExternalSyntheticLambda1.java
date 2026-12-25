package com.android.systemui.accessibility;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WindowMagnificationSettings$$ExternalSyntheticLambda1 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ WindowMagnificationSettings f$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        WindowMagnificationSettings windowMagnificationSettings = this.f$0;
        WindowMagnificationSettings$$ExternalSyntheticLambda5 windowMagnificationSettings$$ExternalSyntheticLambda5 = windowMagnificationSettings.mWindowInsetChangeRunnable;
        if (windowMagnificationSettings.mSettingView.isAttachedToWindow() && !windowMagnificationSettings.mSettingView.getHandler().hasCallbacks(windowMagnificationSettings$$ExternalSyntheticLambda5)) {
            windowMagnificationSettings.mSettingView.getHandler().post(windowMagnificationSettings$$ExternalSyntheticLambda5);
        }
        return view.onApplyWindowInsets(windowInsets);
    }
}
