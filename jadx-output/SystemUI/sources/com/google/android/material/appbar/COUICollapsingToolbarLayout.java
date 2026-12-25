package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import androidx.core.math.MathUtils;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.searchview.COUISearchBar;
import com.coui.appcompat.searchview.COUISearchViewAnimate;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.toolbar.ToolbarTextTransitionController;
import com.coui.appcompat.uiutil.UIUtil;
import com.google.android.material.R$styleable;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.appbar.COUIAppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.StaticLayoutBuilderCompat;
import com.google.android.material.appbar.olivelink.COUICollapsableAppBarLayoutParams;
import com.google.android.material.appbar.olivelink.COUICollapsableAppBarLayoutParamsExtKt;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUICollapsingToolbarLayout extends FrameLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    private static final long DEFAULT_FADE_IN_ALPHA_ANIMATION_DURATION = 200;
    private static final float DEFAULT_FADE_MODE_EXPANSION_FRACTION = 0.15f;
    private static final float DEFAULT_FADE_MODE_EXPANSION_FRACTION_ERROR = 0.02f;
    private static final float DEFAULT_FADE_MODE_START_FRACTION = 1.0f;
    private static final long DEFAULT_FADE_OUT_ALPHA_ANIMATION_DURATION = 150;
    private static final int DEFAULT_NORMAL_TEXT_COLOR_ALPHA = 255;
    private static final float DEFAULT_SCALE_MODE_START_FRACTION = 0.5f;
    private static final int DEFAULT_SCRIM_ANIMATION_DURATION = 600;
    private static final int DEF_STYLE_RES = 2132019704;
    private static final String ELLIPSIS_NORMAL = "…";
    private static final String ELLIPSIS_TWO_DOTS = "‥";
    private static final float FADE_MODE_EXPANSION_FRACTION_ERROR_WITH_SEARCH = 0.0075f;
    private static final float FADE_MODE_EXPANSION_FRACTION_WITH_SEARCH = 0.35f;
    private static final boolean IS_DEBUG_COUI = false;
    private static final String TAG_COUI = "COUICollapsingToolbar";
    private static final float TEXT_RENDER_EFFECT_MAX_VALUE = 15.0f;
    public static final int TITLE_COLLAPSE_MODE_FADE = 1;
    public static final int TITLE_COLLAPSE_MODE_SCALE = 0;
    private static final PathInterpolator TITLE_PATH_INTERPOLATOR = new COUIEaseInterpolator();
    private COUISpringAnimation mAlphaSpringAnimation;
    private Rect mCollapsedBounds;
    private int mCollapsedSubtitleMarginTopIfNotHidden;
    private ColorStateList mCollapsedTextColor;
    private final RectF mCollapsedTitleOverlayRectScratch;
    private float mCollapsedTitleTextSizeDefault;
    private float mCollapsedTitleTextSizeWithSubtitle;
    final COUICollapsingTextHelper mCollapsingTextHelper;
    private boolean mCollapsingTitleEnabled;
    private Drawable mContentScrim;
    private ColorDrawable mContentScrimDrawable;
    private COUIToolbar mCouiToolbar;
    private RectF mCurrentBounds;
    int mCurrentOffset;
    private boolean mDrawCollapsingTitle;
    private View mDummyView;
    final ElevationOverlayProvider mElevationOverlayProvider;
    private Rect mExpandedBounds;
    private int mExpandedMarginBottom;
    private int mExpandedMarginEnd;
    private int mExpandedMarginStart;
    private int mExpandedMarginTop;
    private int mExtraMultilineHeight;
    private boolean mExtraMultilineHeightEnabled;
    private float mFadeModeExpansionFraction;
    private float mFadeModeExpansionFractionError;
    private boolean mForceApplySystemWindowInsetTop;
    private View mIconView;
    private ViewTreeObserver.OnGlobalLayoutListener mIconViewFirstLayoutListener;
    private boolean mIsAllowFadeInAnimation;
    private boolean mIsAllowFadeOutAnimation;
    private boolean mIsContentSwitching;
    private boolean mIsInsideSideNavigationBar;
    WindowInsetsCompat mLastInsets;
    private COUIAppBarLayout.OnOffsetChangedListener mOnOffsetChangedListener;
    private ViewTreeObserver.OnPreDrawListener mPendingTitlePreDraw;
    private boolean mRefreshToolbar;
    private int mScrimAlpha;
    private long mScrimAnimationDuration;
    private ValueAnimator mScrimAnimator;
    private int mScrimVisibleHeightTrigger;
    private boolean mScrimsAreShown;
    Drawable mStatusBarScrim;
    private StaticLayout mTextLayout;
    private TextPaint mTextPaint;
    private ToolbarTextTransitionController mTextTransitionController;
    private int mTitleCollapseMode;
    private StaticLayout mTitleExitOverlayLayoutSnapshot;
    private boolean mTitleExitOverlayPrepared;
    private View mTitleExitOverlayViewCollapsed;
    private View mTitleExitOverlayViewExpanded;
    private float mTitleExtraAlpha;
    private float mTitleExtraScale;
    private float mTitleExtraTranslationY;
    private View mTitleOverlayInView;
    private boolean mTitleSwitchExitOldDirect;
    private boolean mTitleSwitchExitOldExpanded;
    private final RectF mTitleSwitchExitOldRect;
    private final float[] mTitleTransformPivotScratch;
    private int mTitleTranslateOffset;
    private final Rect mTmpRect;
    private ViewGroup mToolbar;
    private View mToolbarDirectChild;
    private int mToolbarId;
    private int mToolbarNormalPaddingEnd;
    private int mToolbarNormalPaddingStart;
    private int mTopInsetApplied;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.material.appbar.COUICollapsingToolbarLayout$4, reason: invalid class name */
    class AnonymousClass4 implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ View val$anchor;
        final /* synthetic */ CharSequence val$newTitle;

        public AnonymousClass4(View view, CharSequence charSequence) {
            this.val$anchor = view;
            this.val$newTitle = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPreDraw$0() throws Resources.NotFoundException {
            COUICollapsingToolbarLayout.this.resetContentSwitchState();
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() throws Resources.NotFoundException {
            ViewTreeObserver viewTreeObserver = this.val$anchor.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            COUICollapsingToolbarLayout.this.mPendingTitlePreDraw = null;
            if (!COUICollapsingToolbarLayout.this.mIsContentSwitching) {
                return true;
            }
            View viewPrepareExitOverlayForTitleSwitch = COUICollapsingToolbarLayout.this.prepareExitOverlayForTitleSwitch();
            COUICollapsingToolbarLayout.this.setTitle(this.val$newTitle);
            TextView cOUITitleTextView = COUICollapsingToolbarLayout.this.mCouiToolbar != null ? COUICollapsingToolbarLayout.this.mCouiToolbar.getCOUITitleTextView() : null;
            boolean z = false;
            boolean z2 = COUICollapsingToolbarLayout.this.mCouiToolbar != null && COUICollapsingToolbarLayout.this.mCouiToolbar.getIsTitleCenterStyle();
            if (!COUICollapsingToolbarLayout.this.isExpanded() && cOUITitleTextView != null && z2) {
                z = true;
            }
            View viewPrepareEnterOverlayForTitleSwitch = COUICollapsingToolbarLayout.this.prepareEnterOverlayForTitleSwitch(this.val$newTitle, z, cOUITitleTextView);
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout = COUICollapsingToolbarLayout.this;
            if (viewPrepareEnterOverlayForTitleSwitch == null) {
                cOUICollapsingToolbarLayout.resetContentSwitchState();
                return true;
            }
            cOUICollapsingToolbarLayout.ensureTextTransitionController();
            ToolbarTextTransitionController toolbarTextTransitionController = COUICollapsingToolbarLayout.this.mTextTransitionController;
            COUICollapsingToolbarLayout$4$$ExternalSyntheticLambda0 cOUICollapsingToolbarLayout$4$$ExternalSyntheticLambda0 = new COUICollapsingToolbarLayout$4$$ExternalSyntheticLambda0();
            cOUICollapsingToolbarLayout$4$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            toolbarTextTransitionController.startCrossFade(viewPrepareExitOverlayForTitleSwitch, viewPrepareEnterOverlayForTitleSwitch, cOUICollapsingToolbarLayout$4$$ExternalSyntheticLambda0);
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class CollapsingTitleDrawOverlay extends View {
        private boolean mAlignDrawToBoundsOrigin;
        private final boolean mForExitOverlay;
        private final COUICollapsingToolbarLayout mHost;
        private final RectF mOverlayBoundsScratch;

        public CollapsingTitleDrawOverlay(Context context, COUICollapsingToolbarLayout cOUICollapsingToolbarLayout, boolean z) {
            super(context);
            this.mOverlayBoundsScratch = new RectF();
            this.mHost = cOUICollapsingToolbarLayout;
            this.mForExitOverlay = z;
            setWillNotDraw(false);
            setVisibility(8);
            setImportantForAccessibility(2);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            boolean z = this.mForExitOverlay;
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout = this.mHost;
            StaticLayout staticLayout = z ? cOUICollapsingToolbarLayout.mTitleExitOverlayLayoutSnapshot : cOUICollapsingToolbarLayout.getCollapsingTextHelper().textLayout;
            if (staticLayout == null) {
                return;
            }
            this.mOverlayBoundsScratch.set(getX(), getY(), getX() + getWidth(), getY() + getHeight());
            this.mHost.getCollapsingTextHelper().drawTextLayoutInOverlayBounds(canvas, this.mOverlayBoundsScratch, staticLayout, this.mAlignDrawToBoundsOrigin);
        }

        public void setAlignDrawToBoundsOrigin(boolean z) {
            this.mAlignDrawToBoundsOrigin = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class OffsetUpdateListener implements COUIAppBarLayout.OnOffsetChangedListener {
        public OffsetUpdateListener() {
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.COUIAppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(COUIAppBarLayout cOUIAppBarLayout, int i) {
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout;
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout2 = COUICollapsingToolbarLayout.this;
            cOUICollapsingToolbarLayout2.mCurrentOffset = i;
            WindowInsetsCompat windowInsetsCompat = cOUICollapsingToolbarLayout2.mLastInsets;
            int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
            int childCount = COUICollapsingToolbarLayout.this.getChildCount();
            int i2 = 0;
            while (true) {
                cOUICollapsingToolbarLayout = COUICollapsingToolbarLayout.this;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = cOUICollapsingToolbarLayout.getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                ViewOffsetHelper viewOffsetHelper = COUICollapsingToolbarLayout.getViewOffsetHelper(childAt);
                int i3 = layoutParams.collapseMode;
                if (i3 == 1) {
                    viewOffsetHelper.setTopAndBottomOffset(MathUtils.clamp(-i, 0, COUICollapsingToolbarLayout.this.getMaxOffsetForPinChild(childAt)));
                } else if (i3 == 2) {
                    viewOffsetHelper.setTopAndBottomOffset(Math.round((-i) * layoutParams.parallaxMult));
                }
                i2++;
            }
            cOUICollapsingToolbarLayout.updateScrimVisibility();
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout3 = COUICollapsingToolbarLayout.this;
            if (cOUICollapsingToolbarLayout3.mStatusBarScrim != null && systemWindowInsetTop > 0) {
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                cOUICollapsingToolbarLayout3.postInvalidateOnAnimation();
            }
            int height = COUICollapsingToolbarLayout.this.getHeight();
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout4 = COUICollapsingToolbarLayout.this;
            WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
            int minimumHeight = (height - cOUICollapsingToolbarLayout4.getMinimumHeight()) - systemWindowInsetTop;
            float f = minimumHeight;
            COUICollapsingToolbarLayout.this.mCollapsingTextHelper.setFadeModeStartFraction(Math.min(1.0f, (height - COUICollapsingToolbarLayout.this.getScrimVisibleHeightTrigger()) / f));
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout5 = COUICollapsingToolbarLayout.this;
            cOUICollapsingToolbarLayout5.mCollapsingTextHelper.setCurrentOffsetY(cOUICollapsingToolbarLayout5.mCurrentOffset + minimumHeight);
            COUICollapsingToolbarLayout.this.mCollapsingTextHelper.setExpansionFraction(Math.abs(i) / f);
            COUICollapsingToolbarLayout.this.ensureCouiToolbar();
            if (COUICollapsingToolbarLayout.this.mCouiToolbar == null || !COUICollapsingToolbarLayout.this.mCouiToolbar.getIsTitleCenterStyle()) {
                COUICollapsingToolbarLayout.this.updateTextLayoutIfNeed();
            } else {
                COUICollapsingToolbarLayout.this.fixCollapsingTitleAlpha();
                COUICollapsingToolbarLayout.this.mCollapsingTextHelper.recalculate();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface TitleCollapseMode {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUICollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        int i2 = DEF_STYLE_RES;
        super(MaterialThemeOverlay.wrap(context, attributeSet, i, i2), attributeSet, i);
        this.mTitleTransformPivotScratch = new float[2];
        this.mRefreshToolbar = true;
        this.mTmpRect = new Rect();
        this.mScrimVisibleHeightTrigger = -1;
        this.mTopInsetApplied = 0;
        this.mExtraMultilineHeight = 0;
        this.mCollapsedSubtitleMarginTopIfNotHidden = 0;
        this.mToolbarNormalPaddingStart = 0;
        this.mToolbarNormalPaddingEnd = 0;
        this.mFadeModeExpansionFraction = DEFAULT_FADE_MODE_EXPANSION_FRACTION;
        this.mFadeModeExpansionFractionError = DEFAULT_FADE_MODE_EXPANSION_FRACTION_ERROR;
        this.mCollapsedBounds = new Rect();
        this.mExpandedBounds = new Rect();
        this.mCurrentBounds = new RectF();
        this.mTitleSwitchExitOldRect = new RectF();
        this.mCollapsedTitleOverlayRectScratch = new RectF();
        this.mTitleExitOverlayPrepared = false;
        this.mIsContentSwitching = false;
        this.mIsAllowFadeInAnimation = false;
        this.mIsAllowFadeOutAnimation = false;
        this.mIsInsideSideNavigationBar = false;
        this.mTitleExtraScale = 1.0f;
        this.mTitleExtraAlpha = 1.0f;
        this.mTitleExtraTranslationY = 0.0f;
        this.mContentScrimDrawable = new ColorDrawable(0);
        this.mIconViewFirstLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.android.material.appbar.COUICollapsingToolbarLayout.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (COUICollapsingToolbarLayout.this.mIconView == null) {
                    return;
                }
                COUICollapsingToolbarLayout.this.mIconView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                COUICollapsingToolbarLayout.this.updateIconViewLocationIfNeed();
            }
        };
        Context context2 = getContext();
        COUICollapsingTextHelper cOUICollapsingTextHelper = new COUICollapsingTextHelper(this);
        this.mCollapsingTextHelper = cOUICollapsingTextHelper;
        cOUICollapsingTextHelper.setRtlTextDirectionHeuristicsEnabled(false);
        this.mElevationOverlayProvider = new ElevationOverlayProvider(context2);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.CollapsingToolbarLayout, i, i2, new int[0]);
        cOUICollapsingTextHelper.setExpandedTextGravity(typedArrayObtainStyledAttributes.getInt(9, 8388691));
        cOUICollapsingTextHelper.setCollapsedTextGravity(typedArrayObtainStyledAttributes.getInt(2, 8388627));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        this.mExpandedMarginBottom = dimensionPixelSize;
        this.mExpandedMarginEnd = dimensionPixelSize;
        this.mExpandedMarginTop = dimensionPixelSize;
        this.mExpandedMarginStart = dimensionPixelSize;
        if (typedArrayObtainStyledAttributes.hasValue(13)) {
            this.mExpandedMarginStart = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(12)) {
            this.mExpandedMarginEnd = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(14)) {
            this.mExpandedMarginTop = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(11)) {
            this.mExpandedMarginBottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
        }
        this.mCollapsingTitleEnabled = typedArrayObtainStyledAttributes.getBoolean(28, true);
        setTitle(typedArrayObtainStyledAttributes.getText(26));
        cOUICollapsingTextHelper.setExpandedTextAppearance(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        cOUICollapsingTextHelper.setCollapsedTextAppearance(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayObtainStyledAttributes.hasValue(16)) {
            cOUICollapsingTextHelper.setExpandedTextAppearance(typedArrayObtainStyledAttributes.getResourceId(16, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            cOUICollapsingTextHelper.setCollapsedTextAppearance(typedArrayObtainStyledAttributes.getResourceId(4, 0));
        }
        this.mCollapsedTitleTextSizeDefault = cOUICollapsingTextHelper.getCollapsedTextSize();
        if (typedArrayObtainStyledAttributes.hasValue(17)) {
            cOUICollapsingTextHelper.setExpandedTextColor(MaterialResources.getColorStateList(context2, typedArrayObtainStyledAttributes, 17));
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            cOUICollapsingTextHelper.setCollapsedTextColor(MaterialResources.getColorStateList(context2, typedArrayObtainStyledAttributes, 5));
        }
        this.mScrimVisibleHeightTrigger = typedArrayObtainStyledAttributes.getDimensionPixelSize(22, -1);
        if (typedArrayObtainStyledAttributes.hasValue(20)) {
            cOUICollapsingTextHelper.setMaxLines(typedArrayObtainStyledAttributes.getInt(20, 1));
        }
        this.mScrimAnimationDuration = typedArrayObtainStyledAttributes.getInt(21, 600);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(6));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(23));
        setTitleCollapseMode(typedArrayObtainStyledAttributes.getInt(27, 0));
        this.mToolbarId = typedArrayObtainStyledAttributes.getResourceId(32, -1);
        this.mForceApplySystemWindowInsetTop = typedArrayObtainStyledAttributes.getBoolean(19, false);
        this.mExtraMultilineHeightEnabled = typedArrayObtainStyledAttributes.getBoolean(18, false);
        typedArrayObtainStyledAttributes.recycle();
        initCoui(attributeSet);
        this.mCollapsedSubtitleMarginTopIfNotHidden = context2.getResources().getDimensionPixelOffset(R.dimen.coui_appbar_subtitle_collapsed_margin_top);
        this.mCollapsedTitleTextSizeWithSubtitle = context2.getResources().getDimension(R.dimen.coui_appbar_title_collapsed_with_subtitle_text_size);
        this.mToolbarNormalPaddingStart = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_appbar_title_expanded_margin_start);
        this.mToolbarNormalPaddingEnd = getContext().getResources().getDimensionPixelOffset(R.dimen.coui_appbar_title_expanded_margin_end);
        this.mCollapsedTextColor = cOUICollapsingTextHelper.getCollapsedTextColor();
        setWillNotDraw(false);
        OnApplyWindowInsetsListener onApplyWindowInsetsListener = new OnApplyWindowInsetsListener() { // from class: com.google.android.material.appbar.COUICollapsingToolbarLayout.2
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return COUICollapsingToolbarLayout.this.onWindowInsetChanged(windowInsetsCompat);
            }
        };
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(this, onApplyWindowInsetsListener);
    }

    private void addIconView() {
        View view = this.mIconView;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CollapsingToolbarLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) ((CollapsingToolbarLayout.LayoutParams) layoutParams)).gravity = 8388691;
        }
        addView(this.mIconView, getChildCount());
        this.mIconView.getViewTreeObserver().addOnGlobalLayoutListener(this.mIconViewFirstLayoutListener);
    }

    private void animateScrim(int i) {
        ensureToolbar();
        ValueAnimator valueAnimator = this.mScrimAnimator;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.mScrimAnimator = valueAnimator2;
            valueAnimator2.setInterpolator(i > this.mScrimAlpha ? AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR : AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR);
            this.mScrimAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.COUICollapsingToolbarLayout.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    COUICollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator3.getAnimatedValue()).intValue());
                }
            });
        } else if (valueAnimator.isRunning()) {
            this.mScrimAnimator.cancel();
        }
        this.mScrimAnimator.setDuration(this.mScrimAnimationDuration);
        this.mScrimAnimator.setIntValues(this.mScrimAlpha, i);
        this.mScrimAnimator.start();
    }

    private void attachEnterCanvasTitleOverlay(View view) {
        this.mCollapsedTitleOverlayRectScratch.setEmpty();
        if (!isExpanded()) {
            computeCollapsedTitleOverlayRectInto(this.mCollapsedTitleOverlayRectScratch);
            if (this.mCollapsedTitleOverlayRectScratch.isEmpty()) {
                COUIToolbar cOUIToolbar = this.mCouiToolbar;
                TextView cOUITitleTextView = cOUIToolbar != null ? cOUIToolbar.getCOUITitleTextView() : null;
                if (cOUITitleTextView != null) {
                    offsetTitleViewBoundsInto(this.mCollapsedTitleOverlayRectScratch, cOUITitleTextView);
                }
            }
        } else if (!this.mCurrentBounds.isEmpty()) {
            fillCollapsedCanvasTitleOverlayRect(this.mCollapsedTitleOverlayRectScratch);
            if (this.mCollapsedTitleOverlayRectScratch.isEmpty()) {
                this.mCollapsedTitleOverlayRectScratch.set(this.mCurrentBounds);
            }
        }
        if (this.mCollapsedTitleOverlayRectScratch.isEmpty()) {
            return;
        }
        COUIToolbar.attachTitleOverlayForCrossFade(this, view, this.mCollapsedTitleOverlayRectScratch, 0);
        view.invalidate();
    }

    private void attachTitleOverlayToSelfOverlay(View view) {
        getOverlay().remove(view);
        getOverlay().add(view);
    }

    private void beginTitleContentSwitching() {
        this.mIsContentSwitching = true;
        this.mIsAllowFadeInAnimation = false;
        this.mIsAllowFadeOutAnimation = false;
        if (!this.mTitleExitOverlayPrepared || !this.mTitleSwitchExitOldDirect) {
            hideToolbarTitleTemporarily();
        }
        invalidate();
    }

    private int calculateCollapsedBound() {
        View viewFindSubtitleContentView;
        int measuredHeight;
        ViewParent parent = getParent();
        if (!(parent instanceof COUICollapsableAppBarLayout)) {
            return 0;
        }
        COUICollapsableAppBarLayout cOUICollapsableAppBarLayout = (COUICollapsableAppBarLayout) parent;
        if (cOUICollapsableAppBarLayout.isSubtitleHideEnable() || (viewFindSubtitleContentView = cOUICollapsableAppBarLayout.findSubtitleContentView()) == null || viewFindSubtitleContentView.getVisibility() == 8 || (measuredHeight = viewFindSubtitleContentView.getMeasuredHeight()) == 0) {
            return 0;
        }
        return ((this.mCollapsedBounds.height() - ((int) this.mCollapsingTextHelper.getCollapsedTextHeight())) / 2) - (measuredHeight + this.mCollapsedSubtitleMarginTopIfNotHidden);
    }

    private boolean calculateIsRtl(CharSequence charSequence) {
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        boolean z = getLayoutDirection() == 1;
        if (this.mCollapsingTextHelper.isRtlTextDirectionHeuristicsEnabled()) {
            return (z ? TextDirectionHeuristicsCompat.FIRSTSTRONG_RTL : TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR).isRtl(charSequence.length(), charSequence);
        }
        return z;
    }

    private void cancelEditModeTransition() {
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar != null) {
            cOUIToolbar.cancelTransition();
        }
        softCancelContentSwitchAnimation();
        COUISpringAnimation cOUISpringAnimation = this.mAlphaSpringAnimation;
        if (cOUISpringAnimation == null || !cOUISpringAnimation.mRunning) {
            return;
        }
        cOUISpringAnimation.cancel();
        this.mAlphaSpringAnimation = null;
    }

    private void captureTitleExitOldPosition() {
        this.mTitleSwitchExitOldRect.setEmpty();
        boolean z = false;
        this.mTitleSwitchExitOldDirect = false;
        this.mTitleSwitchExitOldExpanded = false;
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        TextView cOUITitleTextView = cOUIToolbar != null ? cOUIToolbar.getCOUITitleTextView() : null;
        boolean zIsExpanded = isExpanded();
        COUIToolbar cOUIToolbar2 = this.mCouiToolbar;
        boolean z2 = cOUIToolbar2 != null && cOUIToolbar2.getIsTitleCenterStyle();
        if (!zIsExpanded && cOUITitleTextView != null && z2) {
            z = true;
        }
        if (!zIsExpanded) {
            this.mTitleSwitchExitOldDirect = z;
            computeCollapsedTitleOverlayRectInto(this.mTitleSwitchExitOldRect);
        } else {
            if (this.mCurrentBounds.isEmpty()) {
                return;
            }
            fillCollapsedCanvasTitleOverlayRect(this.mTitleSwitchExitOldRect);
            if (this.mTitleSwitchExitOldRect.isEmpty()) {
                this.mTitleSwitchExitOldRect.set(this.mCurrentBounds);
            }
            this.mTitleSwitchExitOldExpanded = true;
        }
    }

    private void computeCollapsedTitleOverlayRectInto(RectF rectF) {
        rectF.setEmpty();
        if (isExpanded()) {
            return;
        }
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        TextView cOUITitleTextView = cOUIToolbar != null ? cOUIToolbar.getCOUITitleTextView() : null;
        COUIToolbar cOUIToolbar2 = this.mCouiToolbar;
        boolean z = cOUIToolbar2 != null && cOUIToolbar2.getIsTitleCenterStyle();
        if (cOUITitleTextView != null && z) {
            offsetTitleViewBoundsInto(rectF, cOUITitleTextView);
            return;
        }
        if (this.mDrawCollapsingTitle) {
            fillCollapsedCanvasTitleOverlayRect(rectF);
            return;
        }
        if (!this.mCurrentBounds.isEmpty()) {
            fillCollapsedCanvasTitleOverlayRect(rectF);
            if (rectF.isEmpty()) {
                rectF.set(this.mCurrentBounds);
                return;
            }
            return;
        }
        if (cOUITitleTextView != null) {
            offsetTitleViewBoundsInto(rectF, cOUITitleTextView);
        }
        if (!rectF.isEmpty() || this.mCollapsingTextHelper.textLayout == null) {
            return;
        }
        fillCollapsedCanvasTitleOverlayRect(rectF);
    }

    private void computeTitleTransformPivot(float[] fArr) {
        StaticLayout staticLayout;
        float fCenterY = this.mCurrentBounds.centerY();
        if (!this.mCurrentBounds.isEmpty() && (staticLayout = this.mTextLayout) != null && staticLayout.getLineCount() > 0) {
            fArr[0] = Cam$$ExternalSyntheticOutline0.m$1(this.mTextLayout.getLineWidth(0), this.mCollapsingTextHelper.scale, 2.0f, this.mCurrentBounds.left);
        } else if (this.mCurrentBounds.isEmpty()) {
            fArr[0] = getWidth() / 2.0f;
            fCenterY = getHeight() / 2.0f;
        } else {
            fArr[0] = this.mCurrentBounds.centerX();
        }
        fArr[1] = fCenterY;
    }

    private StaticLayout createCouiStaticLayout() {
        if (this.mTextPaint == null) {
            return null;
        }
        COUICollapsingTextHelper cOUICollapsingTextHelper = this.mCollapsingTextHelper;
        float f = cOUICollapsingTextHelper.scale;
        if (f != 1.0f && f != 0.0f) {
            CharSequence text = cOUICollapsingTextHelper.getText();
            try {
                return StaticLayoutBuilderCompat.obtain(text, this.mTextPaint, (int) (this.mCurrentBounds.width() / f)).setEllipsize(TextUtils.TruncateAt.END).setIsRtl(calculateIsRtl(text)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).setMaxLines(1).build();
            } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException unused) {
            }
        }
        return null;
    }

    private void disableLiftOnScrollIfNeeded(COUIAppBarLayout cOUIAppBarLayout) {
        if (isTitleCollapseFadeMode()) {
            cOUIAppBarLayout.setLiftOnScroll(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ensureCouiToolbar() {
        if (this.mCouiToolbar != null) {
            return;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof COUIToolbar) {
                this.mCouiToolbar = (COUIToolbar) childAt;
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ensureTextTransitionController() {
        if (this.mTextTransitionController == null) {
            this.mTextTransitionController = new ToolbarTextTransitionController();
        }
    }

    private void ensureTitleOverlayExitViews() {
        if (this.mTitleExitOverlayViewExpanded == null) {
            this.mTitleExitOverlayViewExpanded = new CollapsingTitleDrawOverlay(getContext(), this, true);
        }
        if (this.mTitleExitOverlayViewCollapsed == null) {
            this.mTitleExitOverlayViewCollapsed = new CollapsingTitleDrawOverlay(getContext(), this, true);
        }
    }

    private void ensureTitleOverlayInView() {
        if (this.mTitleOverlayInView == null) {
            this.mTitleOverlayInView = new CollapsingTitleDrawOverlay(getContext(), this, false);
        }
    }

    private void ensureToolbar() {
        if (this.mRefreshToolbar) {
            ViewGroup viewGroup = null;
            this.mToolbar = null;
            this.mToolbarDirectChild = null;
            int i = this.mToolbarId;
            if (i != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
                this.mToolbar = viewGroup2;
                if (viewGroup2 != null) {
                    this.mToolbarDirectChild = findDirectChild(viewGroup2);
                }
            }
            if (this.mToolbar == null) {
                int childCount = getChildCount();
                int i2 = 0;
                while (true) {
                    if (i2 >= childCount) {
                        break;
                    }
                    View childAt = getChildAt(i2);
                    if (isToolbar(childAt)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                    i2++;
                }
                this.mToolbar = viewGroup;
            }
            updateDummyView();
            this.mRefreshToolbar = false;
        }
    }

    private void fillCollapsedCanvasTitleOverlayRect(RectF rectF) {
        if (this.mCollapsingTextHelper.computeOverlayBoundsPreParentTransform(rectF)) {
            mapCollapsedCanvasOverlayRectThroughTitleTransform(rectF);
            return;
        }
        float currentDrawX = this.mCollapsingTextHelper.getCurrentDrawX();
        float currentDrawY = this.mCollapsingTextHelper.getCurrentDrawY();
        COUICollapsingTextHelper cOUICollapsingTextHelper = this.mCollapsingTextHelper;
        StaticLayout staticLayout = cOUICollapsingTextHelper.textLayout;
        if (staticLayout != null) {
            int iMax = Math.max(staticLayout.getWidth(), 1);
            int iMax2 = Math.max(staticLayout.getHeight(), 1);
            float titleLayoutScale = this.mCollapsingTextHelper.getTitleLayoutScale();
            float fMax = iMax;
            float fMax2 = iMax2;
            if (!isTitleCollapseFadeMode() && titleLayoutScale > 0.0f && titleLayoutScale != 1.0f) {
                fMax = Math.max(fMax * titleLayoutScale, 1.0f);
                fMax2 = Math.max(fMax2 * titleLayoutScale, 1.0f);
            }
            rectF.set(currentDrawX, currentDrawY, fMax + currentDrawX, fMax2 + currentDrawY);
        } else {
            int iMax3 = Math.max(Math.round(cOUICollapsingTextHelper.getCollapsedTextWidth()), 1);
            Paint.FontMetrics fontMetrics = this.mCollapsingTextHelper.textPaint.getFontMetrics();
            rectF.set(currentDrawX, currentDrawY, iMax3 + currentDrawX, Math.max(Math.round(fontMetrics.descent - fontMetrics.ascent), 1) + currentDrawY);
        }
        mapCollapsedCanvasOverlayRectThroughTitleTransform(rectF);
    }

    private View findDirectChild(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = parent;
            }
        }
        return view;
    }

    private void finishParallelTitleExitCleanup() {
        this.mTitleExitOverlayPrepared = false;
        this.mTitleSwitchExitOldRect.setEmpty();
        this.mTitleSwitchExitOldDirect = false;
        this.mTitleSwitchExitOldExpanded = false;
        resetAllTitleCrossFadeOverlaysForReuse();
    }

    private static int getHeightWithMargins(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private float getTitleDrawExtraTranslationY() {
        if (this.mTitleExtraScale == 1.0f && this.mTitleExtraAlpha == 1.0f && this.mTitleExtraTranslationY == 0.0f) {
            return 0.0f;
        }
        return this.mTitleExtraTranslationY;
    }

    private static CharSequence getToolbarTitle(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getTitle();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    public static ViewOffsetHelper getViewOffsetHelper(View view) {
        ViewOffsetHelper viewOffsetHelper = (ViewOffsetHelper) view.getTag(R.id.view_offset_helper);
        if (viewOffsetHelper != null) {
            return viewOffsetHelper;
        }
        ViewOffsetHelper viewOffsetHelper2 = new ViewOffsetHelper(view);
        view.setTag(R.id.view_offset_helper, viewOffsetHelper2);
        return viewOffsetHelper2;
    }

    private boolean hasPersistentSubtitle() {
        View viewFindSubtitleContentView;
        ViewParent parent = getParent();
        if (!(parent instanceof COUICollapsableAppBarLayout)) {
            return false;
        }
        COUICollapsableAppBarLayout cOUICollapsableAppBarLayout = (COUICollapsableAppBarLayout) parent;
        return (cOUICollapsableAppBarLayout.isSubtitleHideEnable() || (viewFindSubtitleContentView = cOUICollapsableAppBarLayout.findSubtitleContentView()) == null || viewFindSubtitleContentView.getVisibility() == 8) ? false : true;
    }

    private void hideToolbarTitleTemporarily() {
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar == null || cOUIToolbar.getCOUITitleTextView() == null) {
            return;
        }
        this.mCouiToolbar.getCOUITitleTextView().setAlpha(0.0f);
    }

    private void initAlphaSpringAnimation(TextView textView, int i, float f, float f2) {
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        this.mAlphaSpringAnimation = cOUISpringAnimation;
        cOUISpringAnimation.setMinimumVisibleChange(0.00390625f);
        COUISpringForce cOUISpringForce = new COUISpringForce(f2);
        COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams = COUICollapsableAppBarLayoutParamsExtKt.get(COUICollapsableAppBarLayoutParams.Companion);
        cOUISpringForce.setBounce(cOUICollapsableAppBarLayoutParams.getAlphaSpring().getBounce()).setResponse(cOUICollapsableAppBarLayoutParams.getAlphaSpring().getResponse());
        this.mAlphaSpringAnimation.setSpring(cOUISpringForce);
        this.mAlphaSpringAnimation.setStartValue(f);
        COUISpringAnimation cOUISpringAnimation2 = this.mAlphaSpringAnimation;
        COUICollapsingToolbarLayout$$ExternalSyntheticLambda1 cOUICollapsingToolbarLayout$$ExternalSyntheticLambda1 = new COUICollapsingToolbarLayout$$ExternalSyntheticLambda1();
        cOUICollapsingToolbarLayout$$ExternalSyntheticLambda1.f$0 = textView;
        cOUICollapsingToolbarLayout$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        cOUISpringAnimation2.addUpdateListener(cOUICollapsingToolbarLayout$$ExternalSyntheticLambda1);
        COUISpringAnimation cOUISpringAnimation3 = this.mAlphaSpringAnimation;
        COUICollapsingToolbarLayout$$ExternalSyntheticLambda2 cOUICollapsingToolbarLayout$$ExternalSyntheticLambda2 = new COUICollapsingToolbarLayout$$ExternalSyntheticLambda2();
        cOUICollapsingToolbarLayout$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation3.addEndListener(cOUICollapsingToolbarLayout$$ExternalSyntheticLambda2);
    }

    private void initCoui(AttributeSet attributeSet) throws Resources.NotFoundException {
        resetTextHelperInterpolator();
        TextPaint textPaint = this.mCollapsingTextHelper.textPaint;
        this.mTextPaint = textPaint;
        if (textPaint != null) {
            this.mTextPaint.setElegantTextHeight(getContext().getResources().getBoolean(R.bool.coui_support_elegant_text_height));
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.support.toolbar.R$styleable.COUICollapsingToolbarLayout);
            try {
                setIconView(typedArrayObtainStyledAttributes.getResourceId(0, 0));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    private boolean isTitleCollapseFadeMode() {
        return this.mTitleCollapseMode == 1;
    }

    private static boolean isToolbar(View view) {
        return (view instanceof Toolbar) || (view instanceof android.widget.Toolbar);
    }

    private boolean isToolbarChild(View view) {
        View view2 = this.mToolbarDirectChild;
        return (view2 == null || view2 == this) ? view == this.mToolbar : view == view2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initAlphaSpringAnimation$0(TextView textView, int i, COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        textView.setAlpha(f);
        float f3 = 1.0f - f;
        textView.setTranslationY(i * f3);
        if (COUIMaterialStateManager.INSTANCE.isLowAnimationLevel()) {
            return;
        }
        float fMax = Math.max(0.0f, f3 * TEXT_RENDER_EFFECT_MAX_VALUE);
        if (fMax <= 0.0f) {
            textView.setRenderEffect(null);
        } else {
            textView.setRenderEffect(RenderEffect.createBlurEffect(fMax, fMax, Shader.TileMode.CLAMP));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initAlphaSpringAnimation$1(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        this.mAlphaSpringAnimation = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$performEditModeTransition$2(boolean[] zArr, Runnable runnable) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performEditModeTransition$3(CharSequence charSequence) {
        switchTitleContentWithAnimation(charSequence, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startParallelTitleExitForEditMode$4(Runnable runnable) {
        finishParallelTitleExitCleanup();
        runnable.run();
    }

    private void mapCollapsedCanvasOverlayRectThroughTitleTransform(RectF rectF) {
        if (this.mTitleExtraScale == 1.0f && this.mTitleExtraTranslationY == 0.0f) {
            return;
        }
        computeTitleTransformPivot(this.mTitleTransformPivotScratch);
        float[] fArr = this.mTitleTransformPivotScratch;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = this.mTitleExtraScale;
        float f4 = this.mTitleExtraTranslationY;
        float f5 = rectF.left;
        float f6 = rectF.top;
        float f7 = rectF.right;
        float f8 = rectF.bottom;
        float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f5, f, f3, f);
        float f9 = ((f6 - f2) * f3) + f2 + f4;
        float fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f7, f, f3, f);
        float f10 = ((f8 - f2) * f3) + f2 + f4;
        rectF.set(Math.min(Math.min(fM, fM2), Math.min(fM, fM2)), Math.min(Math.min(f9, f9), Math.min(f10, f10)), Math.max(Math.max(fM, fM2), Math.max(fM, fM2)), Math.max(Math.max(f9, f9), Math.max(f10, f10)));
    }

    private void offsetTitleViewBoundsInto(RectF rectF, TextView textView) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr);
        textView.getLocationOnScreen(iArr2);
        float f = iArr2[0] - iArr[0];
        float f2 = iArr2[1] - iArr[1];
        rectF.set(f, f2, Math.max(textView.getWidth(), 1) + f, Math.max(textView.getHeight(), 1) + f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View prepareEnterOverlayForTitleSwitch(CharSequence charSequence, boolean z, TextView textView) throws Resources.NotFoundException {
        if (z) {
            if (textView != null) {
                textView.setAlpha(0.0f);
                textView.setText(charSequence);
            }
            return textView;
        }
        ensureTitleOverlayInView();
        View view = this.mTitleOverlayInView;
        if (view == null) {
            resetContentSwitchState();
            return null;
        }
        view.setAlpha(1.0f);
        attachEnterCanvasTitleOverlay(this.mTitleOverlayInView);
        this.mTitleOverlayInView.setVisibility(0);
        attachTitleOverlayToSelfOverlay(this.mTitleOverlayInView);
        return this.mTitleOverlayInView;
    }

    private void prepareExitOverlayBeforeStructureSwitch() {
        this.mTitleExitOverlayPrepared = false;
        if (TextUtils.isEmpty(getTitle()) || this.mTitleSwitchExitOldRect.isEmpty()) {
            return;
        }
        if (this.mTitleSwitchExitOldDirect) {
            this.mTitleExitOverlayPrepared = true;
            return;
        }
        ensureTitleOverlayExitViews();
        View viewResolveTitleExitOverlayForCurrentCapture = resolveTitleExitOverlayForCurrentCapture();
        if (viewResolveTitleExitOverlayForCurrentCapture == null) {
            return;
        }
        resetAllTitleCrossFadeOverlaysForReuse();
        COUIToolbar.attachTitleOverlayForCrossFade(this, viewResolveTitleExitOverlayForCurrentCapture, this.mTitleSwitchExitOldRect, 4);
        this.mTitleExitOverlayLayoutSnapshot = this.mCollapsingTextHelper.textLayout;
        if (viewResolveTitleExitOverlayForCurrentCapture instanceof CollapsingTitleDrawOverlay) {
            ((CollapsingTitleDrawOverlay) viewResolveTitleExitOverlayForCurrentCapture).setAlignDrawToBoundsOrigin(false);
        }
        viewResolveTitleExitOverlayForCurrentCapture.invalidate();
        this.mTitleExitOverlayPrepared = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View prepareExitOverlayForTitleSwitch() {
        if (!this.mTitleExitOverlayPrepared || this.mTitleSwitchExitOldRect.isEmpty()) {
            return null;
        }
        if (!this.mTitleSwitchExitOldDirect) {
            View viewResolveTitleExitOverlayForCurrentCapture = resolveTitleExitOverlayForCurrentCapture();
            if (viewResolveTitleExitOverlayForCurrentCapture == null) {
                return null;
            }
            COUIToolbar.attachTitleOverlayForCrossFade(this, viewResolveTitleExitOverlayForCurrentCapture, this.mTitleSwitchExitOldRect, 0);
            viewResolveTitleExitOverlayForCurrentCapture.invalidate();
            return viewResolveTitleExitOverlayForCurrentCapture;
        }
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        TextView cOUITitleTextView = cOUIToolbar != null ? cOUIToolbar.getCOUITitleTextView() : null;
        if (cOUITitleTextView == null) {
            return null;
        }
        cOUITitleTextView.setVisibility(0);
        cOUITitleTextView.setAlpha(1.0f);
        return cOUITitleTextView;
    }

    private boolean prepareTitleSwitchState(CharSequence charSequence, Runnable runnable) {
        ensureCouiToolbar();
        if (charSequence == null) {
            if (runnable == null) {
                return false;
            }
            runnable.run();
            return false;
        }
        beginTitleContentSwitching();
        if (runnable == null) {
            return true;
        }
        runnable.run();
        return true;
    }

    private void registerTitleCrossFadePreDraw(CharSequence charSequence) {
        View viewResolveTitlePreDrawAnchor = resolveTitlePreDrawAnchor();
        this.mPendingTitlePreDraw = new AnonymousClass4(viewResolveTitlePreDrawAnchor, charSequence);
        viewResolveTitlePreDrawAnchor.getViewTreeObserver().addOnPreDrawListener(this.mPendingTitlePreDraw);
    }

    private void removePendingTitlePreDraw() {
        if (this.mPendingTitlePreDraw != null) {
            ViewTreeObserver viewTreeObserver = resolveTitlePreDrawAnchor().getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.mPendingTitlePreDraw);
            }
            this.mPendingTitlePreDraw = null;
        }
    }

    private void resetAllTitleCrossFadeOverlaysForReuse() {
        View view = this.mTitleOverlayInView;
        if (view != null) {
            resetTitleCrossFadeOverlayForReuse(view);
        }
        View view2 = this.mTitleExitOverlayViewExpanded;
        if (view2 != null) {
            resetTitleCrossFadeOverlayForReuse(view2);
        }
        View view3 = this.mTitleExitOverlayViewCollapsed;
        if (view3 != null) {
            resetTitleCrossFadeOverlayForReuse(view3);
        }
        this.mTitleExitOverlayLayoutSnapshot = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetContentSwitchState() throws Resources.NotFoundException {
        this.mIsContentSwitching = false;
        this.mTitleExitOverlayPrepared = false;
        this.mTitleSwitchExitOldRect.setEmpty();
        this.mCollapsedTitleOverlayRectScratch.setEmpty();
        this.mTitleSwitchExitOldDirect = false;
        this.mTitleSwitchExitOldExpanded = false;
        resetAllTitleCrossFadeOverlaysForReuse();
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar != null && cOUIToolbar.getCOUITitleTextView() != null) {
            TextView cOUITitleTextView = this.mCouiToolbar.getCOUITitleTextView();
            float f = 0.0f;
            cOUITitleTextView.setTranslationY(0.0f);
            if (!COUIMaterialStateManager.INSTANCE.isLowAnimationLevel()) {
                cOUITitleTextView.setRenderEffect(null);
            }
            if (!isExpanded() && this.mCouiToolbar.getIsTitleCenterStyle()) {
                f = 1.0f;
            }
            cOUITitleTextView.setAlpha(f);
        }
        this.mIsAllowFadeInAnimation = isExpanded();
        this.mIsAllowFadeOutAnimation = !isExpanded();
        invalidate();
    }

    private void resetTextHelperInterpolator() {
        COUICollapsingTextHelper cOUICollapsingTextHelper = this.mCollapsingTextHelper;
        PathInterpolator pathInterpolator = TITLE_PATH_INTERPOLATOR;
        cOUICollapsingTextHelper.setTextSizeInterpolator(pathInterpolator);
        this.mCollapsingTextHelper.setPositionInterpolator(pathInterpolator);
        COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams = COUICollapsableAppBarLayoutParamsExtKt.get(COUICollapsableAppBarLayoutParams.Companion);
        this.mCollapsingTextHelper.setBlendInterpolator(new COUISpringInterpolator(cOUICollapsableAppBarLayoutParams.getTitleAlphaSpring().getResponse(), cOUICollapsableAppBarLayoutParams.getTitleAlphaSpring().getBounce()));
    }

    private void resetTitleCrossFadeOverlayForReuse(View view) {
        view.clearAnimation();
        view.animate().cancel();
        getOverlay().remove(view);
        view.setAlpha(1.0f);
        view.setVisibility(8);
        if (view instanceof CollapsingTitleDrawOverlay) {
            ((CollapsingTitleDrawOverlay) view).setAlignDrawToBoundsOrigin(false);
        }
    }

    private void resetToolbarTextState(COUIToolbar cOUIToolbar) throws Resources.NotFoundException {
        TextView cOUITitleTextView = cOUIToolbar.getCOUITitleTextView();
        if (cOUITitleTextView == null) {
            return;
        }
        cOUITitleTextView.setAlpha(1.0f);
        cOUITitleTextView.setTranslationY(0.0f);
        if (COUIMaterialStateManager.INSTANCE.isLowAnimationLevel()) {
            return;
        }
        cOUITitleTextView.setRenderEffect(null);
    }

    private View resolveTitleExitOverlayForCurrentCapture() {
        return this.mTitleSwitchExitOldExpanded ? this.mTitleExitOverlayViewExpanded : this.mTitleExitOverlayViewCollapsed;
    }

    private View resolveTitlePreDrawAnchor() {
        ensureCouiToolbar();
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        return cOUIToolbar != null ? cOUIToolbar : this;
    }

    private void showCollapsedTitleAnimation() throws Resources.NotFoundException {
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar == null || !cOUIToolbar.getIsTitleCenterStyle() || this.mCouiToolbar.getCOUITitleTextView() == null) {
            return;
        }
        getCollapsingTextHelper().setFadeModeStartFraction(1.0f);
        float expansionFraction = getCollapsingTextHelper().getExpansionFraction();
        float f = this.mFadeModeExpansionFraction;
        if (expansionFraction <= f) {
            startFadeAnimation(false, this.mCouiToolbar);
        } else if (expansionFraction > f + this.mFadeModeExpansionFractionError) {
            startFadeAnimation(true, this.mCouiToolbar);
        }
    }

    private void softCancelContentSwitchAnimation() {
        removePendingTitlePreDraw();
        ToolbarTextTransitionController toolbarTextTransitionController = this.mTextTransitionController;
        if (toolbarTextTransitionController != null) {
            toolbarTextTransitionController.cancelAll();
        }
        resetAllTitleCrossFadeOverlaysForReuse();
        this.mTitleExitOverlayPrepared = false;
        this.mCollapsedTitleOverlayRectScratch.setEmpty();
        this.mIsContentSwitching = false;
    }

    private void startFadeAnimation(boolean z, COUIToolbar cOUIToolbar) throws Resources.NotFoundException {
        TextView cOUITitleTextView = cOUIToolbar.getCOUITitleTextView();
        int height = cOUIToolbar.getHeight() - cOUITitleTextView.getBottom();
        if (z) {
            this.mIsAllowFadeOutAnimation = true;
            if (!this.mIsAllowFadeInAnimation) {
                return;
            }
        } else {
            this.mIsAllowFadeInAnimation = true;
            if (!this.mIsAllowFadeOutAnimation) {
                return;
            }
        }
        float f = z ? 0.0f : 1.0f;
        float f2 = z ? 1.0f : 0.0f;
        COUISpringAnimation cOUISpringAnimation = this.mAlphaSpringAnimation;
        if (cOUISpringAnimation != null && cOUISpringAnimation.mRunning) {
            if (z) {
                this.mIsAllowFadeInAnimation = false;
            } else {
                this.mIsAllowFadeOutAnimation = false;
            }
            cOUISpringAnimation.animateToFinalPosition(f2);
            return;
        }
        cOUITitleTextView.setTranslationY(z ? height : 0.0f);
        if (this.mAlphaSpringAnimation == null) {
            initAlphaSpringAnimation(cOUITitleTextView, height, f, f2);
        }
        if (z) {
            this.mIsAllowFadeInAnimation = false;
        } else {
            this.mIsAllowFadeOutAnimation = false;
        }
        this.mAlphaSpringAnimation.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startParallelTitleExitForEditMode(Runnable runnable) {
        if (!this.mTitleExitOverlayPrepared) {
            runnable.run();
            return;
        }
        beginTitleContentSwitching();
        View viewPrepareExitOverlayForTitleSwitch = prepareExitOverlayForTitleSwitch();
        if (viewPrepareExitOverlayForTitleSwitch == null) {
            runnable.run();
            return;
        }
        ensureTextTransitionController();
        ToolbarTextTransitionController toolbarTextTransitionController = this.mTextTransitionController;
        COUICollapsingToolbarLayout$$ExternalSyntheticLambda0 cOUICollapsingToolbarLayout$$ExternalSyntheticLambda0 = new COUICollapsingToolbarLayout$$ExternalSyntheticLambda0(0);
        cOUICollapsingToolbarLayout$$ExternalSyntheticLambda0.f$0 = this;
        cOUICollapsingToolbarLayout$$ExternalSyntheticLambda0.f$1 = runnable;
        VarHandle.storeStoreFence();
        toolbarTextTransitionController.startCrossFade(viewPrepareExitOverlayForTitleSwitch, null, cOUICollapsingToolbarLayout$$ExternalSyntheticLambda0);
    }

    private int transform(Canvas canvas) {
        Canvas canvas2;
        if (!((this.mTitleExtraScale == 1.0f && this.mTitleExtraAlpha == 1.0f && this.mTitleExtraTranslationY == 0.0f) ? false : true)) {
            return -1;
        }
        computeTitleTransformPivot(this.mTitleTransformPivotScratch);
        float[] fArr = this.mTitleTransformPivotScratch;
        float f = fArr[0];
        float f2 = fArr[1];
        int iSave = canvas.save();
        float f3 = this.mTitleExtraAlpha;
        if (f3 != 1.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), Math.round(f3 * 255.0f));
        } else {
            canvas2 = canvas;
        }
        float f4 = this.mTitleExtraScale;
        if (f4 != 1.0f) {
            canvas2.scale(f4, f4, f, f2);
        }
        float f5 = this.mTitleExtraTranslationY;
        if (f5 != 0.0f) {
            canvas2.translate(0.0f, f5);
        }
        return iSave;
    }

    private void translateTitleIfNeed() {
        if (this.mCollapsedBounds == null) {
            return;
        }
        int iCalculateCollapsedBound = calculateCollapsedBound();
        this.mTitleTranslateOffset = iCalculateCollapsedBound;
        if (iCalculateCollapsedBound != 0) {
            this.mCollapsedBounds.offset(0, iCalculateCollapsedBound);
            this.mCollapsingTextHelper.recalculate();
        }
    }

    private void updateCollapsedBounds(boolean z) {
        int titleMarginStart;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        View view = this.mToolbarDirectChild;
        if (view == null) {
            view = this.mToolbar;
        }
        int maxOffsetForPinChild = getMaxOffsetForPinChild(view);
        DescendantOffsetUtils.getDescendantRect(this, this.mDummyView, this.mTmpRect);
        ViewGroup viewGroup = this.mToolbar;
        if (viewGroup instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup;
            titleMarginStart = toolbar.getTitleMarginStart();
            titleMarginEnd = toolbar.getTitleMarginEnd();
            titleMarginTop = toolbar.getTitleMarginTop();
            titleMarginBottom = toolbar.getTitleMarginBottom();
        } else if (viewGroup instanceof android.widget.Toolbar) {
            android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
            titleMarginStart = toolbar2.getTitleMarginStart();
            titleMarginEnd = toolbar2.getTitleMarginEnd();
            titleMarginTop = toolbar2.getTitleMarginTop();
            titleMarginBottom = toolbar2.getTitleMarginBottom();
        } else {
            titleMarginStart = 0;
            titleMarginBottom = 0;
            titleMarginEnd = 0;
            titleMarginTop = 0;
        }
        COUICollapsingTextHelper cOUICollapsingTextHelper = this.mCollapsingTextHelper;
        Rect rect = this.mTmpRect;
        int i = rect.left + (z ? titleMarginEnd : titleMarginStart);
        int i2 = rect.top + maxOffsetForPinChild + titleMarginTop;
        int i3 = rect.right;
        if (!z) {
            titleMarginStart = titleMarginEnd;
        }
        cOUICollapsingTextHelper.setCollapsedBounds(i, i2, i3 - titleMarginStart, (rect.bottom + maxOffsetForPinChild) - titleMarginBottom);
    }

    private void updateContentDescriptionFromTitle() {
        setContentDescription(getTitle());
    }

    private void updateContentScrimBounds(Drawable drawable, View view, int i, int i2) {
        if (isTitleCollapseFadeMode() && view != null && this.mCollapsingTitleEnabled) {
            i2 = view.getBottom();
        }
        drawable.setBounds(0, 0, i, i2);
    }

    private void updateDummyView() {
        View view;
        if (!this.mCollapsingTitleEnabled && (view = this.mDummyView) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.mDummyView);
            }
        }
        if (!this.mCollapsingTitleEnabled || this.mToolbar == null) {
            return;
        }
        if (this.mDummyView == null) {
            this.mDummyView = new View(getContext());
        }
        if (this.mDummyView.getParent() == null) {
            this.mToolbar.addView(this.mDummyView, -1, -1);
        }
    }

    private void updateFadeModeExpansionFraction() {
        ViewParent parent = getParent();
        if (parent instanceof COUIAppBarLayout) {
            boolean z = false;
            int i = 0;
            while (true) {
                COUIAppBarLayout cOUIAppBarLayout = (COUIAppBarLayout) parent;
                if (i >= cOUIAppBarLayout.getChildCount()) {
                    break;
                }
                View childAt = cOUIAppBarLayout.getChildAt(i);
                if ((childAt instanceof COUISearchBar) || (childAt instanceof COUISearchViewAnimate)) {
                    break;
                } else {
                    i++;
                }
            }
            z = true;
            this.mFadeModeExpansionFraction = z ? FADE_MODE_EXPANSION_FRACTION_WITH_SEARCH : DEFAULT_FADE_MODE_EXPANSION_FRACTION;
            this.mFadeModeExpansionFractionError = z ? FADE_MODE_EXPANSION_FRACTION_ERROR_WITH_SEARCH : DEFAULT_FADE_MODE_EXPANSION_FRACTION_ERROR;
        }
    }

    private void updateTextBounds(int i, int i2, int i3, int i4, boolean z) {
        View view;
        if (!this.mCollapsingTitleEnabled || (view = this.mDummyView) == null) {
            return;
        }
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        boolean z2 = view.isAttachedToWindow() && this.mDummyView.getVisibility() == 0;
        this.mDrawCollapsingTitle = z2;
        if (z2 || z) {
            boolean z3 = getLayoutDirection() == 1;
            updateCollapsedBounds(z3);
            this.mCollapsingTextHelper.setExpandedBounds(z3 ? this.mExpandedMarginEnd : this.mExpandedMarginStart, this.mTmpRect.top + this.mExpandedMarginTop, (i3 - i) - (z3 ? this.mExpandedMarginStart : this.mExpandedMarginEnd), (i4 - i2) - this.mExpandedMarginBottom);
            this.mCollapsingTextHelper.setCollapsedTextSize(hasPersistentSubtitle() ? this.mCollapsedTitleTextSizeWithSubtitle : this.mCollapsedTitleTextSizeDefault);
            this.mCollapsingTextHelper.recalculate(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTextLayoutIfNeed() {
        StaticLayout staticLayout;
        StaticLayout staticLayoutCreateCouiStaticLayout;
        if (isExpanded() || isCollapsed() || getMaxLines() > 1 || (staticLayout = this.mTextLayout) == null) {
            return;
        }
        CharSequence text = staticLayout.getText();
        if (TextUtils.isEmpty(text)) {
            return;
        }
        if ((text.toString().contains(ELLIPSIS_TWO_DOTS) || text.toString().contains(ELLIPSIS_NORMAL)) && (staticLayoutCreateCouiStaticLayout = createCouiStaticLayout()) != null) {
            this.mCollapsingTextHelper.textLayout = staticLayoutCreateCouiStaticLayout;
            this.mTextLayout = staticLayoutCreateCouiStaticLayout;
        }
    }

    private void updateTitleFromToolbarIfNeeded() {
        if (this.mToolbar != null && this.mCollapsingTitleEnabled && TextUtils.isEmpty(this.mCollapsingTextHelper.getText())) {
            setTitle(getToolbarTitle(this.mToolbar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) throws Resources.NotFoundException {
        Drawable drawable;
        ensureCouiToolbar();
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar != null && cOUIToolbar.getIsTitleCenterStyle()) {
            setScrimAlpha(255);
            showCollapsedTitleAnimation();
        }
        super.draw(canvas);
        ensureToolbar();
        if (this.mToolbar == null && (drawable = this.mContentScrim) != null && this.mScrimAlpha > 0) {
            drawable.mutate().setAlpha(this.mScrimAlpha);
            this.mContentScrim.draw(canvas);
        }
        if (this.mCollapsingTitleEnabled && this.mDrawCollapsingTitle && !this.mIsContentSwitching) {
            int iTransform = transform(canvas);
            if (this.mToolbar == null || this.mContentScrim == null || this.mScrimAlpha <= 0 || !isTitleCollapseFadeMode() || this.mCollapsingTextHelper.getExpansionFraction() >= this.mCollapsingTextHelper.getFadeModeThresholdFraction()) {
                this.mCollapsingTextHelper.draw(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.mContentScrim.getBounds(), Region.Op.DIFFERENCE);
                this.mCollapsingTextHelper.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (iTransform != -1) {
                canvas.restoreToCount(iTransform);
            }
        }
        if (this.mStatusBarScrim == null || this.mScrimAlpha <= 0) {
            return;
        }
        WindowInsetsCompat windowInsetsCompat = this.mLastInsets;
        int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.mStatusBarScrim.setBounds(0, -this.mCurrentOffset, getWidth(), systemWindowInsetTop - this.mCurrentOffset);
            this.mStatusBarScrim.mutate().setAlpha(this.mScrimAlpha);
            this.mStatusBarScrim.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (this.mContentScrim == null || this.mScrimAlpha <= 0 || !isToolbarChild(view)) {
            z = false;
        } else {
            updateContentScrimBounds(this.mContentScrim, view, getWidth(), getHeight());
            this.mContentScrim.mutate().setAlpha(this.mScrimAlpha);
            this.mContentScrim.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.mStatusBarScrim;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.mContentScrim;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        COUICollapsingTextHelper cOUICollapsingTextHelper = this.mCollapsingTextHelper;
        if (cOUICollapsingTextHelper != null) {
            state |= cOUICollapsingTextHelper.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    public void fixCollapsingTitleAlpha() {
        this.mCollapsingTextHelper.setFadeModeStartFraction(1.0f);
        TextPaint textPaint = this.mTextPaint;
        if (textPaint != null) {
            textPaint.setAlpha(255);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public int getCollapsedTitleGravity() {
        return this.mCollapsingTextHelper.getCollapsedTextGravity();
    }

    public Typeface getCollapsedTitleTypeface() {
        return this.mCollapsingTextHelper.getCollapsedTypeface();
    }

    public COUICollapsingTextHelper getCollapsingTextHelper() {
        return this.mCollapsingTextHelper;
    }

    public StaticLayout getCollapsingTextLayout() {
        return this.mTextLayout;
    }

    public TextPaint getCollapsingTextPaint() {
        return this.mTextPaint;
    }

    public Drawable getContentScrim() {
        return this.mContentScrim;
    }

    public int getExpandedTitleGravity() {
        return this.mCollapsingTextHelper.getExpandedTextGravity();
    }

    public int getExpandedTitleMarginBottom() {
        return this.mExpandedMarginBottom;
    }

    public int getExpandedTitleMarginEnd() {
        return this.mExpandedMarginEnd;
    }

    public int getExpandedTitleMarginStart() {
        return this.mExpandedMarginStart;
    }

    public int getExpandedTitleMarginTop() {
        return this.mExpandedMarginTop;
    }

    public Typeface getExpandedTitleTypeface() {
        return this.mCollapsingTextHelper.getExpandedTypeface();
    }

    public int getHyphenationFrequency() {
        return this.mCollapsingTextHelper.getHyphenationFrequency();
    }

    public View getIconView() {
        return this.mIconView;
    }

    public int getLineCount() {
        return this.mCollapsingTextHelper.getLineCount();
    }

    public float getLineSpacingAdd() {
        return this.mCollapsingTextHelper.getLineSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.mCollapsingTextHelper.getLineSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.mCollapsingTextHelper.getMaxLines();
    }

    public final int getMaxOffsetForPinChild(View view) {
        return ((getHeight() - getViewOffsetHelper(view).getLayoutTop()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    public int getScrimAlpha() {
        return this.mScrimAlpha;
    }

    public long getScrimAnimationDuration() {
        return this.mScrimAnimationDuration;
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.mScrimVisibleHeightTrigger;
        if (i >= 0) {
            return i + this.mTopInsetApplied + this.mExtraMultilineHeight;
        }
        WindowInsetsCompat windowInsetsCompat = this.mLastInsets;
        int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + systemWindowInsetTop, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.mStatusBarScrim;
    }

    public CharSequence getTitle() {
        if (this.mCollapsingTitleEnabled) {
            return this.mCollapsingTextHelper.getText();
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.mTitleCollapseMode;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.mCollapsingTextHelper.getPositionInterpolator();
    }

    public boolean isCollapsed() {
        return this.mCollapsingTextHelper.getExpansionFraction() == 1.0f;
    }

    public boolean isExpanded() {
        return this.mCollapsingTextHelper.getExpansionFraction() == 0.0f;
    }

    public boolean isExtraMultilineHeightEnabled() {
        return this.mExtraMultilineHeightEnabled;
    }

    public boolean isForceApplySystemWindowInsetTop() {
        return this.mForceApplySystemWindowInsetTop;
    }

    public boolean isRtlTextDirectionHeuristicsEnabled() {
        return this.mCollapsingTextHelper.isRtlTextDirectionHeuristicsEnabled();
    }

    public boolean isTitleEnabled() {
        return this.mCollapsingTitleEnabled;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof COUIAppBarLayout) {
            COUIAppBarLayout cOUIAppBarLayout = (COUIAppBarLayout) parent;
            disableLiftOnScrollIfNeeded(cOUIAppBarLayout);
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            setFitsSystemWindows(cOUIAppBarLayout.getFitsSystemWindows());
            if (this.mOnOffsetChangedListener == null) {
                this.mOnOffsetChangedListener = new OffsetUpdateListener();
            }
            cOUIAppBarLayout.addOnOffsetChangedListener(this.mOnOffsetChangedListener);
            requestApplyInsets();
        }
        View view = this.mIconView;
        if (view != null) {
            bringChildToFront(view);
        }
        setTouchscreenBlocksFocus(false);
        getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mCollapsingTextHelper.maybeUpdateFontWeightAdjustment(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ViewParent parent = getParent();
        COUIAppBarLayout.OnOffsetChangedListener onOffsetChangedListener = this.mOnOffsetChangedListener;
        if (onOffsetChangedListener != null && (parent instanceof COUIAppBarLayout)) {
            ((COUIAppBarLayout) parent).removeOnOffsetChangedListener(onOffsetChangedListener);
        }
        super.onDetachedFromWindow();
        ToolbarTextTransitionController toolbarTextTransitionController = this.mTextTransitionController;
        if (toolbarTextTransitionController != null) {
            toolbarTextTransitionController.release();
            this.mTextTransitionController = null;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        updateFadeModeExpansionFraction();
        updateTextLayoutIfNeed();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        StaticLayout staticLayout;
        super.onLayout(z, i, i2, i3, i4);
        WindowInsetsCompat windowInsetsCompat = this.mLastInsets;
        if (windowInsetsCompat != null) {
            int systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < systemWindowInsetTop) {
                    childAt.offsetTopAndBottom(systemWindowInsetTop);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            getViewOffsetHelper(getChildAt(i6)).onViewLayout();
        }
        updateTextBounds(i, i2, i3, i4, true);
        updateTitleFromToolbarIfNeeded();
        updateScrimVisibility();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            getViewOffsetHelper(getChildAt(i7)).applyOffsets();
        }
        this.mTextLayout = this.mCollapsingTextHelper.textLayout;
        if (this.mCurrentBounds.isEmpty()) {
            this.mCurrentBounds = this.mCollapsingTextHelper.currentBounds;
        }
        if (this.mCollapsedBounds.isEmpty()) {
            this.mCollapsedBounds = this.mCollapsingTextHelper.collapsedBounds;
        }
        if (this.mExpandedBounds.isEmpty()) {
            this.mExpandedBounds = this.mCollapsingTextHelper.expandedBounds;
        }
        translateTitleIfNeed();
        ensureCouiToolbar();
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar != null && cOUIToolbar.getIsTitleCenterStyle()) {
            this.mCollapsingTextHelper.setCollapsedBounds(this.mExpandedBounds);
            this.mCollapsingTextHelper.recalculate();
        }
        View view = this.mIconView;
        if (view != null && view.getVisibility() == 0 && (staticLayout = this.mTextLayout) != null) {
            boolean zCalculateIsRtl = calculateIsRtl(staticLayout.getText());
            Rect rect = this.mCollapsedBounds;
            if (zCalculateIsRtl) {
                rect.left = this.mIconView.getMeasuredWidth() + rect.left;
                Rect rect2 = this.mExpandedBounds;
                rect2.left = this.mIconView.getMeasuredWidth() + rect2.left;
            } else {
                rect.right -= this.mIconView.getMeasuredWidth();
                this.mExpandedBounds.right -= this.mIconView.getMeasuredWidth();
            }
            this.mCollapsingTextHelper.recalculate();
        }
        updateIconViewLocationIfNeed();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        COUICollapsingToolbarLayout cOUICollapsingToolbarLayout;
        int dimensionPixelOffset;
        ensureToolbar();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        WindowInsetsCompat windowInsetsCompat = this.mLastInsets;
        int dimensionPixelOffset2 = 0;
        int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
        if ((mode == 0 || this.mForceApplySystemWindowInsetTop) && systemWindowInsetTop > 0) {
            this.mTopInsetApplied = systemWindowInsetTop;
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + systemWindowInsetTop, 1073741824));
        }
        if (!this.mExtraMultilineHeightEnabled || this.mCollapsingTextHelper.getMaxLines() <= 1) {
            cOUICollapsingToolbarLayout = this;
        } else {
            updateTitleFromToolbarIfNeeded();
            cOUICollapsingToolbarLayout = this;
            cOUICollapsingToolbarLayout.updateTextBounds(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
            int expandedLineCount = cOUICollapsingToolbarLayout.mCollapsingTextHelper.getExpandedLineCount();
            if (expandedLineCount > 1) {
                cOUICollapsingToolbarLayout.mExtraMultilineHeight = (expandedLineCount - 1) * Math.round(cOUICollapsingToolbarLayout.mCollapsingTextHelper.getExpandedTextFullHeight());
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cOUICollapsingToolbarLayout.getMeasuredHeight() + cOUICollapsingToolbarLayout.mExtraMultilineHeight, 1073741824));
            }
        }
        ViewGroup viewGroup = cOUICollapsingToolbarLayout.mToolbar;
        if (viewGroup != null) {
            View view = cOUICollapsingToolbarLayout.mToolbarDirectChild;
            if (view == null || view == cOUICollapsingToolbarLayout) {
                cOUICollapsingToolbarLayout.setMinimumHeight(getHeightWithMargins(viewGroup));
            } else {
                cOUICollapsingToolbarLayout.setMinimumHeight(getHeightWithMargins(view));
            }
        }
        if (cOUICollapsingToolbarLayout.mIsInsideSideNavigationBar) {
            cOUICollapsingToolbarLayout.setExpandedTitleMarginStart(cOUICollapsingToolbarLayout.mToolbarNormalPaddingStart);
            cOUICollapsingToolbarLayout.setExpandedTitleMarginEnd(cOUICollapsingToolbarLayout.mToolbarNormalPaddingEnd);
            return;
        }
        if (COUIResponsiveUtils.isSmallScreen(cOUICollapsingToolbarLayout.getContext(), cOUICollapsingToolbarLayout.getMeasuredWidth())) {
            dimensionPixelOffset2 = cOUICollapsingToolbarLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.coui_appbar_title_expanded_margin_start_compat);
            dimensionPixelOffset = cOUICollapsingToolbarLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.coui_appbar_title_expanded_margin_end_compat);
        } else if (COUIResponsiveUtils.isMediumScreen(cOUICollapsingToolbarLayout.getContext(), cOUICollapsingToolbarLayout.getMeasuredWidth(), UIUtil.getScreenHeightMetrics(cOUICollapsingToolbarLayout.getContext()))) {
            dimensionPixelOffset2 = cOUICollapsingToolbarLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.coui_appbar_title_expanded_margin_start_medium);
            dimensionPixelOffset = cOUICollapsingToolbarLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.coui_appbar_title_expanded_margin_end_medium);
        } else if (COUIResponsiveUtils.isLargeScreen(cOUICollapsingToolbarLayout.getContext(), cOUICollapsingToolbarLayout.getMeasuredWidth(), UIUtil.getScreenHeightMetrics(cOUICollapsingToolbarLayout.getContext()))) {
            dimensionPixelOffset2 = cOUICollapsingToolbarLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.coui_appbar_title_expanded_margin_start_expanded);
            dimensionPixelOffset = cOUICollapsingToolbarLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.coui_appbar_title_expanded_margin_end_expanded);
        } else {
            dimensionPixelOffset = 0;
        }
        cOUICollapsingToolbarLayout.setExpandedTitleMarginStart(dimensionPixelOffset2);
        cOUICollapsingToolbarLayout.setExpandedTitleMarginEnd(dimensionPixelOffset);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.mContentScrim;
        if (drawable != null) {
            updateContentScrimBounds(drawable, i, i2);
        }
    }

    public WindowInsetsCompat onWindowInsetChanged(WindowInsetsCompat windowInsetsCompat) {
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        WindowInsetsCompat windowInsetsCompat2 = getFitsSystemWindows() ? windowInsetsCompat : null;
        if (!Objects.equals(this.mLastInsets, windowInsetsCompat2)) {
            this.mLastInsets = windowInsetsCompat2;
            requestLayout();
        }
        return windowInsetsCompat.mImpl.consumeSystemWindowInsets();
    }

    public void performEditModeTransition(CharSequence charSequence, Runnable runnable) {
        COUICollapsingToolbarLayout$$ExternalSyntheticLambda4 cOUICollapsingToolbarLayout$$ExternalSyntheticLambda4;
        ensureCouiToolbar();
        cancelEditModeTransition();
        COUICollapsingToolbarLayout$$ExternalSyntheticLambda0 cOUICollapsingToolbarLayout$$ExternalSyntheticLambda0 = new COUICollapsingToolbarLayout$$ExternalSyntheticLambda0(1);
        cOUICollapsingToolbarLayout$$ExternalSyntheticLambda0.f$0 = new boolean[]{false};
        cOUICollapsingToolbarLayout$$ExternalSyntheticLambda0.f$1 = runnable;
        VarHandle.storeStoreFence();
        captureTitleExitOldPosition();
        prepareExitOverlayBeforeStructureSwitch();
        if (charSequence == null) {
            charSequence = getTitle();
        }
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar == null) {
            switchTitleContentWithAnimation(charSequence, cOUICollapsingToolbarLayout$$ExternalSyntheticLambda0);
            return;
        }
        if (this.mTitleExitOverlayPrepared) {
            cOUICollapsingToolbarLayout$$ExternalSyntheticLambda4 = new COUICollapsingToolbarLayout$$ExternalSyntheticLambda4();
            cOUICollapsingToolbarLayout$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
        } else {
            cOUICollapsingToolbarLayout$$ExternalSyntheticLambda4 = null;
        }
        COUICollapsingToolbarLayout$$ExternalSyntheticLambda0 cOUICollapsingToolbarLayout$$ExternalSyntheticLambda02 = new COUICollapsingToolbarLayout$$ExternalSyntheticLambda0(2);
        cOUICollapsingToolbarLayout$$ExternalSyntheticLambda02.f$0 = this;
        cOUICollapsingToolbarLayout$$ExternalSyntheticLambda02.f$1 = charSequence;
        VarHandle.storeStoreFence();
        cOUIToolbar.editModeGroupTransition(cOUICollapsingToolbarLayout$$ExternalSyntheticLambda0, cOUICollapsingToolbarLayout$$ExternalSyntheticLambda4, cOUICollapsingToolbarLayout$$ExternalSyntheticLambda02);
    }

    public void setCollapsedTitleGravity(int i) {
        this.mCollapsingTextHelper.setCollapsedTextGravity(i);
    }

    public void setCollapsedTitleTextAppearance(int i) {
        this.mCollapsingTextHelper.setCollapsedTextAppearance(i);
    }

    public void setCollapsedTitleTextColor(int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        this.mCollapsingTextHelper.setCollapsedTypeface(typeface);
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.mContentScrim;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.mContentScrim = drawableMutate;
            if (drawableMutate != null) {
                updateContentScrimBounds(drawableMutate, getWidth(), getHeight());
                this.mContentScrim.setCallback(this);
                this.mContentScrim.setAlpha(this.mScrimAlpha);
            }
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            postInvalidateOnAnimation();
        }
    }

    public void setContentScrimColor(int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(int i) {
        setContentScrim(getContext().getDrawable(i));
    }

    @Deprecated
    public void setEditStyle(boolean z) throws Resources.NotFoundException {
        setIsTitleCenterStyle(z);
    }

    public void setExpandedTitleColor(int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleGravity(int i) {
        this.mCollapsingTextHelper.setExpandedTextGravity(i);
    }

    public void setExpandedTitleMargin(int i, int i2, int i3, int i4) {
        this.mExpandedMarginStart = i;
        this.mExpandedMarginTop = i2;
        this.mExpandedMarginEnd = i3;
        this.mExpandedMarginBottom = i4;
        requestLayout();
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.mExpandedMarginBottom = i;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.mExpandedMarginEnd = i;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i) {
        this.mExpandedMarginStart = i;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i) {
        this.mExpandedMarginTop = i;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i) {
        this.mCollapsingTextHelper.setExpandedTextAppearance(i);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        this.mCollapsingTextHelper.setExpandedTextColor(colorStateList);
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        this.mCollapsingTextHelper.setExpandedTypeface(typeface);
    }

    public void setExtraMultilineHeightEnabled(boolean z) {
        this.mExtraMultilineHeightEnabled = z;
    }

    public void setForceApplySystemWindowInsetTop(boolean z) {
        this.mForceApplySystemWindowInsetTop = z;
    }

    public void setHyphenationFrequency(int i) {
        this.mCollapsingTextHelper.setHyphenationFrequency(i);
    }

    public void setIconView(View view) {
        View view2 = this.mIconView;
        if (view2 == view) {
            return;
        }
        if (view != null) {
            this.mIconView = view;
            addIconView();
        } else {
            if (view2 != null) {
                removeView(view2);
            }
            this.mIconView = null;
        }
    }

    public void setIsInsideSideNavigationBar(boolean z) {
        this.mIsInsideSideNavigationBar = z;
        requestLayout();
    }

    public void setIsTitleCenterStyle(boolean z) throws Resources.NotFoundException {
        setTitleCollapseMode(0);
        setContentScrim(this.mContentScrimDrawable);
        ensureCouiToolbar();
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar != null) {
            resetToolbarTextState(cOUIToolbar);
            this.mCouiToolbar.setIsTitleCenterStyle(z);
            if (this.mCouiToolbar.getCOUITitleTextView() != null) {
                this.mCouiToolbar.getCOUITitleTextView().setAlpha(isExpanded() ? 0.0f : 1.0f);
            }
            if (z) {
                getCollapsingTextHelper().setCollapsedTextColor(ColorStateList.valueOf(0));
            } else if (this.mCollapsedTextColor != null) {
                getCollapsingTextHelper().setCollapsedTextColor(this.mCollapsedTextColor);
            } else {
                getCollapsingTextHelper().setFadeModeStartFraction(0.5f);
            }
        }
        this.mIsAllowFadeInAnimation = isExpanded();
        this.mIsAllowFadeOutAnimation = !isExpanded();
    }

    public void setLineSpacingAdd(float f) {
        this.mCollapsingTextHelper.setLineSpacingAdd(f);
    }

    public void setLineSpacingMultiplier(float f) {
        this.mCollapsingTextHelper.setLineSpacingMultiplier(f);
    }

    public void setMaxLines(int i) {
        this.mCollapsingTextHelper.setMaxLines(i);
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z) {
        this.mCollapsingTextHelper.setRtlTextDirectionHeuristicsEnabled(z);
    }

    public void setScrimAlpha(int i) {
        ViewGroup viewGroup;
        if (i != this.mScrimAlpha) {
            if (this.mContentScrim != null && (viewGroup = this.mToolbar) != null) {
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                viewGroup.postInvalidateOnAnimation();
            }
            this.mScrimAlpha = i;
            WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
            postInvalidateOnAnimation();
        }
    }

    public void setScrimAnimationDuration(long j) {
        this.mScrimAnimationDuration = j;
    }

    public void setScrimVisibleHeightTrigger(int i) {
        if (this.mScrimVisibleHeightTrigger != i) {
            this.mScrimVisibleHeightTrigger = i;
            updateScrimVisibility();
        }
    }

    public void setScrimsShown(boolean z, boolean z2) {
        if (this.mScrimsAreShown != z) {
            if (z2) {
                animateScrim(z ? 255 : 0);
            } else {
                setScrimAlpha(z ? 255 : 0);
            }
            this.mScrimsAreShown = z;
        }
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.mStatusBarScrim;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.mStatusBarScrim = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.mStatusBarScrim.setState(getDrawableState());
                }
                Drawable drawable3 = this.mStatusBarScrim;
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.mStatusBarScrim.setVisible(getVisibility() == 0, false);
                this.mStatusBarScrim.setCallback(this);
                this.mStatusBarScrim.setAlpha(this.mScrimAlpha);
            }
            WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarScrimColor(int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(int i) {
        setStatusBarScrim(getContext().getDrawable(i));
    }

    public void setTitle(CharSequence charSequence) {
        this.mCollapsingTextHelper.setText(charSequence);
        updateContentDescriptionFromTitle();
        View view = this.mIconView;
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.mIconViewFirstLayoutListener);
        }
    }

    public void setTitleCollapseMode(int i) throws Resources.NotFoundException {
        this.mTitleCollapseMode = i;
        boolean zIsTitleCollapseFadeMode = isTitleCollapseFadeMode();
        this.mCollapsingTextHelper.setFadeModeEnabled(zIsTitleCollapseFadeMode);
        ViewParent parent = getParent();
        if (parent instanceof COUIAppBarLayout) {
            disableLiftOnScrollIfNeeded((COUIAppBarLayout) parent);
        }
        if (zIsTitleCollapseFadeMode && this.mContentScrim == null) {
            float dimension = getResources().getDimension(R.dimen.design_appbar_elevation);
            ElevationOverlayProvider elevationOverlayProvider = this.mElevationOverlayProvider;
            setContentScrimColor(elevationOverlayProvider.compositeOverlayIfNeeded(dimension, elevationOverlayProvider.colorSurface));
        }
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.mCollapsingTitleEnabled) {
            this.mCollapsingTitleEnabled = z;
            updateContentDescriptionFromTitle();
            updateDummyView();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        this.mCollapsingTextHelper.setPositionInterpolator(timeInterpolator);
    }

    public void setTitleTransform(float f, float f2, float f3) {
        boolean z;
        boolean z2 = true;
        if (this.mTitleExtraScale != f) {
            this.mTitleExtraScale = f;
            z = true;
        } else {
            z = false;
        }
        if (this.mTitleExtraAlpha != f2) {
            this.mTitleExtraAlpha = f2;
            z = true;
        }
        if (this.mTitleExtraTranslationY != f3) {
            this.mTitleExtraTranslationY = f3;
        } else {
            z2 = z;
        }
        if (z2) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.mStatusBarScrim;
        if (drawable != null && drawable.isVisible() != z) {
            this.mStatusBarScrim.setVisible(z, false);
        }
        Drawable drawable2 = this.mContentScrim;
        if (drawable2 == null || drawable2.isVisible() == z) {
            return;
        }
        this.mContentScrim.setVisible(z, false);
    }

    public void switchTitleContentWithAnimation(CharSequence charSequence, Runnable runnable) {
        if (prepareTitleSwitchState(charSequence, runnable)) {
            removePendingTitlePreDraw();
            registerTitleCrossFadePreDraw(charSequence);
        }
    }

    public void updateIconViewLocationIfNeed() {
        View view;
        int measuredWidth;
        int i;
        StaticLayout staticLayout = this.mTextLayout;
        if (staticLayout == null || this.mTextPaint == null) {
            return;
        }
        CharSequence text = staticLayout.getText();
        if (TextUtils.isEmpty(text) || (view = this.mIconView) == null || view.getVisibility() != 0) {
            return;
        }
        String string = text.toString();
        boolean z = string.contains(ELLIPSIS_TWO_DOTS) || string.contains(ELLIPSIS_NORMAL);
        Paint.FontMetricsInt fontMetricsInt = this.mTextPaint.getFontMetricsInt();
        float f = this.mCollapsingTextHelper.scale;
        boolean zCalculateIsRtl = calculateIsRtl(text);
        int i2 = (int) ((fontMetricsInt.descent - fontMetricsInt.ascent) * f);
        int expansionFraction = (int) ((this.mCollapsingTextHelper.getExpansionFraction() * this.mTitleTranslateOffset) + ((getMeasuredHeight() - this.mCurrentBounds.top) - i2));
        int measuredWidth2 = (getMeasuredWidth() - this.mIconView.getMeasuredWidth()) - getExpandedTitleMarginEnd();
        if (!z) {
            measuredWidth2 = Math.min((int) ((zCalculateIsRtl ? getMeasuredWidth() - this.mCurrentBounds.right : this.mCurrentBounds.left) + ((int) (this.mTextLayout.getLineWidth(0) * f))), measuredWidth2);
        } else if (!isExpanded()) {
            RectF rectF = this.mCurrentBounds;
            measuredWidth2 = (int) (zCalculateIsRtl ? rectF.width() + getExpandedTitleMarginStart() : rectF.right);
        }
        int measuredWidth3 = this.mIconView.getMeasuredWidth();
        if (measuredWidth3 <= 0 || getMeasuredHeight() <= 0) {
            return;
        }
        int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - expansionFraction) - i2;
        int i3 = i2 + measuredHeight;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        if (getLayoutDirection() == 1) {
            measuredWidth = (getMeasuredWidth() - getPaddingRight()) - measuredWidth2;
            i = measuredWidth - measuredWidth3;
        } else {
            int paddingLeft = getPaddingLeft() + measuredWidth2;
            measuredWidth = measuredWidth3 + paddingLeft;
            i = paddingLeft;
        }
        this.mIconView.layout(i, measuredHeight, measuredWidth, i3);
    }

    public final void updateScrimVisibility() {
        if (this.mContentScrim == null && this.mStatusBarScrim == null) {
            return;
        }
        setScrimsShown(getHeight() + this.mCurrentOffset < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mContentScrim || drawable == this.mStatusBarScrim;
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.mCollapsingTextHelper.setCollapsedTextColor(colorStateList);
        this.mCollapsedTextColor = colorStateList;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    private void updateContentScrimBounds(Drawable drawable, int i, int i2) {
        updateContentScrimBounds(drawable, this.mToolbar, i, i2);
    }

    public void setIconView(int i) {
        setIconView(i == 0 ? null : LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this, false));
    }

    public void setScrimsShown(boolean z) {
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        setScrimsShown(z, isLaidOut() && !isInEditMode());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class LayoutParams extends FrameLayout.LayoutParams {
        public static final int COLLAPSE_MODE_OFF = 0;
        public static final int COLLAPSE_MODE_PARALLAX = 2;
        public static final int COLLAPSE_MODE_PIN = 1;
        private static final float DEFAULT_PARALLAX_MULTIPLIER = 0.5f;
        int collapseMode;
        float parallaxMult;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.collapseMode = 0;
            this.parallaxMult = 0.5f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CollapsingToolbarLayout_Layout);
            this.collapseMode = typedArrayObtainStyledAttributes.getInt(0, 0);
            setParallaxMultiplier(typedArrayObtainStyledAttributes.getFloat(1, 0.5f));
            typedArrayObtainStyledAttributes.recycle();
        }

        public int getCollapseMode() {
            return this.collapseMode;
        }

        public float getParallaxMultiplier() {
            return this.parallaxMult;
        }

        public void setCollapseMode(int i) {
            this.collapseMode = i;
        }

        public void setParallaxMultiplier(float f) {
            this.parallaxMult = f;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.collapseMode = 0;
            this.parallaxMult = 0.5f;
        }

        public LayoutParams(int i, int i2, int i3) {
            super(i, i2, i3);
            this.collapseMode = 0;
            this.parallaxMult = 0.5f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.collapseMode = 0;
            this.parallaxMult = 0.5f;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.collapseMode = 0;
            this.parallaxMult = 0.5f;
        }

        public LayoutParams(FrameLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.collapseMode = 0;
            this.parallaxMult = 0.5f;
        }
    }

    public COUICollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.collapsingToolbarLayoutStyle);
    }

    public COUICollapsingToolbarLayout(Context context) {
        this(context, null);
    }
}
