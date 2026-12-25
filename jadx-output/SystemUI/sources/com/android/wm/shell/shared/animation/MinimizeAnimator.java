package com.android.wm.shell.shared.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.shared.animation.WindowAnimator;
import com.heytap.accessory.constant.AFConstants;
import java.time.Duration;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MinimizeAnimator {
    private static final long MINIMIZE_ANIM_ALPHA_DURATION_MS = 100;
    public static final MinimizeAnimator INSTANCE = new MinimizeAnimator();
    private static final WindowAnimator.BoundsAnimationParams minimizeBoundsAnimationDef = new WindowAnimator.BoundsAnimationParams(200, 0.0f, 12.0f, 0.0f, 0.97f, Interpolators.STANDARD_ACCELERATE, WindowAnimator.BoundsAnimationParams.AnimationBounds.START, 10, null);

    private MinimizeAnimator() {
    }

    public static final Animator create(final Context context, final TransitionInfo.Change change, final SurfaceControl.Transaction transaction, final Function1 function1, final InteractionJankMonitor interactionJankMonitor, final Handler handler, Duration duration) {
        ValueAnimator valueAnimatorCreateBoundsAnimator = WindowAnimator.INSTANCE.createBoundsAnimator(context.getResources().getDisplayMetrics(), minimizeBoundsAnimationDef, change, transaction);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.shared.animation.MinimizeAnimator$create$alphaAnimator$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                transaction.setAlpha(change.getLeash(), ((Float) valueAnimator.getAnimatedValue()).floatValue()).setFrameTimeline(Choreographer.getInstance().getVsyncId()).apply();
            }
        });
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: com.android.wm.shell.shared.animation.MinimizeAnimator$create$listener$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                interactionJankMonitor.cancel(AFConstants.ACTION_DEVICE_STATE_CHANGED);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                interactionJankMonitor.end(AFConstants.ACTION_DEVICE_STATE_CHANGED);
                function1.invoke(animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                interactionJankMonitor.begin(change.getLeash(), context, handler, AFConstants.ACTION_DEVICE_STATE_CHANGED);
            }
        };
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(duration.toMillis());
        animatorSet.playTogether(valueAnimatorCreateBoundsAnimator, valueAnimatorOfFloat);
        animatorSet.addListener(animatorListener);
        return animatorSet;
    }

    public static /* synthetic */ Animator create$default(Context context, TransitionInfo.Change change, SurfaceControl.Transaction transaction, Function1 function1, InteractionJankMonitor interactionJankMonitor, Handler handler, Duration duration, int i, Object obj) {
        if ((i & 64) != 0) {
            duration = Duration.ZERO;
        }
        return create(context, change, transaction, function1, interactionJankMonitor, handler, duration);
    }

    public static final Animator create(Context context, TransitionInfo.Change change, SurfaceControl.Transaction transaction, Function1 function1, InteractionJankMonitor interactionJankMonitor, Handler handler) {
        return create$default(context, change, transaction, function1, interactionJankMonitor, handler, null, 64, null);
    }
}
