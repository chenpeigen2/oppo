package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.node.LayoutModifierNodeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeadsUpLayoutNode$headsUpHeightChangedListener$1 implements Runnable {
    public /* synthetic */ HeadsUpLayoutNode this$0;

    @Override // java.lang.Runnable
    public final void run() {
        HeadsUpLayoutNode headsUpLayoutNode = this.this$0;
        if (headsUpLayoutNode.isAttached) {
            LayoutModifierNodeKt.invalidateMeasurement(headsUpLayoutNode);
        }
    }
}
