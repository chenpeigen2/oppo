package com.oplus.flashback.manager;

import android.view.Choreographer;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DragViewHelper$$ExternalSyntheticLambda0 implements Choreographer.FrameCallback {
    public /* synthetic */ View f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        View view = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        view.setTranslationX(f + DisplayConfigurationManager.getArrowWidth());
        view.setTranslationY(f2);
    }
}
