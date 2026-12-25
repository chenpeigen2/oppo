package com.android.systemui.lifecycle;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SnapshotViewBindingKt$bindingRoot$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ SnapshotViewBindingRoot $newRoot;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.$newRoot.start();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.$newRoot.stop();
    }
}
