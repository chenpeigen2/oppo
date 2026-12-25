package com.oplus.systemui.plugins.qs.customize.view.animation.pull;

import android.view.View;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.qs.base.widget.recyclerview.StaggeredPagerLayoutManager;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PullAnimationProxy$special$$inlined$doOnAttach$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ COUIRecyclerView $this_doOnAttach;
    public /* synthetic */ PullAnimationProxy this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.$this_doOnAttach.removeOnAttachStateChangeListener(this);
        PullAnimationProxy pullAnimationProxy = this.this$0;
        RecyclerView.LayoutManager layoutManager = pullAnimationProxy.recyclerView.getLayoutManager();
        StaggeredPagerLayoutManager staggeredPagerLayoutManager = layoutManager instanceof StaggeredPagerLayoutManager ? (StaggeredPagerLayoutManager) layoutManager : null;
        if (staggeredPagerLayoutManager != null) {
            pullAnimationProxy.customLayoutManager = staggeredPagerLayoutManager;
        } else {
            Path$$ExternalSyntheticBUOutline0.m("recyclerview layoutManager is not StaggeredPagerLayoutManager");
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
