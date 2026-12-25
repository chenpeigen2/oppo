package com.android.wm.shell.compatui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.TaskInfo;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.function.BiConsumer;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ReachabilityEduLayout extends FrameLayout {
    private static final float ALPHA_FULL_OPAQUE = 1.0f;
    private static final float ALPHA_FULL_TRANSPARENT = 0.0f;
    private static final String ALPHA_PROPERTY_NAME = "alpha";
    private static final long MARGINS_ANIMATION_DURATION_MS = 250;
    private static final long VISIBILITY_ANIMATION_DURATION_MS = 400;
    private int mLastBottomMargin;
    private int mLastLeftMargin;
    private int mLastRightMargin;
    private int mLastTopMargin;
    private View mMoveDownButton;
    private View mMoveLeftButton;
    private View mMoveRightButton;
    private View mMoveUpButton;
    private ReachabilityEduWindowManager mWindowManager;

    public ReachabilityEduLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mLastLeftMargin = -1;
        this.mLastRightMargin = -1;
        this.mLastTopMargin = -1;
        this.mLastBottomMargin = -1;
    }

    private void handleLetterboxHorizontalPosition(int i, int i2) {
        ReachabilityEduLayout reachabilityEduLayout;
        hideItem(this.mMoveUpButton);
        hideItem(this.mMoveDownButton);
        this.mLastTopMargin = -1;
        this.mLastBottomMargin = -1;
        int i3 = i / 2;
        int i4 = i2 * i3;
        int i5 = i - i4;
        int measuredWidth = this.mMoveLeftButton.getMeasuredWidth();
        View view = this.mMoveLeftButton;
        int i6 = 2;
        if (i4 >= measuredWidth) {
            int measuredWidth2 = (i3 - view.getMeasuredWidth()) / 2;
            if (this.mLastLeftMargin == -1) {
                this.mLastLeftMargin = measuredWidth2;
            }
            int i7 = this.mLastLeftMargin;
            View view2 = this.mMoveLeftButton;
            if (i7 != measuredWidth2) {
                reachabilityEduLayout = this;
                reachabilityEduLayout.marginAnimator(view2, new ReachabilityEduLayout$$ExternalSyntheticLambda0(i6), new ReachabilityEduLayout$$ExternalSyntheticLambda1(i6), i7, measuredWidth2).start();
            } else {
                reachabilityEduLayout = this;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
                layoutParams.leftMargin = reachabilityEduLayout.mLastLeftMargin;
                reachabilityEduLayout.mMoveLeftButton.setLayoutParams(layoutParams);
            }
            reachabilityEduLayout.showItem(reachabilityEduLayout.mMoveLeftButton);
        } else {
            reachabilityEduLayout = this;
            reachabilityEduLayout.hideItem(view);
            reachabilityEduLayout.mLastLeftMargin = -1;
        }
        int measuredWidth3 = reachabilityEduLayout.mMoveRightButton.getMeasuredWidth();
        View view3 = reachabilityEduLayout.mMoveRightButton;
        if (i5 < measuredWidth3) {
            reachabilityEduLayout.hideItem(view3);
            reachabilityEduLayout.mLastRightMargin = -1;
            return;
        }
        int measuredWidth4 = (i3 - view3.getMeasuredWidth()) / 2;
        if (reachabilityEduLayout.mLastRightMargin == -1) {
            reachabilityEduLayout.mLastRightMargin = measuredWidth4;
        }
        int i8 = reachabilityEduLayout.mLastRightMargin;
        View view4 = reachabilityEduLayout.mMoveRightButton;
        if (i8 != measuredWidth4) {
            int i9 = 3;
            reachabilityEduLayout.marginAnimator(view4, new ReachabilityEduLayout$$ExternalSyntheticLambda0(i9), new ReachabilityEduLayout$$ExternalSyntheticLambda1(i9), i8, measuredWidth4).start();
        } else {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view4.getLayoutParams();
            layoutParams2.rightMargin = reachabilityEduLayout.mLastRightMargin;
            reachabilityEduLayout.mMoveRightButton.setLayoutParams(layoutParams2);
        }
        reachabilityEduLayout.showItem(reachabilityEduLayout.mMoveRightButton);
    }

    private void handleLetterboxVerticalPosition(int i, int i2) {
        ReachabilityEduLayout reachabilityEduLayout;
        hideItem(this.mMoveLeftButton);
        hideItem(this.mMoveRightButton);
        this.mLastLeftMargin = -1;
        this.mLastRightMargin = -1;
        int i3 = i / 2;
        int i4 = i2 * i3;
        int i5 = i - i4;
        int measuredHeight = this.mMoveUpButton.getMeasuredHeight();
        View view = this.mMoveUpButton;
        if (i4 >= measuredHeight) {
            int measuredHeight2 = (i3 - view.getMeasuredHeight()) / 2;
            if (this.mLastTopMargin == -1) {
                this.mLastTopMargin = measuredHeight2;
            }
            int i6 = this.mLastTopMargin;
            View view2 = this.mMoveUpButton;
            if (i6 != measuredHeight2) {
                int i7 = 0;
                reachabilityEduLayout = this;
                reachabilityEduLayout.marginAnimator(view2, new ReachabilityEduLayout$$ExternalSyntheticLambda0(i7), new ReachabilityEduLayout$$ExternalSyntheticLambda1(i7), i6, measuredHeight2).start();
            } else {
                reachabilityEduLayout = this;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
                layoutParams.topMargin = reachabilityEduLayout.mLastTopMargin;
                reachabilityEduLayout.mMoveUpButton.setLayoutParams(layoutParams);
            }
            reachabilityEduLayout.showItem(reachabilityEduLayout.mMoveUpButton);
        } else {
            reachabilityEduLayout = this;
            reachabilityEduLayout.hideItem(view);
            reachabilityEduLayout.mLastTopMargin = -1;
        }
        int measuredHeight3 = reachabilityEduLayout.mMoveDownButton.getMeasuredHeight();
        View view3 = reachabilityEduLayout.mMoveDownButton;
        if (i5 < measuredHeight3) {
            reachabilityEduLayout.hideItem(view3);
            reachabilityEduLayout.mLastBottomMargin = -1;
            return;
        }
        int measuredHeight4 = (i3 - view3.getMeasuredHeight()) / 2;
        if (reachabilityEduLayout.mLastBottomMargin == -1) {
            reachabilityEduLayout.mLastBottomMargin = measuredHeight4;
        }
        int i8 = reachabilityEduLayout.mLastBottomMargin;
        View view4 = reachabilityEduLayout.mMoveDownButton;
        if (i8 != measuredHeight4) {
            int i9 = 1;
            reachabilityEduLayout.marginAnimator(view4, new ReachabilityEduLayout$$ExternalSyntheticLambda0(i9), new ReachabilityEduLayout$$ExternalSyntheticLambda1(i9), i8, measuredHeight4).start();
        } else {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view4.getLayoutParams();
            layoutParams2.bottomMargin = reachabilityEduLayout.mLastBottomMargin;
            reachabilityEduLayout.mMoveDownButton.setLayoutParams(layoutParams2);
        }
        reachabilityEduLayout.showItem(reachabilityEduLayout.mMoveDownButton);
    }

    private void hideImmediately(View view) {
        view.setAlpha(0.0f);
        view.setVisibility(4);
    }

    private void hideItem(final View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.compatui.ReachabilityEduLayout.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                view.setVisibility(4);
            }
        });
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$handleLetterboxHorizontalPosition$1(FrameLayout.LayoutParams layoutParams) {
        return Integer.valueOf(layoutParams.leftMargin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleLetterboxHorizontalPosition$2(FrameLayout.LayoutParams layoutParams, Integer num) {
        layoutParams.leftMargin = num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$handleLetterboxHorizontalPosition$3(FrameLayout.LayoutParams layoutParams) {
        return Integer.valueOf(layoutParams.rightMargin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleLetterboxHorizontalPosition$4(FrameLayout.LayoutParams layoutParams, Integer num) {
        layoutParams.rightMargin = num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$handleLetterboxVerticalPosition$5(FrameLayout.LayoutParams layoutParams) {
        return Integer.valueOf(layoutParams.topMargin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleLetterboxVerticalPosition$6(FrameLayout.LayoutParams layoutParams, Integer num) {
        layoutParams.topMargin = num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$handleLetterboxVerticalPosition$7(FrameLayout.LayoutParams layoutParams) {
        return Integer.valueOf(layoutParams.bottomMargin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleLetterboxVerticalPosition$8(FrameLayout.LayoutParams layoutParams, Integer num) {
        layoutParams.bottomMargin = num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$marginAnimator$0(BiConsumer biConsumer, FrameLayout.LayoutParams layoutParams, View view, ValueAnimator valueAnimator) {
        biConsumer.accept(layoutParams, (Integer) valueAnimator.getAnimatedValue());
        view.requestLayout();
    }

    private Animator marginAnimator(View view, Function<FrameLayout.LayoutParams, Integer> function, BiConsumer<FrameLayout.LayoutParams, Integer> biConsumer, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(function.apply(layoutParams).intValue(), i, i2);
        ReachabilityEduLayout$$ExternalSyntheticLambda8 reachabilityEduLayout$$ExternalSyntheticLambda8 = new ReachabilityEduLayout$$ExternalSyntheticLambda8();
        reachabilityEduLayout$$ExternalSyntheticLambda8.f$0 = biConsumer;
        reachabilityEduLayout$$ExternalSyntheticLambda8.f$1 = layoutParams;
        reachabilityEduLayout$$ExternalSyntheticLambda8.f$2 = view;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(reachabilityEduLayout$$ExternalSyntheticLambda8);
        valueAnimatorOfInt.setDuration(250L);
        return valueAnimatorOfInt;
    }

    private void showItem(final View view) {
        view.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.compatui.ReachabilityEduLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                view.setVisibility(0);
            }
        });
        objectAnimatorOfFloat.start();
    }

    public void handleVisibility(boolean z, boolean z2, int i, int i2, int i3, int i4, CompatUIConfiguration compatUIConfiguration, TaskInfo taskInfo) {
        hideAllImmediately();
        if (z && i2 != -1) {
            handleLetterboxHorizontalPosition(i3, i2);
            compatUIConfiguration.setUserHasSeenHorizontalReachabilityEducation(taskInfo);
        } else {
            if (!z2 || i == -1) {
                return;
            }
            handleLetterboxVerticalPosition(i4, i);
            compatUIConfiguration.setUserHasSeenVerticalReachabilityEducation(taskInfo);
        }
    }

    public void hideAllImmediately() {
        hideImmediately(this.mMoveLeftButton);
        hideImmediately(this.mMoveRightButton);
        hideImmediately(this.mMoveUpButton);
        hideImmediately(this.mMoveDownButton);
        this.mLastLeftMargin = -1;
        this.mLastRightMargin = -1;
        this.mLastTopMargin = -1;
        this.mLastBottomMargin = -1;
    }

    public void inject(ReachabilityEduWindowManager reachabilityEduWindowManager) {
        this.mWindowManager = reachabilityEduWindowManager;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mMoveLeftButton = findViewById(R.id.reachability_move_left_button);
        this.mMoveRightButton = findViewById(R.id.reachability_move_right_button);
        this.mMoveUpButton = findViewById(R.id.reachability_move_up_button);
        this.mMoveDownButton = findViewById(R.id.reachability_move_down_button);
        this.mMoveLeftButton.measure(0, 0);
        this.mMoveRightButton.measure(0, 0);
        this.mMoveUpButton.measure(0, 0);
        this.mMoveDownButton.measure(0, 0);
    }

    public ReachabilityEduLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ReachabilityEduLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ReachabilityEduLayout(Context context) {
        this(context, null);
    }
}
