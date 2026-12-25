package com.android.wm.shell.desktopmode.animation;

import android.animation.Animator;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.shared.R;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.OnTaskResizeAnimationListener;
import kotlin.jvm.functions.Function0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class EnterDesktopTaskAnimator {
    private final int animationDuration;
    private final OnTaskResizeAnimationListener onTaskResizeAnimationListener;
    private final RectEvaluator rectEvaluator = new RectEvaluator();
    private final Function0 transactionSupplier;

    public EnterDesktopTaskAnimator(Context context, Function0 function0, OnTaskResizeAnimationListener onTaskResizeAnimationListener) {
        this.transactionSupplier = function0;
        this.onTaskResizeAnimationListener = onTaskResizeAnimationListener;
        this.animationDuration = context.getResources().getInteger(R.integer.to_desktop_animation_duration_ms);
    }

    public static /* synthetic */ void animate$default(EnterDesktopTaskAnimator enterDesktopTaskAnimator, TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback, Function0 function0, int i, Object obj) {
        if ((i & 16) != 0) {
            function0 = null;
        }
        enterDesktopTaskAnimator.animate(change, transaction, transaction2, transitionFinishCallback, function0);
    }

    public final void animate(TransitionInfo.Change change, SurfaceControl.Transaction transaction, final SurfaceControl.Transaction transaction2, final Transitions.TransitionFinishCallback transitionFinishCallback, final Function0 function0) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null taskId");
            return;
        }
        final int i = taskInfo.taskId;
        final SurfaceControl leash = change.getLeash();
        Rect startAbsBounds = change.getStartAbsBounds();
        final Rect endAbsBounds = change.getEndAbsBounds();
        final Point endRelOffset = change.getEndRelOffset();
        transaction.setPosition(leash, startAbsBounds.left, startAbsBounds.top).setWindowCrop(leash, startAbsBounds.width(), startAbsBounds.height());
        OnTaskResizeAnimationListener onTaskResizeAnimationListener = this.onTaskResizeAnimationListener;
        if (!(onTaskResizeAnimationListener != null ? onTaskResizeAnimationListener.onAnimationStart(i, transaction, startAbsBounds) : false)) {
            transaction.apply();
        }
        final SurfaceControl.Transaction transaction3 = (SurfaceControl.Transaction) this.transactionSupplier.invoke();
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.rectEvaluator, startAbsBounds, endAbsBounds);
        valueAnimatorOfObject.setDuration(this.animationDuration);
        valueAnimatorOfObject.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.desktopmode.animation.EnterDesktopTaskAnimator$animate$lambda$1$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SurfaceControl.Transaction transaction4 = transaction2;
                SurfaceControl surfaceControl = leash;
                Point point = endRelOffset;
                transaction4.setPosition(surfaceControl, point.x, point.y).setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).apply();
                OnTaskResizeAnimationListener onTaskResizeAnimationListener2 = this.onTaskResizeAnimationListener;
                if (onTaskResizeAnimationListener2 != null) {
                    onTaskResizeAnimationListener2.onAnimationEnd(i);
                }
                transitionFinishCallback.onTransitionFinished(null);
                Function0 function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.desktopmode.animation.EnterDesktopTaskAnimator$animate$1$2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Rect rect = (Rect) valueAnimator.getAnimatedValue();
                transaction3.setPosition(leash, rect.left, rect.top).setWindowCrop(leash, rect.width(), rect.height());
                OnTaskResizeAnimationListener onTaskResizeAnimationListener2 = this.onTaskResizeAnimationListener;
                if (onTaskResizeAnimationListener2 != null ? onTaskResizeAnimationListener2.onBoundsChange(i, transaction3, rect) : false) {
                    return;
                }
                transaction3.apply();
            }
        });
        valueAnimatorOfObject.start();
    }
}
