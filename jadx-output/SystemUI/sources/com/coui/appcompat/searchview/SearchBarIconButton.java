package com.coui.appcompat.searchview;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageView;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialBlurEffect;
import com.coui.appcompat.COUIMaterialEffect;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.COUIMaterialStrokeEffect;
import com.coui.appcompat.animation.touchanimation.COUIViewTouchAnimator;
import com.coui.appcompat.animation.touchanimation.TouchMotionParamConfig;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.toolbar.ToolbarMaterialEffectResolver;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.view.material.OplusMaterialCornerParams;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SearchBarIconButton extends AppCompatImageView {
    public final ColorDrawable mBackgroundColor;
    public final Paint mBackgroundPaint;
    public boolean mBlurEffective;
    public final RectF mBounds;
    public OplusMaterialCornerParams mCornerParams;
    public int mDefaultBackgroundColor;
    public boolean mIsDrawableMaterialEffect;
    public COUIMaskEffectDrawable mMaskEffectDrawable;
    public COUIMaskRippleDrawable mMaskRippleDrawable;
    public int mMaterialType;
    public COUIShadowEdgeDrawable mNoBlurShadowEdge;
    public int mNoBlurSolidColor;
    public boolean mNoMaterialInContent;
    public final int mNormalBackgroundColorAlpha;
    public final Path mPath;
    public final COUISpotLightEffectDrawable mSpotLight;
    public boolean mSpotlightEnabled;
    public boolean mStrokeEffectForceDark;
    public boolean mStrokeEnabled;
    public final COUIViewTouchAnimator mTouchAnimator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.searchview.SearchBarIconButton$1, reason: invalid class name */
    public final class AnonymousClass1 extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            outline.setOval(0, 0, view.getWidth(), view.getHeight());
        }
    }

    public SearchBarIconButton(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.mBackgroundPaint = paint;
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = new COUISpotLightEffectDrawable();
        this.mSpotLight = cOUISpotLightEffectDrawable;
        ColorDrawable colorDrawable = new ColorDrawable(COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorBar));
        this.mBackgroundColor = colorDrawable;
        this.mPath = new Path();
        this.mBounds = new RectF();
        this.mNoMaterialInContent = false;
        this.mCornerParams = null;
        this.mIsDrawableMaterialEffect = false;
        this.mNoBlurSolidColor = 0;
        this.mBlurEffective = false;
        this.mStrokeEnabled = false;
        this.mSpotlightEnabled = false;
        this.mMaterialType = 0;
        cOUISpotLightEffectDrawable.setSpotLightType(context, COUISpotLightEffect.SpotLightType.TYPE_OPAQUE_MEDIUM_2);
        this.mBlurEffective = MaterialUtils.isBlurEnable(getContext());
        this.mStrokeEnabled = MaterialUtils.isStrokeEnable(getContext());
        setOutlineProvider(new AnonymousClass1());
        setClipToOutline(!MaterialUtils.isBlurEnable(getContext()));
        UIUtil.setViewShadowClippingEnabled(this, true);
        COUIViewTouchAnimator cOUIViewTouchAnimator = new COUIViewTouchAnimator(getContext(), this);
        this.mTouchAnimator = cOUIViewTouchAnimator;
        cOUIViewTouchAnimator.setDeformationEnable(true).setRubberEnable(true).setPressScaleEnable(true);
        cOUIViewTouchAnimator.onSizeChange(getWidth(), getHeight());
        cOUIViewTouchAnimator.config(new TouchMotionParamConfig());
        int toolbarBackgroundColor = ToolbarMaterialEffectResolver.getToolbarBackgroundColor(context, this.mMaterialType);
        this.mDefaultBackgroundColor = toolbarBackgroundColor;
        colorDrawable.setColor(toolbarBackgroundColor);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(toolbarBackgroundColor);
        this.mNormalBackgroundColorAlpha = paint.getAlpha();
    }

    private void setCornerRadius(float f) {
        if (MaterialUtils.isBlurEnable(getContext()) || MaterialUtils.isMaterialForceEnable(this.mBlurEffective)) {
            if (this.mCornerParams == null) {
                this.mCornerParams = new OplusMaterialCornerParams(60.0f, 2.0f);
            }
            this.mCornerParams.setRadius(f);
            if (this.mIsDrawableMaterialEffect) {
                return;
            }
            COUIMaterialEffect.setCornerParams(this, this.mCornerParams);
        }
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.mSpotLight.onTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mSpotLight.setCallback(this);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mSpotLight.setCallback(null);
        this.mSpotLight.cancel();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable;
        if (this.mSpotLight.mEnabled) {
            canvas.save();
            canvas.clipPath(this.mPath);
            this.mSpotLight.draw(canvas);
            canvas.restore();
        }
        if (this.mNoMaterialInContent) {
            canvas.drawPath(this.mPath, this.mBackgroundPaint);
        }
        super.onDraw(canvas);
        if (this.mIsDrawableMaterialEffect && (cOUIShadowEdgeDrawable = this.mNoBlurShadowEdge) != null && cOUIShadowEdgeDrawable.mDrawableEnabled) {
            int iRound = Math.round(this.mBounds.width());
            int iRound2 = Math.round(this.mBounds.height());
            if (iRound <= 0 || iRound2 <= 0) {
                return;
            }
            this.mNoBlurShadowEdge.setBounds(Math.round(this.mBounds.left), Math.round(this.mBounds.top), Math.round(this.mBounds.right), Math.round(this.mBounds.bottom));
            this.mNoBlurShadowEdge.setCornerRadius(Math.min(iRound, iRound2) / 2.0f);
            this.mNoBlurShadowEdge.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        COUIViewTouchAnimator cOUIViewTouchAnimator = this.mTouchAnimator;
        if (cOUIViewTouchAnimator != null) {
            cOUIViewTouchAnimator.onSizeChange(i, i2);
        }
        this.mSpotLight.setBounds(0, 0, i, i2);
        setCornerRadius(getMeasuredWidth() / 2.0f);
        this.mBounds.set(0.0f, 0.0f, getWidth(), getHeight());
        this.mPath.reset();
        this.mPath.addOval(this.mBounds, Path.Direction.CW);
    }

    public final void refreshMaterialSurfaceEffects() {
        if (!this.mIsDrawableMaterialEffect) {
            this.mBackgroundColor.setColor(this.mDefaultBackgroundColor);
            if (this.mBlurEffective) {
                COUIMaterialEffect.setViewBlurEffect(this, ToolbarMaterialEffectResolver.getBlurEffectType(this.mMaterialType));
            } else {
                COUIMaterialEffect.setViewBlurEffect(this, COUIMaterialBlurEffect.BlurEffectType.TYPE_NO_EFFECT);
            }
            if (this.mStrokeEnabled) {
                COUIMaterialEffect.setViewStrokeEffect(this, ToolbarMaterialEffectResolver.getCircleStrokeEffectType(this.mMaterialType));
            } else {
                COUIMaterialEffect.setViewStrokeEffect(this, COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT);
            }
            setSpotLightEnabled(this.mSpotlightEnabled);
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
                this.mNoBlurShadowEdge.setEdgeEnable(true).setShadowEnable(true).setEdgeStyle(IShadowEdgeEffect.EdgeStyle.EDGE_STYLE_1).setShadowStyle(IShadowEdgeEffect.ShadowStyle.SHADOW_STYLE_1).setCornerType(2).setWeight(2.0f).setIsDarkMode(this.mStrokeEffectForceDark || COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(getContext()));
                this.mNoBlurShadowEdge.setPaintBlendMode(BlendMode.SRC_OVER);
            }
            if (this.mNoBlurShadowEdge != null) {
                Context context = getContext();
                COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeParamsByType = COUIMaterialEffect.getStrokeParamsByType(getContext(), ToolbarMaterialEffectResolver.getCircleStrokeEffectTypeInWindow(this.mMaterialType));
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
            cOUIMaskEffectDrawable.setMaskPath(this.mPath);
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
        refreshMaterialSurfaceEffects();
    }

    public final void setCrossWindowBlurEffect(int i, boolean z, boolean z2) {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable;
        if (this.mIsDrawableMaterialEffect == z && this.mStrokeEffectForceDark == z2 && this.mNoBlurSolidColor == i) {
            return;
        }
        this.mIsDrawableMaterialEffect = z;
        if (!z && (cOUIShadowEdgeDrawable = this.mNoBlurShadowEdge) != null) {
            cOUIShadowEdgeDrawable.setCallback(null);
            this.mNoBlurShadowEdge = null;
        }
        this.mStrokeEffectForceDark = z2;
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable2 = this.mNoBlurShadowEdge;
        if (cOUIShadowEdgeDrawable2 != null) {
            cOUIShadowEdgeDrawable2.setIsDarkMode(z2 || COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(getContext()));
        }
        this.mNoBlurSolidColor = i;
        if (this.mIsDrawableMaterialEffect) {
            this.mBackgroundColor.setColor(i);
            refreshMaterialSurfaceEffects();
        }
    }

    @Override // android.view.View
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
        refreshMaterialSurfaceEffects();
    }

    public void setNoMaterialInContent(boolean z) {
        this.mNoMaterialInContent = z;
        invalidate();
    }

    public void setSpotLightEnabled(boolean z) {
        this.mSpotlightEnabled = z;
        this.mSpotLight.setEnabled(z && isEnabled());
    }

    public final void setStrokeEffectEnable(boolean z) {
        this.mStrokeEnabled = z;
        refreshMaterialSurfaceEffects();
    }

    public void setTouchAnimationEnable(boolean z) {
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

    public SearchBarIconButton(Context context, boolean z, boolean z2) {
        this(context);
        this.mIsDrawableMaterialEffect = z;
        this.mStrokeEffectForceDark = z2;
        refreshMaterialSurfaceEffects();
    }
}
