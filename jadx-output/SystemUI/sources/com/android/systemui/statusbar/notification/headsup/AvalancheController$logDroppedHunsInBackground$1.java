package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.statusbar.notification.headsup.AvalancheController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AvalancheController$logDroppedHunsInBackground$1 implements Runnable {
    public /* synthetic */ int $numDropped;
    public /* synthetic */ AvalancheController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        if (1 > this.$numDropped) {
            return;
        }
        while (true) {
            this.this$0.uiEventLogger.log(AvalancheController.ThrottleEvent.AVALANCHE_THROTTLING_HUN_DROPPED);
            if (i == this.$numDropped) {
                return;
            } else {
                i++;
            }
        }
    }
}
