package com.android.systemui.accessibility;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MagnificationModeSwitch$$ExternalSyntheticLambda3 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ MagnificationModeSwitch f$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        MagnificationModeSwitch magnificationModeSwitch = this.f$0;
        if (!magnificationModeSwitch.mImageView.getHandler().hasCallbacks(magnificationModeSwitch.mWindowInsetChangeRunnable)) {
            magnificationModeSwitch.mImageView.getHandler().post(magnificationModeSwitch.mWindowInsetChangeRunnable);
        }
        return view.onApplyWindowInsets(windowInsets);
    }
}
