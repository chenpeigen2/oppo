package com.oplus.systemui.qs.base.widget;

import android.view.View;
import com.oplus.systemui.qs.base.widget.QsViewOutlineProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QsViewOutlineProvider$QsViewBaseOutlineProvider$invalidateOutlineRunnable$1 implements Runnable {
    public /* synthetic */ View $hostView;
    public /* synthetic */ QsViewOutlineProvider.QsViewBaseOutlineProvider this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.$hostView.invalidateOutline();
        this.this$0.refreshSmoothRound();
    }
}
