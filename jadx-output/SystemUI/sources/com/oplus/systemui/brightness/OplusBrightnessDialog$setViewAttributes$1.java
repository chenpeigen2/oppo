package com.oplus.systemui.brightness;

import android.graphics.Rect;
import android.view.View;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBrightnessDialog$setViewAttributes$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ Rect $bounds;
    public /* synthetic */ int $horizontalMargin;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Rect rect = this.$bounds;
        int i9 = this.$horizontalMargin;
        rect.set(-i9, 0, (i3 - i) + i9, i4 - i2);
        view.setSystemGestureExclusionRects(CollectionsKt__CollectionsJVMKt.listOf(this.$bounds));
    }
}
