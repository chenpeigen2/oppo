package com.android.wm.shell.bubbles.bar;

import android.animation.Animator;
import android.view.SurfaceControl;
import com.android.wm.shell.taskview.TaskView;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleBarAnimationHelper$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ BubbleBarAnimationHelper f$0;
    public /* synthetic */ BubbleBarExpandedView f$1;
    public /* synthetic */ SurfaceControl f$2;
    public /* synthetic */ SurfaceControl f$3;
    public /* synthetic */ TaskView f$4;
    public /* synthetic */ Runnable f$5;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.lambda$animateConvert$9(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, (Animator) obj);
    }
}
