package com.android.systemui.animation;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ TransitionInfo f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ WindowAnimationState[] f$2;
    public /* synthetic */ ActivityTransitionAnimator.OriginTransition f$3;
    public /* synthetic */ IBinder f$4;
    public /* synthetic */ IRemoteTransitionFinishedCallback f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ActivityTransitionAnimator.OriginTransition.takeOverAnimation$lambda$9$lambda$8(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, (ActivityTransitionAnimator.TransitionAnimationDelegate) obj);
    }
}
