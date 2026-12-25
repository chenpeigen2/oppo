package com.android.wm.shell.transition;

import android.animation.ValueAnimator;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.transition.DefaultSurfaceAnimator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class DefaultSurfaceAnimator$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ DefaultSurfaceAnimator.AnimationAdapter f$0;
    public /* synthetic */ ShellExecutor f$1;
    public /* synthetic */ Runnable f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DefaultSurfaceAnimator.lambda$buildSurfaceAnimation$1(this.f$0, this.f$1, this.f$2, (ValueAnimator) obj);
    }
}
