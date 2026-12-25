package com.android.systemui.animation;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ TransitionInfo f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ActivityTransitionAnimator.OriginTransition.startAnimation$lambda$2((ActivityTransitionAnimator.OriginTransition) this.f$0, (IBinder) this.f$1, this.f$2, (IRemoteTransitionFinishedCallback) this.f$3);
            case 1:
                return ActivityTransitionAnimator.OriginTransition.takeOverAnimation$lambda$6((ActivityTransitionAnimator.OriginTransition) this.f$0, (IBinder) this.f$1, this.f$2, (IRemoteTransitionFinishedCallback) this.f$3);
            default:
                return ((ActivityTransitionAnimator.TransitionAnimationDelegate) this.f$0).resolveAnimatedSurface(this.f$2, (WindowAnimationState[]) this.f$1, (SurfaceControl.Transaction) this.f$3);
        }
    }
}
