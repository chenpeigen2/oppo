package com.android.wm.shell.transition;

import android.view.SurfaceControl;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AdaptiveSmoothShellAnimManager$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ AppSelfRotationAnimation f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ Consumer f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        AdaptiveSmoothShellAnimManager.lambda$startRotationAnimation$0(this.f$0, this.f$1, this.f$2, (WindowAnimation) obj);
    }
}
