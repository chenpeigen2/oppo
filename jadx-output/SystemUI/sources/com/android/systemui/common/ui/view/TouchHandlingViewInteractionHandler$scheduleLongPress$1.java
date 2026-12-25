package com.android.systemui.common.ui.view;

import com.android.systemui.log.TouchHandlingViewLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TouchHandlingViewInteractionHandler$scheduleLongPress$1 implements Runnable {
    public /* synthetic */ int $x;
    public /* synthetic */ int $y;
    public /* synthetic */ TouchHandlingViewInteractionHandler this$0;

    @Override // java.lang.Runnable
    public final void run() {
        TouchHandlingViewLogger logger = this.this$0.getLogger();
        if (logger != null) {
            logger.longPressTriggered();
        }
        TouchHandlingViewInteractionHandler.access$dispatchLongPress(this.this$0, this.$x, this.$y);
    }
}
