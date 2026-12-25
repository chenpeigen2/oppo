package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.FadeThroughDrawable;
import com.google.android.material.internal.FadeThroughUpdateListener;
import com.google.android.material.internal.MultiViewUpdateListener;
import com.google.android.material.internal.RectEvaluator;
import com.google.android.material.internal.ReversableAnimatedValueInterpolator;
import com.google.android.material.internal.ToolbarUtils;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.motion.MaterialMainContainerBackHelper;
import com.google.android.material.search.SearchView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SearchViewAnimationHelper {
    public MaterialMainContainerBackHelper backHelper;
    public AnimatorSet backProgressAnimatorSet;
    public ImageButton clearButton;
    public TouchObserverFrameLayout contentContainer;
    public View divider;
    public Toolbar dummyToolbar;
    public EditText editText;
    public FrameLayout headerContainer;
    public ClippableRoundedCornerLayout rootView;
    public View scrim;
    public SearchBar searchBar;
    public TextView searchPrefix;
    public SearchView searchView;
    public LinearLayout textContainer;
    public MaterialToolbar toolbar;
    public FrameLayout toolbarContainer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.material.search.SearchViewAnimationHelper$1, reason: invalid class name */
    public final class AnonymousClass1 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ SearchViewAnimationHelper this$0;

        public /* synthetic */ AnonymousClass1(SearchViewAnimationHelper searchViewAnimationHelper, int i) {
            this.$r8$classId = i;
            this.this$0 = searchViewAnimationHelper;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i = this.$r8$classId;
            SearchView.TransitionState transitionState = SearchView.TransitionState.SHOWN;
            SearchView.TransitionState transitionState2 = SearchView.TransitionState.HIDDEN;
            switch (i) {
                case 0:
                    if (!this.this$0.searchView.isAdjustNothingSoftInputMode()) {
                        this.this$0.searchView.requestFocusAndShowKeyboardIfNeeded();
                    }
                    this.this$0.searchView.setTransitionState(transitionState);
                    break;
                case 1:
                    this.this$0.rootView.setVisibility(8);
                    if (!this.this$0.searchView.isAdjustNothingSoftInputMode()) {
                        this.this$0.searchView.clearFocusAndHideKeyboard();
                    }
                    this.this$0.searchView.setTransitionState(transitionState2);
                    break;
                case 2:
                    if (!this.this$0.searchView.isAdjustNothingSoftInputMode()) {
                        this.this$0.searchView.requestFocusAndShowKeyboardIfNeeded();
                    }
                    this.this$0.searchView.setTransitionState(transitionState);
                    break;
                default:
                    this.this$0.rootView.setVisibility(8);
                    if (!this.this$0.searchView.isAdjustNothingSoftInputMode()) {
                        this.this$0.searchView.clearFocusAndHideKeyboard();
                    }
                    this.this$0.searchView.setTransitionState(transitionState2);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            int i = this.$r8$classId;
            SearchView.TransitionState transitionState = SearchView.TransitionState.HIDING;
            switch (i) {
                case 0:
                    this.this$0.rootView.setVisibility(0);
                    SearchBar searchBar = this.this$0.searchBar;
                    searchBar.searchBarAnimationHelper.getClass();
                    View centerView = searchBar.getCenterView();
                    if (centerView != null) {
                        centerView.setAlpha(0.0f);
                        break;
                    }
                    break;
                case 1:
                    this.this$0.searchView.setTransitionState(transitionState);
                    break;
                case 2:
                    this.this$0.rootView.setVisibility(0);
                    this.this$0.searchView.setTransitionState(SearchView.TransitionState.SHOWING);
                    break;
                default:
                    this.this$0.searchView.setTransitionState(transitionState);
                    break;
            }
        }
    }

    private int getFromTranslationY() {
        int height = (this.toolbarContainer.getHeight() / 2) + this.toolbarContainer.getTop();
        SearchBar searchBar = this.searchBar;
        int top = searchBar.getTop();
        for (ViewParent parent = searchBar.getParent(); (parent instanceof View) && parent != this.searchView.getParent(); parent = parent.getParent()) {
            top += ((View) parent).getTop();
        }
        return ((this.searchBar.getHeight() / 2) + top) - height;
    }

    public static Animator getTranslationAnimator(int i, int i2, View view, boolean z) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.translationXListener(view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(i2, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(MultiViewUpdateListener.translationYListener(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(z ? 300L : 250L);
        animatorSet.setInterpolator(ReversableAnimatedValueInterpolator.of(z, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
        return animatorSet;
    }

    private Animator getTranslationYAnimator() {
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.rootView;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.translationYListener(clippableRoundedCornerLayout));
        return valueAnimatorOfFloat;
    }

    private void setActionMenuViewAlphaIfNeeded(float f) {
        ActionMenuView actionMenuView;
        if (!this.searchView.animatedMenuItems || (actionMenuView = ToolbarUtils.getActionMenuView(this.toolbar)) == null) {
            return;
        }
        actionMenuView.setAlpha(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContentViewsAlpha(float f) {
        this.clearButton.setAlpha(f);
        this.divider.setAlpha(f);
        this.contentContainer.setAlpha(f);
        setActionMenuViewAlphaIfNeeded(f);
    }

    private void setFullDrawableProgressIfNeeded(Drawable drawable) {
        if (drawable instanceof DrawerArrowDrawable) {
            ((DrawerArrowDrawable) drawable).setProgress(1.0f);
        }
        if (drawable instanceof FadeThroughDrawable) {
            ((FadeThroughDrawable) drawable).setProgress(1.0f);
        }
    }

    private void setMenuItemsNotClickable(Toolbar toolbar) {
        ActionMenuView actionMenuView = ToolbarUtils.getActionMenuView(toolbar);
        if (actionMenuView != null) {
            for (int i = 0; i < actionMenuView.getChildCount(); i++) {
                View childAt = actionMenuView.getChildAt(i);
                childAt.setClickable(false);
                childAt.setFocusable(false);
                childAt.setFocusableInTouchMode(false);
            }
        }
    }

    public final void addBackButtonProgressAnimatorIfNeeded(AnimatorSet animatorSet) {
        ImageButton navigationIconButton = ToolbarUtils.getNavigationIconButton(this.toolbar);
        if (navigationIconButton == null) {
            return;
        }
        Drawable drawable = navigationIconButton.getDrawable();
        if (!this.searchView.animatedNavigationIcon) {
            setFullDrawableProgressIfNeeded(drawable);
            return;
        }
        int i = 0;
        int i2 = 1;
        if (drawable instanceof DrawerArrowDrawable) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            SearchViewAnimationHelper$$ExternalSyntheticLambda2 searchViewAnimationHelper$$ExternalSyntheticLambda2 = new SearchViewAnimationHelper$$ExternalSyntheticLambda2(i);
            searchViewAnimationHelper$$ExternalSyntheticLambda2.f$0 = (DrawerArrowDrawable) drawable;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(searchViewAnimationHelper$$ExternalSyntheticLambda2);
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
        if (drawable instanceof FadeThroughDrawable) {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            SearchViewAnimationHelper$$ExternalSyntheticLambda2 searchViewAnimationHelper$$ExternalSyntheticLambda22 = new SearchViewAnimationHelper$$ExternalSyntheticLambda2(i2);
            searchViewAnimationHelper$$ExternalSyntheticLambda22.f$0 = (FadeThroughDrawable) drawable;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(searchViewAnimationHelper$$ExternalSyntheticLambda22);
            animatorSet.playTogether(valueAnimatorOfFloat2);
        }
        SearchBar searchBar = this.searchBar;
        if (searchBar == null || searchBar.getNavigationIcon() != null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        SearchViewAnimationHelper$$ExternalSyntheticLambda2 searchViewAnimationHelper$$ExternalSyntheticLambda23 = new SearchViewAnimationHelper$$ExternalSyntheticLambda2(3);
        searchViewAnimationHelper$$ExternalSyntheticLambda23.f$0 = navigationIconButton;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat3.addUpdateListener(searchViewAnimationHelper$$ExternalSyntheticLambda23);
        animatorSet.playTogether(valueAnimatorOfFloat3);
    }

    public MaterialMainContainerBackHelper getBackHelper() {
        return this.backHelper;
    }

    public final AnimatorSet getButtonsTranslationAnimator(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        MaterialToolbar materialToolbar = this.toolbar;
        ImageButton navigationIconButton = ToolbarUtils.getNavigationIconButton(materialToolbar);
        if (navigationIconButton != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getTranslationXBetweenViews(ToolbarUtils.getNavigationIconButton(this.searchBar), navigationIconButton), 0.0f);
            valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.translationXListener(navigationIconButton));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(getFromTranslationY(), 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(MultiViewUpdateListener.translationYListener(navigationIconButton));
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        }
        ActionMenuView actionMenuView = ToolbarUtils.getActionMenuView(materialToolbar);
        if (actionMenuView != null) {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(getTranslationXBetweenViews(ToolbarUtils.getActionMenuView(this.searchBar), actionMenuView), 0.0f);
            valueAnimatorOfFloat3.addUpdateListener(MultiViewUpdateListener.translationXListener(actionMenuView));
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(getFromTranslationY(), 0.0f);
            valueAnimatorOfFloat4.addUpdateListener(MultiViewUpdateListener.translationYListener(actionMenuView));
            animatorSet.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4);
        }
        animatorSet.setDuration(z ? 300L : 250L);
        animatorSet.setInterpolator(ReversableAnimatedValueInterpolator.of(z, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
        return animatorSet;
    }

    public final AnimatorSet getExpandCollapseAnimatorSet(final boolean z) {
        Toolbar toolbar = this.dummyToolbar;
        SearchView searchView = this.searchView;
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.backProgressAnimatorSet == null) {
            Animator[] animatorArr = new Animator[2];
            AnimatorSet animatorSet2 = new AnimatorSet();
            addBackButtonProgressAnimatorIfNeeded(animatorSet2);
            animatorSet2.setDuration(z ? 300L : 250L);
            animatorSet2.setInterpolator(ReversableAnimatedValueInterpolator.of(z, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
            animatorArr[0] = animatorSet2;
            animatorArr[1] = getButtonsTranslationAnimator(z);
            animatorSet.playTogether(animatorArr);
        }
        Animator[] animatorArr2 = new Animator[10];
        TimeInterpolator timeInterpolator = z ? AnimationUtils.LINEAR_INTERPOLATOR : AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z ? 300L : 250L);
        valueAnimatorOfFloat.setStartDelay(z ? 100L : 0L);
        valueAnimatorOfFloat.setInterpolator(ReversableAnimatedValueInterpolator.of(z, timeInterpolator));
        valueAnimatorOfFloat.addUpdateListener(MultiViewUpdateListener.alphaListener(this.scrim));
        animatorArr2[0] = valueAnimatorOfFloat;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.rootView;
        MaterialMainContainerBackHelper materialMainContainerBackHelper = this.backHelper;
        Rect initialHideToClipBounds = materialMainContainerBackHelper.getInitialHideToClipBounds();
        Rect initialHideFromClipBounds = materialMainContainerBackHelper.getInitialHideFromClipBounds();
        if (initialHideToClipBounds == null) {
            initialHideToClipBounds = ViewUtils.calculateRectFromBounds(searchView);
        }
        if (initialHideFromClipBounds == null) {
            initialHideFromClipBounds = ViewUtils.calculateOffsetRectFromBounds(clippableRoundedCornerLayout, this.searchBar);
        }
        Rect rect = new Rect(initialHideFromClipBounds);
        float cornerSize = this.searchBar.getCornerSize();
        float[] cornerRadii = clippableRoundedCornerLayout.getCornerRadii();
        float[] expandedCornerRadii = materialMainContainerBackHelper.getExpandedCornerRadii();
        float[] fArr = {Math.max(cornerRadii[0], expandedCornerRadii[0]), Math.max(cornerRadii[1], expandedCornerRadii[1]), Math.max(cornerRadii[2], expandedCornerRadii[2]), Math.max(cornerRadii[3], expandedCornerRadii[3]), Math.max(cornerRadii[4], expandedCornerRadii[4]), Math.max(cornerRadii[5], expandedCornerRadii[5]), Math.max(cornerRadii[6], expandedCornerRadii[6]), Math.max(cornerRadii[7], expandedCornerRadii[7])};
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new RectEvaluator(rect), initialHideFromClipBounds, initialHideToClipBounds);
        SearchViewAnimationHelper$$ExternalSyntheticLambda1 searchViewAnimationHelper$$ExternalSyntheticLambda1 = new SearchViewAnimationHelper$$ExternalSyntheticLambda1();
        searchViewAnimationHelper$$ExternalSyntheticLambda1.f$0 = this;
        searchViewAnimationHelper$$ExternalSyntheticLambda1.f$1 = cornerSize;
        searchViewAnimationHelper$$ExternalSyntheticLambda1.f$2 = fArr;
        searchViewAnimationHelper$$ExternalSyntheticLambda1.f$3 = rect;
        VarHandle.storeStoreFence();
        valueAnimatorOfObject.addUpdateListener(searchViewAnimationHelper$$ExternalSyntheticLambda1);
        valueAnimatorOfObject.setDuration(z ? 300L : 250L);
        FastOutSlowInInterpolator fastOutSlowInInterpolator = AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
        valueAnimatorOfObject.setInterpolator(ReversableAnimatedValueInterpolator.of(z, fastOutSlowInInterpolator));
        animatorArr2[1] = valueAnimatorOfObject;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(z ? 50L : 42L);
        valueAnimatorOfFloat2.setStartDelay(z ? 250L : 0L);
        TimeInterpolator timeInterpolator2 = AnimationUtils.LINEAR_INTERPOLATOR;
        valueAnimatorOfFloat2.setInterpolator(ReversableAnimatedValueInterpolator.of(z, timeInterpolator2));
        valueAnimatorOfFloat2.addUpdateListener(MultiViewUpdateListener.alphaListener(this.clearButton));
        animatorArr2[2] = valueAnimatorOfFloat2;
        TouchObserverFrameLayout touchObserverFrameLayout = this.contentContainer;
        AnimatorSet animatorSet3 = new AnimatorSet();
        Animator[] animatorArr3 = new Animator[3];
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setDuration(z ? 150L : 83L);
        valueAnimatorOfFloat3.setStartDelay(z ? 75L : 0L);
        valueAnimatorOfFloat3.setInterpolator(ReversableAnimatedValueInterpolator.of(z, timeInterpolator2));
        valueAnimatorOfFloat3.addUpdateListener(MultiViewUpdateListener.alphaListener(this.divider, touchObserverFrameLayout));
        animatorArr3[0] = valueAnimatorOfFloat3;
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat((touchObserverFrameLayout.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        valueAnimatorOfFloat4.setDuration(z ? 300L : 250L);
        valueAnimatorOfFloat4.setInterpolator(ReversableAnimatedValueInterpolator.of(z, fastOutSlowInInterpolator));
        valueAnimatorOfFloat4.addUpdateListener(MultiViewUpdateListener.translationYListener(this.divider));
        animatorArr3[1] = valueAnimatorOfFloat4;
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.95f, 1.0f);
        valueAnimatorOfFloat5.setDuration(z ? 300L : 250L);
        valueAnimatorOfFloat5.setInterpolator(ReversableAnimatedValueInterpolator.of(z, fastOutSlowInInterpolator));
        valueAnimatorOfFloat5.addUpdateListener(MultiViewUpdateListener.scaleListener(touchObserverFrameLayout));
        animatorArr3[2] = valueAnimatorOfFloat5;
        animatorSet3.playTogether(animatorArr3);
        animatorArr2[3] = animatorSet3;
        View view = this.headerContainer;
        animatorArr2[4] = getTranslationAnimator(getFromTranslationXEnd(view), getFromTranslationY(), view, z);
        animatorArr2[5] = getTranslationAnimator(getFromTranslationXEnd(toolbar), getFromTranslationY(), toolbar, z);
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat6.setDuration(z ? 300L : 250L);
        valueAnimatorOfFloat6.setInterpolator(ReversableAnimatedValueInterpolator.of(z, fastOutSlowInInterpolator));
        if (searchView.animatedMenuItems) {
            valueAnimatorOfFloat6.addUpdateListener(new FadeThroughUpdateListener(ToolbarUtils.getActionMenuView(toolbar), ToolbarUtils.getActionMenuView(this.toolbar)));
        }
        animatorArr2[6] = valueAnimatorOfFloat6;
        animatorArr2[7] = getTranslationAnimatorForText(this.editText, z);
        animatorArr2[8] = getTranslationAnimatorForText(this.searchPrefix, z);
        AnimatorSet animatorSet4 = new AnimatorSet();
        if (this.searchBar != null && !TextUtils.equals(this.editText.getText(), this.searchBar.getText())) {
            ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
            SearchViewAnimationHelper$$ExternalSyntheticLambda2 searchViewAnimationHelper$$ExternalSyntheticLambda2 = new SearchViewAnimationHelper$$ExternalSyntheticLambda2(2);
            searchViewAnimationHelper$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat7.addUpdateListener(searchViewAnimationHelper$$ExternalSyntheticLambda2);
            animatorSet4.playTogether(valueAnimatorOfFloat7);
        }
        if (this.searchBar != null && TextUtils.equals(this.editText.getText(), this.searchBar.getText())) {
            Rect rect2 = new Rect(0, 0, this.editText.getWidth(), this.editText.getHeight());
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.searchBar.getTextView().getWidth(), this.editText.getWidth());
            SearchViewAnimationHelper$$ExternalSyntheticLambda0 searchViewAnimationHelper$$ExternalSyntheticLambda0 = new SearchViewAnimationHelper$$ExternalSyntheticLambda0();
            searchViewAnimationHelper$$ExternalSyntheticLambda0.f$0 = this;
            searchViewAnimationHelper$$ExternalSyntheticLambda0.f$1 = rect2;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt.addUpdateListener(searchViewAnimationHelper$$ExternalSyntheticLambda0);
            animatorSet4.playTogether(valueAnimatorOfInt);
        }
        animatorSet4.setDuration(z ? 300L : 250L);
        animatorSet4.setInterpolator(ReversableAnimatedValueInterpolator.of(z, timeInterpolator2));
        animatorArr2[9] = animatorSet4;
        animatorSet.playTogether(animatorArr2);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.search.SearchViewAnimationHelper.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                SearchViewAnimationHelper.this.setContentViewsAlpha(z ? 1.0f : 0.0f);
                SearchViewAnimationHelper.this.editText.setAlpha(1.0f);
                SearchBar searchBar = SearchViewAnimationHelper.this.searchBar;
                if (searchBar != null) {
                    searchBar.getTextView().setAlpha(1.0f);
                }
                SearchViewAnimationHelper.this.editText.setClipBounds(null);
                SearchViewAnimationHelper.this.rootView.resetClipBoundsAndCornerRadii();
                if (z) {
                    return;
                }
                SearchViewAnimationHelper.this.backHelper.expandedCornerRadii = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                SearchViewAnimationHelper.this.setContentViewsAlpha(z ? 0.0f : 1.0f);
            }
        });
        return animatorSet;
    }

    public final int getFromTranslationXEnd(View view) {
        int marginEnd = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginEnd();
        int viewLeftFromSearchViewParent = getViewLeftFromSearchViewParent(this.searchBar);
        return ViewUtils.isLayoutRtl(this.searchBar) ? viewLeftFromSearchViewParent - marginEnd : ((this.searchBar.getWidth() + viewLeftFromSearchViewParent) + marginEnd) - this.searchView.getWidth();
    }

    public final AnimatorSet getTranslateAnimatorSet(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(getTranslationYAnimator());
        addBackButtonProgressAnimatorIfNeeded(animatorSet);
        animatorSet.setInterpolator(ReversableAnimatedValueInterpolator.of(z, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
        animatorSet.setDuration(z ? 350L : 300L);
        return animatorSet;
    }

    public final Animator getTranslationAnimatorForText(View view, boolean z) {
        TextView placeholderTextView = this.searchBar.getPlaceholderTextView();
        if (TextUtils.isEmpty(placeholderTextView.getText()) || z) {
            placeholderTextView = this.searchBar.getTextView();
        }
        return getTranslationAnimator(getViewLeftFromSearchViewParent(placeholderTextView) - (this.textContainer.getLeft() + view.getLeft()), getFromTranslationY(), view, z);
    }

    public final int getTranslationXBetweenViews(View view, View view2) {
        if (view != null) {
            return getViewLeftFromSearchViewParent(view) - getViewLeftFromSearchViewParent(view2);
        }
        int marginStart = ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).getMarginStart();
        int paddingStart = this.searchBar.getPaddingStart();
        int viewLeftFromSearchViewParent = getViewLeftFromSearchViewParent(this.searchBar);
        return ViewUtils.isLayoutRtl(this.searchBar) ? (((this.searchBar.getWidth() + viewLeftFromSearchViewParent) + marginStart) - paddingStart) - this.searchView.getRight() : (viewLeftFromSearchViewParent - marginStart) + paddingStart;
    }

    public final int getViewLeftFromSearchViewParent(View view) {
        int left = view.getLeft();
        for (ViewParent parent = view.getParent(); (parent instanceof View) && parent != this.searchView.getParent(); parent = parent.getParent()) {
            left += ((View) parent).getLeft();
        }
        return left;
    }

    public final AnimatorSet hide() {
        SearchBar searchBar = this.searchBar;
        SearchView searchView = this.searchView;
        if (searchBar != null) {
            if (searchView.isAdjustNothingSoftInputMode()) {
                searchView.clearFocusAndHideKeyboard();
            }
            AnimatorSet expandCollapseAnimatorSet = getExpandCollapseAnimatorSet(false);
            expandCollapseAnimatorSet.addListener(new AnonymousClass1(this, 1));
            expandCollapseAnimatorSet.start();
            return expandCollapseAnimatorSet;
        }
        if (searchView.isAdjustNothingSoftInputMode()) {
            searchView.clearFocusAndHideKeyboard();
        }
        AnimatorSet translateAnimatorSet = getTranslateAnimatorSet(false);
        translateAnimatorSet.addListener(new AnonymousClass1(this, 3));
        translateAnimatorSet.start();
        return translateAnimatorSet;
    }

    public void setSearchBar(SearchBar searchBar) {
        this.searchBar = searchBar;
    }

    public final void show() {
        SearchView searchView = this.searchView;
        SearchBar searchBar = this.searchBar;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.rootView;
        if (searchBar == null) {
            if (searchView.isAdjustNothingSoftInputMode()) {
                SearchViewAnimationHelper$$ExternalSyntheticLambda6 searchViewAnimationHelper$$ExternalSyntheticLambda6 = new SearchViewAnimationHelper$$ExternalSyntheticLambda6(2);
                searchViewAnimationHelper$$ExternalSyntheticLambda6.f$0 = searchView;
                VarHandle.storeStoreFence();
                searchView.postDelayed(searchViewAnimationHelper$$ExternalSyntheticLambda6, 150L);
            }
            clippableRoundedCornerLayout.setVisibility(4);
            SearchViewAnimationHelper$$ExternalSyntheticLambda6 searchViewAnimationHelper$$ExternalSyntheticLambda62 = new SearchViewAnimationHelper$$ExternalSyntheticLambda6(1);
            searchViewAnimationHelper$$ExternalSyntheticLambda62.f$0 = this;
            VarHandle.storeStoreFence();
            clippableRoundedCornerLayout.post(searchViewAnimationHelper$$ExternalSyntheticLambda62);
            return;
        }
        if (searchView.isAdjustNothingSoftInputMode()) {
            searchView.requestFocusAndShowKeyboardIfNeeded();
        }
        searchView.setTransitionState(SearchView.TransitionState.SHOWING);
        Toolbar toolbar = this.dummyToolbar;
        Menu menu = toolbar.getMenu();
        if (menu != null) {
            menu.clear();
        }
        int i = 0;
        if (this.searchBar.getMenuResId() == -1 || !searchView.animatedMenuItems) {
            toolbar.setVisibility(8);
        } else {
            toolbar.inflateMenu(this.searchBar.getMenuResId());
            setMenuItemsNotClickable(toolbar);
            toolbar.setVisibility(0);
        }
        this.editText.setText(this.searchBar.getText());
        EditText editText = this.editText;
        editText.setSelection(editText.getText().length());
        clippableRoundedCornerLayout.setVisibility(4);
        SearchViewAnimationHelper$$ExternalSyntheticLambda6 searchViewAnimationHelper$$ExternalSyntheticLambda63 = new SearchViewAnimationHelper$$ExternalSyntheticLambda6(i);
        searchViewAnimationHelper$$ExternalSyntheticLambda63.f$0 = this;
        VarHandle.storeStoreFence();
        clippableRoundedCornerLayout.post(searchViewAnimationHelper$$ExternalSyntheticLambda63);
    }
}
