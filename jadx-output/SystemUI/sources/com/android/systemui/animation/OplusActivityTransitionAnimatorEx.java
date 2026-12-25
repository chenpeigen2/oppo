package com.android.systemui.animation;

import android.content.Context;
import android.graphics.Matrix;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.OplusTransitionAnimatorExImpl;
import com.android.systemui.animation.TransitionAnimator;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface OplusActivityTransitionAnimatorEx {
    SurfaceControl.Transaction applySmoothCornerG2Radius(SurfaceControl surfaceControl, float f, float f2);

    SurfaceControl.Transaction applySmoothCornerRadius(SurfaceControl surfaceControl, float f, float f2);

    boolean applyStateToZoomWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view, float f2);

    void checkIfNeedPauseAnimator(AnimatedSurface animatedSurface, ActivityTransitionAnimator.Controller controller, float f, TransitionAnimator.Animation animation, Function0 function0);

    boolean checkIfNeedResumeAnimator(AnimatedSurface animatedSurface, ActivityTransitionAnimator.Controller controller, TransitionAnimator.Animation animation);

    Object getBase();

    boolean getOplusStyle();

    WeakReference<SurfaceControl> getOriginSurfaceControlRef();

    TransitionAnimator.Timings getTimingsToZoom();

    OplusTransitionAnimatorExImpl.ZoomTimings getTimingsZoom();

    boolean isDesiredRemoteAnimationTarget(ActivityTransitionAnimator.Controller controller, RemoteAnimationTarget remoteAnimationTarget);

    boolean isNeedCancelAnimator(ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal, ActivityTransitionAnimator.Controller controller);

    boolean isNeedInterruptAnimator(Context context, ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal, ActivityTransitionAnimator.Callback callback, ActivityTransitionAnimator.Controller controller, int i);

    void onAnimationFinished(Function1 function1, Function1 function12, ActivityTransitionAnimator.Controller controller);

    void onAnimationStartForZoomWithOutWindowReadyDelegate(ActivityTransitionAnimator.Controller controller, boolean z, ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal);

    void onAnimationStartForZoomWithOutWindowReadyRunner(Context context, ActivityTransitionAnimator.LegacyAnimationDelegate legacyAnimationDelegate, ActivityTransitionAnimator.Controller controller);

    void setBase(Object obj);

    void setOriginSurfaceControlRef(WeakReference<SurfaceControl> weakReference);

    RemoteAnimationTarget setParamsForLocal(Context context, ActivityTransitionAnimator.Controller controller, AnimatedSurface animatedSurface, TransitionAnimator.Animation animation, Function1 function1);

    AnimatedSurface setParamsForRemote(AnimatedSurface animatedSurface, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, ActivityTransitionAnimator.Controller controller, TransitionAnimator.Animation animation, AnimatedSurface animatedSurface2);

    boolean shouldFinishTransitionForLateRemote(AnimatedSurface animatedSurface, TransitionAnimator.Animation animation, AnimatedSurface animatedSurface2, Function1 function1);
}
