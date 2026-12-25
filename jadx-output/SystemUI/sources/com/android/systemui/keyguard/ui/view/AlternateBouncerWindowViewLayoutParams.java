package com.android.systemui.keyguard.ui.view;

import android.view.WindowManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AlternateBouncerWindowViewLayoutParams {
    public static final AlternateBouncerWindowViewLayoutParams INSTANCE = new AlternateBouncerWindowViewLayoutParams();

    public final WindowManager.LayoutParams getLayoutParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2009, 16777472, -3);
        layoutParams.setTitle("AlternateBouncerView");
        layoutParams.setFitInsetsTypes(0);
        layoutParams.gravity = 8388659;
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.privateFlags = 536870976;
        layoutParams.accessibilityTitle = " ";
        return layoutParams;
    }
}
