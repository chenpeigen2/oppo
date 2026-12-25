package com.android.wm.shell.transition;

import android.view.SurfaceControl;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DefaultTransitionHandler$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ DefaultTransitionHandler f$0;
    public /* synthetic */ WindowThumbnail f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;
    public /* synthetic */ Consumer f$3;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.lambda$startThumbnailAnimation$8(this.f$1, this.f$2, this.f$3, (WindowAnimation) obj);
    }
}
