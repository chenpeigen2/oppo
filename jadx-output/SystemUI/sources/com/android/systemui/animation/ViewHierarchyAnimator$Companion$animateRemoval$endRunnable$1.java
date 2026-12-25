package com.android.systemui.animation;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ViewHierarchyAnimator$Companion$animateRemoval$endRunnable$1 implements Runnable {
    public /* synthetic */ Runnable $onAnimationEnd;
    public /* synthetic */ ViewGroup $parent;
    public /* synthetic */ View $rootView;
    public /* synthetic */ boolean $viewHasSiblings;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.$viewHasSiblings;
        ViewGroup viewGroup = this.$parent;
        if (z) {
            viewGroup.getOverlay().remove(this.$rootView);
        } else {
            viewGroup.removeView(this.$rootView);
        }
        Runnable runnable = this.$onAnimationEnd;
        if (runnable != null) {
            runnable.run();
        }
    }
}
