package com.android.wm.shell.windowdecor;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import com.android.wm.shell.R;
import com.google.android.setupdesign.view.GradientCircularProgressIndicator;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MaximizeButtonView extends FrameLayout {
    public static final Companion Companion = new Companion(null);
    private static final int OPACITY_15 = 38;
    private boolean hoverDisabled;
    private final AnimatorSet hoverProgressAnimatorSet;
    private final ImageButton maximizeWindow;
    public Function0 onHoverAnimationFinishedListener;
    private final Lazy progressBar$delegate;
    private ViewStub stubProgressBarContainer;

    public MaximizeButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.hoverProgressAnimatorSet = new AnimatorSet();
        MaximizeButtonView$$ExternalSyntheticLambda2 maximizeButtonView$$ExternalSyntheticLambda2 = new MaximizeButtonView$$ExternalSyntheticLambda2();
        maximizeButtonView$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.progressBar$delegate = LazyKt__LazyJVMKt.lazy(maximizeButtonView$$ExternalSyntheticLambda2);
        LayoutInflater.from(context).inflate(R.layout.maximize_menu_button, (ViewGroup) this, true);
        this.stubProgressBarContainer = (ViewStub) requireViewById(R.id.stub_progress_bar_container);
        this.maximizeWindow = (ImageButton) requireViewById(R.id.maximize_window);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProgressBar getProgressBar() {
        return (ProgressBar) this.progressBar$delegate.getValue();
    }

    private final void onProgressBarInflated(final Function2 function2) {
        ViewStub viewStub = this.stubProgressBarContainer;
        if (viewStub == null) {
            viewStub = null;
        }
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: com.android.wm.shell.windowdecor.MaximizeButtonView.onProgressBarInflated.1
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                FrameLayout frameLayout = (FrameLayout) view;
                function2.invoke(frameLayout, (ProgressBar) frameLayout.requireViewById(R.id.progress_bar));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProgressBar progressBar_delegate$lambda$0(MaximizeButtonView maximizeButtonView) {
        ViewStub viewStub = maximizeButtonView.stubProgressBarContainer;
        if (viewStub == null) {
            viewStub = null;
        }
        return (ProgressBar) ((FrameLayout) viewStub.inflate()).requireViewById(R.id.progress_bar);
    }

    public static /* synthetic */ void setAnimationTints$default(MaximizeButtonView maximizeButtonView, boolean z, ColorStateList colorStateList, Integer num, Drawable drawable, int i, Object obj) {
        if ((i & 2) != 0) {
            colorStateList = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            drawable = null;
        }
        maximizeButtonView.setAnimationTints(z, colorStateList, num, drawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setAnimationTints$lambda$9(Integer num, FrameLayout frameLayout, ProgressBar progressBar) {
        progressBar.setProgressTintList(ColorStateList.valueOf(num.intValue()).withAlpha(38));
        progressBar.setProgressBackgroundTintList(ColorStateList.valueOf(0));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setDimensions$lambda$15(int i, int i2, FrameLayout frameLayout, ProgressBar progressBar) {
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        frameLayout.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = progressBar.getLayoutParams();
        layoutParams2.width = i;
        layoutParams2.height = i2;
        progressBar.setLayoutParams(layoutParams2);
        return Unit.INSTANCE;
    }

    public final void cancelHoverAnimation() {
        ArrayList<Animator> childAnimations = this.hoverProgressAnimatorSet.getChildAnimations();
        int size = childAnimations.size();
        int i = 0;
        while (i < size) {
            Animator animator = childAnimations.get(i);
            i++;
            animator.removeAllListeners();
        }
        this.hoverProgressAnimatorSet.cancel();
        getProgressBar().setVisibility(4);
    }

    public final boolean getHoverDisabled() {
        return this.hoverDisabled;
    }

    public final Function0 getOnHoverAnimationFinishedListener() {
        Function0 function0 = this.onHoverAnimationFinishedListener;
        if (function0 != null) {
            return function0;
        }
        return null;
    }

    public final void setAnimationTints(boolean z, ColorStateList colorStateList, Integer num, Drawable drawable) {
        if (colorStateList == null) {
            Path$$ExternalSyntheticBUOutline0.m("Icon foreground color must be non-null");
            return;
        }
        if (num == null) {
            Path$$ExternalSyntheticBUOutline0.m("Base foreground color must be non-null");
            return;
        }
        if (drawable == null) {
            Path$$ExternalSyntheticBUOutline0.m("Background drawable must be non-null");
            return;
        }
        this.maximizeWindow.setImageTintList(colorStateList);
        this.maximizeWindow.setBackground(drawable);
        MaximizeButtonView$$ExternalSyntheticLambda0 maximizeButtonView$$ExternalSyntheticLambda0 = new MaximizeButtonView$$ExternalSyntheticLambda0();
        maximizeButtonView$$ExternalSyntheticLambda0.f$0 = num;
        VarHandle.storeStoreFence();
        onProgressBarInflated(maximizeButtonView$$ExternalSyntheticLambda0);
    }

    public final void setDimensions(int i, int i2, Rect rect) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        setLayoutParams(layoutParams);
        ImageButton imageButton = this.maximizeWindow;
        ViewGroup.LayoutParams layoutParams2 = imageButton.getLayoutParams();
        layoutParams2.width = i;
        layoutParams2.height = i2;
        imageButton.setLayoutParams(layoutParams2);
        this.maximizeWindow.setPadding(rect.left, rect.top, rect.right, rect.bottom);
        ViewStub viewStub = this.stubProgressBarContainer;
        ViewStub viewStub2 = viewStub == null ? null : viewStub;
        if (viewStub == null) {
            viewStub = null;
        }
        ViewGroup.LayoutParams layoutParams3 = viewStub.getLayoutParams();
        layoutParams3.width = i;
        layoutParams3.height = i2;
        viewStub2.setLayoutParams(layoutParams3);
        MaximizeButtonView$$ExternalSyntheticLambda1 maximizeButtonView$$ExternalSyntheticLambda1 = new MaximizeButtonView$$ExternalSyntheticLambda1();
        maximizeButtonView$$ExternalSyntheticLambda1.f$0 = i;
        maximizeButtonView$$ExternalSyntheticLambda1.f$1 = i2;
        VarHandle.storeStoreFence();
        onProgressBarInflated(maximizeButtonView$$ExternalSyntheticLambda1);
    }

    public final void setHoverDisabled(boolean z) {
        this.hoverDisabled = z;
    }

    public final void setIcon(int i) {
        this.maximizeWindow.setImageResource(i);
    }

    public final void setOnHoverAnimationFinishedListener(Function0 function0) {
        this.onHoverAnimationFinishedListener = function0;
    }

    public final void startHoverAnimation() {
        if (this.hoverDisabled) {
            return;
        }
        if (this.hoverProgressAnimatorSet.isRunning()) {
            cancelHoverAnimation();
        }
        this.maximizeWindow.getBackground().setAlpha(0);
        AnimatorSet animatorSet = this.hoverProgressAnimatorSet;
        final ValueAnimator duration = ValueAnimator.ofInt(0, 255).setDuration(50L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.windowdecor.MaximizeButtonView$startHoverAnimation$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.this$0.maximizeWindow.getBackground().setAlpha(((Integer) duration.getAnimatedValue()).intValue());
            }
        });
        ObjectAnimator duration2 = ObjectAnimator.ofInt(getProgressBar(), GradientCircularProgressIndicator.STATE_PROGRESS, 100).setDuration(350L);
        duration2.getClass();
        duration2.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.windowdecor.MaximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnStart$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                this.this$0.getProgressBar().setProgress(0, false);
                this.this$0.getProgressBar().setVisibility(0);
            }
        });
        duration2.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.windowdecor.MaximizeButtonView$startHoverAnimation$lambda$4$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                this.this$0.getProgressBar().setVisibility(4);
                this.this$0.getOnHoverAnimationFinishedListener().invoke();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        animatorSet.playSequentially(duration, duration2);
        this.hoverProgressAnimatorSet.start();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
