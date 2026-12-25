package com.android.systemui.statusbar.chips.ui.viewmodel;

import android.view.View;
import com.android.systemui.statusbar.chips.ui.OplusChipBackgroundAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OplusOngoingActivityChipViewModel$Companion$showOplusDialog$dialog$1 implements Runnable {
    public /* synthetic */ OplusChipBackgroundAnimator $chipBackgroundAnimator;
    public /* synthetic */ View $chipBackgroundView;

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.$chipBackgroundView;
        if (view != null) {
            this.$chipBackgroundAnimator.startTransitionAnimation(view, true);
        }
    }
}
