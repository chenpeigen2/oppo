package com.android.wm.shell.animation;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;
import android.view.View;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SizeChangeAnimation$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ SurfaceControl f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ View f$2;
    public /* synthetic */ SurfaceControl f$3;
    public /* synthetic */ Consumer f$4;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        SizeChangeAnimation.lambda$buildAnimatorInner$0(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (ValueAnimator) obj);
    }
}
