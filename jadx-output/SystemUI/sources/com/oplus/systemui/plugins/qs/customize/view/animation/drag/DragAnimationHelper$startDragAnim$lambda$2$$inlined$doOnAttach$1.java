package com.oplus.systemui.plugins.qs.customize.view.animation.drag;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DragAnimationHelper$startDragAnim$lambda$2$$inlined$doOnAttach$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ Function0 $dragViewReady$inlined;
    public /* synthetic */ View $this_doOnAttach;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.$this_doOnAttach.removeOnAttachStateChangeListener(this);
        Function0 function0 = this.$dragViewReady$inlined;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
