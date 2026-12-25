package com.coui.appcompat.poplist;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.OnMaterialStateChangeListener;
import com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;
import com.coui.appcompat.uiutil.COUIBackgroundBlurBuilder;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.graphics.OplusPath;
import com.oplus.graphics.OplusPathAdapter;
import com.support.poplist.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class RoundFrameLayout extends FrameLayout implements OnMaterialStateChangeListener {
    public boolean mAllowDispatchEvent;
    public final COUIBackgroundBlurBuilder mBackgroundBlurBuilder;
    public final float mBaseRoundCornerRadius;
    public int mClipMode;
    public Boolean mIsThemeBitmapBackground;
    public BasePopupMenuAnimationController$$ExternalSyntheticLambda0 mOnDispatchTouchEventListener;
    public OplusPathAdapter mOplusPathAdapter;
    public float mOutlineAlpha;
    public final Rect mOutlineRect;
    public final Rect mOverrideRect;
    public final Path mPath;
    public float mRadius;
    public final RectF mRectF;
    public float mRoundCornerRadius;
    public final float mRoundCornerWeight;
    public COUIShadowEdgeDrawable mShadowEdgeDrawable;
    public boolean mShadowEdgeEnabled;
    public COUISpotLightEffectDrawable mSpotLight;
    public boolean mSpotLightEnabled;
    public boolean mSpotLightTouchEnabled;

    public RoundFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mOutlineRect = new Rect();
        this.mOverrideRect = new Rect();
        this.mOutlineAlpha = 1.0f;
        this.mAllowDispatchEvent = true;
        this.mSpotLightEnabled = false;
        this.mShadowEdgeEnabled = false;
        this.mSpotLightTouchEnabled = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RoundFrameLayout);
        this.mRoundCornerRadius = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        this.mRadius = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.mClipMode = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.mRoundCornerWeight = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        this.mPath = new Path();
        Paint paint = new Paint(1);
        this.mRectF = new RectF();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.mRoundCornerRadius = getSmoothRadiusAndWeight()[0];
        this.mRoundCornerWeight = getSmoothRadiusAndWeight()[1];
        this.mBaseRoundCornerRadius = getResources().getDimension(R.dimen.coui_round_corner_xxl);
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.poplist.RoundFrameLayout.1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) throws ClassNotFoundException {
                boolean zIsEmpty = RoundFrameLayout.this.mOverrideRect.isEmpty();
                RoundFrameLayout roundFrameLayout = RoundFrameLayout.this;
                if (zIsEmpty) {
                    Rect rect = roundFrameLayout.mOutlineRect;
                    RectF rectF = roundFrameLayout.mRectF;
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                } else {
                    outline.setAlpha(roundFrameLayout.mOutlineAlpha);
                    RoundFrameLayout roundFrameLayout2 = RoundFrameLayout.this;
                    roundFrameLayout2.mOutlineRect.set(roundFrameLayout2.mOverrideRect);
                }
                RoundFrameLayout roundFrameLayout3 = RoundFrameLayout.this;
                float f = roundFrameLayout3.mRoundCornerRadius;
                if (f == 0.0f) {
                    f = roundFrameLayout3.mRadius;
                }
                if (!RoundCornerUtil.supportSRCCompatibleBlur(roundFrameLayout3.mBackgroundBlurBuilder.mUseBackgroundBlur) || COUIMaterialStateManager.INSTANCE.isLowAnimationLevel()) {
                    outline.setRoundRect(RoundFrameLayout.this.mOutlineRect, f);
                    return;
                }
                if (RoundFrameLayout.this.execute15SRC()) {
                    OplusOutline oplusOutline = new OplusOutline(outline);
                    RoundFrameLayout roundFrameLayout4 = RoundFrameLayout.this;
                    oplusOutline.setSmoothRoundRect(roundFrameLayout4.mOutlineRect, f, roundFrameLayout4.mRoundCornerWeight);
                } else {
                    if (RoundCornerUtil.getSmoothStyleType() != 1) {
                        outline.setRoundRect(RoundFrameLayout.this.mOutlineRect, f);
                        return;
                    }
                    OplusOutlineAdapter oplusOutlineAdapter = new OplusOutlineAdapter(outline, 1);
                    int oSVersionCode = COUIVersionUtil.getOSVersionCode();
                    RoundFrameLayout roundFrameLayout5 = RoundFrameLayout.this;
                    if (oSVersionCode > 37) {
                        oplusOutlineAdapter.setSmoothRoundRect(roundFrameLayout5.mOutlineRect, f, roundFrameLayout5.mRoundCornerWeight);
                        return;
                    }
                    if (!roundFrameLayout5.mBackgroundBlurBuilder.mUseBackgroundBlur) {
                        f = roundFrameLayout5.mBaseRoundCornerRadius;
                    }
                    oplusOutlineAdapter.setSmoothRoundRect(roundFrameLayout5.mOutlineRect, f);
                }
            }
        });
        setClipMode(this.mClipMode);
        setDefaultFocusHighlightEnabled(false);
        this.mBackgroundBlurBuilder = new COUIBackgroundBlurBuilder(getContext());
    }

    private float[] getSmoothRadiusAndWeight() throws ClassNotFoundException {
        float[] fArr = new float[2];
        int oSVersionCode = COUIVersionUtil.getOSVersionCode();
        if (COUIMaterialStateManager.INSTANCE.isLowAnimationLevel()) {
            fArr[0] = getResources().getDimension(R.dimen.coui_round_corner_xxl_radius);
            fArr[1] = COUIContextUtil.getFloat(R.dimen.coui_round_corner_xxl_weight, getContext());
            return fArr;
        }
        if (oSVersionCode > 37) {
            fArr[0] = getResources().getDimension(R.dimen.coui_popup_round_frame_layout_corner_radius);
            fArr[1] = COUIContextUtil.getFloat(R.dimen.weight_16_1_normal, getContext());
            return fArr;
        }
        fArr[0] = getResources().getDimension(R.dimen.coui_round_corner_xxl_radius);
        fArr[1] = COUIContextUtil.getFloat(R.dimen.coui_round_corner_xxl_weight, getContext());
        return fArr;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!this.mOverrideRect.isEmpty()) {
            getBackground().setBounds(this.mOverrideRect);
        }
        canvas.save();
        this.mPath.reset();
        float f = this.mRoundCornerRadius;
        if (f == 0.0f) {
            f = this.mRadius;
        }
        float f2 = f;
        if (!RoundCornerUtil.supportSRCCompatibleBlur(this.mBackgroundBlurBuilder.mUseBackgroundBlur)) {
            this.mPath.addRoundRect(this.mRectF, f2, f2, Path.Direction.CW);
        } else if (execute15SRC()) {
            new OplusPath(this.mPath).addSmoothRoundRect(this.mRectF, f2, this.mRoundCornerWeight, Path.Direction.CW);
        } else if (RoundCornerUtil.getSmoothStyleType() == 1) {
            if (this.mOplusPathAdapter == null) {
                this.mOplusPathAdapter = new OplusPathAdapter(this.mPath, 1);
            }
            if (COUIVersionUtil.getOSVersionCode() > 37) {
                this.mOplusPathAdapter.addSmoothRoundRect(this.mRectF, f2, f2, this.mRoundCornerWeight, Path.Direction.CCW);
            } else {
                if (!this.mBackgroundBlurBuilder.mUseBackgroundBlur) {
                    f2 = this.mBaseRoundCornerRadius;
                }
                this.mOplusPathAdapter.addSmoothRoundRect(this.mRectF, f2, f2, Path.Direction.CCW);
            }
        } else {
            this.mPath.addRoundRect(this.mRectF, f2, f2, Path.Direction.CW);
        }
        canvas.clipPath(this.mPath);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable;
        BasePopupMenuAnimationController$$ExternalSyntheticLambda0 basePopupMenuAnimationController$$ExternalSyntheticLambda0;
        if (!this.mAllowDispatchEvent) {
            return false;
        }
        if (hasWindowFocus() && isShown() && (basePopupMenuAnimationController$$ExternalSyntheticLambda0 = this.mOnDispatchTouchEventListener) != null) {
            switch (basePopupMenuAnimationController$$ExternalSyntheticLambda0.$r8$classId) {
                case 0:
                    BasePopupMenuAnimationController basePopupMenuAnimationController = basePopupMenuAnimationController$$ExternalSyntheticLambda0.f$0;
                    RoundFrameLayout roundFrameLayout = basePopupMenuAnimationController$$ExternalSyntheticLambda0.f$1;
                    COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = basePopupMenuAnimationController$$ExternalSyntheticLambda0.f$2;
                    if (roundFrameLayout != basePopupMenuAnimationController.mMainMenuRoot || !basePopupMenuAnimationController.isSubMenuVisible()) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.transform(roundFrameLayout.getMatrix());
                        cOUIPopupTouchMotionAnimator.handleTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                        break;
                    }
                    break;
                default:
                    BasePopupMenuAnimationController basePopupMenuAnimationController2 = basePopupMenuAnimationController$$ExternalSyntheticLambda0.f$0;
                    RoundFrameLayout roundFrameLayout2 = basePopupMenuAnimationController$$ExternalSyntheticLambda0.f$1;
                    COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator2 = basePopupMenuAnimationController$$ExternalSyntheticLambda0.f$2;
                    if (roundFrameLayout2 != basePopupMenuAnimationController2.mMainMenuRoot || !basePopupMenuAnimationController2.isSubMenuVisible()) {
                        cOUIPopupTouchMotionAnimator2.handleTouchEvent(motionEvent);
                        break;
                    }
                    break;
            }
        }
        if (!this.mOverrideRect.isEmpty() && !this.mOverrideRect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        if (this.mSpotLightEnabled && this.mSpotLightTouchEnabled && (cOUISpotLightEffectDrawable = this.mSpotLight) != null) {
            cOUISpotLightEffectDrawable.onTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int iSave = 0;
        boolean z = !this.mOverrideRect.isEmpty() && shouldSkipOutlineClipForTheme$1();
        if (z) {
            iSave = canvas.save();
            canvas.clipRect(this.mOverrideRect);
        }
        if (!this.mOverrideRect.isEmpty()) {
            getBackground().setBounds(this.mOverrideRect);
        }
        super.draw(canvas);
        if (z) {
            canvas.restoreToCount(iSave);
        }
    }

    public final boolean execute15SRC() {
        if (RoundCornerUtil.getSmoothStyleType() != 0 || this.mRoundCornerWeight <= 0.0f) {
            return this.mBackgroundBlurBuilder.mUseBackgroundBlur && COUIVersionUtil.getOSVersionCode() == 37;
        }
        return true;
    }

    public boolean getUseBackgroundBlur() {
        return this.mBackgroundBlurBuilder.mUseBackgroundBlur;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws ClassNotFoundException {
        float hdrSdrRatio;
        super.onAttachedToWindow();
        if (!isHardwareAccelerated()) {
            COUILog.e("RoundFrameLayout", "Hardware accelerate is disabled! Set background blur failed.");
            return;
        }
        COUIMaterialStateManager.INSTANCE.addOnMaterialStateChangedListener(this);
        COUIBackgroundBlurBuilder cOUIBackgroundBlurBuilder = this.mBackgroundBlurBuilder;
        if (cOUIBackgroundBlurBuilder.mUseBackgroundBlur) {
            cOUIBackgroundBlurBuilder.setTargetView(this);
            float f = this.mRoundCornerRadius;
            if (f == 0.0f) {
                f = this.mRadius;
            }
            float f2 = this.mRoundCornerWeight;
            this.mBackgroundBlurBuilder.setCornerRadius(f);
            if (RoundCornerUtil.isSupportRoundCornerWhenBlur()) {
                COUILog.i("RoundFrameLayout", "current version support roundCorner when use blur");
                this.mBackgroundBlurBuilder.setSmoothWeight(f2);
            }
            try {
                hdrSdrRatio = getContext().getDisplay().getHdrSdrRatio();
            } catch (UnsupportedOperationException e) {
                COUILog.e("RoundFrameLayout", String.valueOf(e));
                hdrSdrRatio = 1.0f;
            }
            COUILog.d("RoundFrameLayout", "hdrsdr ratio=" + hdrSdrRatio);
            COUIBackgroundBlurBuilder cOUIBackgroundBlurBuilder2 = this.mBackgroundBlurBuilder;
            if (hdrSdrRatio > 1.0f) {
                cOUIBackgroundBlurBuilder2.setMixColorLight(UIUtil.colorToFloats(getContext().getColor(R.color.coui_popup_list_mix_blur_light_hdr)));
                this.mBackgroundBlurBuilder.setMixColorDark(UIUtil.colorToFloats(getContext().getColor(R.color.coui_popup_list_mix_blur_dark_hdr)));
                this.mBackgroundBlurBuilder.setBlendColorLight(UIUtil.colorToFloats(getContext().getColor(R.color.coui_popup_list_blend_blur_light_hdr)));
                this.mBackgroundBlurBuilder.setBlendColorDark(UIUtil.colorToFloats(getContext().getColor(R.color.coui_popup_list_blend_blur_dark_hdr)));
                this.mBackgroundBlurBuilder.setMode(COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(getContext()) ? 2 : 3);
            } else {
                cOUIBackgroundBlurBuilder2.setMixColorLight(UIUtil.colorToFloats(getContext().getColor(R.color.coui_popup_list_mix_blur_light)));
                this.mBackgroundBlurBuilder.setMixColorDark(UIUtil.colorToFloats(getContext().getColor(R.color.coui_popup_list_mix_blur_dark)));
                this.mBackgroundBlurBuilder.setBlendColorLight(UIUtil.colorToFloats(getContext().getColor(R.color.coui_popup_list_blend_blur_light)));
                this.mBackgroundBlurBuilder.setBlendColorDark(UIUtil.colorToFloats(getContext().getColor(R.color.coui_popup_list_blend_blur_dark)));
                this.mBackgroundBlurBuilder.setMode(4);
            }
            this.mBackgroundBlurBuilder.setBlurRadius(160);
            this.mBackgroundBlurBuilder.applyBlurBackground();
            boolean zIsCOUIDarkThemeOrNightMode = COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(getContext());
            if (this.mSpotLight == null) {
                this.mSpotLight = new COUISpotLightEffectDrawable();
            }
            this.mSpotLight.setSpotLightType(getContext(), COUISpotLightEffect.SpotLightType.TYPE_TRANSLUCENT_LARGE_1);
            if (this.mShadowEdgeDrawable == null) {
                this.mShadowEdgeDrawable = new COUIShadowEdgeDrawable();
            }
            this.mShadowEdgeDrawable.setShadowStyle(IShadowEdgeEffect.ShadowStyle.SHADOW_STYLE_2);
            this.mShadowEdgeDrawable.setEdgeStyle(IShadowEdgeEffect.EdgeStyle.EDGE_STYLE_2);
            float[] smoothRadiusAndWeight = getSmoothRadiusAndWeight();
            this.mShadowEdgeDrawable.setCornerRadius(smoothRadiusAndWeight[0]);
            this.mShadowEdgeDrawable.setWeight(smoothRadiusAndWeight[1]);
            this.mShadowEdgeDrawable.setCornerType(2);
            this.mShadowEdgeDrawable.setIsDarkMode(zIsCOUIDarkThemeOrNightMode);
            COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable;
            if (zIsCOUIDarkThemeOrNightMode) {
                cOUIShadowEdgeDrawable.setLineAlpha(0.4f);
                this.mShadowEdgeDrawable.setLineAngle(0.0f);
                this.mShadowEdgeDrawable.setLineWidth(TypedValue.applyDimension(1, 2.0f, getContext().getResources().getDisplayMetrics()));
                this.mShadowEdgeDrawable.setFadeWidthScale(1.0f);
                this.mShadowEdgeDrawable.setFadeAlpha(0.1f, 0.0f);
                this.mShadowEdgeDrawable.setPaintBlendMode(BlendMode.SRC_OVER);
            } else {
                cOUIShadowEdgeDrawable.setLineAlpha(0.9f);
                this.mShadowEdgeDrawable.setLineAngle(0.0f);
                this.mShadowEdgeDrawable.setLineWidth(TypedValue.applyDimension(1, 4.0f, getContext().getResources().getDisplayMetrics()));
                this.mShadowEdgeDrawable.setFadeWidthScale(1.0f);
                this.mShadowEdgeDrawable.setFadeAlpha(0.9f, 0.0f);
                this.mShadowEdgeDrawable.setPaintBlendMode(BlendMode.SRC_OVER);
            }
            this.mSpotLight.setCallback(this);
        }
        updateMaterialEffectsState();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        COUIMaterialStateManager.INSTANCE.removeOnMaterialStateChangedListener(this);
        this.mBackgroundBlurBuilder.release();
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLight;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.setCallback(null);
            this.mSpotLight.cancel();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable;
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable;
        super.onDraw(canvas);
        if (this.mShadowEdgeEnabled && (cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable) != null) {
            cOUIShadowEdgeDrawable.draw(canvas);
        }
        if (!this.mSpotLightEnabled || (cOUISpotLightEffectDrawable = this.mSpotLight) == null) {
            return;
        }
        cOUISpotLightEffectDrawable.draw(canvas);
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final CharSequence onDump() {
        return "RoundFrameLayout: spotlightEnabled=" + this.mSpotLightEnabled + ", shadowEdgeEnabled=" + this.mShadowEdgeEnabled + ", useBackgroundBlur=" + this.mBackgroundBlurBuilder.mUseBackgroundBlur;
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final void onMaterialStateChange(int i, boolean z) {
        if (i == 2 || i == 1 || i == 4) {
            updateMaterialEffectsState();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mRectF.set(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLight;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.setBounds(0, 0, i, i2);
        }
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable;
        if (cOUIShadowEdgeDrawable != null) {
            cOUIShadowEdgeDrawable.setBounds(0, 0, i, i2);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        updateBlurCornerRadiusInternal(Float.NaN, Float.NaN, false);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        updateBlurCornerRadiusInternal(Float.NaN, Float.NaN, false);
    }

    public void setAllowDispatchEvent(boolean z) {
        this.mAllowDispatchEvent = z;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable;
        View view;
        super.setAlpha(f);
        COUIBackgroundBlurBuilder cOUIBackgroundBlurBuilder = this.mBackgroundBlurBuilder;
        if (cOUIBackgroundBlurBuilder != null && (view = cOUIBackgroundBlurBuilder.mTargetView) != null && cOUIBackgroundBlurBuilder.mBackgroundBlurDrawable != null) {
            Drawable background = view.getBackground();
            Drawable drawable = cOUIBackgroundBlurBuilder.mBackgroundBlurDrawable;
            if (background == drawable) {
                drawable.setAlpha((int) (cOUIBackgroundBlurBuilder.mTargetView.getAlpha() * 255.0f));
            }
        }
        if (!this.mSpotLightEnabled || (cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable) == null) {
            return;
        }
        cOUIShadowEdgeDrawable.setAlpha((int) (f * 255.0f));
    }

    public void setClipMode(int i) {
        this.mClipMode = i;
        if (i == 0) {
            setClipToOutline(false);
            setElevation(0.0f);
            setBackgroundColor(0);
        } else if (i == 1) {
            setClipToOutline(!shouldSkipOutlineClipForTheme$1());
            if (ShadowUtils.checkOPlusViewElevationSDK()) {
                ShadowUtils.setElevationToView(this, 3, 0, 0);
            } else {
                setElevation(getContext().getResources().getDimensionPixelSize(R.dimen.support_shadow_size_level_five));
                setOutlineSpotShadowColor(getContext().getColor(R.color.coui_popup_outline_spot_shadow_color));
            }
            setBackgroundColor(-1);
        }
    }

    public void setRadius(float f) {
        this.mRadius = f;
        postInvalidate();
    }

    public void setRoundCornerRadius(float f) {
        this.mRoundCornerRadius = f;
        postInvalidate();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        updateBlurCornerRadiusInternal(Float.NaN, Float.NaN, false);
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        updateBlurCornerRadiusInternal(Float.NaN, Float.NaN, false);
    }

    public void setSpotLightTouchEnabled(boolean z) {
        this.mSpotLightTouchEnabled = z;
    }

    public final boolean shouldSkipOutlineClipForTheme$1() {
        if (this.mIsThemeBitmapBackground == null) {
            Drawable drawable = getContext().getDrawable(R.drawable.coui_popup_window_background);
            this.mIsThemeBitmapBackground = Boolean.valueOf((drawable instanceof NinePatchDrawable) || (drawable instanceof BitmapDrawable));
        }
        return this.mIsThemeBitmapBackground.booleanValue();
    }

    public final void updateBlurCornerRadiusInternal(float f, float f2, boolean z) {
        COUIBackgroundBlurBuilder cOUIBackgroundBlurBuilder = this.mBackgroundBlurBuilder;
        if (cOUIBackgroundBlurBuilder != null && cOUIBackgroundBlurBuilder.mUseBackgroundBlur && getWindowVisibility() == 0) {
            if (z || hasWindowFocus()) {
                if (Float.isNaN(f)) {
                    f = getScaleX();
                }
                if (Float.isNaN(f2)) {
                    f2 = getScaleY();
                }
                this.mBackgroundBlurBuilder.setCornerRadius(Math.max(f, f2) * this.mRoundCornerRadius);
                this.mBackgroundBlurBuilder.refreshCornerRadius();
            }
        }
    }

    public final void updateMaterialEffectsState() {
        COUIMaterialStateManager cOUIMaterialStateManager = COUIMaterialStateManager.INSTANCE;
        if (!this.mBackgroundBlurBuilder.mUseBackgroundBlur || !cOUIMaterialStateManager.checkThemeEnable(getContext()) || cOUIMaterialStateManager.isLowAnimationLevel() || COUIMaterialStateManager.IS_LOW_POWER_MODE || COUIMaterialStateManager.IS_SUPER_POWER_SAVE_MODE) {
            this.mSpotLightEnabled = false;
            this.mShadowEdgeEnabled = false;
            COUILog.d("RoundFrameLayout", "Material effects disabled by common condition");
            invalidate();
            return;
        }
        boolean mATERIAL_SPOTLIGHT_ENABLE$coui_support_effect_release = cOUIMaterialStateManager.getMATERIAL_SPOTLIGHT_ENABLE$coui_support_effect_release();
        boolean z = COUIMaterialStateManager.MATERIAL_STROKE_ENABLE;
        boolean z2 = this.mSpotLightEnabled;
        boolean z3 = this.mShadowEdgeEnabled;
        this.mSpotLightEnabled = mATERIAL_SPOTLIGHT_ENABLE$coui_support_effect_release;
        this.mShadowEdgeEnabled = z;
        if (z2 == mATERIAL_SPOTLIGHT_ENABLE$coui_support_effect_release && z3 == z) {
            return;
        }
        COUILog.d("RoundFrameLayout", "Material effects state updated: spotlight=" + this.mSpotLightEnabled + ", shadowEdge=" + this.mShadowEdgeEnabled);
        invalidate();
    }

    public RoundFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundFrameLayout(Context context) {
        this(context, null);
    }
}
