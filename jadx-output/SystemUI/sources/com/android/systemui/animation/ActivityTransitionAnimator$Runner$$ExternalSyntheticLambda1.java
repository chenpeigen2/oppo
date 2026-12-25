package com.android.systemui.animation;

import android.os.IBinder;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ActivityTransitionAnimator.Runner.takeOverAnimation$lambda$2((RemoteAnimationTarget[]) this.f$0, (WindowAnimationState[]) this.f$1, (SurfaceControl.Transaction) this.f$2, (IRemoteAnimationFinishedCallback) this.f$3, (ActivityTransitionAnimator.LegacyAnimationDelegate) obj);
            case 1:
                return ActivityTransitionAnimator.OriginTransition.startAnimation$lambda$5$lambda$4$lambda$3((ActivityTransitionAnimator.OriginTransition) this.f$0, (IBinder) this.f$1, (TransitionInfo) this.f$2, (IRemoteTransitionFinishedCallback) this.f$3, (SurfaceControl.Transaction) obj);
            default:
                return ActivityTransitionAnimator.OriginTransition.takeOverAnimation$lambda$9$lambda$8$lambda$7((ActivityTransitionAnimator.OriginTransition) this.f$0, (IBinder) this.f$1, (TransitionInfo) this.f$2, (IRemoteTransitionFinishedCallback) this.f$3, (SurfaceControl.Transaction) obj);
        }
    }
}
