package com.oplus.flashback.manager.panel;

import android.view.Choreographer;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashViewsWindowManager$2$$ExternalSyntheticLambda0 implements Choreographer.FrameCallback {
    public /* synthetic */ FlashViewsWindowManager.AnonymousClass2 f$0;
    public /* synthetic */ int f$1;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        FlashViewsWindowManager.AnonymousClass2 anonymousClass2 = this.f$0;
        anonymousClass2.this$0.performLongClick(this.f$1);
    }
}
