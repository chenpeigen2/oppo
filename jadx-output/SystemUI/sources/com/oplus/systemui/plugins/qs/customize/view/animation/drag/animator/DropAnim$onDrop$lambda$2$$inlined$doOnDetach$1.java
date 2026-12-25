package com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator;

import android.view.GhostView;
import android.view.View;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DropAnim$onDrop$lambda$2$$inlined$doOnDetach$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ View $this_doOnDetach;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.$this_doOnDetach.removeOnAttachStateChangeListener(this);
        LogUtil.i$default(LogUtil.TAG_QS, "DropAnim", "onDrop doOnDetach removeGhost " + view, null, 8);
        GhostView.removeGhost(view);
    }
}
