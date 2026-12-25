package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.windowdecor.OnTaskRepositionAnimationListener;
import java.util.function.Supplier;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ReturnToDragStartAnimator {
    public static final Companion Companion = new Companion(null);
    public static final long RETURN_TO_DRAG_START_ANIMATION_MS = 300;
    private static final String TAG = "ReturnToDragStartAnimator";
    private Animator boundsAnimator;
    private final InteractionJankMonitor interactionJankMonitor;
    private OnTaskRepositionAnimationListener taskRepositionAnimationListener;
    private final Supplier<SurfaceControl.Transaction> transactionSupplier;

    public ReturnToDragStartAnimator(Supplier<SurfaceControl.Transaction> supplier, InteractionJankMonitor interactionJankMonitor) {
        this.transactionSupplier = supplier;
        this.interactionJankMonitor = interactionJankMonitor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SurfaceControl checkValid(SurfaceControl surfaceControl) {
        if (surfaceControl.isValid()) {
            return surfaceControl;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SurfaceControl checkValidOrCancel(SurfaceControl surfaceControl) {
        if (surfaceControl.isValid()) {
            return surfaceControl;
        }
        Animator animator = this.boundsAnimator;
        if (animator == null) {
            return null;
        }
        animator.cancel();
        return null;
    }

    public static /* synthetic */ void start$default(ReturnToDragStartAnimator returnToDragStartAnimator, int i, SurfaceControl surfaceControl, Rect rect, Rect rect2, Function0 function0, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            function0 = null;
        }
        returnToDragStartAnimator.start(i, surfaceControl, rect, rect2, function0);
    }

    public final void setTaskRepositionAnimationListener(OnTaskRepositionAnimationListener onTaskRepositionAnimationListener) {
        this.taskRepositionAnimationListener = onTaskRepositionAnimationListener;
    }

    public final void start(final int i, final SurfaceControl surfaceControl, final Rect rect, final Rect rect2, final Function0 function0) {
        if (Intrinsics.areEqual(rect, rect2)) {
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "ReturnToDragStartAnimator: reposition animation request with equal start/end bounds=%s, ignoring", new Object[]{rect});
            return;
        }
        final SurfaceControl.Transaction transaction = this.transactionSupplier.get();
        Animator animator = this.boundsAnimator;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofObject(new RectEvaluator(), rect, rect2).setDuration(300L);
        duration.getClass();
        duration.addListener(new Animator.AnimatorListener(surfaceControl, i, function0, rect2, this, surfaceControl, rect, i) { // from class: com.android.wm.shell.desktopmode.ReturnToDragStartAnimator$start$lambda$4$$inlined$addListener$default$1
            final /* synthetic */ Function0 $doOnEnd$inlined;
            final /* synthetic */ Rect $endBounds$inlined;
            final /* synthetic */ Rect $startBounds$inlined;
            final /* synthetic */ int $taskId$inlined;
            final /* synthetic */ int $taskId$inlined$1;
            final /* synthetic */ SurfaceControl $taskSurface$inlined;
            final /* synthetic */ SurfaceControl $taskSurface$inlined$1;

            {
                this.$taskSurface$inlined$1 = surfaceControl;
                this.$startBounds$inlined = rect;
                this.$taskId$inlined$1 = i;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                SurfaceControl surfaceControlCheckValid = this.this$0.checkValid(this.$taskSurface$inlined);
                if (surfaceControlCheckValid != null) {
                    SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) this.this$0.transactionSupplier.get();
                    Rect rect3 = this.$endBounds$inlined;
                    transaction2.setPosition(surfaceControlCheckValid, rect3.left, rect3.top).show(surfaceControlCheckValid).apply();
                }
                OnTaskRepositionAnimationListener onTaskRepositionAnimationListener = this.this$0.taskRepositionAnimationListener;
                if (onTaskRepositionAnimationListener == null) {
                    onTaskRepositionAnimationListener = null;
                }
                onTaskRepositionAnimationListener.onAnimationEnd(this.$taskId$inlined);
                this.this$0.boundsAnimator = null;
                Function0 function02 = this.$doOnEnd$inlined;
                if (function02 != null) {
                    function02.invoke();
                }
                this.this$0.interactionJankMonitor.end(118);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                SurfaceControl surfaceControlCheckValidOrCancel = this.this$0.checkValidOrCancel(this.$taskSurface$inlined$1);
                if (surfaceControlCheckValidOrCancel != null) {
                    SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) this.this$0.transactionSupplier.get();
                    Rect rect3 = this.$startBounds$inlined;
                    transaction2.setPosition(surfaceControlCheckValidOrCancel, rect3.left, rect3.top).show(surfaceControlCheckValidOrCancel).apply();
                    OnTaskRepositionAnimationListener onTaskRepositionAnimationListener = this.this$0.taskRepositionAnimationListener;
                    if (onTaskRepositionAnimationListener == null) {
                        onTaskRepositionAnimationListener = null;
                    }
                    onTaskRepositionAnimationListener.onAnimationStart(this.$taskId$inlined$1);
                }
            }
        });
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.desktopmode.ReturnToDragStartAnimator$start$1$3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SurfaceControl surfaceControlCheckValidOrCancel = this.this$0.checkValidOrCancel(surfaceControl);
                if (surfaceControlCheckValidOrCancel != null) {
                    SurfaceControl.Transaction transaction2 = transaction;
                    Rect rect3 = (Rect) valueAnimator.getAnimatedValue();
                    transaction2.setPosition(surfaceControlCheckValidOrCancel, rect3.left, rect3.top).show(surfaceControlCheckValidOrCancel).apply();
                }
            }
        });
        duration.start();
        this.boundsAnimator = duration;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ReturnToDragStartAnimator(InteractionJankMonitor interactionJankMonitor) {
        this(new Supplier() { // from class: com.android.wm.shell.desktopmode.ReturnToDragStartAnimator.1
            @Override // java.util.function.Supplier
            public final SurfaceControl.Transaction get() {
                return new SurfaceControl.Transaction();
            }
        }, interactionJankMonitor);
    }
}
