package com.android.systemui.statusbar.layout;

import android.graphics.Insets;
import android.graphics.Rect;
import android.view.DisplayCutout;
import com.android.systemui.statusbar.policy.CallbackController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface StatusBarContentInsetsProvider extends CallbackController {
    Rect getBoundingRectForPrivacyChipForRotation(int i, DisplayCutout displayCutout);

    Rect getStatusBarContentAreaForCurrentRotation();

    Rect getStatusBarContentAreaForRotation(int i);

    Insets getStatusBarContentInsetsForCurrentRotation();

    Insets getStatusBarContentInsetsForRotation(int i);

    int getStatusBarPaddingTop(Integer num);
}
