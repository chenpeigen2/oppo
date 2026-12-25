package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import com.android.internal.graphics.drawable.BackgroundBlurDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceEntryIconViewBinder$bind$layoutChangeListener$1 implements View.OnLayoutChangeListener {
    public static final DeviceEntryIconViewBinder$bind$layoutChangeListener$1 INSTANCE = new DeviceEntryIconViewBinder$bind$layoutChangeListener$1();

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        BackgroundBlurDrawable background;
        int i9 = i3 - i;
        int i10 = i4 - i2;
        if (i10 <= 0 || i9 <= 0) {
            return;
        }
        if ((i10 == i8 - i6 && i9 == i5 - i7) || view == null || (background = view.getBackground()) == null || !(background instanceof BackgroundBlurDrawable)) {
            return;
        }
        background.setCornerRadius(Math.min(i10, i9) / 2.0f);
    }
}
