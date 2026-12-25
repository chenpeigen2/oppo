package com.oplus.systemui.volume.view;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusVolumeSideAccessoryButton$notifyBlurReadyIfNeeded$$inlined$doOnLayout$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ OplusVolumeSideAccessoryButton this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Function1 function1;
        view.removeOnLayoutChangeListener(this);
        if (!this.this$0.isAttachedToWindow() || !this.this$0.isShown() || this.this$0.getWidth() <= 0 || this.this$0.getHeight() <= 0 || (function1 = this.this$0.blurReadyCallback) == null) {
            return;
        }
        function1.invoke(this.this$0);
    }
}
