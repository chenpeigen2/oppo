package com.android.wm.shell.pinnedlayer.phone;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.animation.Interpolator;
import android.window.TransitionInfo;
import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerAnimator;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.transition.Transitions;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PinnedLayerAnimator {
    private static final long PIN_ANIMATION_DURATION_MS = 300;
    public static final Companion Companion = new Companion(null);
    private static final Interpolator PIN_ANIMATION_INTERPOLATOR = Interpolators.FAST_OUT_SLOW_IN;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static final void createPinAnimator$addTxWithBounds(TransitionInfo.Change change, SurfaceControl.Transaction transaction, float f, float f2, int i, int i2) {
            transaction.setPosition(change.getLeash(), f, f2);
            transaction.setWindowCrop(change.getLeash(), i, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void createPinAnimator$addTxWithBounds$6(TransitionInfo.Change change, SurfaceControl.Transaction transaction, Rect rect) {
            createPinAnimator$addTxWithBounds(change, transaction, rect.left, rect.top, rect.width(), rect.height());
        }

        public static /* synthetic */ Animator createPinAnimator$default(Companion companion, TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback, Function0 function0, Function3 function3, Function3 function32, Function1 function1, int i, Object obj) {
            Function3 function33;
            Function3 function34;
            Function0 pinnedLayerAnimator$Companion$$ExternalSyntheticLambda0 = (i & 16) != 0 ? new PinnedLayerAnimator$Companion$$ExternalSyntheticLambda0() : function0;
            if ((i & 32) != 0) {
                final int i2 = 0;
                function33 = new Function3() { // from class: com.android.wm.shell.pinnedlayer.phone.PinnedLayerAnimator$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        boolean zCreatePinAnimator$lambda$1;
                        Integer num = (Integer) obj2;
                        switch (i2) {
                            case 0:
                                zCreatePinAnimator$lambda$1 = PinnedLayerAnimator.Companion.createPinAnimator$lambda$1(num.intValue(), (SurfaceControl.Transaction) obj3, (Rect) obj4);
                                break;
                            default:
                                zCreatePinAnimator$lambda$1 = PinnedLayerAnimator.Companion.createPinAnimator$lambda$2(num.intValue(), (SurfaceControl.Transaction) obj3, (Rect) obj4);
                                break;
                        }
                        return Boolean.valueOf(zCreatePinAnimator$lambda$1);
                    }
                };
            } else {
                function33 = function3;
            }
            if ((i & 64) != 0) {
                final int i3 = 1;
                function34 = new Function3() { // from class: com.android.wm.shell.pinnedlayer.phone.PinnedLayerAnimator$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        boolean zCreatePinAnimator$lambda$1;
                        Integer num = (Integer) obj2;
                        switch (i3) {
                            case 0:
                                zCreatePinAnimator$lambda$1 = PinnedLayerAnimator.Companion.createPinAnimator$lambda$1(num.intValue(), (SurfaceControl.Transaction) obj3, (Rect) obj4);
                                break;
                            default:
                                zCreatePinAnimator$lambda$1 = PinnedLayerAnimator.Companion.createPinAnimator$lambda$2(num.intValue(), (SurfaceControl.Transaction) obj3, (Rect) obj4);
                                break;
                        }
                        return Boolean.valueOf(zCreatePinAnimator$lambda$1);
                    }
                };
            } else {
                function34 = function32;
            }
            return companion.createPinAnimator(change, transaction, transaction2, transitionFinishCallback, pinnedLayerAnimator$Companion$$ExternalSyntheticLambda0, function33, function34, (i & 128) != 0 ? new PinnedLayerAnimator$Companion$$ExternalSyntheticLambda3() : function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SurfaceControl.Transaction createPinAnimator$lambda$0() {
            return new SurfaceControl.Transaction();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean createPinAnimator$lambda$1(int i, SurfaceControl.Transaction transaction, Rect rect) {
            transaction.apply();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean createPinAnimator$lambda$2(int i, SurfaceControl.Transaction transaction, Rect rect) {
            transaction.apply();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit createPinAnimator$lambda$3(int i) {
            return Unit.INSTANCE;
        }

        public final Animator createPinAnimator(final TransitionInfo.Change change, final SurfaceControl.Transaction transaction, final SurfaceControl.Transaction transaction2, final Transitions.TransitionFinishCallback transitionFinishCallback, final Function0 function0, final Function3 function3, final Function3 function32, final Function1 function1) {
            final ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo == null) {
                Lifecycle$Event$$ExternalSyntheticBUOutline0.m("The change=", change, " doesn't contain a task to animate.");
                return null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.setInterpolator(PinnedLayerAnimator.PIN_ANIMATION_INTERPOLATOR);
            final Rect rect = new Rect(change.getStartAbsBounds());
            final Rect rect2 = new Rect(change.getEndAbsBounds());
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pinnedlayer.phone.PinnedLayerAnimator$Companion$createPinAnimator$5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    PinnedLayerAnimator.Companion.createPinAnimator$addTxWithBounds$6(change, transaction2, rect2);
                    function1.invoke(Integer.valueOf(taskInfo.taskId));
                    transitionFinishCallback.onTransitionFinished(null);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    PinnedLayerAnimator.Companion.createPinAnimator$addTxWithBounds$6(change, transaction, rect);
                    if (((Boolean) function3.invoke(Integer.valueOf(taskInfo.taskId), transaction, rect)).booleanValue()) {
                        return;
                    }
                    transaction.apply();
                }
            });
            final Rect rect3 = new Rect();
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.pinnedlayer.phone.PinnedLayerAnimator$Companion$createPinAnimator$6
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SurfaceControl.Transaction transaction3 = (SurfaceControl.Transaction) function0.invoke();
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    Rect rect4 = rect;
                    Rect rect5 = rect2;
                    rect3.set(MathKt.roundToInt(((rect5.left - r3) * animatedFraction) + rect4.left), MathKt.roundToInt(((rect5.top - r4) * animatedFraction) + rect4.top), MathKt.roundToInt(((rect5.right - r5) * animatedFraction) + rect4.right), MathKt.roundToInt(((rect5.bottom - r1) * animatedFraction) + rect4.bottom));
                    PinnedLayerAnimator.Companion.createPinAnimator$addTxWithBounds$6(change, transaction3, rect3);
                    if (((Boolean) function32.invoke(Integer.valueOf(taskInfo.taskId), transaction3, rect3)).booleanValue()) {
                        return;
                    }
                    transaction3.apply();
                }
            });
            return valueAnimatorOfFloat;
        }

        private Companion() {
        }
    }
}
