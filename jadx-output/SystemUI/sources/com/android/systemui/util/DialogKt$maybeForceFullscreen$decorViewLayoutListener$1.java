package com.android.systemui.util;

import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.android.systemui.animation.view.LaunchableFrameLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DialogKt$maybeForceFullscreen$decorViewLayoutListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ LaunchableFrameLayout $dialogContentWithBackground;
    public /* synthetic */ Window $window;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.$window.getAttributes().width == -1 && this.$window.getAttributes().height == -1) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.$dialogContentWithBackground.getLayoutParams();
        layoutParams.width = this.$window.getAttributes().width;
        layoutParams.height = this.$window.getAttributes().height;
        this.$dialogContentWithBackground.setLayoutParams(layoutParams);
        this.$window.setLayout(-1, -1);
    }
}
