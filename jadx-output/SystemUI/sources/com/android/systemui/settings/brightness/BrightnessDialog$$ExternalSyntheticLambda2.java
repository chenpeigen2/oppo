package com.android.systemui.settings.brightness;

import android.graphics.Rect;
import android.view.View;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BrightnessDialog$$ExternalSyntheticLambda2 implements View.OnLayoutChangeListener {
    public /* synthetic */ Rect f$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.f$0;
        int i9 = BrightnessDialog.DIALOG_TIMEOUT_MILLIS;
        rect.set(0, 0, i3 - i, i4 - i2);
        view.setSystemGestureExclusionRects(List.of(rect));
    }
}
