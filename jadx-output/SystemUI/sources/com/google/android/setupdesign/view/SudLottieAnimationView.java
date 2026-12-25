package com.google.android.setupdesign.view;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.android.systemui.R;
import com.google.android.setupcompat.util.Logger;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SudLottieAnimationView extends LottieAnimationView implements View.OnClickListener, Animator.AnimatorListener, Animator.AnimatorPauseListener {
    private static final Companion Companion = new Companion();
    private static final Logger LOG = new Logger("SudLottieAnimationView");
    private final AccessibilityNodeInfoCompat.AccessibilityActionCompat actionInfoAnimatorPaused;
    private final AccessibilityNodeInfoCompat.AccessibilityActionCompat actionInfoAnimatorPlaying;
    private View.OnClickListener clickListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Logger getLOG() {
            return SudLottieAnimationView.LOG;
        }
    }

    public SudLottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.actionInfoAnimatorPlaying = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, getResources().getString(R.string.sud_lottie_animation_view_accessibility_action_pause));
        this.actionInfoAnimatorPaused = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, getResources().getString(R.string.sud_lottie_animation_view_accessibility_action_resume));
        super.setOnClickListener(this);
        setContentDescription(getResources().getString(R.string.sud_lottie_animation_view_accessibility_description));
        addAnimatorListener(this);
        addAnimatorPauseListener(this);
    }

    private final void setAccessibilityDelegate(final AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat) {
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: com.google.android.setupdesign.view.SudLottieAnimationView.setAccessibilityDelegate.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.addAction(accessibilityActionCompat);
            }
        });
    }

    public final View.OnClickListener getClickListener() {
        return this.clickListener;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorPauseListener
    public void onAnimationPause(Animator animator) {
        LOG.atInfo("onAnimationPause");
        setAccessibilityDelegate(this.actionInfoAnimatorPaused);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorPauseListener
    public void onAnimationResume(Animator animator) {
        LOG.atInfo("onAnimationResume");
        setAccessibilityDelegate(this.actionInfoAnimatorPlaying);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        LOG.atInfo("onAnimationStart");
        setAccessibilityDelegate(this.actionInfoAnimatorPlaying);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.clickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        if (isAnimating()) {
            pauseAnimation();
        } else {
            resumeAnimation();
        }
    }

    public final void setClickListener(View.OnClickListener onClickListener) {
        this.clickListener = onClickListener;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.clickListener = onClickListener;
    }

    public /* synthetic */ SudLottieAnimationView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SudLottieAnimationView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }
}
