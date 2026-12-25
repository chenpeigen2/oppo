package com.coui.appcompat.searchview;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialBlurEffect;
import com.coui.appcompat.COUIMaterialEffect;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.COUIMaterialStrokeEffect;
import com.coui.appcompat.animation.touchanimation.COUIViewTouchAnimator;
import com.coui.appcompat.animation.touchanimation.TouchMotionParamConfig;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.rippleutil.COUIRippleDrawableUtil;
import com.coui.appcompat.searchview.COUISearchBar;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.toolbar.ToolbarMaterialEffectResolver;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.view.material.OplusMaterialBaseParams;
import com.oplus.view.material.OplusMaterialCornerParams;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SearchBarBackgroundView extends ViewGroup {
    public static final ArgbEvaluator DEFAULT_EVALUATOR = new ArgbEvaluator();
    public int mAnimEditFrameMaxWidth;
    public int mAnimEditFrameMinWidth;
    public final RectF mBackgroundBounds;
    public final ColorDrawable mBackgroundColor;
    public final Paint mBackgroundPaint;
    public final Rect mBackgroundRect;
    public final COUISearchBar.SmoothRoundCornerHelper mBackgroundSmoothRoundCornerHelper;
    public boolean mBlurEffective;
    public int mButtonDividerColor;
    public COUIHintAnimationLayout mCOUIHintAnimationLayout;
    public int mClearTextDrawableResourceId;
    public OplusMaterialCornerParams mCornerParams;
    public int mCurrentAnimClipWidth;
    public int mCurrentBackgroundColor;
    public float mDividerAlpha;
    public final int mDividerHeight;
    public final Paint mDividerPaint;
    public final Rect mDividerRect;
    public final int mDividerWidth;
    public final RectF mDrawingBounds;
    public final Rect mEditFrameClipRect;
    public final int mEditFrameEndGap;
    public TextView mFunctionalButton;
    public boolean mHideFunctionalButton;
    public final RectF mIconExpandClipBounds;
    public int mIconMaxHeight;
    public int mIconMaxWidth;
    public final int mInnerIconSize;
    public ImageView mInnerPrimaryButton;
    public ImageView mInnerSecondaryButton;
    public boolean mIsAnimating;
    public boolean mIsDragging;
    public boolean mIsDrawableMaterialEffect;
    public boolean mIsIconExpandClipping;
    public boolean mIsToolbarFadeAnimating;
    public COUIMaskEffectDrawable mMaskEffectDrawable;
    public OplusMaterialBaseParams mMaterialBaseParams;
    public int mMaterialType;
    public COUIShadowEdgeDrawable mNoBlurShadowEdge;
    public int mNoBlurSolidColor;
    public boolean mNoMaterialInContent;
    public final int mNonInstantSearchInnerGap;
    public int mNormalBackgroundColorAlpha;
    public final int mNormalBackgroundHeight;
    public ColorStateList mNormalHintColor;
    public ImageView mQuickDeleteButton;
    public final AppCompatEditText mSearchEditText;
    public final int mSearchIconStartGap;
    public ImageView mSearchIconView;
    public int mSearchViewType;
    public final Path mSmoothRoundPath;
    public final RectF mSmoothRoundRectF;
    public final COUISpotLightEffectDrawable mSpotLight;
    public boolean mSpotlightEnabled;
    public int mState;
    public boolean mStrokeEffectForceDark;
    public boolean mStrokeEnabled;
    public final COUIViewTouchAnimator mTouchMotionAnimator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.searchview.SearchBarBackgroundView$2, reason: invalid class name */
    public final class AnonymousClass2 implements TextWatcher {
        public /* synthetic */ SearchBarBackgroundView this$0;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            boolean zIsEmpty = TextUtils.isEmpty(editable);
            SearchBarBackgroundView searchBarBackgroundView = this.this$0;
            ImageView imageView = searchBarBackgroundView.mInnerPrimaryButton;
            if (zIsEmpty) {
                searchBarBackgroundView.showButton(imageView, true);
                SearchBarBackgroundView searchBarBackgroundView2 = this.this$0;
                searchBarBackgroundView2.showButton(searchBarBackgroundView2.mInnerSecondaryButton, true);
                SearchBarBackgroundView searchBarBackgroundView3 = this.this$0;
                searchBarBackgroundView3.showButton(searchBarBackgroundView3.mQuickDeleteButton, false);
                return;
            }
            searchBarBackgroundView.showButton(imageView, false);
            SearchBarBackgroundView searchBarBackgroundView4 = this.this$0;
            searchBarBackgroundView4.showButton(searchBarBackgroundView4.mInnerSecondaryButton, false);
            SearchBarBackgroundView searchBarBackgroundView5 = this.this$0;
            searchBarBackgroundView5.showButton(searchBarBackgroundView5.mQuickDeleteButton, true);
            ImageView imageView2 = this.this$0.mInnerPrimaryButton;
            if (imageView2 != null) {
                imageView2.setTranslationX(0.0f);
            }
            ImageView imageView3 = this.this$0.mInnerSecondaryButton;
            if (imageView3 != null) {
                imageView3.setTranslationX(0.0f);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Resources.NotFoundException {
            SearchBarBackgroundView searchBarBackgroundView = this.this$0;
            if (searchBarBackgroundView.mQuickDeleteButton != null) {
                return;
            }
            Resources resources = searchBarBackgroundView.getResources();
            int i4 = searchBarBackgroundView.mClearTextDrawableResourceId;
            Resources.Theme theme = searchBarBackgroundView.getContext().getTheme();
            ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
            Drawable drawable = resources.getDrawable(i4, theme);
            if (drawable != null) {
                ImageView imageViewEnsureImageView = searchBarBackgroundView.ensureImageView(drawable, true, true, searchBarBackgroundView.mInnerIconSize / 2);
                searchBarBackgroundView.mQuickDeleteButton = imageViewEnsureImageView;
                imageViewEnsureImageView.setContentDescription(searchBarBackgroundView.getResources().getString(R.string.coui_search_clear_button_description));
                ImageView imageView = searchBarBackgroundView.mQuickDeleteButton;
                int i5 = searchBarBackgroundView.mInnerIconSize;
                if (imageView != null) {
                    imageView.setImageDrawable(drawable);
                    imageView.setClickable(true);
                    int intrinsicWidth = (i5 - drawable.getIntrinsicWidth()) / 2;
                    imageView.setPadding(intrinsicWidth, 0, intrinsicWidth, 0);
                }
                searchBarBackgroundView.showButton(searchBarBackgroundView.mQuickDeleteButton, false);
                ImageView imageView2 = searchBarBackgroundView.mQuickDeleteButton;
                SearchBarBackgroundView$$ExternalSyntheticLambda0 searchBarBackgroundView$$ExternalSyntheticLambda0 = new SearchBarBackgroundView$$ExternalSyntheticLambda0();
                searchBarBackgroundView$$ExternalSyntheticLambda0.f$0 = searchBarBackgroundView;
                VarHandle.storeStoreFence();
                imageView2.setOnClickListener(searchBarBackgroundView$$ExternalSyntheticLambda0);
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public SearchBarBackgroundView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mDividerPaint = new Paint(1);
        Paint paint = new Paint(1);
        this.mBackgroundPaint = paint;
        this.mIconExpandClipBounds = new RectF();
        Path path = new Path();
        this.mSmoothRoundPath = path;
        this.mSmoothRoundRectF = new RectF();
        this.mEditFrameClipRect = new Rect();
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = new COUISpotLightEffectDrawable();
        this.mSpotLight = cOUISpotLightEffectDrawable;
        ColorDrawable colorDrawable = new ColorDrawable(COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorBar));
        this.mBackgroundColor = colorDrawable;
        this.mDrawingBounds = new RectF();
        this.mBackgroundBounds = new RectF();
        this.mBackgroundRect = new Rect();
        this.mDividerRect = new Rect();
        this.mCornerParams = null;
        this.mMaterialBaseParams = null;
        this.mSearchViewType = 0;
        this.mClearTextDrawableResourceId = -1;
        this.mHideFunctionalButton = false;
        this.mDividerAlpha = 0.0f;
        this.mIsIconExpandClipping = false;
        this.mIsToolbarFadeAnimating = false;
        this.mAnimEditFrameMaxWidth = -1;
        this.mAnimEditFrameMinWidth = -1;
        this.mCurrentAnimClipWidth = -1;
        this.mNoMaterialInContent = false;
        this.mIsDrawableMaterialEffect = false;
        this.mNoBlurSolidColor = 0;
        this.mBlurEffective = false;
        this.mStrokeEnabled = false;
        this.mSpotlightEnabled = false;
        this.mMaterialType = 0;
        this.mState = 0;
        this.mIsDragging = false;
        this.mEditFrameEndGap = context.getResources().getDimensionPixelOffset(R.dimen.coui_search_bar_edittext_end_gap);
        this.mNonInstantSearchInnerGap = context.getResources().getDimensionPixelOffset(R.dimen.coui_search_bar_non_instant_search_inner_gap);
        this.mNormalBackgroundHeight = context.getResources().getDimensionPixelOffset(R.dimen.coui_search_bar_normal_background_height);
        this.mInnerIconSize = context.getResources().getDimensionPixelOffset(R.dimen.coui_search_bar_inner_search_icon_size);
        this.mSearchIconStartGap = context.getResources().getDimensionPixelOffset(R.dimen.coui_search_bar_inner_search_icon_start_gap);
        this.mDividerWidth = context.getResources().getDimensionPixelOffset(R.dimen.coui_search_bar_functional_button_divider_width);
        this.mDividerHeight = context.getResources().getDimensionPixelOffset(R.dimen.coui_search_bar_functional_button_divider_height);
        AppCompatEditText appCompatEditText = new AppCompatEditText(new ContextThemeWrapper(getContext(), R.style.Widget_COUI_EditText_SearchViewStyle), null);
        this.mSearchEditText = appCompatEditText;
        appCompatEditText.setVerticalScrollBarEnabled(false);
        this.mSearchEditText.setMaxLines(1);
        this.mSearchEditText.setInputType(1);
        this.mSearchEditText.setEllipsize(TextUtils.TruncateAt.END);
        this.mSearchEditText.setImeOptions(3);
        this.mSearchEditText.setId(R.id.search_src_text);
        this.mSearchEditText.setImportantForAccessibility(2);
        this.mSearchEditText.setImportantForAutofill(2);
        AppCompatEditText appCompatEditText2 = this.mSearchEditText;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        appCompatEditText2.addTextChangedListener(anonymousClass2);
        addView(this.mSearchEditText);
        setWillNotDraw(false);
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.searchview.SearchBarBackgroundView.1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                SearchBarBackgroundView searchBarBackgroundView = SearchBarBackgroundView.this;
                ArgbEvaluator argbEvaluator = SearchBarBackgroundView.DEFAULT_EVALUATOR;
                boolean z = searchBarBackgroundView.mBackgroundSmoothRoundCornerHelper.getSmoothStyleType() == 1;
                SearchBarBackgroundView searchBarBackgroundView2 = SearchBarBackgroundView.this;
                if (z) {
                    outline.setPath(searchBarBackgroundView2.mSmoothRoundPath);
                } else {
                    outline.setRoundRect(searchBarBackgroundView2.mBackgroundRect, r1.height() / 2.0f);
                }
            }
        });
        setClipToOutline(!MaterialUtils.isBlurEnable(getContext()));
        UIUtil.setViewShadowClippingEnabled(this, true);
        COUIMaterialStateManager.INSTANCE.getClass();
        if (COUIMaterialStateManager.materialVersionCheck()) {
            this.mCurrentBackgroundColor = ToolbarMaterialEffectResolver.getToolbarBackgroundColor(context, this.mMaterialType);
        } else {
            Resources resources = getContext().getResources();
            Resources.Theme theme = getContext().getTheme();
            ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
            this.mCurrentBackgroundColor = resources.getColor(R.color.coui_search_view_selector_color_normal, theme);
        }
        colorDrawable.setColor(this.mCurrentBackgroundColor);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.mCurrentBackgroundColor);
        this.mNormalBackgroundColorAlpha = paint.getAlpha();
        this.mTouchMotionAnimator = new COUIViewTouchAnimator(getContext(), this);
        setTouchAnimationEnable(true);
        this.mTouchMotionAnimator.config(new TouchMotionParamConfig());
        cOUISpotLightEffectDrawable.setSpotLightType(context, COUISpotLightEffect.SpotLightType.TYPE_OPAQUE_MEDIUM_2);
        setFocusable(true);
        setClickable(true);
        this.mBackgroundSmoothRoundCornerHelper = new COUISearchBar.SmoothRoundCornerHelper(path);
    }

    public static int calculateRelativeTop(int i, int i2, int i3) {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(i2, i3, 2, i);
    }

    public static boolean isInsideView(float f, float f2, View view) {
        if (view == null || view.getVisibility() == 8) {
            return false;
        }
        if (f < view.getTranslationX() + view.getLeft()) {
            return false;
        }
        if (f > view.getTranslationX() + view.getRight()) {
            return false;
        }
        if (f2 >= view.getTranslationY() + view.getTop()) {
            return f2 <= view.getTranslationY() + ((float) view.getBottom());
        }
        return false;
    }

    private void setCornerRadius(float f) {
        if (MaterialUtils.isBlurEnable(getContext()) || MaterialUtils.isMaterialForceEnable(this.mBlurEffective)) {
            if (this.mCornerParams == null) {
                this.mCornerParams = new OplusMaterialCornerParams(60.0f, 1.0f);
            }
            this.mCornerParams.setRadius(f);
            if (this.mIsDrawableMaterialEffect) {
                return;
            }
            COUIMaterialEffect.setCornerParams(this, this.mCornerParams);
        }
    }

    public static boolean shouldLayoutOut(View view) {
        if (view == null) {
            return false;
        }
        return view instanceof ImageView ? (((ImageView) view).getDrawable() == null || view.getVisibility() == 8) ? false : true : view.getVisibility() != 8;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!MaterialUtils.isBlurEnable(getContext()) || this.mSmoothRoundPath.isEmpty()) {
            super.dispatchDraw(canvas);
        } else {
            canvas.clipPath(this.mSmoothRoundPath);
            super.dispatchDraw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.mIsAnimating) {
            this.mMaskEffectDrawable.setHoverExited();
            return super.dispatchHoverEvent(motionEvent);
        }
        if (isEnabled() && motionEvent.getActionMasked() == 9) {
            this.mMaskEffectDrawable.setHoverEntered();
        }
        if (motionEvent.getActionMasked() == 10) {
            this.mMaskEffectDrawable.setHoverExited();
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (!isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            this.mIsDragging = (!isInsideBackground(x, y) || isInsideView(x, y, this.mInnerPrimaryButton) || isInsideView(x, y, this.mInnerSecondaryButton) || (this.mSearchViewType == 1 && isInsideBackground(x, y) && isInsideView(x, y, this.mFunctionalButton))) ? false : true;
        }
        if (this.mIsDragging) {
            requestDisallowInterceptTouchEvent(true);
            this.mTouchMotionAnimator.handleTouchEvent(motionEvent);
            this.mSpotLight.onTouchEvent(motionEvent);
            if (actionMasked == 1 || actionMasked == 3) {
                this.mIsDragging = false;
            }
        }
        if (actionMasked != 0 || isInsideBackground(x, y)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        float fHeight;
        if (isRtl()) {
            this.mBackgroundBounds.set(getWidth() - this.mDrawingBounds.width(), getHeight() - this.mDrawingBounds.height(), getWidth(), getHeight());
        } else {
            this.mBackgroundBounds.set(0.0f, 0.0f, this.mDrawingBounds.width(), this.mDrawingBounds.height());
        }
        this.mSmoothRoundPath.reset();
        boolean z = this.mIsIconExpandClipping;
        Rect rect = this.mBackgroundRect;
        if (z) {
            RectF rectF = this.mIconExpandClipBounds;
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.mSmoothRoundRectF.set(this.mIconExpandClipBounds);
            fHeight = this.mIconExpandClipBounds.height();
        } else {
            rect.set(Math.round(this.mBackgroundBounds.left), Math.round(this.mBackgroundBounds.top), Math.round(this.mBackgroundBounds.right), Math.round(this.mBackgroundBounds.bottom));
            RectF rectF2 = this.mSmoothRoundRectF;
            RectF rectF3 = this.mBackgroundBounds;
            rectF2.set(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom);
            fHeight = this.mBackgroundBounds.height();
        }
        float f = fHeight / 2.0f;
        if (this.mBackgroundSmoothRoundCornerHelper.getSmoothStyleType() == 1) {
            this.mBackgroundSmoothRoundCornerHelper.getPathAdapter().addSmoothRoundRect(this.mSmoothRoundRectF, f, f, 1.0f, Path.Direction.CCW);
        } else {
            this.mSmoothRoundPath.addRoundRect(this.mSmoothRoundRectF, f, f, Path.Direction.CW);
        }
        invalidateOutline();
        Rect rect2 = this.mBackgroundRect;
        if (MaterialUtils.isBlurEnable(getContext()) || MaterialUtils.isMaterialForceEnable(this.mBlurEffective)) {
            if (this.mMaterialBaseParams == null) {
                this.mMaterialBaseParams = new OplusMaterialBaseParams(0, (Rect) null);
            }
            this.mMaterialBaseParams.setInnerBounds(rect2);
            if (!this.mIsDrawableMaterialEffect) {
                COUIMaterialEffect.setBaseParams(this, this.mMaterialBaseParams);
            }
        }
        if (this.mNoMaterialInContent && this.mBlurEffective) {
            canvas.drawPath(this.mSmoothRoundPath, this.mBackgroundPaint);
        }
        super.draw(canvas);
    }

    public final ImageView ensureImageView(Drawable drawable, boolean z, boolean z2, int i) {
        ImageView imageView = new ImageView(getContext());
        if (!z2) {
            imageView.setClickable(false);
            imageView.setFocusable(false);
        }
        if (z && z2) {
            COUIRippleDrawableUtil.setIconPressRippleDrawable(i, imageView);
        }
        addView(imageView);
        return imageView;
    }

    public int getCurrentBackgroundColor() {
        return this.mCurrentBackgroundColor;
    }

    public COUIHintAnimationLayout getHintAnimationLayout() {
        if (this.mCOUIHintAnimationLayout == null) {
            this.mCOUIHintAnimationLayout = new COUIHintAnimationLayout(getContext());
            removeView(this.mSearchEditText);
            this.mCOUIHintAnimationLayout.setSearchEditText(this.mSearchEditText);
            addView(this.mCOUIHintAnimationLayout);
            ColorStateList colorStateList = this.mNormalHintColor;
            if (colorStateList != null) {
                this.mCOUIHintAnimationLayout.setHintTextColor(colorStateList);
            }
        }
        return this.mCOUIHintAnimationLayout;
    }

    public COUIHintAnimationLayout getHintLayoutMayBeNull() {
        return this.mCOUIHintAnimationLayout;
    }

    public ImageView getInnerPrimaryButton() {
        return this.mInnerPrimaryButton;
    }

    public ImageView getInnerSecondaryButton() {
        return this.mInnerSecondaryButton;
    }

    public ImageView getQuickDeleteButton() {
        return this.mQuickDeleteButton;
    }

    public View getSearchEditOrAnimationLayout() {
        COUIHintAnimationLayout cOUIHintAnimationLayout = this.mCOUIHintAnimationLayout;
        return cOUIHintAnimationLayout != null ? cOUIHintAnimationLayout : this.mSearchEditText;
    }

    public EditText getSearchEditText() {
        return this.mSearchEditText;
    }

    public ImageView getSearchIconView() {
        return this.mSearchIconView;
    }

    public final boolean isInsideBackground(float f, float f2) {
        return this.mIsIconExpandClipping ? this.mIconExpandClipBounds.contains((int) f, (int) f2) : this.mDrawingBounds.contains((int) f, (int) f2);
    }

    public final boolean isRtl() {
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        return getLayoutDirection() == 1;
    }

    public final void layoutBackgroundArea() {
        int right;
        int iWidth;
        int i;
        boolean zIsRtl = isRtl();
        Rect rect = this.mBackgroundRect;
        if (zIsRtl) {
            rect.set(0, 0, Math.max(getMeasuredWidth(), getWidth()), getMeasuredHeight());
        } else {
            rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
        if (shouldLayoutOut(this.mSearchIconView)) {
            Rect rect2 = this.mBackgroundRect;
            int iCalculateRelativeTop = calculateRelativeTop(rect2.top, rect2.height(), this.mSearchIconView.getMeasuredHeight());
            boolean zIsRtl2 = isRtl();
            Rect rect3 = this.mBackgroundRect;
            if (zIsRtl2) {
                int i2 = rect3.right - this.mSearchIconStartGap;
                ImageView imageView = this.mSearchIconView;
                imageView.layout(i2 - imageView.getMeasuredWidth(), iCalculateRelativeTop, i2, this.mSearchIconView.getMeasuredHeight() + iCalculateRelativeTop);
            } else {
                int i3 = rect3.left + this.mSearchIconStartGap;
                ImageView imageView2 = this.mSearchIconView;
                imageView2.layout(i3, iCalculateRelativeTop, imageView2.getMeasuredWidth() + i3, this.mSearchIconView.getMeasuredHeight() + iCalculateRelativeTop);
            }
        }
        Rect rect4 = this.mBackgroundRect;
        int iCalculateRelativeTop2 = calculateRelativeTop(rect4.top, rect4.height(), getSearchEditOrAnimationLayout().getMeasuredHeight());
        boolean zIsRtl3 = isRtl();
        ImageView imageView3 = this.mSearchIconView;
        if (zIsRtl3) {
            int left = shouldLayoutOut(imageView3) ? this.mSearchIconView.getLeft() : this.mBackgroundRect.right;
            getSearchEditOrAnimationLayout().layout(left - getSearchEditOrAnimationLayout().getMeasuredWidth(), iCalculateRelativeTop2, left, getSearchEditOrAnimationLayout().getMeasuredHeight() + iCalculateRelativeTop2);
        } else {
            int right2 = shouldLayoutOut(imageView3) ? this.mSearchIconView.getRight() : this.mBackgroundRect.left;
            getSearchEditOrAnimationLayout().layout(right2, iCalculateRelativeTop2, getSearchEditOrAnimationLayout().getMeasuredWidth() + right2, getSearchEditOrAnimationLayout().getMeasuredHeight() + iCalculateRelativeTop2);
        }
        if (isRtl()) {
            right = getSearchEditOrAnimationLayout().getLeft() - this.mEditFrameEndGap;
            if (shouldLayoutOut(this.mQuickDeleteButton)) {
                Rect rect5 = this.mBackgroundRect;
                int iCalculateRelativeTop3 = calculateRelativeTop(rect5.top, rect5.height(), this.mQuickDeleteButton.getMeasuredHeight());
                ImageView imageView4 = this.mQuickDeleteButton;
                imageView4.layout(right - imageView4.getMeasuredWidth(), iCalculateRelativeTop3, right, this.mQuickDeleteButton.getMeasuredHeight() + iCalculateRelativeTop3);
                right -= this.mQuickDeleteButton.getMeasuredWidth();
            }
            if (shouldLayoutOut(this.mInnerPrimaryButton)) {
                Rect rect6 = this.mBackgroundRect;
                int iCalculateRelativeTop4 = calculateRelativeTop(rect6.top, rect6.height(), this.mInnerPrimaryButton.getMeasuredHeight());
                ImageView imageView5 = this.mInnerPrimaryButton;
                imageView5.layout(right - imageView5.getMeasuredWidth(), iCalculateRelativeTop4, right, this.mInnerPrimaryButton.getMeasuredHeight() + iCalculateRelativeTop4);
                right -= this.mInnerPrimaryButton.getMeasuredWidth();
            }
            if (shouldLayoutOut(this.mInnerSecondaryButton)) {
                Rect rect7 = this.mBackgroundRect;
                int iCalculateRelativeTop5 = calculateRelativeTop(rect7.top, rect7.height(), this.mInnerSecondaryButton.getMeasuredHeight());
                ImageView imageView6 = this.mInnerSecondaryButton;
                imageView6.layout(right - imageView6.getMeasuredWidth(), iCalculateRelativeTop5, right, this.mInnerSecondaryButton.getMeasuredHeight() + iCalculateRelativeTop5);
                right -= this.mInnerSecondaryButton.getMeasuredWidth();
            }
            if (right != getSearchEditOrAnimationLayout().getLeft()) {
                right -= this.mNonInstantSearchInnerGap;
            }
        } else {
            right = getSearchEditOrAnimationLayout().getRight() + this.mEditFrameEndGap;
            if (shouldLayoutOut(this.mQuickDeleteButton)) {
                Rect rect8 = this.mBackgroundRect;
                int iCalculateRelativeTop6 = calculateRelativeTop(rect8.top, rect8.height(), this.mQuickDeleteButton.getMeasuredHeight());
                ImageView imageView7 = this.mQuickDeleteButton;
                imageView7.layout(right, iCalculateRelativeTop6, imageView7.getMeasuredWidth() + right, this.mQuickDeleteButton.getMeasuredHeight() + iCalculateRelativeTop6);
                right += this.mQuickDeleteButton.getMeasuredWidth();
            }
            if (shouldLayoutOut(this.mInnerPrimaryButton)) {
                Rect rect9 = this.mBackgroundRect;
                int iCalculateRelativeTop7 = calculateRelativeTop(rect9.top, rect9.height(), this.mInnerPrimaryButton.getMeasuredHeight());
                ImageView imageView8 = this.mInnerPrimaryButton;
                imageView8.layout(right, iCalculateRelativeTop7, imageView8.getMeasuredWidth() + right, this.mInnerPrimaryButton.getMeasuredHeight() + iCalculateRelativeTop7);
                right += this.mInnerPrimaryButton.getMeasuredWidth();
            }
            if (shouldLayoutOut(this.mInnerSecondaryButton)) {
                Rect rect10 = this.mBackgroundRect;
                int iCalculateRelativeTop8 = calculateRelativeTop(rect10.top, rect10.height(), this.mInnerSecondaryButton.getMeasuredHeight());
                ImageView imageView9 = this.mInnerSecondaryButton;
                imageView9.layout(right, iCalculateRelativeTop8, imageView9.getMeasuredWidth() + right, this.mInnerSecondaryButton.getMeasuredHeight() + iCalculateRelativeTop8);
                right = this.mInnerSecondaryButton.getMeasuredWidth() + right;
            }
            if (right != getSearchEditOrAnimationLayout().getRight()) {
                right += this.mNonInstantSearchInnerGap;
            }
        }
        if (this.mSearchViewType == 1) {
            Rect rect11 = this.mBackgroundRect;
            int iCalculateRelativeTop9 = calculateRelativeTop(rect11.top, rect11.height(), this.mDividerRect.height());
            int iHeight = this.mDividerRect.height() + iCalculateRelativeTop9;
            boolean zIsRtl4 = isRtl();
            Rect rect12 = this.mDividerRect;
            if (zIsRtl4) {
                int iWidth2 = right - rect12.width();
                i = right - this.mNonInstantSearchInnerGap;
                iWidth = right;
                right = iWidth2;
            } else {
                iWidth = rect12.width() + right;
                i = this.mNonInstantSearchInnerGap + right;
            }
            int iWidth3 = this.mDividerRect.width() + i;
            this.mDividerRect.set(right, iCalculateRelativeTop9, iWidth, iHeight);
            if (shouldLayoutOut(this.mFunctionalButton)) {
                Rect rect13 = this.mBackgroundRect;
                int iCalculateRelativeTop10 = calculateRelativeTop(rect13.top, rect13.height(), this.mFunctionalButton.getMeasuredHeight());
                boolean zIsRtl5 = isRtl();
                TextView textView = this.mFunctionalButton;
                if (zIsRtl5) {
                    textView.layout(iWidth3 - textView.getMeasuredWidth(), iCalculateRelativeTop10, iWidth3, this.mFunctionalButton.getMeasuredHeight() + iCalculateRelativeTop10);
                } else {
                    textView.layout(iWidth3, iCalculateRelativeTop10, textView.getMeasuredWidth() + iWidth3, this.mFunctionalButton.getMeasuredHeight() + iCalculateRelativeTop10);
                }
            }
        }
    }

    public final void layoutEditFrame(int i) {
        Rect rect = this.mBackgroundRect;
        int iCalculateRelativeTop = calculateRelativeTop(rect.top, rect.height(), getSearchEditOrAnimationLayout().getMeasuredHeight());
        boolean zIsRtl = isRtl();
        ImageView imageView = this.mSearchIconView;
        if (zIsRtl) {
            int left = shouldLayoutOut(imageView) ? this.mSearchIconView.getLeft() : this.mBackgroundRect.right;
            getSearchEditOrAnimationLayout().layout(left - i, iCalculateRelativeTop, left, getSearchEditOrAnimationLayout().getMeasuredHeight() + iCalculateRelativeTop);
        } else {
            int right = shouldLayoutOut(imageView) ? this.mSearchIconView.getRight() : this.mBackgroundRect.left;
            getSearchEditOrAnimationLayout().layout(right, iCalculateRelativeTop, i + right, getSearchEditOrAnimationLayout().getMeasuredHeight() + iCalculateRelativeTop);
        }
    }

    public final int measureInnerButton(int i) {
        int measuredWidth;
        int i2;
        if (shouldLayoutOut(this.mInnerPrimaryButton)) {
            ImageView imageView = this.mInnerPrimaryButton;
            imageView.measure(View.MeasureSpec.makeMeasureSpec(this.mInnerIconSize, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mInnerIconSize, 1073741824));
            measuredWidth = i - imageView.getMeasuredWidth();
        } else {
            measuredWidth = i;
        }
        if (shouldLayoutOut(this.mInnerSecondaryButton)) {
            ImageView imageView2 = this.mInnerSecondaryButton;
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(this.mInnerIconSize, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mInnerIconSize, 1073741824));
            measuredWidth -= imageView2.getMeasuredWidth();
        }
        if (shouldLayoutOut(this.mQuickDeleteButton)) {
            ImageView imageView3 = this.mQuickDeleteButton;
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(this.mInnerIconSize, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mInnerIconSize, 1073741824));
            measuredWidth -= imageView3.getMeasuredWidth();
        }
        if (measuredWidth != i) {
            i2 = this.mNonInstantSearchInnerGap;
        } else {
            if (this.mSearchViewType != 1 || !shouldLayoutOut(this.mFunctionalButton)) {
                return measuredWidth;
            }
            i2 = this.mNonInstantSearchInnerGap;
        }
        return measuredWidth - i2;
    }

    public final void measureInsideBackground(int i) {
        if (shouldLayoutOut(this.mSearchIconView)) {
            ImageView imageView = this.mSearchIconView;
            imageView.measure(View.MeasureSpec.makeMeasureSpec(this.mInnerIconSize, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mInnerIconSize, 1073741824));
            int measuredWidth = i - imageView.getMeasuredWidth();
            i = measuredWidth != i ? measuredWidth - this.mSearchIconStartGap : measuredWidth;
        }
        int i2 = this.mSearchViewType;
        if (i2 == 0) {
            i = measureInnerButton(i);
        } else if (i2 == 1) {
            if (shouldLayoutOut(this.mFunctionalButton)) {
                i -= this.mFunctionalButton.getMeasuredWidth() + this.mNonInstantSearchInnerGap;
                if (this.mSearchViewType == 1) {
                    Rect rect = this.mDividerRect;
                    int i3 = this.mDividerWidth;
                    int i4 = this.mDividerHeight;
                    if (rect != null) {
                        rect.set(0, 0, i3, i4);
                    }
                    i = (i - this.mNonInstantSearchInnerGap) - this.mDividerWidth;
                }
            }
            i = measureInnerButton(i);
        }
        int i5 = i - this.mEditFrameEndGap;
        int i6 = this.mCurrentAnimClipWidth;
        if (i6 > 0) {
            i5 = i6;
        }
        View searchEditOrAnimationLayout = getSearchEditOrAnimationLayout();
        searchEditOrAnimationLayout.measure(View.MeasureSpec.makeMeasureSpec(i5, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mNormalBackgroundHeight, Integer.MIN_VALUE));
        searchEditOrAnimationLayout.getMeasuredWidth();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mSpotLight.setCallback(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mSpotLight.setCallback(null);
        this.mSpotLight.cancel();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable;
        super.onDraw(canvas);
        if (!this.mDividerRect.isEmpty()) {
            this.mDividerPaint.setColor(((Integer) DEFAULT_EVALUATOR.evaluate(this.mDividerAlpha, 0, Integer.valueOf(this.mButtonDividerColor))).intValue());
            canvas.drawRect(this.mDividerRect, this.mDividerPaint);
        }
        if (this.mSpotLight.mEnabled) {
            canvas.save();
            canvas.clipPath(this.mSmoothRoundPath);
            this.mSpotLight.draw(canvas);
            canvas.restore();
        }
        if (this.mIsDrawableMaterialEffect && (cOUIShadowEdgeDrawable = this.mNoBlurShadowEdge) != null && cOUIShadowEdgeDrawable.mDrawableEnabled) {
            float fWidth = this.mBackgroundBounds.width();
            float fHeight = this.mBackgroundBounds.height();
            if (fWidth <= 0.0f || fHeight <= 0.0f || this.mSmoothRoundPath.isEmpty()) {
                return;
            }
            this.mNoBlurShadowEdge.setBounds(Math.round(this.mBackgroundBounds.left), Math.round(this.mBackgroundBounds.top), Math.round(this.mBackgroundBounds.left + fWidth), Math.round(this.mBackgroundBounds.top + fHeight));
            this.mNoBlurShadowEdge.setCornerRadius(fHeight / 2.0f);
            this.mNoBlurShadowEdge.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = this.mMaskEffectDrawable;
        if (z) {
            cOUIMaskEffectDrawable.setFocusEntered();
        } else {
            cOUIMaskEffectDrawable.setFocusExited();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if ((this.mSearchViewType == 1 && isInsideBackground(x, y) && isInsideView(x, y, this.mFunctionalButton)) || isInsideView(x, y, this.mInnerPrimaryButton) || isInsideView(x, y, this.mInnerSecondaryButton)) {
            return false;
        }
        if (this.mState == 0 && isInsideBackground(x, y)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        layoutBackgroundArea();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        measureInsideBackground(View.MeasureSpec.getSize(i));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mTouchMotionAnimator.onSizeChange(i, i2);
        this.mSpotLight.setBounds(0, 0, i, i2);
        setCornerRadius(getMeasuredHeight() / 2.0f);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public final void refreshMaterialSurfaceEffects() {
        if (!this.mIsDrawableMaterialEffect) {
            if (this.mBlurEffective) {
                COUIMaterialEffect.setViewBlurEffect(this, ToolbarMaterialEffectResolver.getBlurEffectType(this.mMaterialType));
            } else {
                COUIMaterialEffect.setViewBlurEffect(this, COUIMaterialBlurEffect.BlurEffectType.TYPE_NO_EFFECT);
            }
            if (this.mStrokeEnabled) {
                COUIMaterialEffect.setViewStrokeEffect(this, ToolbarMaterialEffectResolver.getCapsuleStrokeEffectType(this.mMaterialType));
            } else {
                COUIMaterialEffect.setViewStrokeEffect(this, COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT);
            }
            setBackgroundColorTransparent(this.mBlurEffective);
            setClipToOutline(!this.mBlurEffective);
            setCornerRadius(getMeasuredHeight() / 2.0f);
            return;
        }
        COUIMaterialEffect.setViewBlurEffect(this, COUIMaterialBlurEffect.BlurEffectType.TYPE_NO_EFFECT);
        COUIMaterialEffect.setViewStrokeEffect(this, COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT);
        this.mBackgroundColor.setColor(this.mNoBlurSolidColor);
        setBackgroundColorTransparent(false);
        setClipToOutline(true);
        setCornerRadius(getMeasuredHeight() / 2.0f);
        COUIMaterialStateManager.INSTANCE.getClass();
        if (COUIMaterialStateManager.materialVersionCheck() && this.mStrokeEnabled) {
            if (this.mNoBlurShadowEdge == null) {
                COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = new COUIShadowEdgeDrawable();
                this.mNoBlurShadowEdge = cOUIShadowEdgeDrawable;
                cOUIShadowEdgeDrawable.setCallback(this);
                this.mNoBlurShadowEdge.setEdgeEnable(true).setShadowEnable(true).setEdgeStyle(IShadowEdgeEffect.EdgeStyle.EDGE_STYLE_0).setShadowStyle(IShadowEdgeEffect.ShadowStyle.SHADOW_STYLE_0).setCornerType(2).setWeight(1.0f).setIsDarkMode(this.mStrokeEffectForceDark || COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(getContext()));
                this.mNoBlurShadowEdge.setPaintBlendMode(BlendMode.SRC_OVER);
            }
            if (this.mNoBlurShadowEdge != null) {
                Context context = getContext();
                COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeParamsByType = COUIMaterialEffect.getStrokeParamsByType(getContext(), ToolbarMaterialEffectResolver.getCapsuleStrokeEffectTypeInWindow(this.mMaterialType));
                this.mNoBlurShadowEdge.setLineAlpha(strokeParamsByType.getEdgeAlpha());
                this.mNoBlurShadowEdge.setLineWidth(strokeParamsByType.getEdgeWidth(context));
                this.mNoBlurShadowEdge.setLineAngle(strokeParamsByType.getEdgeAngle());
                this.mNoBlurShadowEdge.setFadeAlpha(strokeParamsByType.getShadowFadeIn(), strokeParamsByType.getShadowFadeOut());
                this.mNoBlurShadowEdge.setFadeWidthScale(strokeParamsByType.getShadowFadeScale());
                this.mNoBlurShadowEdge.setDrawableEnabled(true);
            }
        } else {
            COUIShadowEdgeDrawable cOUIShadowEdgeDrawable2 = this.mNoBlurShadowEdge;
            if (cOUIShadowEdgeDrawable2 != null) {
                cOUIShadowEdgeDrawable2.setCallback(null);
                this.mNoBlurShadowEdge = null;
            }
        }
        invalidate();
    }

    public final void setBackgroundColorTransparent(boolean z) {
        if (this.mMaskEffectDrawable == null) {
            COUIMaskEffectDrawable cOUIMaskEffectDrawable = new COUIMaskEffectDrawable(getContext(), 1);
            this.mMaskEffectDrawable = cOUIMaskEffectDrawable;
            cOUIMaskEffectDrawable.setMaskPath(this.mSmoothRoundPath);
        }
        COUIMaskEffectDrawable cOUIMaskEffectDrawable2 = this.mMaskEffectDrawable;
        Drawable[] drawableArr = {cOUIMaskEffectDrawable2};
        if (!z) {
            drawableArr = new Drawable[]{this.mBackgroundColor, cOUIMaskEffectDrawable2};
        }
        setBackground(new COUIStateEffectDrawable(drawableArr));
    }

    public final void setBlurEffectEnable(boolean z) {
        this.mBlurEffective = z;
        refreshMaterialSurfaceEffects();
    }

    public void setButtonDividerColor(int i) {
        this.mButtonDividerColor = i;
        invalidate();
    }

    public void setCurrentBackgroundColor(int i) {
        this.mCurrentBackgroundColor = i;
        this.mBackgroundColor.setColor(i);
        this.mBackgroundPaint.setColor(i);
        this.mNormalBackgroundColorAlpha = this.mBackgroundPaint.getAlpha();
        invalidate();
    }

    public void setDividerAlpha(float f) {
        this.mDividerAlpha = f;
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (getSearchIconView() != null) {
            getSearchIconView().setEnabled(z);
        }
        if (getQuickDeleteButton() != null) {
            getQuickDeleteButton().setEnabled(z);
        }
        if (getInnerPrimaryButton() != null) {
            getInnerPrimaryButton().setEnabled(z);
        }
        if (getInnerSecondaryButton() != null) {
            getInnerSecondaryButton().setEnabled(z);
        }
        AppCompatEditText appCompatEditText = this.mSearchEditText;
        if (appCompatEditText != null) {
            appCompatEditText.setEnabled(z);
        }
        COUIHintAnimationLayout cOUIHintAnimationLayout = this.mCOUIHintAnimationLayout;
        if (cOUIHintAnimationLayout != null) {
            cOUIHintAnimationLayout.setEnabled(z);
        }
        setSpotLightEnabled(this.mSpotlightEnabled);
    }

    public void setIconExpandClip(boolean z) {
        this.mIsIconExpandClipping = z;
    }

    public void setInnerPrimaryButton(ImageView imageView) {
        this.mInnerPrimaryButton = imageView;
    }

    public void setInnerSecondaryButton(ImageView imageView) {
        this.mInnerSecondaryButton = imageView;
    }

    public final void setMaterialEffectType(int i) {
        if (this.mMaterialType == i) {
            return;
        }
        this.mMaterialType = i;
        setCurrentBackgroundColor(ToolbarMaterialEffectResolver.getToolbarBackgroundColor(getContext(), this.mMaterialType));
        refreshMaterialSurfaceEffects();
    }

    public void setNoMaterialInContent(boolean z) {
        this.mNoMaterialInContent = z;
        invalidate();
    }

    public void setSearchAnimateType(int i) {
        this.mSearchViewType = i;
    }

    public void setSpotLightEnabled(boolean z) {
        this.mSpotlightEnabled = z;
        this.mSpotLight.setEnabled(z && isEnabled());
    }

    public void setState(int i) {
        this.mState = i;
    }

    public final void setStrokeEffectEnable(boolean z) {
        this.mStrokeEnabled = z;
        refreshMaterialSurfaceEffects();
    }

    public void setToolbarFadeAnimating(boolean z) {
        this.mIsToolbarFadeAnimating = z;
    }

    public void setTouchAnimationEnable(boolean z) {
        this.mTouchMotionAnimator.setDeformationEnable(z).setRubberEnable(z).setPressScaleEnable(z);
    }

    public void setTouchAnimationReset(boolean z) {
        this.mTouchMotionAnimator.reset(z);
    }

    public final void showButton(View view, boolean z) {
        if (view == null) {
            return;
        }
        int i = z ? 0 : 8;
        if (view.getVisibility() == i) {
            return;
        }
        view.setVisibility(i);
        if ((this.mIsIconExpandClipping || this.mIsToolbarFadeAnimating) && view == this.mQuickDeleteButton) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            if (!isLaidOut() || getMeasuredWidth() <= 0) {
                return;
            }
            measureInsideBackground(getMeasuredWidth());
            layoutBackgroundArea();
        }
    }

    public SearchBarBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SearchBarBackgroundView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SearchBarBackgroundView(Context context) {
        this(context, null);
    }
}
