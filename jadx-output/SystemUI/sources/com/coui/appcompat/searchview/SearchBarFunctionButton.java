package com.coui.appcompat.searchview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatTextView;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialBlurEffect;
import com.coui.appcompat.COUIMaterialEffect;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.COUIMaterialStrokeEffect;
import com.coui.appcompat.animation.touchanimation.COUIViewTouchAnimator;
import com.coui.appcompat.animation.touchanimation.TouchMotionParamConfig;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.searchview.COUISearchBar;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.toolbar.ToolbarMaterialEffectResolver;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.view.material.OplusMaterialCornerParams;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SearchBarFunctionButton extends AppCompatTextView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ColorDrawable mBackgroundColor;
    public final COUISearchBar.SmoothRoundCornerHelper mBackgroundSmoothRoundCornerHelper;
    public boolean mBlurEffective;
    public OplusMaterialCornerParams mCornerParams;
    public int mDefaultBackgroundColor;
    public final int mInstantPaddingH;
    public final int mInstantSearchButtonHeight;
    public boolean mIsDrawableMaterialEffect;
    public COUIMaskEffectDrawable mMaskEffectDrawable;
    public COUIMaskRippleDrawable mMaskRippleDrawable;
    public int mMaterialType;
    public COUIShadowEdgeDrawable mNoBlurShadowEdge;
    public int mNoBlurSolidColor;
    public final int mNonInstantPaddingH;
    public final int mNonInstantPaddingV;
    public int mSearchViewType;
    public final Path mSmoothRoundPath;
    public final RectF mSmoothRoundRectF;
    public final COUISpotLightEffectDrawable mSpotLight;
    public boolean mSpotlightEnabled;
    public boolean mStrokeEffectForceDark;
    public boolean mStrokeEnabled;
    public final COUIViewTouchAnimator mTouchAnimator;

    public SearchBarFunctionButton(Context context) throws Resources.NotFoundException {
        super(context);
        Path path = new Path();
        this.mSmoothRoundPath = path;
        this.mSmoothRoundRectF = new RectF();
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = new COUISpotLightEffectDrawable();
        this.mSpotLight = cOUISpotLightEffectDrawable;
        this.mBackgroundColor = new ColorDrawable(COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorBar));
        this.mCornerParams = null;
        this.mSearchViewType = 0;
        this.mIsDrawableMaterialEffect = false;
        this.mNoBlurSolidColor = 0;
        this.mBlurEffective = false;
        this.mStrokeEnabled = false;
        this.mSpotlightEnabled = false;
        this.mMaterialType = 0;
        this.mDefaultBackgroundColor = ToolbarMaterialEffectResolver.getToolbarBackgroundColor(getContext(), this.mMaterialType);
        cOUISpotLightEffectDrawable.setSpotLightType(context, COUISpotLightEffect.SpotLightType.TYPE_OPAQUE_MEDIUM_2);
        this.mBackgroundSmoothRoundCornerHelper = new COUISearchBar.SmoothRoundCornerHelper(path);
        this.mBlurEffective = MaterialUtils.isBlurEnable(getContext());
        this.mStrokeEnabled = MaterialUtils.isStrokeEnable(getContext());
        setGravity(17);
        this.mInstantSearchButtonHeight = context.getResources().getDimensionPixelOffset(R.dimen.coui_search_bar_normal_background_height);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.coui_search_bar_functional_button_text_padding_horizontal);
        this.mInstantPaddingH = dimensionPixelOffset;
        this.mNonInstantPaddingV = getResources().getDimensionPixelOffset(R.dimen.text_ripple_bg_padding_vertical);
        this.mNonInstantPaddingH = getResources().getDimensionPixelOffset(R.dimen.text_ripple_bg_padding_horizontal);
        setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.searchview.SearchBarFunctionButton.1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                SearchBarFunctionButton searchBarFunctionButton = SearchBarFunctionButton.this;
                int i = SearchBarFunctionButton.$r8$clinit;
                boolean z = searchBarFunctionButton.mBackgroundSmoothRoundCornerHelper.getSmoothStyleType() == 1;
                SearchBarFunctionButton searchBarFunctionButton2 = SearchBarFunctionButton.this;
                if (z) {
                    outline.setPath(searchBarFunctionButton2.mSmoothRoundPath);
                } else {
                    RectF rectF = searchBarFunctionButton2.mSmoothRoundRectF;
                    outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, rectF.height() / 2.0f);
                }
            }
        });
        setClipToOutline(!MaterialUtils.isBlurEnable(getContext()));
        UIUtil.setViewShadowClippingEnabled(this, true);
        COUIViewTouchAnimator cOUIViewTouchAnimator = new COUIViewTouchAnimator(getContext(), this);
        this.mTouchAnimator = cOUIViewTouchAnimator;
        setTouchAnimationEnable(true);
        cOUIViewTouchAnimator.onSizeChange(getWidth(), getHeight());
        cOUIViewTouchAnimator.config(new TouchMotionParamConfig());
    }

    private void setCornerRadius(float f) {
        if (MaterialUtils.isBlurEnable(getContext()) || MaterialUtils.isMaterialForceEnable(this.mBlurEffective)) {
            if (this.mCornerParams == null) {
                this.mCornerParams = new OplusMaterialCornerParams(60.0f, 1.0f);
            }
            this.mCornerParams.setRadius(f);
            if (isNoBlurMaterialActive()) {
                return;
            }
            COUIMaterialEffect.setCornerParams(this, this.mCornerParams);
        }
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.mTouchAnimator != null) {
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            this.mTouchAnimator.handleTouchEvent(motionEvent);
        }
        this.mSpotLight.onTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public final boolean isNoBlurMaterialActive() {
        return this.mSearchViewType == 0 && this.mIsDrawableMaterialEffect;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mSpotLight.setCallback(this);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mSpotLight.setCallback(null);
        this.mSpotLight.cancel();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable;
        super.onDraw(canvas);
        this.mSmoothRoundPath.reset();
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            float f = height;
            this.mSmoothRoundRectF.set(0.0f, 0.0f, width, f);
            float f2 = f / 2.0f;
            if (this.mBackgroundSmoothRoundCornerHelper.getSmoothStyleType() == 1) {
                this.mBackgroundSmoothRoundCornerHelper.getPathAdapter().addSmoothRoundRect(this.mSmoothRoundRectF, f2, f2, 1.0f, Path.Direction.CCW);
            } else {
                this.mSmoothRoundPath.addRoundRect(this.mSmoothRoundRectF, f2, f2, Path.Direction.CW);
            }
            invalidateOutline();
        }
        if (this.mSpotLight.mEnabled) {
            canvas.save();
            canvas.clipPath(this.mSmoothRoundPath);
            this.mSpotLight.draw(canvas);
            canvas.restore();
        }
        if (isNoBlurMaterialActive() && (cOUIShadowEdgeDrawable = this.mNoBlurShadowEdge) != null && cOUIShadowEdgeDrawable.mDrawableEnabled) {
            int iRound = Math.round(this.mSmoothRoundRectF.width());
            int iRound2 = Math.round(this.mSmoothRoundRectF.height());
            if (iRound <= 0 || iRound2 <= 0 || this.mSmoothRoundPath.isEmpty()) {
                return;
            }
            this.mNoBlurShadowEdge.setBounds(Math.round(this.mSmoothRoundRectF.left), Math.round(this.mSmoothRoundRectF.top), Math.round(this.mSmoothRoundRectF.right), Math.round(this.mSmoothRoundRectF.bottom));
            this.mNoBlurShadowEdge.setCornerRadius(iRound2 / 2.0f);
            this.mNoBlurShadowEdge.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.mSearchViewType == 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(this.mInstantSearchButtonHeight, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        COUIViewTouchAnimator cOUIViewTouchAnimator = this.mTouchAnimator;
        if (cOUIViewTouchAnimator != null) {
            cOUIViewTouchAnimator.onSizeChange(i, i2);
        }
        this.mSpotLight.setBounds(0, 0, i, i2);
        if (this.mSearchViewType == 0) {
            setCornerRadius(getMeasuredHeight() / 2.0f);
        }
    }

    public final void refreshInstantSearchMaterialSurface() {
        if (this.mSearchViewType != 0) {
            return;
        }
        if (!isNoBlurMaterialActive()) {
            this.mBackgroundColor.setColor(this.mDefaultBackgroundColor);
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
        COUIStateEffectDrawable cOUIStateEffectDrawable = new COUIStateEffectDrawable(drawableArr);
        COUIMaterialStateManager.INSTANCE.getClass();
        if (COUIMaterialStateManager.materialVersionCheck()) {
            setBackground(cOUIStateEffectDrawable);
            return;
        }
        if (this.mMaskRippleDrawable == null) {
            COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(getContext());
            this.mMaskRippleDrawable = cOUIMaskRippleDrawable;
            cOUIMaskRippleDrawable.setCustomRippleMask();
        }
        setBackground(this.mMaskRippleDrawable);
    }

    public final void setBlurEffectEnable(boolean z) {
        this.mBlurEffective = z;
        if (this.mSearchViewType == 0) {
            refreshInstantSearchMaterialSurface();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setSpotLightEnabled(this.mSpotlightEnabled);
    }

    public final void setMaterialEffectType(int i) {
        if (this.mMaterialType == i) {
            return;
        }
        this.mMaterialType = i;
        this.mDefaultBackgroundColor = ToolbarMaterialEffectResolver.getToolbarBackgroundColor(getContext(), this.mMaterialType);
        if (this.mSearchViewType == 0) {
            refreshInstantSearchMaterialSurface();
        }
    }

    public final void setSearchAnimateType(int i) {
        this.mSearchViewType = i;
        if (i == 0) {
            int i2 = this.mInstantPaddingH;
            setPadding(i2, 0, i2, 0);
            refreshInstantSearchMaterialSurface();
            setSpotLightEnabled(this.mSpotlightEnabled);
            return;
        }
        int i3 = this.mNonInstantPaddingH;
        int i4 = this.mNonInstantPaddingV;
        setPadding(i3, i4, i3, i4);
        COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(getContext());
        cOUIMaskRippleDrawable.setCustomRippleMask();
        setBackground(cOUIMaskRippleDrawable);
        COUIMaterialEffect.clearBlurEffect(this);
        COUIMaterialEffect.setViewBlurEffect(this, COUIMaterialBlurEffect.BlurEffectType.TYPE_NO_EFFECT);
        COUIMaterialEffect.setViewStrokeEffect(this, COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT);
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.mNoBlurShadowEdge;
        if (cOUIShadowEdgeDrawable != null) {
            cOUIShadowEdgeDrawable.setCallback(null);
            this.mNoBlurShadowEdge = null;
        }
        setTouchAnimationEnable(false);
        ShadowUtils.clearShadow(this);
        setSpotLightEnabled(this.mSpotlightEnabled);
    }

    public final void setSpotLightEnabled(boolean z) {
        this.mSpotlightEnabled = z;
        this.mSpotLight.setEnabled(z && isEnabled() && this.mSearchViewType == 0);
    }

    public final void setStrokeEffectEnable(boolean z) {
        this.mStrokeEnabled = z;
        if (this.mSearchViewType == 0) {
            refreshInstantSearchMaterialSurface();
        }
    }

    public final void setTouchAnimationEnable(boolean z) {
        COUIViewTouchAnimator cOUIViewTouchAnimator = this.mTouchAnimator;
        if (cOUIViewTouchAnimator != null) {
            cOUIViewTouchAnimator.setDeformationEnable(z).setRubberEnable(z).setPressScaleEnable(z);
        }
    }

    public void setTouchAnimationReset(boolean z) {
        COUIViewTouchAnimator cOUIViewTouchAnimator = this.mTouchAnimator;
        if (cOUIViewTouchAnimator != null) {
            cOUIViewTouchAnimator.reset(z);
        }
    }
}
