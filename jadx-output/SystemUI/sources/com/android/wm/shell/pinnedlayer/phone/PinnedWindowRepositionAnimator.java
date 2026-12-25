package com.android.wm.shell.pinnedlayer.phone;

import android.animation.Animator;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.SurfaceControl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PinnedWindowRepositionAnimator {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long RESIZE_DURATION_MS = 300;
    private ValueAnimator animator;
    private final RectEvaluator rectEvaluator = new RectEvaluator(new Rect());
    private final Function0 transactionFactory;

    public PinnedWindowRepositionAnimator(Function0 function0) {
        this.transactionFactory = function0;
    }

    public static /* synthetic */ void start$default(PinnedWindowRepositionAnimator pinnedWindowRepositionAnimator, SurfaceControl surfaceControl, Rect rect, Rect rect2, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Function1 function1, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            transaction = null;
        }
        if ((i & 16) != 0) {
            transaction2 = null;
        }
        if ((i & 32) != 0) {
            function1 = new PinnedWindowRepositionAnimator$$ExternalSyntheticLambda0();
        }
        if ((i & 64) != 0) {
            function0 = new PinnedWindowRepositionAnimator$$ExternalSyntheticLambda1();
        }
        pinnedWindowRepositionAnimator.start(surfaceControl, rect, rect2, transaction, transaction2, function1, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start$lambda$0(SurfaceControl.Transaction transaction) {
        return Unit.INSTANCE;
    }

    public final void start(final SurfaceControl surfaceControl, final Rect rect, final Rect rect2, final SurfaceControl.Transaction transaction, final SurfaceControl.Transaction transaction2, final Function1 function1, final Function0 function0) {
        if (Intrinsics.areEqual(rect, rect2)) {
            return;
        }
        final SurfaceControl.Transaction transaction3 = (SurfaceControl.Transaction) this.transactionFactory.invoke();
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofObject(this.rectEvaluator, rect, rect2).setDuration(300L);
        duration.getClass();
        duration.addListener(new Animator.AnimatorListener(transaction2, this, surfaceControl, rect2, function0, transaction, this, function1, surfaceControl, rect) { // from class: com.android.wm.shell.pinnedlayer.phone.PinnedWindowRepositionAnimator$start$lambda$4$$inlined$addListener$default$1
            final /* synthetic */ Rect $endBounds$inlined;
            final /* synthetic */ SurfaceControl.Transaction $finishTransaction$inlined;
            final /* synthetic */ SurfaceControl $leash$inlined;
            final /* synthetic */ SurfaceControl $leash$inlined$1;
            final /* synthetic */ Function0 $onEnd$inlined;
            final /* synthetic */ Function1 $onStart$inlined;
            final /* synthetic */ Rect $startBounds$inlined;
            final /* synthetic */ SurfaceControl.Transaction $startTransaction$inlined;
            final /* synthetic */ PinnedWindowRepositionAnimator this$0;

            {
                this.$onStart$inlined = function1;
                this.$leash$inlined$1 = surfaceControl;
                this.$startBounds$inlined = rect;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SurfaceControl.Transaction transaction4 = this.$finishTransaction$inlined;
                if (transaction4 == null) {
                    transaction4 = (SurfaceControl.Transaction) this.this$0.transactionFactory.invoke();
                }
                SurfaceControl surfaceControl2 = this.$leash$inlined;
                Rect rect3 = this.$endBounds$inlined;
                transaction4.setPosition(surfaceControl2, rect3.left, rect3.top).show(this.$leash$inlined).apply();
                this.$onEnd$inlined.invoke();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                SurfaceControl.Transaction transaction4 = this.$startTransaction$inlined;
                if (transaction4 == null) {
                    transaction4 = (SurfaceControl.Transaction) this.this$0.transactionFactory.invoke();
                }
                this.$onStart$inlined.invoke(transaction4);
                SurfaceControl surfaceControl2 = this.$leash$inlined$1;
                Rect rect3 = this.$startBounds$inlined;
                transaction4.setPosition(surfaceControl2, rect3.left, rect3.top).show(this.$leash$inlined$1).apply();
            }
        });
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.pinnedlayer.phone.PinnedWindowRepositionAnimator$start$3$3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                Rect rect3 = (Rect) valueAnimator2.getAnimatedValue();
                transaction3.setPosition(surfaceControl, rect3.left, rect3.top).setFrameTimeline(Choreographer.getInstance().getVsyncId()).apply();
            }
        });
        duration.start();
        this.animator = duration;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
