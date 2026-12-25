package com.android.wm.shell.common.split;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.split.DividerSnapAlgorithm;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DividerResizeMenu extends FrameLayout {
    public static final Companion Companion = new Companion(null);
    private static final long HIDE_TIMEOUT_MS = 3000;
    private static final long TOUCH_ANIMATION_DURATION = 150;
    private boolean isShowing;
    private int mButtonGap;
    private int mButtonSize;
    private final Runnable mHideRunnable;
    private SplitLayout mSplitLayout;
    private final Rect mTempRect;
    private Function0 mVisibilityCallback;
    private final ImageView nextButton;
    private final ImageView prevButton;

    public DividerResizeMenu(Context context) {
        super(context);
        ImageView imageView = new ImageView(context);
        this.prevButton = imageView;
        ImageView imageView2 = new ImageView(context);
        this.nextButton = imageView2;
        this.mTempRect = new Rect();
        this.mHideRunnable = new Runnable() { // from class: com.android.wm.shell.common.split.DividerResizeMenu$mHideRunnable$1
            @Override // java.lang.Runnable
            public final void run() {
                this.this$0.hide();
            }
        };
        setupButton(imageView);
        setupButton(imageView2);
        addView(imageView);
        addView(imageView2);
        setClipChildren(false);
        setClipToPadding(false);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.common.split.DividerResizeMenu.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DividerResizeMenu.this.snapToPrev();
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.common.split.DividerResizeMenu.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DividerResizeMenu.this.snapToNext();
            }
        });
    }

    @VisibleForTesting
    public static /* synthetic */ void getNextButton$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getPrevButton$annotations() {
    }

    private final boolean isTouchInView(View view, float f, float f2) {
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        view.getGlobalVisibleRect(this.mTempRect);
        return this.mTempRect.contains((int) f, (int) f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetHideTimer() {
        removeCallbacks(this.mHideRunnable);
        postDelayed(this.mHideRunnable, HIDE_TIMEOUT_MS);
    }

    private final void setupButton(ImageView imageView) {
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.selectableItemBackgroundBorderless});
        imageView.setBackground(typedArrayObtainStyledAttributes.getDrawable(0));
        typedArrayObtainStyledAttributes.recycle();
        imageView.setVisibility(8);
        imageView.setAlpha(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void snapToNext() {
        resetHideTimer();
        SplitLayout splitLayout = this.mSplitLayout;
        if (splitLayout == null) {
            return;
        }
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, "DividerResizeMenu: Snap to next", new Object[0]);
        int dividerPosition = splitLayout.getDividerPosition();
        splitLayout.snapToTarget(dividerPosition, splitLayout.mDividerSnapAlgorithm.snapToNext(dividerPosition));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void snapToPrev() {
        resetHideTimer();
        SplitLayout splitLayout = this.mSplitLayout;
        if (splitLayout == null) {
            return;
        }
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, "DividerResizeMenu: Snap to previous", new Object[0]);
        int dividerPosition = splitLayout.getDividerPosition();
        splitLayout.snapToTarget(dividerPosition, splitLayout.mDividerSnapAlgorithm.snapToPrev(dividerPosition));
    }

    private final void updateButtonIcon(ImageView imageView, DividerSnapAlgorithm.SnapTarget snapTarget, boolean z, boolean z2) {
        SplitLayout splitLayout = this.mSplitLayout;
        if (splitLayout == null) {
            return;
        }
        DividerSnapAlgorithm dividerSnapAlgorithm = splitLayout.mDividerSnapAlgorithm;
        if (snapTarget == dividerSnapAlgorithm.getDismissStartTarget() || snapTarget == dividerSnapAlgorithm.getDismissEndTarget()) {
            imageView.setImageResource(com.android.wm.shell.R.drawable.split_ic_divider_menu_close);
            imageView.setRotation(0.0f);
            return;
        }
        imageView.setImageResource(com.android.wm.shell.R.drawable.split_ic_divider_menu_arrow);
        if (z2) {
            imageView.setRotation(z ? 0 : 180);
        } else {
            imageView.setRotation(z ? 90 : 270);
        }
    }

    private final void updateButtonSize(ImageView imageView) {
        if (this.mButtonSize > 0) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            int i = this.mButtonSize;
            layoutParams.width = i;
            layoutParams.height = i;
            layoutParams.gravity = 17;
            imageView.setLayoutParams(layoutParams);
        }
    }

    public final ImageView getNextButton() {
        return this.nextButton;
    }

    public final ImageView getPrevButton() {
        return this.prevButton;
    }

    public final void hide() {
        if (this.isShowing) {
            removeCallbacks(this.mHideRunnable);
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, "Hiding DividerResizeMenu", new Object[0]);
            AnimatorSet animatorSet = new AnimatorSet();
            ImageView imageView = this.prevButton;
            Property property = FrameLayout.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.nextButton, (Property<ImageView, Float>) property, 0.0f));
            animatorSet.setDuration(150L);
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.DividerResizeMenu.hide.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    DividerResizeMenu.this.getPrevButton().setVisibility(8);
                    DividerResizeMenu.this.getNextButton().setVisibility(8);
                    DividerResizeMenu.this.isShowing = false;
                    Function0 function0 = DividerResizeMenu.this.mVisibilityCallback;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
            animatorSet.start();
        }
    }

    public final boolean isShowing() {
        return this.isShowing;
    }

    public final boolean isTouchInside(float f, float f2) {
        if (this.isShowing) {
            return isTouchInView(this.prevButton, f, f2) || isTouchInView(this.nextButton, f, f2);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.mHideRunnable);
    }

    @VisibleForTesting
    public final void setVisible(boolean z) {
        this.isShowing = z;
    }

    public final void setup(SplitLayout splitLayout, Function0 function0) {
        this.mSplitLayout = splitLayout;
        this.mVisibilityCallback = function0;
        this.mButtonSize = getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.split_divider_button_size);
        this.mButtonGap = getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.split_divider_button_margin);
        updateButtonSize(this.prevButton);
        updateButtonSize(this.nextButton);
    }

    public final void show() {
        if (this.isShowing) {
            resetHideTimer();
            return;
        }
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, "Showing DividerResizeMenu", new Object[0]);
        updateButtons();
        AnimatorSet animatorSet = new AnimatorSet();
        ImageView imageView = this.prevButton;
        Property property = FrameLayout.ALPHA;
        animatorSet.playTogether(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.nextButton, (Property<ImageView, Float>) property, 1.0f));
        animatorSet.setDuration(150L);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.common.split.DividerResizeMenu.show.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DividerResizeMenu.this.isShowing = true;
                DividerResizeMenu.this.getPrevButton().setVisibility(0);
                DividerResizeMenu.this.getNextButton().setVisibility(0);
                DividerResizeMenu.this.getPrevButton().setAlpha(0.0f);
                DividerResizeMenu.this.getNextButton().setAlpha(0.0f);
                Function0 function0 = DividerResizeMenu.this.mVisibilityCallback;
                if (function0 != null) {
                    function0.invoke();
                }
                DividerResizeMenu.this.resetHideTimer();
            }
        });
        animatorSet.start();
    }

    public final void updateButtons() {
        SplitLayout splitLayout = this.mSplitLayout;
        if (splitLayout == null) {
            return;
        }
        resetHideTimer();
        boolean zIsLeftRightSplit = splitLayout.isLeftRightSplit();
        int dividerPosition = splitLayout.getDividerPosition();
        DividerSnapAlgorithm dividerSnapAlgorithm = splitLayout.mDividerSnapAlgorithm;
        DividerSnapAlgorithm.SnapTarget snapTargetSnapToPrev = dividerSnapAlgorithm.snapToPrev(dividerPosition);
        DividerSnapAlgorithm.SnapTarget snapTargetSnapToNext = dividerSnapAlgorithm.snapToNext(dividerPosition);
        ImageView imageView = this.prevButton;
        snapTargetSnapToPrev.getClass();
        updateButtonIcon(imageView, snapTargetSnapToPrev, true, zIsLeftRightSplit);
        ImageView imageView2 = this.nextButton;
        snapTargetSnapToNext.getClass();
        updateButtonIcon(imageView2, snapTargetSnapToNext, false, zIsLeftRightSplit);
        int dimensionPixelSize = getResources().getDimensionPixelSize(zIsLeftRightSplit ? com.android.wm.shell.R.dimen.split_divider_handle_height : com.android.wm.shell.R.dimen.split_divider_handle_width);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(zIsLeftRightSplit ? com.android.wm.shell.R.dimen.split_divider_handle_width : com.android.wm.shell.R.dimen.split_divider_handle_height);
        ImageView imageView3 = this.prevButton;
        if (zIsLeftRightSplit) {
            imageView3.setTranslationX((((-dimensionPixelSize) / 2.0f) - (this.mButtonSize / 2.0f)) - this.mButtonGap);
            this.prevButton.setTranslationY(0.0f);
            this.nextButton.setTranslationX((this.mButtonSize / 2.0f) + (dimensionPixelSize / 2.0f) + this.mButtonGap);
            this.nextButton.setTranslationY(0.0f);
            return;
        }
        imageView3.setTranslationX(0.0f);
        this.prevButton.setTranslationY((((-dimensionPixelSize2) / 2.0f) - (this.mButtonSize / 2.0f)) - this.mButtonGap);
        this.nextButton.setTranslationX(0.0f);
        this.nextButton.setTranslationY((this.mButtonSize / 2.0f) + (dimensionPixelSize2 / 2.0f) + this.mButtonGap);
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
