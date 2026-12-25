package com.android.wm.shell.compatui.letterbox.animations;

import android.animation.Animator;
import android.animation.RectEvaluator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.view.animation.Interpolator;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.suppliers.TransactionSupplier;
import com.android.wm.shell.compatui.letterbox.LetterboxKey;
import com.android.wm.shell.compatui.letterbox.MixedLetterboxController;
import com.android.wm.shell.compatui.letterbox.events.LetterboxState;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.Lazy;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes2.dex */
public final class LetterboxAnimationHandler implements Transitions.TransitionHandler {
    private final ShellExecutor animExecutor;
    private ValueAnimator boundsAnimator;
    private final LetterboxState letterboxState;
    private final Lazy mixedLetterboxController;
    private final RectEvaluator rectEvaluator = new RectEvaluator(new Rect());
    private final TransactionSupplier transactionSupplier;
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "LetterboxAnimationHandler";
    private static final long ANIMATION_DURATION_MS = 500;
    private static final Interpolator ANIMATION_INTERPOLATOR = Interpolators.EMPHASIZED;

    public LetterboxAnimationHandler(ShellInit shellInit, final Transitions transitions, @ShellMainThread ShellExecutor shellExecutor, TransactionSupplier transactionSupplier, Lazy lazy, LetterboxState letterboxState) {
        this.animExecutor = shellExecutor;
        this.transactionSupplier = transactionSupplier;
        this.mixedLetterboxController = lazy;
        this.letterboxState = letterboxState;
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, Bundler$$ExternalSyntheticOutline0.m(TAG, ": Initializing..."), new Object[0]);
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.compatui.letterbox.animations.LetterboxAnimationHandler.1
            @Override // java.lang.Runnable
            public final void run() {
                transitions.addHandler(this);
            }
        }, this);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, final TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, final SurfaceControl.Transaction transaction2, final Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (transitionInfo.getType() == 1023 && !transitionInfo.getChanges().isEmpty()) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(0);
            final MixedLetterboxController mixedLetterboxController = (MixedLetterboxController) this.mixedLetterboxController.get();
            int lastInputSourceId = this.letterboxState.getLastInputSourceId();
            if (lastInputSourceId >= 0) {
                final LetterboxKey letterboxKey = new LetterboxKey(change.getEndDisplayId(), lastInputSourceId);
                final Rect endAbsBounds = change.getEndAbsBounds();
                Rect startAbsBounds = change.getStartAbsBounds();
                int i = change.getEndRelOffset().x;
                int i2 = change.getEndRelOffset().y;
                if (i == startAbsBounds.left && i2 == startAbsBounds.top) {
                    return false;
                }
                mixedLetterboxController.updateLetterboxSurfaceBounds(letterboxKey, transaction, endAbsBounds, startAbsBounds);
                final SurfaceControl.Transaction transaction3 = this.transactionSupplier.get();
                this.animExecutor.execute(new Runnable() { // from class: com.android.wm.shell.compatui.letterbox.animations.LetterboxAnimationHandler.startAnimation.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ValueAnimator valueAnimator = LetterboxAnimationHandler.this.boundsAnimator;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                    }
                });
                final ValueAnimator duration = ValueAnimator.ofObject(this.rectEvaluator, startAbsBounds, new Rect(i, i2, startAbsBounds.width() + i, startAbsBounds.height() + i2)).setDuration(ANIMATION_DURATION_MS);
                duration.setInterpolator(new TimeInterpolator() { // from class: com.android.wm.shell.compatui.letterbox.animations.LetterboxAnimationHandler$startAnimation$2$1
                    @Override // android.animation.TimeInterpolator
                    public final float getInterpolation(float f) {
                        return LetterboxAnimationHandler.ANIMATION_INTERPOLATOR.getInterpolation(f);
                    }
                });
                duration.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.compatui.letterbox.animations.LetterboxAnimationHandler$startAnimation$2$2
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        transaction2.apply();
                        transitionFinishCallback.onTransitionFinished(null);
                        this.boundsAnimator = null;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }
                });
                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.compatui.letterbox.animations.LetterboxAnimationHandler$startAnimation$2$3
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        Rect rect = (Rect) valueAnimator.getAnimatedValue();
                        Iterator it = transitionInfo.getChanges().iterator();
                        while (it.hasNext()) {
                            transaction3.setPosition(((TransitionInfo.Change) it.next()).getLeash(), rect.left, rect.top);
                        }
                        mixedLetterboxController.updateLetterboxSurfaceBounds(letterboxKey, transaction3, endAbsBounds, rect);
                        transaction3.apply();
                    }
                });
                this.animExecutor.execute(new Runnable() { // from class: com.android.wm.shell.compatui.letterbox.animations.LetterboxAnimationHandler$startAnimation$2$4
                    @Override // java.lang.Runnable
                    public final void run() {
                        Iterator it = transitionInfo.getChanges().iterator();
                        while (it.hasNext()) {
                            transaction3.show(((TransitionInfo.Change) it.next()).getLeash()).apply();
                        }
                        duration.start();
                    }
                });
                return true;
            }
        }
        return false;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static /* synthetic */ void getANIMATION_DURATION_MS$annotations() {
        }

        private static /* synthetic */ void getANIMATION_INTERPOLATOR$annotations() {
        }

        private static /* synthetic */ void getTAG$annotations() {
        }

        private Companion() {
        }
    }
}
