package com.oplus.systemui.subdisplay.aod.fullscreen;

import com.oplus.systemui.aod.display.AODDisplayUtil;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodSubFullscreenController$mUpdateCallback$1 implements Consumer {
    public /* synthetic */ AodSubFullscreenController this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 2) {
            AodSubFullscreenController.access$hideFullscreen(this.this$0);
            return;
        }
        if (num != null && num.intValue() == 1) {
            AodSubFullscreenController.access$showFullscreen(this.this$0);
            return;
        }
        if (num != null && num.intValue() == 3) {
            AodSubFullscreenController.access$hideAndResetState(this.this$0);
            return;
        }
        if (num != null && num.intValue() == 4) {
            this.this$0.requestDoze(1000);
            return;
        }
        if (num != null && num.intValue() == 5) {
            AodSubFullscreenController aodSubFullscreenController = this.this$0;
            aodSubFullscreenController.mDreamingStarted = false;
            AODDisplayUtil aODDisplayUtil = aodSubFullscreenController.mAODDisplayUtil;
            if (aODDisplayUtil == null) {
                aODDisplayUtil = null;
            }
            aODDisplayUtil.requestScreenState(1, 1000, "AodSubFullscreenController");
        }
    }
}
