package com.android.wm.shell.bubbles;

import android.animation.Animator;
import android.view.SurfaceControl;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda20 implements Consumer {
    public /* synthetic */ BubbleStackView f$0;
    public /* synthetic */ SurfaceControl f$1;
    public /* synthetic */ BubbleExpandedView f$2;
    public /* synthetic */ Runnable f$3;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.lambda$animateConvert$10(this.f$1, this.f$2, this.f$3, (Animator) obj);
    }
}
