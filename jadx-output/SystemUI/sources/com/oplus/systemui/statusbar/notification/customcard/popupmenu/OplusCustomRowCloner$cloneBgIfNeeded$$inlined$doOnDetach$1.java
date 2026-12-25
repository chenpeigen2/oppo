package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.view.View;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCustomRowCloner$cloneBgIfNeeded$$inlined$doOnDetach$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ OplusCustomViewRoundClipView $this_cloneBgIfNeeded$inlined;
    public /* synthetic */ OplusCustomViewRoundClipView $this_doOnDetach;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.$this_doOnDetach.removeOnAttachStateChangeListener(this);
        if (this.$this_cloneBgIfNeeded$inlined.getBackground() instanceof AutoBlurDrawable) {
            this.$this_cloneBgIfNeeded$inlined.setBackground(null);
        }
    }
}
