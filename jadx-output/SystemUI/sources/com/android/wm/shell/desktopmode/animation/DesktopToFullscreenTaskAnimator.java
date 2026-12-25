package com.android.wm.shell.desktopmode.animation;

import android.animation.Animator;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.OnTaskResizeAnimationListener;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopToFullscreenTaskAnimator {
    private static final long ANIMATION_DURATION_MS = 336;
    public static final Companion Companion = new Companion(null);
    private final Context context;
    private final DisplayController displayController;
    private final OnTaskResizeAnimationListener onTaskResizeAnimationListener;
    private final RectEvaluator rectEvaluator;
    private final Function0 transactionSupplier;

    public DesktopToFullscreenTaskAnimator(Context context, Function0 function0, DisplayController displayController, OnTaskResizeAnimationListener onTaskResizeAnimationListener) {
        this.context = context;
        this.transactionSupplier = function0;
        this.displayController = displayController;
        this.onTaskResizeAnimationListener = onTaskResizeAnimationListener;
        this.rectEvaluator = new RectEvaluator();
    }

    public static /* synthetic */ void animate$default(DesktopToFullscreenTaskAnimator desktopToFullscreenTaskAnimator, TransitionInfo.Change change, SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback, Function0 function0, Point point, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = null;
        }
        if ((i & 16) != 0) {
            point = null;
        }
        desktopToFullscreenTaskAnimator.animate(change, transaction, transitionFinishCallback, function0, point);
    }

    public final void animate(TransitionInfo.Change change, SurfaceControl.Transaction transaction, final Transitions.TransitionFinishCallback transitionFinishCallback, final Function0 function0, Point point) {
        final ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null task info");
            return;
        }
        Context displayContext = this.displayController.getDisplayContext(taskInfo.displayId);
        if (displayContext == null) {
            displayContext = this.context;
        }
        int i = displayContext.getResources().getDisplayMetrics().widthPixels;
        int i2 = displayContext.getResources().getDisplayMetrics().heightPixels;
        final SurfaceControl leash = change.getLeash();
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect endAbsBounds = change.getEndAbsBounds();
        if (point == null) {
            point = new Point(startAbsBounds.left, startAbsBounds.top);
        }
        Rect rect = new Rect(change.getStartAbsBounds());
        rect.offsetTo(point.x, point.y);
        rect.width();
        rect.height();
        transaction.setPosition(leash, rect.left, rect.top).setWindowCrop(leash, rect.width(), rect.height());
        OnTaskResizeAnimationListener onTaskResizeAnimationListener = this.onTaskResizeAnimationListener;
        if (!(onTaskResizeAnimationListener != null ? onTaskResizeAnimationListener.onAnimationStart(taskInfo.taskId, transaction, rect) : false)) {
            transaction.apply();
        }
        final SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) this.transactionSupplier.invoke();
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.rectEvaluator, rect, endAbsBounds);
        valueAnimatorOfObject.setDuration(336L);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.desktopmode.animation.DesktopToFullscreenTaskAnimator$animate$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Rect rect2 = (Rect) valueAnimator.getAnimatedValue();
                transaction2.setPosition(leash, rect2.left, rect2.top).setWindowCrop(leash, rect2.width(), rect2.height()).show(leash).setFrameTimeline(Choreographer.getInstance().getVsyncId());
                OnTaskResizeAnimationListener onTaskResizeAnimationListener2 = this.onTaskResizeAnimationListener;
                if (onTaskResizeAnimationListener2 != null ? onTaskResizeAnimationListener2.onBoundsChange(taskInfo.taskId, transaction2, rect2) : false) {
                    return;
                }
                transaction2.apply();
            }
        });
        valueAnimatorOfObject.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.desktopmode.animation.DesktopToFullscreenTaskAnimator$animate$lambda$2$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                OnTaskResizeAnimationListener onTaskResizeAnimationListener2 = this.this$0.onTaskResizeAnimationListener;
                if (onTaskResizeAnimationListener2 != null) {
                    onTaskResizeAnimationListener2.onAnimationEnd(taskInfo.taskId);
                }
                Function0 function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                transitionFinishCallback.onTransitionFinished(null);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        valueAnimatorOfObject.start();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ DesktopToFullscreenTaskAnimator(Context context, Function0 function0, DisplayController displayController, OnTaskResizeAnimationListener onTaskResizeAnimationListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function0, displayController, (i & 8) != 0 ? null : onTaskResizeAnimationListener);
    }
}
