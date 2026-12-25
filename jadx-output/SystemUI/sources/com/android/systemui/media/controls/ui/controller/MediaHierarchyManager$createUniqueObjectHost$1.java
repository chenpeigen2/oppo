package com.android.systemui.media.controls.ui.controller;

import android.view.View;
import android.view.ViewGroupOverlay;
import com.android.systemui.util.animation.UniqueObjectHostView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaHierarchyManager$createUniqueObjectHost$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ UniqueObjectHostView $viewHost;
    public /* synthetic */ MediaHierarchyManager this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        if (this.this$0.rootOverlay == null) {
            this.this$0.rootView = this.$viewHost.getViewRootImpl().getView();
            MediaHierarchyManager mediaHierarchyManager = this.this$0;
            View view2 = mediaHierarchyManager.rootView;
            view2.getClass();
            mediaHierarchyManager.rootOverlay = (ViewGroupOverlay) view2.getOverlay();
        }
        this.$viewHost.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
