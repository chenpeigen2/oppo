package com.android.systemui.clipboardoverlay;

import com.android.systemui.clipboardoverlay.ClipboardOverlayController;
import com.android.systemui.screenshot.TimeoutHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardOverlayController$$ExternalSyntheticLambda13 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((TimeoutHandler) obj).resetTimeout();
                break;
            default:
                ((ClipboardOverlayController.AnonymousClass4) obj).this$0.animateIn();
                break;
        }
    }
}
