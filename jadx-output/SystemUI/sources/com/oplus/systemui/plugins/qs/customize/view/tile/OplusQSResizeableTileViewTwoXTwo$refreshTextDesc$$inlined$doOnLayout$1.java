package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.view.View;
import android.widget.TextSwitcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSResizeableTileViewTwoXTwo$refreshTextDesc$$inlined$doOnLayout$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ boolean $isOpen$inlined;
    public /* synthetic */ OplusQSResizeableTileViewTwoXTwo this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        float measuredHeight = this.this$0.labelDesc.getMeasuredHeight() / 2.0f;
        this.this$0.labelTitle.setTranslationY(this.$isOpen$inlined ? 0.0f : measuredHeight);
        TextSwitcher textSwitcher = this.this$0.labelDesc;
        if (this.$isOpen$inlined) {
            measuredHeight = 0.0f;
        }
        textSwitcher.setTranslationY(measuredHeight);
        this.this$0.labelDesc.setAlpha(this.$isOpen$inlined ? 1.0f : 0.0f);
    }
}
