package com.android.wm.shell.transition;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.transition.ScreenRotationSpringAnimation;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ScreenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ ScreenRotationSpringAnimation.SpringRotateScaleAnim f$0;
    public /* synthetic */ ArrayList f$1;
    public /* synthetic */ ShellExecutor f$2;
    public /* synthetic */ Runnable f$3;

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        this.f$0.lambda$buildSpringAnimInner$2(this.f$1, this.f$2, this.f$3, dynamicAnimation, z, f, f2);
    }
}
