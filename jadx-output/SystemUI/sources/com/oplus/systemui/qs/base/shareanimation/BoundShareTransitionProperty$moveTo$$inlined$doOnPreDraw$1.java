package com.oplus.systemui.qs.base.shareanimation;

import android.graphics.Rect;
import android.view.ViewGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BoundShareTransitionProperty$moveTo$$inlined$doOnPreDraw$1 implements Runnable {
    public /* synthetic */ BoundShareTransitionProperty $copied$inlined;
    public /* synthetic */ ViewGroup $newTargetViewHost$inlined;
    public /* synthetic */ BoundShareTransitionProperty this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = (Rect) this.this$0.getSavedValueWhenEnd();
        if (rect == null) {
            return;
        }
        this.$copied$inlined.setValue(this.this$0.tryMinusBoundsDiff(this.$newTargetViewHost$inlined, rect));
    }
}
