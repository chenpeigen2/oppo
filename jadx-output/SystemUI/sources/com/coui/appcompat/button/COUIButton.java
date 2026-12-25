package com.coui.appcompat.button;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import com.android.systemui.R;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import com.coui.appcompat.COUIEffectVersionUtil;
import com.coui.appcompat.COUIMaterialBlurEffect;
import com.coui.appcompat.COUIMaterialEffect;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.COUIMaterialStrokeEffect;
import com.coui.appcompat.OnMaterialStateChangeListener;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.button.PopupGradientBackgroundHelper;
import com.coui.appcompat.button.listener.OnSizeChangeListener;
import com.coui.appcompat.button.listener.OnTextChangeListener;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.effect.COUIMaterialThemeBlurEffect;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.shadowedge.COUIShadowEdgeDrawable;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.state.COUIStrokeDrawable;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.view.material.OplusMaterialCornerParams;
import com.support.appcompat.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class COUIButton extends AppCompatButton implements OnMaterialStateChangeListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean mAnimEnable;
    public int mAnimType;
    public final Path mBackgroundPath;
    public boolean mBlurEffectEnabled;
    public int mButtonMaxHeight;
    public int mButtonMaxWidth;
    public int mButtonType;
    public boolean mCausticShadowEffectEnabled;
    public OplusMaterialCornerParams mCornerParams;
    public String mDescText;
    public int mDisabledColor;
    public int mDrawableColor;
    public final Paint mFillPaint;
    public final boolean mHasSecondaryElevatedColor;
    public final boolean mIsDescType;
    public boolean mIsDrawMaterialEffect;
    public boolean mIsNeedVibrate;
    public int mLowLevelDrawableColor;
    public final COUIMaskEffectDrawable mMaskDrawable;
    public final int mMaxSingleLargeWidth;
    public boolean mNeedLimitMaxWidth;
    public final Rect mOplusOutLineRect;
    public OplusOutlineAdapter mOplusOutline;
    public final PopupGradientBackgroundHelper.GradientParams mPopupGradientParams;
    public float mRadius;
    public final float mRadiusOffset;
    public final COUIMaskRippleDrawable mRippleBackgroundDrawable;
    public int mRoundType;
    public boolean mScaleEnable;
    public final int mSecondaryElevatedColor;
    public final COUIShadowEdgeDrawable mShadowEdgeDrawable;
    public boolean mShadowEdgeEffectEnabled;
    public int mShadowLevel;
    public final COUISpotLightEffectDrawable mSpotLightDrawable;
    public boolean mSpotLightEffectEnabled;
    public final COUIStateEffectDrawable mStateEffectBackground;
    public int mStrokeColor;
    public final COUIStrokeDrawable mStrokeDrawable;
    public float mStrokeWidth;
    public final int mStyle;
    public String mText;
    public final Rect mTmpRect;
    public final RectF mTmpRectF;
    public final COUITouchMotionAnimator mTouchMotionAnimator;
    public int mUseMaterialEffectAttr;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum ButtonType {
        PRIMARY(1),
        SECONDARY(2),
        TRANSPARENT(3),
        AI_PAYMENT(4),
        AI_PAYMENT_SECONDARY(5),
        UNKNOWN(-1);

        private final int mValue;

        ButtonType(int i) {
            this.mValue = i;
        }

        public static ButtonType fromInt(int i) {
            for (ButtonType buttonType : values()) {
                if (buttonType.mValue == i) {
                    return buttonType;
                }
            }
            return UNKNOWN;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum MaterialEffectState {
        FORCE_ENABLE(1),
        FORCE_DISABLE(0),
        FOLLOW_SYSTEM(-1);

        private final int value;

        MaterialEffectState(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    public static void $r8$lambda$4pxn9j3RGJaqaUy5RMr6XX5hyhE(COUIButton cOUIButton, CharSequence charSequence, TextView.BufferType bufferType) throws Resources.NotFoundException {
        String string = charSequence.toString();
        cOUIButton.getPaddingStart();
        cOUIButton.getPaddingRight();
        int paddingStart = (cOUIButton.mButtonMaxWidth - cOUIButton.getPaddingStart()) - cOUIButton.getPaddingRight();
        cOUIButton.getPaddingBottom();
        cOUIButton.getPaddingTop();
        Context context = cOUIButton.getContext();
        String str = cOUIButton.mDescText;
        int currentTextColor = cOUIButton.getCurrentTextColor();
        TextPaint paint = cOUIButton.getPaint();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        boolean z = cOUIButton.getLayoutDirection() == 1;
        DescButtonTextSpan descButtonTextSpan = new DescButtonTextSpan();
        descButtonTextSpan.mText = string;
        descButtonTextSpan.mDescText = str;
        descButtonTextSpan.mIsRtl = z;
        TextPaint textPaint = new TextPaint(paint);
        descButtonTextSpan.mTextPaint = textPaint;
        float f = context.getResources().getConfiguration().fontScale;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.coui_btn_desc_text_size);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.coui_btn_desc_sub_text_size);
        int suitableFontSize = (int) COUIChangeTextUtil.getSuitableFontSize(dimensionPixelSize, f, 2);
        int suitableFontSize2 = (int) COUIChangeTextUtil.getSuitableFontSize(dimensionPixelSize2, f, 2);
        textPaint.setTextSize(suitableFontSize);
        textPaint.setColor(currentTextColor);
        TextPaint textPaint2 = new TextPaint(textPaint);
        descButtonTextSpan.mDescPaint = textPaint2;
        textPaint2.setTextSize(suitableFontSize2);
        descButtonTextSpan.mDescPaint.setColor(currentTextColor);
        descButtonTextSpan.mDescTextWidth = (int) descButtonTextSpan.mDescPaint.measureText(descButtonTextSpan.mDescText);
        descButtonTextSpan.mTextWidth = (int) textPaint.measureText(descButtonTextSpan.mText);
        descButtonTextSpan.mTopMargin = context.getResources().getDimensionPixelSize(R.dimen.coui_btn_desc_top_margin);
        if (descButtonTextSpan.mDescTextWidth > paddingStart) {
            String subStringByWidth = DescButtonTextSpan.getSubStringByWidth(descButtonTextSpan.mDescText, paddingStart, descButtonTextSpan.mDescPaint);
            descButtonTextSpan.mDescText = subStringByWidth;
            descButtonTextSpan.mDescTextWidth = (int) descButtonTextSpan.mDescPaint.measureText(subStringByWidth);
        }
        if (descButtonTextSpan.mTextWidth > paddingStart) {
            String subStringByWidth2 = DescButtonTextSpan.getSubStringByWidth(descButtonTextSpan.mText, paddingStart, textPaint);
            descButtonTextSpan.mText = subStringByWidth2;
            descButtonTextSpan.mTextWidth = (int) textPaint.measureText(subStringByWidth2);
        }
        SpannableString spannableString = new SpannableString("  ");
        spannableString.setSpan(descButtonTextSpan, spannableString.length() - 1, spannableString.length(), 33);
        super.setText(spannableString, bufferType);
    }

    public COUIButton(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        boolean z;
        super(context, attributeSet, i);
        Path path = new Path();
        this.mBackgroundPath = path;
        this.mScaleEnable = true;
        this.mUseMaterialEffectAttr = MaterialEffectState.FOLLOW_SYSTEM.getValue();
        this.mBlurEffectEnabled = false;
        this.mShadowEdgeEffectEnabled = false;
        this.mIsDrawMaterialEffect = false;
        this.mSpotLightEffectEnabled = false;
        this.mCausticShadowEffectEnabled = false;
        this.mFillPaint = new Paint(1);
        this.mPopupGradientParams = new PopupGradientBackgroundHelper.GradientParams();
        this.mRadius = 21.0f;
        this.mButtonType = 0;
        this.mTmpRect = new Rect();
        this.mTmpRectF = new RectF();
        this.mNeedLimitMaxWidth = false;
        this.mOplusOutLineRect = new Rect();
        this.mShadowLevel = -1;
        if (attributeSet == null || attributeSet.getStyleAttribute() == 0) {
            this.mStyle = i;
        } else {
            this.mStyle = attributeSet.getStyleAttribute();
        }
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIButton, i, 0);
        this.mAnimEnable = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.mAnimType = typedArrayObtainStyledAttributes.getInteger(2, 1);
        this.mRoundType = typedArrayObtainStyledAttributes.getInteger(7, 0);
        this.mIsNeedVibrate = typedArrayObtainStyledAttributes.getBoolean(17, true);
        this.mScaleEnable = typedArrayObtainStyledAttributes.getBoolean(20, this.mScaleEnable);
        this.mButtonType = typedArrayObtainStyledAttributes.getInteger(4, 0);
        if (UIUtil.confirmLevelAnim(AnimLevel.MID_END)) {
            COUIMaterialStateManager cOUIMaterialStateManager = COUIMaterialStateManager.INSTANCE;
            cOUIMaterialStateManager.getClass();
            if (COUIMaterialStateManager.materialVersionCheck() && cOUIMaterialStateManager.checkThemeEnable(getContext())) {
                this.mUseMaterialEffectAttr = typedArrayObtainStyledAttributes.getInteger(24, -1);
            }
        }
        this.mIsDrawMaterialEffect = typedArrayObtainStyledAttributes.getBoolean(11, false);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(21);
        this.mHasSecondaryElevatedColor = zHasValue;
        if (zHasValue) {
            this.mSecondaryElevatedColor = typedArrayObtainStyledAttributes.getColor(21, 0);
        }
        this.mLowLevelDrawableColor = getLightLevelDrawableColor(context);
        if (this.mAnimEnable) {
            typedArrayObtainStyledAttributes.getFloat(3, 0.8f);
            this.mRadius = typedArrayObtainStyledAttributes.getDimension(12, -1.0f);
            adapterDisableColor(typedArrayObtainStyledAttributes);
            int i2 = this.mLowLevelDrawableColor;
            this.mDrawableColor = i2 == 0 ? typedArrayObtainStyledAttributes.getColor(10, 0) : i2;
            this.mStrokeColor = typedArrayObtainStyledAttributes.getColor(22, 0);
            typedArrayObtainStyledAttributes.getInteger(19, 0);
            z = typedArrayObtainStyledAttributes.getBoolean(6, false);
            if (this.mAnimType == 1) {
                setBackgroundDrawable(null);
            }
        } else {
            z = false;
        }
        this.mStrokeWidth = typedArrayObtainStyledAttributes.getDimension(23, context.getResources().getDimension(R.dimen.coui_bordless_btn_stroke_width));
        this.mMaxSingleLargeWidth = getResources().getDimensionPixelSize(R.dimen.coui_single_larger_btn_width);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.mIsDescType = z2;
        if (z2 && !TextUtils.isEmpty(getText())) {
            this.mDescText = typedArrayObtainStyledAttributes.getString(8);
            this.mText = getText().toString();
            if (isDescType()) {
                boolean z3 = this.mIsDescType;
                String str = this.mDescText;
                if (z3 && !TextUtils.isEmpty(getText()) && !TextUtils.isEmpty(str)) {
                    this.mIsDescType = true;
                    this.mDescText = str;
                    int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.coui_btn_desc_padding_horizontal);
                    int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.coui_btn_desc_padding_vertical);
                    setPaddingRelative(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
                    setGravity(17);
                    float f = getResources().getConfiguration().fontScale;
                    float dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.coui_btn_desc_height_min);
                    int i3 = (int) (f < 1.15f ? dimensionPixelSize3 * 1.0f : dimensionPixelSize3 * 1.15f);
                    setMinHeight(i3);
                    setMinimumHeight(i3);
                    setMinWidth(0);
                    setMinimumWidth(0);
                    requestLayout();
                    setText(getText());
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        this.mRadiusOffset = getResources().getDimension(R.dimen.coui_button_radius_offset);
        if (!z) {
            COUIChangeTextUtil.adaptFontSize(this, 4);
        }
        context.getResources().getDimension(R.dimen.default_focus_stroke_radius);
        Drawable background = getBackground();
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = new COUIMaskEffectDrawable(context, 0);
        this.mMaskDrawable = cOUIMaskEffectDrawable;
        cOUIMaskEffectDrawable.setMaskPath(path);
        this.mMaskDrawable.setCallback(this);
        COUIStrokeDrawable cOUIStrokeDrawable = new COUIStrokeDrawable(context);
        this.mStrokeDrawable = cOUIStrokeDrawable;
        cOUIStrokeDrawable.setStrokePath(path);
        this.mStrokeDrawable.setCallback(this);
        COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(context);
        this.mRippleBackgroundDrawable = cOUIMaskRippleDrawable;
        cOUIMaskRippleDrawable.setCustomRippleMask();
        this.mRippleBackgroundDrawable.setMaskPath(path);
        Drawable[] drawableArr = new Drawable[2];
        drawableArr[0] = background == null ? new ColorDrawable(0) : background;
        drawableArr[1] = this.mRippleBackgroundDrawable;
        COUIStateEffectDrawable cOUIStateEffectDrawable = new COUIStateEffectDrawable(drawableArr);
        this.mStateEffectBackground = cOUIStateEffectDrawable;
        super.setBackground(cOUIStateEffectDrawable);
        COUIStateEffectDrawable cOUIStateEffectDrawable2 = this.mStateEffectBackground;
        cOUIStateEffectDrawable2.mEnableScaleEffect = false;
        COUIPressFeedbackHelper cOUIPressFeedbackHelper = cOUIStateEffectDrawable2.mScaleHelper;
        if (cOUIPressFeedbackHelper != null) {
            cOUIPressFeedbackHelper.setTargetView(null);
        }
        setAnimType(this.mAnimType);
        COUIMaterialStateManager cOUIMaterialStateManager2 = COUIMaterialStateManager.INSTANCE;
        if (!cOUIMaterialStateManager2.isLowAnimationLevel() && this.mSpotLightDrawable == null) {
            COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = new COUISpotLightEffectDrawable();
            this.mSpotLightDrawable = cOUISpotLightEffectDrawable;
            cOUISpotLightEffectDrawable.setCallback(this);
            this.mSpotLightDrawable.setEnabled(isEnabled());
        }
        if (!cOUIMaterialStateManager2.isLowAnimationLevel() && this.mShadowEdgeDrawable == null) {
            this.mShadowEdgeDrawable = new COUIShadowEdgeDrawable();
        }
        if (supportAddOnSmoothRound()) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.button.COUIButton.1
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) throws ClassNotFoundException {
                    COUIButton.this.mOplusOutline = new OplusOutlineAdapter(outline, 1);
                    COUIButton cOUIButton = COUIButton.this;
                    Rect rect = cOUIButton.mOplusOutLineRect;
                    RectF rectF = cOUIButton.mTmpRectF;
                    rect.left = (int) rectF.left;
                    rect.top = (int) rectF.top;
                    rect.right = (int) rectF.right;
                    rect.bottom = (int) rectF.bottom;
                    int oSVersionCode = COUIVersionUtil.getOSVersionCode();
                    COUIButton cOUIButton2 = COUIButton.this;
                    if (oSVersionCode <= 37) {
                        cOUIButton2.mOplusOutline.setSmoothRoundRect(cOUIButton2.mOplusOutLineRect, cOUIButton2.getDrawableRadius());
                        return;
                    }
                    if (cOUIButton2.mRadius <= 0.0f) {
                        float drawableRadius = cOUIButton2.getDrawableRadius();
                        COUIButton cOUIButton3 = COUIButton.this;
                        cOUIButton3.mOplusOutline.setSmoothRoundRect(cOUIButton3.mOplusOutLineRect, drawableRadius, 1.0f);
                    } else {
                        float roundCornerForOS17 = RoundCornerUtil.getRoundCornerForOS17(COUIButton.this.mRadius, cOUIButton2.getContext());
                        COUIButton cOUIButton4 = COUIButton.this;
                        cOUIButton4.mOplusOutline.setSmoothRoundRect(cOUIButton4.mOplusOutLineRect, roundCornerForOS17, 3.0f);
                    }
                }
            });
            setClipToOutline(false);
            ShadowUtils.clearShadow(this);
        }
        COUITouchMotionAnimator cOUITouchMotionAnimator = new COUITouchMotionAnimator(context);
        this.mTouchMotionAnimator = cOUITouchMotionAnimator;
        COUITouchMotionAnimator pressScaleEnable = cOUITouchMotionAnimator.setDeformationEnable(isEnabled()).setRubberEnable(isEnabled()).setPressScaleEnable(isEnabled() && this.mScaleEnable);
        COUIButton$$ExternalSyntheticLambda0 cOUIButton$$ExternalSyntheticLambda0 = new COUIButton$$ExternalSyntheticLambda0();
        cOUIButton$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        pressScaleEnable.addOnAnimationUpdateCallback(cOUIButton$$ExternalSyntheticLambda0);
    }

    private int getAnimatorColor() {
        return !isEnabled() ? this.mDisabledColor : ColorUtils.compositeColors(this.mMaskDrawable.getCompositeMaskColor(), this.mDrawableColor);
    }

    private ButtonType getButtonTypeFromStyle() {
        return ButtonType.fromInt(this.mButtonType);
    }

    private OplusMaterialCornerParams getCornerParams() {
        OplusMaterialCornerParams oplusMaterialCornerParams = this.mCornerParams;
        if (oplusMaterialCornerParams != null) {
            return oplusMaterialCornerParams;
        }
        COUIMaterialEffect cOUIMaterialEffect = COUIMaterialEffect.INSTANCE;
        if (!COUIEffectVersionUtil.isMaterialVersion()) {
            return null;
        }
        OplusMaterialCornerParams oplusMaterialCornerParams2 = new OplusMaterialCornerParams(0.0f, 0.0f);
        this.mCornerParams = oplusMaterialCornerParams2;
        return oplusMaterialCornerParams2;
    }

    private void setSpotLightEffectAttrs(boolean z) {
        if (!isSpotlightEffectEnabled() || this.mSpotLightDrawable == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLightDrawable;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.setBounds(0, 0, width, height);
        }
        if (getButtonTypeFromStyle() == ButtonType.SECONDARY) {
            this.mSpotLightDrawable.setSpotLightType(getContext(), COUISpotLightEffect.SpotLightType.TYPE_OPAQUE_MEDIUM_2);
            return;
        }
        ButtonType buttonTypeFromStyle = getButtonTypeFromStyle();
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable2 = this.mSpotLightDrawable;
        if (buttonTypeFromStyle == ButtonType.TRANSPARENT) {
            cOUISpotLightEffectDrawable2.setSpotLightType(getContext(), COUISpotLightEffect.SpotLightType.TYPE_TRANSPARENT_MEDIUM_1);
        } else {
            cOUISpotLightEffectDrawable2.setSpotLightType(getContext(), COUISpotLightEffect.SpotLightType.TYPE_OPAQUE_MEDIUM_1);
        }
    }

    public final void adapterDisableColor(TypedArray typedArray) {
        if (getButtonTypeFromStyle() == ButtonType.AI_PAYMENT) {
            this.mDisabledColor = shouldUsePopupGradientRadial() ? getContext().getColor(R.color.coui_transparence) : COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorAiPaymentPrimaryDisabled);
            return;
        }
        if (getButtonTypeFromStyle() == ButtonType.AI_PAYMENT_SECONDARY) {
            this.mDisabledColor = COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorAiPaymentSecondaryDisabled);
            return;
        }
        if (typedArray == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.couiColorDisable});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        int resourceId2 = typedArray.getResourceId(9, 0);
        if (resourceId == 0 || resourceId != resourceId2) {
            this.mDisabledColor = typedArray.getColor(9, 0);
        } else {
            this.mDisabledColor = COUIContextUtil.getAttrColor(getContext(), R.attr.couiColorDisable);
        }
    }

    public final void applyBlurEffect() {
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = this.mMaskDrawable;
        if (cOUIMaskEffectDrawable != null) {
            cOUIMaskEffectDrawable.mEnablePressedState = !isBlurEffectEnabled();
        }
        COUIMaterialEffect cOUIMaterialEffect = COUIMaterialEffect.INSTANCE;
        if (!COUIEffectVersionUtil.isMaterialVersion() || this.mStyle == 0) {
            return;
        }
        ButtonType buttonTypeFromStyle = getButtonTypeFromStyle();
        boolean z = this.mIsDrawMaterialEffect;
        ButtonType buttonType = ButtonType.PRIMARY;
        ButtonType buttonType2 = ButtonType.SECONDARY;
        ButtonType buttonType3 = ButtonType.TRANSPARENT;
        if (z) {
            COUIMaterialEffect.setViewBlurEffect(this, COUIMaterialBlurEffect.BlurEffectType.TYPE_NO_EFFECT);
            boolean zIsBlurEffectEnabled = isBlurEffectEnabled();
            if (getButtonTypeFromStyle() == ButtonType.AI_PAYMENT) {
                int lightLevelDrawableColor = getLightLevelDrawableColor(getContext());
                this.mLowLevelDrawableColor = lightLevelDrawableColor;
                if (this.mAnimEnable) {
                    this.mDrawableColor = lightLevelDrawableColor;
                }
                adapterDisableColor(null);
            } else {
                boolean zIsCOUIDarkThemeOrNightMode = COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(getContext());
                ButtonType buttonType4 = ButtonType.AI_PAYMENT_SECONDARY;
                if (zIsBlurEffectEnabled) {
                    if (buttonTypeFromStyle == buttonType) {
                        int attrColor = COUIContextUtil.getAttrColor(R.attr.couiColorContainerTheme, 0, getContext());
                        setDrawableColor(Color.argb(255, Color.red(attrColor), Color.green(attrColor), Color.blue(attrColor)));
                    } else {
                        if (buttonTypeFromStyle == buttonType2 || buttonTypeFromStyle == buttonType4) {
                            setDrawableColor(Color.argb(zIsCOUIDarkThemeOrNightMode ? 51 : ThemeUtilsKt.OPACITY_65, Color.red(-1), Color.green(-1), Color.blue(-1)));
                        } else if (buttonTypeFromStyle == buttonType3) {
                            setDrawableColor(Color.argb(zIsCOUIDarkThemeOrNightMode ? 25 : 51, Color.red(-1), Color.green(-1), Color.blue(-1)));
                        }
                    }
                } else if (buttonTypeFromStyle == buttonType) {
                    setDrawableColor(COUIContextUtil.getAttrColor(R.attr.couiColorContainerTheme, 0, getContext()));
                } else if (buttonTypeFromStyle == buttonType2) {
                    setDrawableColor(getSecondaryCompositeColors(getContext()));
                } else if (buttonTypeFromStyle == buttonType4) {
                    int lightLevelDrawableColor2 = getLightLevelDrawableColor(getContext());
                    this.mLowLevelDrawableColor = lightLevelDrawableColor2;
                    if (this.mAnimEnable) {
                        this.mDrawableColor = lightLevelDrawableColor2;
                    }
                } else if (buttonTypeFromStyle == buttonType3) {
                    setDrawableColor(getContext().getResources().getColor(R.color.coui_button_translate_color));
                }
                if (buttonTypeFromStyle == buttonType4) {
                    adapterDisableColor(null);
                }
            }
        } else {
            if (buttonTypeFromStyle == ButtonType.UNKNOWN) {
                COUIMaterialEffect.setViewBlurEffect(this, COUIMaterialBlurEffect.BlurEffectType.TYPE_NO_EFFECT);
                return;
            }
            if (!isBlurEffectEnabled()) {
                COUIMaterialEffect.setViewBlurEffect(this, COUIMaterialBlurEffect.BlurEffectType.TYPE_NO_EFFECT);
            } else if (buttonTypeFromStyle == buttonType) {
                COUIMaterialThemeBlurEffect.Companion.setViewBlurEffect(this, isEnabled() ? COUIMaterialThemeBlurEffect.ThemeBlurEffectType.TYPE_CONTENT_PRIMARY_BUTTON : COUIMaterialThemeBlurEffect.ThemeBlurEffectType.TYPE_CONTENT_DISABLED_PRIMARY_BUTTON);
            } else if (buttonTypeFromStyle == buttonType2) {
                COUIMaterialEffect.setViewBlurEffect(this, COUIMaterialBlurEffect.BlurEffectType.TYPE_CONTENT_SECONDARY_BUTTON);
            } else if (buttonTypeFromStyle == buttonType3) {
                COUIMaterialEffect.setViewBlurEffect(this, COUIMaterialBlurEffect.BlurEffectType.TYPE_CONTENT_TRANSPARENT_BUTTON);
            }
        }
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        if (com.coui.appcompat.COUIMaterialStateManager.MATERIAL_FEATURE_ENABLE != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
    
        if (r0 == 6) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applyCausticShadowEffect() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.button.COUIButton.applyCausticShadowEffect():void");
    }

    public final void applySpotlightEffect() {
        ButtonType buttonTypeFromStyle = getButtonTypeFromStyle();
        if (buttonTypeFromStyle == ButtonType.UNKNOWN) {
            return;
        }
        setSpotLightEffectAttrs(buttonTypeFromStyle == ButtonType.PRIMARY || buttonTypeFromStyle == ButtonType.AI_PAYMENT);
    }

    public final void applyStrokeEffect() {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable;
        COUIMaterialEffect cOUIMaterialEffect = COUIMaterialEffect.INSTANCE;
        if (!COUIEffectVersionUtil.isMaterialVersion() || this.mStyle == 0) {
            return;
        }
        updateStrokeCorner(getWidth(), getHeight());
        ButtonType buttonTypeFromStyle = getButtonTypeFromStyle();
        boolean z = this.mIsDrawMaterialEffect;
        ButtonType buttonType = ButtonType.AI_PAYMENT_SECONDARY;
        ButtonType buttonType2 = ButtonType.SECONDARY;
        ButtonType buttonType3 = ButtonType.AI_PAYMENT;
        ButtonType buttonType4 = ButtonType.PRIMARY;
        if (z) {
            if (z && isStrokeEffectEnabled()) {
                boolean zIsEnabled = isEnabled();
                COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeParamsByType = (buttonTypeFromStyle == buttonType4 || buttonTypeFromStyle == buttonType3) ? !zIsEnabled ? COUIMaterialEffect.getStrokeParamsByType(getContext(), COUIMaterialStrokeEffect.StrokeEffectType.TYPE_CONTENT_CAPSULE_DISABLED_4) : COUIMaterialEffect.getStrokeParamsByType(getContext(), COUIMaterialStrokeEffect.StrokeEffectType.TYPE_CONTENT_CAPSULE_4) : (buttonTypeFromStyle == buttonType2 || buttonTypeFromStyle == buttonType) ? !zIsEnabled ? COUIMaterialEffect.getStrokeParamsByType(getContext(), COUIMaterialStrokeEffect.StrokeEffectType.TYPE_CONTENT_CAPSULE_DISABLED_5) : COUIMaterialEffect.getStrokeParamsByType(getContext(), COUIMaterialStrokeEffect.StrokeEffectType.TYPE_CONTENT_CAPSULE_5) : buttonTypeFromStyle == ButtonType.TRANSPARENT ? !zIsEnabled ? COUIMaterialEffect.getStrokeParamsByType(getContext(), COUIMaterialStrokeEffect.StrokeEffectType.TYPE_CONTENT_CAPSULE_DISABLED_6) : COUIMaterialEffect.getStrokeParamsByType(getContext(), COUIMaterialStrokeEffect.StrokeEffectType.TYPE_CONTENT_CAPSULE_6) : null;
                boolean zIsCOUIDarkThemeOrNightMode = COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(getContext());
                if (strokeParamsByType != null && (cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable) != null) {
                    cOUIShadowEdgeDrawable.setDrawableEnabled(true).setEdgeEnable(true).setShadowEnable(true).setEdgeStyle(IShadowEdgeEffect.EdgeStyle.EDGE_STYLE_0).setShadowStyle(IShadowEdgeEffect.ShadowStyle.SHADOW_STYLE_0).setLineAlpha(strokeParamsByType.getEdgeAlpha()).setLineAngle(strokeParamsByType.getEdgeAngle()).setLineWidth(strokeParamsByType.getEdgeWidth(getContext())).setFadeAlpha(strokeParamsByType.getShadowFadeIn(), strokeParamsByType.getShadowFadeOut()).setFadeWidthScale(strokeParamsByType.getShadowFadeScale()).setIsDarkMode(zIsCOUIDarkThemeOrNightMode).setCornerType(2).setWeight(2.0f);
                }
            } else {
                COUIShadowEdgeDrawable cOUIShadowEdgeDrawable2 = this.mShadowEdgeDrawable;
                if (cOUIShadowEdgeDrawable2 != null) {
                    cOUIShadowEdgeDrawable2.setEdgeEnable(false).setShadowEnable(false);
                    this.mShadowEdgeDrawable.setDrawableEnabled(false);
                }
            }
            clearMaterialShadowEdgeCornerAndStroke();
        } else if (buttonTypeFromStyle == ButtonType.UNKNOWN) {
            clearMaterialShadowEdgeCornerAndStroke();
            return;
        } else if (isStrokeEffectEnabled()) {
            COUIMaterialEffect.setViewStrokeEffect(this, (buttonTypeFromStyle == buttonType4 || buttonTypeFromStyle == buttonType3) ? isEnabled() ? COUIMaterialStrokeEffect.StrokeEffectType.TYPE_CONTENT_CAPSULE_1 : COUIMaterialStrokeEffect.StrokeEffectType.TYPE_CONTENT_CAPSULE_DISABLED_1 : (buttonTypeFromStyle == buttonType2 || buttonTypeFromStyle == buttonType) ? isEnabled() ? COUIMaterialStrokeEffect.StrokeEffectType.TYPE_CONTENT_CAPSULE_2 : COUIMaterialStrokeEffect.StrokeEffectType.TYPE_CONTENT_CAPSULE_DISABLED_2 : isEnabled() ? COUIMaterialStrokeEffect.StrokeEffectType.TYPE_CONTENT_CAPSULE_3 : COUIMaterialStrokeEffect.StrokeEffectType.TYPE_CONTENT_CAPSULE_DISABLED_3);
        } else {
            clearMaterialShadowEdgeCornerAndStroke();
        }
        invalidate();
    }

    public final void clearMaterialShadowEdgeCornerAndStroke() {
        COUIMaterialEffect cOUIMaterialEffect = COUIMaterialEffect.INSTANCE;
        if (COUIEffectVersionUtil.isMaterialVersion() && this.mIsDrawMaterialEffect) {
            COUIMaterialEffect.setCornerParams(this, null);
            COUIMaterialEffect.setViewStrokeEffect(this, COUIMaterialStrokeEffect.StrokeEffectType.TYPE_NO_EFFECT);
        }
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (isEnabled() && motionEvent.getActionMasked() == 9) {
            this.mMaskDrawable.setHoverEntered();
        }
        if (motionEvent.getActionMasked() == 10) {
            this.mMaskDrawable.setHoverExited();
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        COUITouchMotionAnimator cOUITouchMotionAnimator;
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (zDispatchTouchEvent && (cOUITouchMotionAnimator = this.mTouchMotionAnimator) != null) {
            cOUITouchMotionAnimator.handleTouchEvent(motionEvent);
        }
        return zDispatchTouchEvent;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        updateRoundRectPath();
        super.draw(canvas);
        if (!isSpotlightEffectEnabled() || this.mSpotLightDrawable == null) {
            return;
        }
        canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        canvas.clipPath(this.mBackgroundPath);
        this.mSpotLightDrawable.draw(canvas);
        canvas.translate(-getScrollX(), -getScrollY());
        canvas.restore();
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = this.mMaskDrawable;
        if (cOUIMaskEffectDrawable != null) {
            cOUIMaskEffectDrawable.setState(getDrawableState());
        }
        COUIStrokeDrawable cOUIStrokeDrawable = this.mStrokeDrawable;
        if (cOUIStrokeDrawable != null) {
            cOUIStrokeDrawable.setState(getDrawableState());
        }
    }

    public String getDescText() {
        return this.mDescText;
    }

    public int getDrawableColor() {
        return this.mDrawableColor;
    }

    public float getDrawableRadius() {
        Rect rect = this.mTmpRect;
        if (this.mRadius < 0.0f && supportAddOnSmoothRound()) {
            return rect.height() / 2.0f;
        }
        float f = this.mRadius;
        return f < 0.0f ? (rect.height() / 2.0f) - this.mRadiusOffset : f;
    }

    public final int getLightLevelDrawableColor(Context context) {
        int iOrdinal = getButtonTypeFromStyle().ordinal();
        if (iOrdinal == 0) {
            return COUIContextUtil.getAttrColor(context, R.attr.couiColorContainerTheme);
        }
        if (iOrdinal == 1) {
            return getSecondaryCompositeColors(context);
        }
        if (iOrdinal == 2) {
            return COUIContextUtil.getAttrColor(context, R.color.coui_button_translate_color_lightOS);
        }
        if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                return 0;
            }
            return COUIContextUtil.getAttrColor(context, R.attr.couiColorAiPaymentSecondary);
        }
        if (shouldUsePopupGradientRadial()) {
            return 0;
        }
        return COUIContextUtil.getAttrColor(context, R.attr.couiColorAiPaymentPrimary);
    }

    public int getMeasureMaxHeight() {
        return this.mButtonMaxHeight;
    }

    public int getMeasureMaxWidth() {
        return this.mButtonMaxWidth;
    }

    public int getRoundType() {
        return this.mRoundType;
    }

    public final int getSecondaryCompositeColors(Context context) {
        int attrColor = COUIContextUtil.getAttrColor(context, R.attr.couiColorContainer8);
        COUIMaterialEffect cOUIMaterialEffect = COUIMaterialEffect.INSTANCE;
        if (COUIEffectVersionUtil.isMaterialVersion() || !this.mIsDrawMaterialEffect) {
            return ColorUtils.compositeColors(attrColor, this.mHasSecondaryElevatedColor ? this.mSecondaryElevatedColor : COUIContextUtil.getAttrColor(context, R.attr.couiColorBackgroundElevated));
        }
        return attrColor;
    }

    @Override // android.view.View
    public int getSolidColor() {
        return (this.mAnimEnable && this.mAnimType == 1) ? getAnimatorColor() : super.getSolidColor();
    }

    public float getStrokeWidth() {
        return this.mStrokeWidth;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        return isDescType() ? this.mText : super.getText();
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
        invalidate();
    }

    public final boolean isBlurEffectEnabled() {
        if (this.mUseMaterialEffectAttr == MaterialEffectState.FORCE_ENABLE.getValue()) {
            return true;
        }
        return (this.mUseMaterialEffectAttr == MaterialEffectState.FORCE_DISABLE.getValue() || !this.mBlurEffectEnabled || getButtonTypeFromStyle() == ButtonType.UNKNOWN) ? false : true;
    }

    public final boolean isDescType() {
        return (!this.mIsDescType || TextUtils.isEmpty(this.mText) || TextUtils.isEmpty(this.mDescText)) ? false : true;
    }

    public final boolean isSpotlightEffectEnabled() {
        if (this.mUseMaterialEffectAttr == MaterialEffectState.FORCE_ENABLE.getValue()) {
            COUIMaterialStateManager.INSTANCE.getClass();
            return COUIMaterialStateManager.MATERIAL_FEATURE_ENABLE;
        }
        if (this.mUseMaterialEffectAttr != MaterialEffectState.FORCE_DISABLE.getValue() && this.mSpotLightEffectEnabled && getButtonTypeFromStyle() != ButtonType.UNKNOWN) {
            COUIMaterialStateManager.INSTANCE.getClass();
            if (COUIMaterialStateManager.MATERIAL_FEATURE_ENABLE) {
                return true;
            }
        }
        return false;
    }

    public final boolean isStrokeEffectEnabled() {
        if (this.mUseMaterialEffectAttr == MaterialEffectState.FORCE_ENABLE.getValue()) {
            return true;
        }
        return (this.mUseMaterialEffectAttr == MaterialEffectState.FORCE_DISABLE.getValue() || !this.mShadowEdgeEffectEnabled || getButtonTypeFromStyle() == ButtonType.UNKNOWN) ? false : true;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        COUIMaterialStateManager.INSTANCE.addOnMaterialStateChangedListener(this);
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable;
        if (cOUIShadowEdgeDrawable != null) {
            cOUIShadowEdgeDrawable.setCallback(this);
        }
        if (!isSpotlightEffectEnabled() || this.mSpotLightDrawable == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLightDrawable;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.setBounds(0, 0, width, height);
        }
        this.mSpotLightDrawable.setCallback(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        applyBlurEffect();
        applyStrokeEffect();
        applySpotlightEffect();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        COUIMaterialStateManager.INSTANCE.removeOnMaterialStateChangedListener(this);
        COUITouchMotionAnimator cOUITouchMotionAnimator = this.mTouchMotionAnimator;
        if (cOUITouchMotionAnimator != null) {
            cOUITouchMotionAnimator.reset(false);
        }
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable;
        if (cOUIShadowEdgeDrawable != null) {
            cOUIShadowEdgeDrawable.setCallback(null);
        }
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLightDrawable;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.setCallback(null);
            this.mSpotLightDrawable.cancel();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        float fWidth;
        float fHeight;
        RadialGradient radialGradient;
        if ((!isBlurEffectEnabled() || this.mIsDrawMaterialEffect) && this.mAnimEnable) {
            int iSave = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            this.mFillPaint.setStyle(Paint.Style.FILL);
            this.mFillPaint.setAntiAlias(true);
            canvas.clipPath(this.mBackgroundPath);
            ButtonType buttonTypeFromStyle = getButtonTypeFromStyle();
            ButtonType buttonType = ButtonType.AI_PAYMENT;
            int i = 0;
            if (buttonTypeFromStyle == buttonType && shouldUsePopupGradientRadial()) {
                RectF rectF = this.mTmpRectF;
                Paint paint = this.mFillPaint;
                Context context = getContext();
                boolean zIsEnabled = isEnabled();
                PopupGradientBackgroundHelper.GradientParams gradientParams = this.mPopupGradientParams;
                boolean zIsCOUIDarkThemeOrNightMode = COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context);
                int[] iArr = gradientParams.enabledColors;
                int[] iArr2 = PopupGradientBackgroundHelper.LIGHT_COLOR_STOPS;
                int[] iArr3 = PopupGradientBackgroundHelper.DARK_COLOR_STOPS;
                if (iArr == null || gradientParams.dark != zIsCOUIDarkThemeOrNightMode) {
                    int[] iArr4 = zIsCOUIDarkThemeOrNightMode ? iArr3 : iArr2;
                    gradientParams.enabledColors = iArr4;
                    gradientParams.disabledColors = new int[iArr4.length];
                    while (true) {
                        int[] iArr5 = gradientParams.enabledColors;
                        if (i >= iArr5.length) {
                            break;
                        }
                        int[] iArr6 = gradientParams.disabledColors;
                        int i2 = iArr5[i];
                        int i3 = i;
                        iArr6[i3] = Color.argb((int) (Color.alpha(i2) * 0.3f), Color.red(i2), Color.green(i2), Color.blue(i2));
                        i = i3 + 1;
                    }
                    gradientParams.gradient = null;
                }
                int[] iArr7 = zIsEnabled ? gradientParams.enabledColors : gradientParams.disabledColors;
                int iWidth = (int) rectF.width();
                int iHeight = (int) rectF.height();
                if (gradientParams.gradient == null || gradientParams.width != iWidth || gradientParams.height != iHeight || gradientParams.dark != zIsCOUIDarkThemeOrNightMode || gradientParams.colors != iArr7 || gradientParams.localMatrix == null) {
                    int[] iArr8 = zIsCOUIDarkThemeOrNightMode ? iArr3 : iArr2;
                    float[] fArr = zIsCOUIDarkThemeOrNightMode ? PopupGradientBackgroundHelper.DARK_RADIAL_STOPS : PopupGradientBackgroundHelper.LIGHT_RADIAL_STOPS;
                    Matrix matrix = gradientParams.localMatrix;
                    float fWidth2 = rectF.width() * 0.5f;
                    float fHeight2 = rectF.top;
                    if (zIsCOUIDarkThemeOrNightMode) {
                        fWidth = rectF.width() * 0.80444443f;
                        fHeight = rectF.height() * 1.0f;
                    } else {
                        fHeight2 += rectF.height() * (-0.11321429f);
                        fWidth = rectF.width() * 1.0951731f;
                        fHeight = rectF.height() * 1.3613929f;
                    }
                    float f = fHeight2;
                    float f2 = fHeight;
                    RadialGradient radialGradient2 = new RadialGradient(fWidth2, f, f2, iArr8, fArr, Shader.TileMode.CLAMP);
                    float f3 = fWidth / f2;
                    if (f3 != 1.0f) {
                        if (matrix == null) {
                            matrix = new Matrix();
                        }
                        matrix.reset();
                        matrix.setScale(f3, 1.0f, fWidth2, f);
                        radialGradient = radialGradient2;
                        radialGradient.setLocalMatrix(matrix);
                    } else {
                        radialGradient = radialGradient2;
                    }
                    gradientParams.gradient = radialGradient;
                    gradientParams.width = iWidth;
                    gradientParams.height = iHeight;
                    gradientParams.dark = zIsCOUIDarkThemeOrNightMode;
                    gradientParams.colors = iArr7;
                    gradientParams.localMatrix = new Matrix();
                }
                paint.setShader(gradientParams.gradient);
                canvas.drawRect(rectF, paint);
                paint.setShader(null);
            } else {
                int i4 = this.mAnimType;
                Paint paint2 = this.mFillPaint;
                if (i4 == 1) {
                    paint2.setColor(isEnabled() ? this.mDrawableColor : this.mDisabledColor);
                    canvas.drawRect(this.mTmpRectF, this.mFillPaint);
                } else {
                    paint2.setColor(0);
                    canvas.drawRect(this.mTmpRectF, this.mFillPaint);
                }
            }
            if (this.mAnimType != 1 && getButtonTypeFromStyle() != buttonType) {
                this.mFillPaint.setColor(isEnabled() ? this.mStrokeColor : this.mDisabledColor);
                this.mFillPaint.setStrokeWidth(this.mStrokeWidth * 2.0f);
                this.mFillPaint.setStyle(Paint.Style.STROKE);
                canvas.drawPath(this.mBackgroundPath, this.mFillPaint);
            }
            canvas.restoreToCount(iSave);
        }
        int iSave2 = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        this.mMaskDrawable.draw(canvas);
        this.mStrokeDrawable.draw(canvas);
        canvas.restoreToCount(iSave2);
        super.onDraw(canvas);
        if (this.mIsDrawMaterialEffect && isStrokeEffectEnabled() && this.mShadowEdgeDrawable != null) {
            canvas.translate(getScrollX(), getScrollY());
            this.mShadowEdgeDrawable.draw(canvas);
            canvas.translate(-getScrollX(), -getScrollY());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        COUIStrokeDrawable cOUIStrokeDrawable = this.mStrokeDrawable;
        if (z) {
            cOUIStrokeDrawable.setFocusEntered();
            this.mMaskDrawable.setFocusEntered();
        } else {
            cOUIStrokeDrawable.setFocusExited();
            this.mMaskDrawable.setFocusExited();
        }
        ViewParent parent = getParent();
        if (this.mAnimType == 1 && (parent instanceof ViewGroup) && !((ViewGroup) parent).getClipChildren()) {
            COUILog.w("COUIButton", "Button parent view should set clip children false to make drawing focused stroke effect works.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mTmpRect.right = getWidth();
        this.mTmpRect.bottom = getHeight();
        this.mTmpRectF.set(this.mTmpRect);
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final void onMaterialStateChange(int i, boolean z) throws Resources.NotFoundException {
        if (i == 1) {
            this.mShadowEdgeEffectEnabled = z;
            applyStrokeEffect();
            return;
        }
        if (i == 2) {
            this.mBlurEffectEnabled = z;
            applyBlurEffect();
        } else if (i == 4) {
            this.mSpotLightEffectEnabled = z;
            applySpotlightEffect();
        } else if (i == 8) {
            this.mCausticShadowEffectEnabled = z;
            applyCausticShadowEffect();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r4, int r5) {
        /*
            r3 = this;
            int r0 = android.view.View.MeasureSpec.getSize(r4)
            r3.mButtonMaxWidth = r0
            int r0 = android.view.View.MeasureSpec.getSize(r5)
            r3.mButtonMaxHeight = r0
            android.view.View.MeasureSpec.getMode(r5)
            int r0 = android.view.View.MeasureSpec.getMode(r4)
            boolean r1 = r3.mNeedLimitMaxWidth
            if (r1 == 0) goto L32
            if (r0 == 0) goto L32
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            if (r0 == 0) goto L32
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            int r1 = r3.mButtonMaxWidth
            int r2 = r3.mMaxSingleLargeWidth
            if (r1 <= r2) goto L32
            r0.width = r2
            r0 = 1073741824(0x40000000, float:2.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            goto L33
        L32:
            r0 = 0
        L33:
            if (r0 == 0) goto L36
            r4 = r0
        L36:
            super.onMeasure(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.button.COUIButton.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (isDescType()) {
            setText(this.mText);
        }
        COUITouchMotionAnimator cOUITouchMotionAnimator = this.mTouchMotionAnimator;
        if (cOUITouchMotionAnimator != null) {
            cOUITouchMotionAnimator.onSizeChange(i, i2);
        }
        updateStrokeCorner(i, i2);
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLightDrawable;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.setBounds(0, 0, i, i2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable;
        if (isSpotlightEffectEnabled() && (cOUISpotLightEffectDrawable = this.mSpotLightDrawable) != null) {
            cOUISpotLightEffectDrawable.onTouchEvent(motionEvent);
        }
        if (isEnabled() && this.mAnimEnable) {
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.mIsNeedVibrate) {
                    performHapticFeedback(302);
                }
                this.mMaskDrawable.setTouchEntered();
                this.mStateEffectBackground.setTouched(true);
            } else if (action == 1 || action == 3) {
                if (this.mIsNeedVibrate) {
                    performHapticFeedback(302);
                }
                this.mMaskDrawable.setTouchExited();
                this.mStateEffectBackground.setTouched(false);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAnimEnable(boolean z) {
        this.mAnimEnable = z;
    }

    public void setAnimType(int i) {
        this.mAnimType = i;
        if (i == 1 || i == 0) {
            this.mMaskDrawable.setDrawableEnabled(true);
            this.mMaskDrawable.setMaskType(0);
            this.mStrokeDrawable.setDrawableEnabled(true);
            this.mRippleBackgroundDrawable.setDrawableEnabled(false);
        } else if (i == 2) {
            this.mMaskDrawable.setDrawableEnabled(true);
            this.mMaskDrawable.setMaskType(1);
            this.mStrokeDrawable.setDrawableEnabled(false);
            this.mRippleBackgroundDrawable.setDrawableEnabled(false);
        }
        updateRoundRectPath();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        COUIStateEffectDrawable cOUIStateEffectDrawable = this.mStateEffectBackground;
        if (cOUIStateEffectDrawable == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            cOUIStateEffectDrawable.setViewBackground(new ColorDrawable(0));
        } else {
            cOUIStateEffectDrawable.setViewBackground(drawable);
        }
    }

    public void setButtonType(ButtonType buttonType) throws Resources.NotFoundException {
        this.mButtonType = buttonType.getValue();
        int lightLevelDrawableColor = getLightLevelDrawableColor(getContext());
        this.mLowLevelDrawableColor = lightLevelDrawableColor;
        if (this.mAnimEnable) {
            this.mDrawableColor = lightLevelDrawableColor;
        }
        adapterDisableColor(null);
        applyBlurEffect();
        applyStrokeEffect();
        applySpotlightEffect();
        applyCausticShadowEffect();
    }

    public void setCausticShadow(int i) throws Resources.NotFoundException {
        this.mShadowLevel = i;
        applyCausticShadowEffect();
    }

    public void setDescText(String str) {
        this.mDescText = str;
        if (isDescType()) {
            setText(getText());
        }
    }

    public void setDisabledColor(int i) {
        this.mDisabledColor = i;
    }

    public void setDrawableColor(int i) {
        this.mDrawableColor = i;
    }

    public void setDrawableRadius(int i) {
        this.mRadius = i;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        boolean z2 = false;
        boolean z3 = z != isEnabled();
        if (z3 && isDescType()) {
            setText(this.mText);
        }
        COUITouchMotionAnimator cOUITouchMotionAnimator = this.mTouchMotionAnimator;
        if (cOUITouchMotionAnimator != null && z3) {
            if (z) {
                if (COUITouchMotionAnimator.DEBUG) {
                    cOUITouchMotionAnimator.getClass();
                    Log.d("TouchMotionAnimator", "enable");
                }
                cOUITouchMotionAnimator.mIsDisabled = false;
                COUITouchMotionAnimator rubberEnable = this.mTouchMotionAnimator.setDeformationEnable(z).setRubberEnable(z);
                if (z && this.mScaleEnable) {
                    z2 = true;
                }
                rubberEnable.setPressScaleEnable(z2);
            } else {
                if (COUITouchMotionAnimator.DEBUG) {
                    cOUITouchMotionAnimator.getClass();
                    Log.d("TouchMotionAnimator", "disable");
                }
                cOUITouchMotionAnimator.mIsDisabled = true;
                this.mTouchMotionAnimator.reset(true);
            }
        }
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = this.mSpotLightDrawable;
        if (cOUISpotLightEffectDrawable != null) {
            cOUISpotLightEffectDrawable.setEnabled(z);
        }
        super.setEnabled(z);
        applyBlurEffect();
        applyStrokeEffect();
    }

    public void setIsDrawableMaterialEffect(boolean z) {
        if (this.mIsDrawMaterialEffect == z) {
            return;
        }
        this.mIsDrawMaterialEffect = z;
        applyBlurEffect();
        applyStrokeEffect();
        if (getButtonTypeFromStyle() == ButtonType.AI_PAYMENT || getButtonTypeFromStyle() == ButtonType.AI_PAYMENT_SECONDARY) {
            return;
        }
        int lightLevelDrawableColor = getLightLevelDrawableColor(getContext());
        this.mLowLevelDrawableColor = lightLevelDrawableColor;
        if (this.mAnimEnable && lightLevelDrawableColor != 0) {
            this.mDrawableColor = lightLevelDrawableColor;
        }
        adapterDisableColor(null);
    }

    public void setIsNeedVibrate(boolean z) {
        this.mIsNeedVibrate = z;
    }

    public void setLimitHeight(boolean z) {
    }

    public void setMaxBrightness(int i) {
    }

    @Override // android.widget.TextView
    public void setMinHeight(int i) {
        int dimensionPixelSize;
        if (isDescType() && i < (dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.coui_btn_large_height_min))) {
            i = dimensionPixelSize;
        }
        super.setMinHeight(i);
    }

    public void setNeedLimitMaxWidth(boolean z) {
        this.mNeedLimitMaxWidth = z;
    }

    public void setOnSizeChangeListener(OnSizeChangeListener onSizeChangeListener) {
    }

    public void setOnTextChangeListener(OnTextChangeListener onTextChangeListener) {
    }

    public void setRoundType(int i) {
        if (i != 0 && i != 1) {
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Invalid roundType"));
        } else if (this.mRoundType != i) {
            this.mRoundType = i;
            invalidate();
        }
    }

    public void setScaleEnable(boolean z) {
        this.mScaleEnable = z;
        COUITouchMotionAnimator cOUITouchMotionAnimator = this.mTouchMotionAnimator;
        if (cOUITouchMotionAnimator != null) {
            cOUITouchMotionAnimator.setPressScaleEnable(isEnabled() && z);
        }
    }

    public void setStrokeColor(int i) {
        this.mStrokeColor = i;
    }

    public void setStrokeWidth(float f) {
        this.mStrokeWidth = f;
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (!this.mIsDescType || TextUtils.isEmpty(charSequence) || TextUtils.isEmpty(this.mDescText)) {
            super.setText(charSequence, bufferType);
        } else {
            COUIButton$$ExternalSyntheticLambda1 cOUIButton$$ExternalSyntheticLambda1 = new COUIButton$$ExternalSyntheticLambda1();
            cOUIButton$$ExternalSyntheticLambda1.f$0 = this;
            cOUIButton$$ExternalSyntheticLambda1.f$1 = charSequence;
            cOUIButton$$ExternalSyntheticLambda1.f$2 = bufferType;
            VarHandle.storeStoreFence();
            post(cOUIButton$$ExternalSyntheticLambda1);
        }
        this.mText = charSequence == null ? null : charSequence.toString();
    }

    public final void setUseMaterialEffectAttr(MaterialEffectState materialEffectState, ButtonType buttonType) throws Resources.NotFoundException {
        this.mButtonType = buttonType.getValue();
        if (UIUtil.confirmLevelAnim(AnimLevel.MID_END)) {
            COUIMaterialStateManager cOUIMaterialStateManager = COUIMaterialStateManager.INSTANCE;
            cOUIMaterialStateManager.getClass();
            if (COUIMaterialStateManager.materialVersionCheck() && cOUIMaterialStateManager.checkThemeEnable(getContext())) {
                this.mUseMaterialEffectAttr = materialEffectState.getValue();
                applyBlurEffect();
                applyStrokeEffect();
                applySpotlightEffect();
                applyCausticShadowEffect();
            }
        }
    }

    public final boolean shouldUsePopupGradientRadial() {
        if (getButtonTypeFromStyle() != ButtonType.AI_PAYMENT || !isStrokeEffectEnabled()) {
            return false;
        }
        COUIMaterialEffect cOUIMaterialEffect = COUIMaterialEffect.INSTANCE;
        if (!COUIEffectVersionUtil.isMaterialVersion()) {
            return false;
        }
        COUIMaterialStateManager.INSTANCE.getClass();
        return COUIMaterialStateManager.MATERIAL_FEATURE_ENABLE;
    }

    public final boolean supportAddOnSmoothRound() {
        return RoundCornerUtil.getSmoothStyleType() == 1 && this.mRoundType == 0;
    }

    public final void updateRoundRectPath() {
        if (this.mRoundType == 1) {
            this.mBackgroundPath.reset();
            Path path = this.mBackgroundPath;
            RectF rectF = this.mTmpRectF;
            path.addRoundRect(rectF, getDrawableRadius(rectF), getDrawableRadius(this.mTmpRectF), Path.Direction.CCW);
            return;
        }
        if (!supportAddOnSmoothRound()) {
            COUIShapePath.getRoundRectPath(this.mBackgroundPath, this.mTmpRectF, getDrawableRadius());
            return;
        }
        if (COUIVersionUtil.getOSVersionCode() <= 37) {
            COUIShapePath.getSmoothRoundRectPath(this.mBackgroundPath, this.mTmpRectF, getDrawableRadius(), 0.0f);
            return;
        }
        float f = this.mRadius;
        Path path2 = this.mBackgroundPath;
        RectF rectF2 = this.mTmpRectF;
        if (f <= 0.0f) {
            COUIShapePath.getSmoothRoundRectPath(path2, rectF2, getDrawableRadius(), 1.0f);
        } else {
            COUIShapePath.getSmoothRoundRectPath(path2, rectF2, RoundCornerUtil.getRoundCornerForOS17(this.mRadius, getContext()), 3.0f);
        }
    }

    public final void updateStrokeCorner(int i, int i2) {
        COUIShadowEdgeDrawable cOUIShadowEdgeDrawable;
        this.mTmpRect.set(0, 0, i, i2);
        float f = this.mRadius;
        float f2 = ((f >= 0.0f && f != ((float) i2) / 2.0f) || i != i2) ? (!this.mAnimEnable || f < 0.0f || f == ((float) i2) / 2.0f) ? 1.0f : 3.0f : 2.0f;
        if (this.mIsDrawMaterialEffect && isStrokeEffectEnabled() && (cOUIShadowEdgeDrawable = this.mShadowEdgeDrawable) != null) {
            cOUIShadowEdgeDrawable.setCornerRadius(getDrawableRadius());
            this.mShadowEdgeDrawable.setWeight(f2);
            this.mShadowEdgeDrawable.setBounds(0, 0, i, i2);
        }
        COUIMaterialEffect cOUIMaterialEffect = COUIMaterialEffect.INSTANCE;
        if (COUIEffectVersionUtil.isMaterialVersion()) {
            if (this.mIsDrawMaterialEffect) {
                COUIMaterialEffect.setCornerParams(this, null);
                return;
            }
            OplusMaterialCornerParams cornerParams = getCornerParams();
            if (cornerParams != null) {
                cornerParams.setRadius(getDrawableRadius());
                cornerParams.setWeight(f2);
                COUIMaterialEffect.setCornerParams(this, cornerParams);
            }
        }
    }

    public final float getDrawableRadius(RectF rectF) {
        if (this.mRadius < 0.0f && supportAddOnSmoothRound()) {
            return rectF.height() / 2.0f;
        }
        float f = this.mRadius;
        return f < 0.0f ? (rectF.height() / 2.0f) - this.mRadiusOffset : f;
    }

    public void setUseMaterialEffectAttr(MaterialEffectState materialEffectState) throws Resources.NotFoundException {
        setUseMaterialEffectAttr(materialEffectState, ButtonType.UNKNOWN);
    }

    public COUIButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    public COUIButton(Context context) {
        this(context, null);
    }
}
