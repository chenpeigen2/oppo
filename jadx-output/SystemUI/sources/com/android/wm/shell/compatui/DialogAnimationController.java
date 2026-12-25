package com.android.wm.shell.compatui;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.IntProperty;
import android.util.Property;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.animation.Animation;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.internal.R$styleable;
import com.android.internal.policy.TransitionAnimation;
import com.android.wm.shell.compatui.DialogContainerSupplier;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class DialogAnimationController<T extends DialogContainerSupplier> {
    static final int BACKGROUND_DIM_ALPHA = 204;
    private static final Property<Drawable, Integer> DRAWABLE_ALPHA = new IntProperty<Drawable>("alpha") { // from class: com.android.wm.shell.compatui.DialogAnimationController.3
        @Override // android.util.Property
        public Integer get(Drawable drawable) {
            return Integer.valueOf(drawable.getAlpha());
        }

        @Override // android.util.IntProperty
        public void setValue(Drawable drawable, int i) {
            drawable.setAlpha(i);
        }
    };
    private static final int ENTER_ANIM_START_DELAY_MILLIS = 300;
    private final int mAnimStyleResId;

    @Nullable
    private Animator mBackgroundDimAnimator;

    @Nullable
    private Animation mDialogAnimation;
    private final String mPackageName;
    private final String mTag;
    private final TransitionAnimation mTransitionAnimation;

    public DialogAnimationController(Context context, String str) {
        this.mTransitionAnimation = new TransitionAnimation(context, false, str);
        this.mAnimStyleResId = new ContextThemeWrapper(context, R.style.ThemeOverlay.Material.Dialog).getTheme().obtainStyledAttributes(R$styleable.Window).getResourceId(8, 0);
        this.mPackageName = context.getPackageName();
        this.mTag = str;
    }

    private static Animator getAlphaAnimator(Drawable drawable, int i, long j) {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, DRAWABLE_ALPHA, i);
        objectAnimatorOfInt.setDuration(j);
        return objectAnimatorOfInt;
    }

    private Animation.AnimationListener getAnimationListener(final Runnable runnable, final Runnable runnable2) {
        return new Animation.AnimationListener(this) { // from class: com.android.wm.shell.compatui.DialogAnimationController.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                runnable2.run();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                runnable.run();
            }
        };
    }

    private AnimatorListenerAdapter getDimAnimatorListener() {
        return new AnimatorListenerAdapter() { // from class: com.android.wm.shell.compatui.DialogAnimationController.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                DialogAnimationController.this.mBackgroundDimAnimator = null;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startEnterAnimation$1(Runnable runnable) {
        this.mDialogAnimation = null;
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startExitAnimation$2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startExitAnimation$3(View view, Runnable runnable) {
        view.setAlpha(0.0f);
        this.mDialogAnimation = null;
        runnable.run();
    }

    private Animation loadAnimation(int i) {
        Animation animationLoadAnimationAttr = this.mTransitionAnimation.loadAnimationAttr(this.mPackageName, this.mAnimStyleResId, i, false);
        if (animationLoadAnimationAttr == null) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Failed to load animation ", this.mTag);
        }
        return animationLoadAnimationAttr;
    }

    public void cancelAnimation() {
        Animation animation = this.mDialogAnimation;
        if (animation != null) {
            animation.cancel();
            this.mDialogAnimation = null;
        }
        Animator animator = this.mBackgroundDimAnimator;
        if (animator != null) {
            animator.cancel();
            this.mBackgroundDimAnimator = null;
        }
    }

    public void startEnterAnimation(@NonNull T t, Runnable runnable) {
        cancelAnimation();
        View dialogContainerView = t.getDialogContainerView();
        Animation animationLoadAnimation = loadAnimation(0);
        this.mDialogAnimation = animationLoadAnimation;
        if (animationLoadAnimation == null) {
            runnable.run();
            return;
        }
        DialogAnimationController$$ExternalSyntheticLambda0 dialogAnimationController$$ExternalSyntheticLambda0 = new DialogAnimationController$$ExternalSyntheticLambda0();
        dialogAnimationController$$ExternalSyntheticLambda0.f$0 = dialogContainerView;
        VarHandle.storeStoreFence();
        DialogAnimationController$$ExternalSyntheticLambda1 dialogAnimationController$$ExternalSyntheticLambda1 = new DialogAnimationController$$ExternalSyntheticLambda1();
        dialogAnimationController$$ExternalSyntheticLambda1.f$0 = this;
        dialogAnimationController$$ExternalSyntheticLambda1.f$1 = runnable;
        VarHandle.storeStoreFence();
        animationLoadAnimation.setAnimationListener(getAnimationListener(dialogAnimationController$$ExternalSyntheticLambda0, dialogAnimationController$$ExternalSyntheticLambda1));
        Animator alphaAnimator = getAlphaAnimator(t.getBackgroundDimDrawable(), 204, this.mDialogAnimation.getDuration());
        this.mBackgroundDimAnimator = alphaAnimator;
        alphaAnimator.addListener(getDimAnimatorListener());
        this.mDialogAnimation.setStartOffset(300L);
        this.mBackgroundDimAnimator.setStartDelay(300L);
        dialogContainerView.startAnimation(this.mDialogAnimation);
        this.mBackgroundDimAnimator.start();
    }

    public void startExitAnimation(@NonNull T t, Runnable runnable) {
        cancelAnimation();
        View dialogContainerView = t.getDialogContainerView();
        Animation animationLoadAnimation = loadAnimation(1);
        this.mDialogAnimation = animationLoadAnimation;
        if (animationLoadAnimation == null) {
            runnable.run();
            return;
        }
        DialogAnimationController$$ExternalSyntheticLambda2 dialogAnimationController$$ExternalSyntheticLambda2 = new DialogAnimationController$$ExternalSyntheticLambda2();
        DialogAnimationController$$ExternalSyntheticLambda3 dialogAnimationController$$ExternalSyntheticLambda3 = new DialogAnimationController$$ExternalSyntheticLambda3();
        dialogAnimationController$$ExternalSyntheticLambda3.f$0 = this;
        dialogAnimationController$$ExternalSyntheticLambda3.f$1 = dialogContainerView;
        dialogAnimationController$$ExternalSyntheticLambda3.f$2 = runnable;
        VarHandle.storeStoreFence();
        animationLoadAnimation.setAnimationListener(getAnimationListener(dialogAnimationController$$ExternalSyntheticLambda2, dialogAnimationController$$ExternalSyntheticLambda3));
        Animator alphaAnimator = getAlphaAnimator(t.getBackgroundDimDrawable(), 0, this.mDialogAnimation.getDuration());
        this.mBackgroundDimAnimator = alphaAnimator;
        alphaAnimator.addListener(getDimAnimatorListener());
        dialogContainerView.startAnimation(this.mDialogAnimation);
        this.mBackgroundDimAnimator.start();
    }
}
