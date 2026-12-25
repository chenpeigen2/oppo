package com.oplus.systemui.plugins.qs.customize.view.tile;

import android.view.View;
import android.view.ViewParent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSThreeStageLayout$checkLongPress$1 implements Runnable {
    public /* synthetic */ OplusQSThreeStageLayout this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusQSThreeStageLayout oplusQSThreeStageLayout = this.this$0;
        oplusQSThreeStageLayout.isLongPressTriggered = true;
        View.OnLongClickListener onLongClickListener = oplusQSThreeStageLayout.onLongClickListener;
        if (onLongClickListener != null) {
            onLongClickListener.onLongClick(this.this$0);
        }
        this.this$0.performHapticFeedback(0);
        ViewParent parent = this.this$0.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }
}
