package com.oplus.systemui.keyguard.clockstyle;

import android.view.Display;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardStyleClockControllerImpl$hdrSdrRatioChangedListener$1 implements Consumer {
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.this$0.handleHdrSdrRatioChanged(((Display) obj).getHdrSdrRatio(), "listener");
    }
}
