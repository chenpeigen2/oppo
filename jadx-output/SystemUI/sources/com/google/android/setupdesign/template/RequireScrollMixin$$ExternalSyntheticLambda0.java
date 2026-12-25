package com.google.android.setupdesign.template;

import android.widget.ScrollView;
import com.google.android.setupdesign.GlifLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RequireScrollMixin$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ RequireScrollMixin f$0;

    @Override // java.lang.Runnable
    public final void run() {
        ScrollView scrollView;
        RequireScrollMixin requireScrollMixin = this.f$0;
        GlifLayout glifLayout = requireScrollMixin.templateLayout;
        if (glifLayout == null || (scrollView = glifLayout.getScrollView()) == null || !scrollView.canScrollVertically(1)) {
            if (requireScrollMixin.requiringScrollToBottom) {
                requireScrollMixin.postScrollStateChange(false);
                requireScrollMixin.requiringScrollToBottom = false;
                requireScrollMixin.setEverScrolledToBottom(true);
                return;
            }
            return;
        }
        if (requireScrollMixin.requiringScrollToBottom || requireScrollMixin.everScrolledToBottom) {
            return;
        }
        requireScrollMixin.postScrollStateChange(true);
        requireScrollMixin.requiringScrollToBottom = true;
    }
}
