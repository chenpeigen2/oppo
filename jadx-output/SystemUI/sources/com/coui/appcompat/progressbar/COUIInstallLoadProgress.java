package com.coui.appcompat.progressbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ProgressBar;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import androidx.core.graphics.ColorUtils;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.tintimageview.COUITintUtil;
import com.oplus.graphics.OplusPathAdapter;
import com.support.progressbar.R$styleable;
import java.lang.invoke.VarHandle;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIInstallLoadProgress extends COUILoadProgress {
    public static final int[] mAttrArray = {R.attr.couiColorPrimary, R.attr.couiColorSecondary};
    public final String mApostrophe;
    public int mBtnTextColor;
    public boolean mBtnTextColorChanged;
    public ColorStateList mBtnTextColorStateList;
    public Bitmap mCircleLoadBitmap;
    public Paint mCirclePaint;
    public Bitmap mCirclePauseBitmap;
    public Bitmap mCircleReloadBitmap;
    public final float[] mColorHsl;
    public final int mColorPrimary;
    public final int mColorSecondary;
    public final int mColorWhite;
    public float mCurrentBrightness;
    public float mCurrentCircleRadius;
    public int mCurrentInBitmapAlpha;
    public int mCurrentOutBitmapAlpha;
    public final int mCurrentRoundBorderRadius;
    public int mDefaultCircleRadius;
    public final ColorStateList mDefaultTextColor;
    public int mDefaultTextSize;
    public int mDefaultWidth;
    public int mDisabledColor;
    public String mDownloadingContentDecrpition;
    public int mExpandOffsetX;
    public int mExpandOffsetY;
    public Paint.FontMetricsInt mFmi;
    public boolean mHasBrightness;
    public Paint mInBitmapPaint;
    public boolean mIsChangeTextColor;
    public boolean mIsNeedVibrate;
    public int mLoadStyle;
    public Locale mLocale;
    public float mMaxBrightness;
    public float mNarrowOffsetFont;
    public final COUIMoveEaseInterpolator mNormalAnimationInterpolator;
    public ValueAnimator mNormalAnimator;
    public final OplusPathAdapter mOplusPath;
    public Paint mOutBitmapPaint;
    public final COUIMoveEaseInterpolator mPressAnimationInterpolator;
    public ValueAnimator mPressedAnimator;
    public final float mRadiusOffset;
    public Paint mRoundRectPaint;
    public final Path mRoundRectPath;
    public int mSpace;
    public int mSurpassProgressColor;
    public int mTextColor;
    public int mTextPadding;
    public TextPaint mTextPaint;
    public String mTextView;
    public int mThemeColor;
    public ColorStateList mThemeColorStateList;
    public int mThemeSecondaryColor;
    public ColorStateList mThemeSecondaryColorStateList;
    public int mTouchModeHeight;
    public int mTouchModeWidth;
    public int mUserTextColor;
    public int mUserTextSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.progressbar.COUIInstallLoadProgress$2, reason: invalid class name */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUIInstallLoadProgress this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.mCurrentBrightness = ((Float) valueAnimator.getAnimatedValue("brightnessHolder")).floatValue();
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue("narrowHolderX")).floatValue();
                    float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue("narrowHolderY")).floatValue();
                    float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue("narrowHolderFont")).floatValue();
                    if (fFloatValue < this.this$0.getMeasuredWidth() * 0.005f && fFloatValue2 < this.this$0.getMeasuredHeight() * 0.005f) {
                        fFloatValue = this.this$0.getMeasuredWidth() * 0.005f;
                        fFloatValue2 = this.this$0.getMeasuredHeight() * 0.005f;
                    }
                    COUIInstallLoadProgress cOUIInstallLoadProgress = this.this$0;
                    cOUIInstallLoadProgress.mExpandOffsetX = (int) (fFloatValue + 0.5d);
                    cOUIInstallLoadProgress.mExpandOffsetY = (int) (fFloatValue2 + 0.5d);
                    cOUIInstallLoadProgress.mNarrowOffsetFont = fFloatValue3;
                    cOUIInstallLoadProgress.updateRoundRectPath$1();
                    this.this$0.invalidate();
                    break;
                case 1:
                    this.this$0.mCurrentCircleRadius = ((Float) valueAnimator.getAnimatedValue("circleRadiusHolder")).floatValue();
                    this.this$0.mCurrentBrightness = ((Float) valueAnimator.getAnimatedValue("circleBrightnessHolder")).floatValue();
                    this.this$0.invalidate();
                    break;
                case 2:
                    this.this$0.mCurrentBrightness = ((Float) valueAnimator.getAnimatedValue("brightnessHolder")).floatValue();
                    float fFloatValue4 = ((Float) valueAnimator.getAnimatedValue("narrowHolderX")).floatValue();
                    float fFloatValue5 = ((Float) valueAnimator.getAnimatedValue("narrowHolderY")).floatValue();
                    this.this$0.mNarrowOffsetFont = ((Float) valueAnimator.getAnimatedValue("narrowHolderFont")).floatValue();
                    COUIInstallLoadProgress cOUIInstallLoadProgress2 = this.this$0;
                    cOUIInstallLoadProgress2.mExpandOffsetX = (int) (fFloatValue4 + 0.5d);
                    cOUIInstallLoadProgress2.mExpandOffsetY = (int) (fFloatValue5 + 0.5d);
                    cOUIInstallLoadProgress2.updateRoundRectPath$1();
                    this.this$0.invalidate();
                    break;
                default:
                    this.this$0.mCurrentCircleRadius = ((Float) valueAnimator.getAnimatedValue("circleRadiusHolder")).floatValue();
                    this.this$0.mCurrentBrightness = ((Float) valueAnimator.getAnimatedValue("circleBrightnessHolder")).floatValue();
                    this.this$0.mCurrentInBitmapAlpha = ((Integer) valueAnimator.getAnimatedValue("circleInAlphaHolder")).intValue();
                    this.this$0.mCurrentOutBitmapAlpha = ((Integer) valueAnimator.getAnimatedValue("circleOutAlphaHolder")).intValue();
                    this.this$0.invalidate();
                    break;
            }
        }
    }

    public COUIInstallLoadProgress(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.mTextPaint = null;
        this.mUserTextSize = 0;
        this.mTextPadding = 0;
        this.mApostrophe = null;
        this.mFmi = null;
        this.mCurrentRoundBorderRadius = 0;
        this.mRoundRectPaint = null;
        this.mSpace = 0;
        this.mIsChangeTextColor = false;
        Path path = new Path();
        this.mRoundRectPath = path;
        this.mDefaultCircleRadius = 0;
        this.mCurrentCircleRadius = 0.0f;
        this.mCurrentInBitmapAlpha = 255;
        this.mCurrentOutBitmapAlpha = 0;
        this.mCirclePaint = null;
        this.mInBitmapPaint = null;
        this.mOutBitmapPaint = null;
        this.mLoadStyle = 0;
        this.mBtnTextColorChanged = false;
        this.mCurrentBrightness = 1.0f;
        this.mUserTextColor = -1;
        this.mExpandOffsetY = 0;
        this.mExpandOffsetX = 0;
        this.mNarrowOffsetFont = 1.0f;
        this.mColorHsl = new float[3];
        setForceDarkAllowed(false);
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(mAttrArray);
        this.mColorPrimary = typedArrayObtainStyledAttributes.getColor(0, 0);
        this.mColorSecondary = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.mLocale = Locale.getDefault();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadProgress, i, i2);
        this.mColorWhite = getResources().getColor(R.color.coui_install_load_progress_text_color_in_progress);
        this.mSurpassProgressColor = getResources().getColor(R.color.coui_install_load_progress_text_color_in_progress);
        this.mIsNeedVibrate = typedArrayObtainStyledAttributes2.getBoolean(9, false);
        Drawable drawable = typedArrayObtainStyledAttributes2.getDrawable(0);
        if (drawable != null) {
            setButtonDrawable(drawable);
        }
        setState(typedArrayObtainStyledAttributes2.getInteger(4, 0));
        typedArrayObtainStyledAttributes2.recycle();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.coui_install_download_progress_textsize);
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInstallLoadProgress, i, i2);
        setLoadStyle(typedArrayObtainStyledAttributes3.getInteger(8, 0));
        typedArrayObtainStyledAttributes3.getDrawable(2);
        this.mTouchModeHeight = typedArrayObtainStyledAttributes3.getDimensionPixelSize(6, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes3.getDimensionPixelOffset(7, 0);
        this.mTouchModeWidth = dimensionPixelOffset;
        this.mDefaultWidth = getDefaultSize(dimensionPixelOffset, false);
        this.mMaxBrightness = typedArrayObtainStyledAttributes3.getFloat(0, 0.8f);
        this.mDisabledColor = typedArrayObtainStyledAttributes3.getColor(12, 0);
        this.mPressAnimationInterpolator = new COUIMoveEaseInterpolator();
        this.mNormalAnimationInterpolator = new COUIMoveEaseInterpolator();
        int i3 = this.mLoadStyle;
        if (i3 != 2) {
            if (i3 == 1) {
                this.mCurrentRoundBorderRadius = getResources().getDimensionPixelSize(R.dimen.coui_install_download_progress_round_border_radius);
            } else {
                this.mCurrentRoundBorderRadius = getResources().getDimensionPixelSize(R.dimen.coui_install_download_progress_round_border_radius_small);
                if (!"zh".equalsIgnoreCase(this.mLocale.getLanguage())) {
                    int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.coui_install_download_progress_width_in_foreign_language);
                    this.mTouchModeWidth += dimensionPixelSize2;
                    this.mDefaultWidth += dimensionPixelSize2;
                }
            }
            this.mDefaultTextColor = typedArrayObtainStyledAttributes3.getColorStateList(1);
            this.mTextPadding = typedArrayObtainStyledAttributes3.getDimensionPixelOffset(3, 0);
            this.mTextView = typedArrayObtainStyledAttributes3.getString(5);
            this.mDefaultTextSize = typedArrayObtainStyledAttributes3.getDimensionPixelSize(4, dimensionPixelSize);
            this.mDefaultTextSize = (int) COUIChangeTextUtil.getSuitableFontSize(this.mDefaultTextSize, getResources().getConfiguration().fontScale, 2);
            this.mApostrophe = getResources().getString(R.string.coui_install_load_progress_apostrophe);
        } else {
            this.mCurrentRoundBorderRadius = getResources().getDimensionPixelSize(R.dimen.coui_install_download_progress_circle_round_border_radius);
        }
        setThemeColorStateList(typedArrayObtainStyledAttributes3.getColorStateList(9));
        setThemeSecondaryColorStateList(typedArrayObtainStyledAttributes3.getColorStateList(10));
        setBtnTextColorStateList(typedArrayObtainStyledAttributes3.getColorStateList(11));
        typedArrayObtainStyledAttributes3.recycle();
        this.mRadiusOffset = getResources().getDimension(R.dimen.coui_install_download_progress_round_border_radius_offset);
        if (RoundCornerUtil.getSmoothStyleType() == 1) {
            this.mOplusPath = new OplusPathAdapter(path, 1);
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.progressbar.COUIInstallLoadProgress.1
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    outline.setPath(COUIInstallLoadProgress.this.mRoundRectPath);
                }
            });
            setClipToOutline(true);
        }
        init$15();
    }

    public final void addApostrophe() {
        int iLastIndexOf;
        int i = this.mDefaultWidth;
        String strSubstring = this.mTextView;
        int iBreakText = this.mTextPaint.breakText(strSubstring, true, i, null);
        if (iBreakText != 0 && iBreakText != strSubstring.length()) {
            strSubstring = strSubstring.substring(0, iBreakText - 1);
        }
        if (strSubstring.length() <= 0 || strSubstring.length() >= this.mTextView.length()) {
            return;
        }
        int iBreakText2 = this.mTextPaint.breakText(strSubstring, true, (this.mDefaultWidth - (this.mTextPadding * 2)) - ((int) this.mTextPaint.measureText(this.mApostrophe)), null);
        if (iBreakText2 != 0 && iBreakText2 != strSubstring.length()) {
            strSubstring = strSubstring.substring(0, iBreakText2 - 1);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < strSubstring.length(); i3++) {
            if (Character.toString(strSubstring.charAt(i3)).matches("^[一-龥]{1}$")) {
                i2++;
            }
        }
        if (i2 <= 0 && (iLastIndexOf = strSubstring.lastIndexOf(32)) > 0) {
            strSubstring = strSubstring.substring(0, iLastIndexOf);
        }
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(strSubstring);
        sbM.append(this.mApostrophe);
        this.mTextView = sbM.toString();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return ProgressBar.class.getName();
    }

    public final Bitmap getBitmapFromVectorDrawable(int i) {
        Drawable drawable = getContext().getDrawable(i);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final int getCurrentColor(int i) {
        if (!isEnabled()) {
            return this.mDisabledColor;
        }
        ColorUtils.colorToHSL(i, this.mColorHsl);
        float[] fArr = this.mColorHsl;
        fArr[2] = fArr[2] * this.mCurrentBrightness;
        int iHSLToColor = ColorUtils.HSLToColor(fArr);
        int iRed = Color.red(iHSLToColor);
        int iGreen = Color.green(iHSLToColor);
        int iBlue = Color.blue(iHSLToColor);
        int iAlpha = Color.alpha(i);
        if (iRed > 255) {
            iRed = 255;
        }
        if (iGreen > 255) {
            iGreen = 255;
        }
        if (iBlue > 255) {
            iBlue = 255;
        }
        return Color.argb(iAlpha, iRed, iGreen, iBlue);
    }

    public final int getDefaultSize(int i, boolean z) {
        Context context = getContext();
        return i - (z ? (int) ((1.5f * context.getResources().getDisplayMetrics().density) + 0.5d) : ((int) ((1.5f * context.getResources().getDisplayMetrics().density) + 0.5d)) * 2);
    }

    public final void init$15() {
        if (this.mLoadStyle == 2) {
            return;
        }
        TextPaint textPaint = new TextPaint(1);
        this.mTextPaint = textPaint;
        textPaint.setAntiAlias(true);
        int i = this.mUserTextSize;
        if (i == 0) {
            i = this.mDefaultTextSize;
        }
        int i2 = this.mUserTextColor;
        this.mTextColor = i2;
        if (i2 == -1) {
            this.mTextColor = this.mDefaultTextColor.getColorForState(getDrawableState(), COUIContextUtil.getAttrColor(R.attr.couiDefaultTextColor, 0, getContext()));
        }
        this.mTextPaint.setTextSize(i);
        COUIChangeTextUtil.adaptBoldAndMediumFont(this.mTextPaint);
        this.mFmi = this.mTextPaint.getFontMetricsInt();
        addApostrophe();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mLoadStyle == 2) {
            Bitmap bitmap = this.mCircleLoadBitmap;
            if (bitmap == null || bitmap.isRecycled()) {
                Bitmap bitmapFromVectorDrawable = getBitmapFromVectorDrawable(R.drawable.coui_install_load_progress_circle_load);
                this.mCircleLoadBitmap = bitmapFromVectorDrawable;
                this.mCircleLoadBitmap = COUITintUtil.tintBitmap(bitmapFromVectorDrawable, this.mThemeColorStateList == null ? this.mColorPrimary : this.mThemeColor);
            }
            Bitmap bitmap2 = this.mCircleReloadBitmap;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                this.mCircleReloadBitmap = getBitmapFromVectorDrawable(R.drawable.coui_install_load_progress_circle_reload);
            }
            Bitmap bitmap3 = this.mCirclePauseBitmap;
            if (bitmap3 == null || bitmap3.isRecycled()) {
                this.mCirclePauseBitmap = getBitmapFromVectorDrawable(R.drawable.coui_install_load_progress_circle_pause);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        Locale locale = Locale.getDefault();
        if (this.mLoadStyle != 0 || this.mLocale.getLanguage().equalsIgnoreCase(locale.getLanguage())) {
            return;
        }
        this.mLocale = locale;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.coui_install_download_progress_width_in_foreign_language);
        boolean zEqualsIgnoreCase = "zh".equalsIgnoreCase(this.mLocale.getLanguage());
        int i = this.mTouchModeWidth;
        if (zEqualsIgnoreCase) {
            this.mTouchModeWidth = i - dimensionPixelSize;
            this.mDefaultWidth -= dimensionPixelSize;
        } else {
            this.mTouchModeWidth = i + dimensionPixelSize;
            this.mDefaultWidth += dimensionPixelSize;
        }
        invalidate();
    }

    @Override // com.coui.appcompat.progressbar.COUILoadProgress, android.view.View
    public final void onDetachedFromWindow() {
        if (this.mLoadStyle == 2) {
            Bitmap bitmap = this.mCircleLoadBitmap;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.mCircleLoadBitmap.recycle();
            }
            Bitmap bitmap2 = this.mCirclePauseBitmap;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                this.mCirclePauseBitmap.recycle();
            }
            Bitmap bitmap3 = this.mCircleReloadBitmap;
            if (bitmap3 != null && !bitmap3.isRecycled()) {
                this.mCircleReloadBitmap.recycle();
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // com.coui.appcompat.progressbar.COUILoadProgress, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        super.onDraw(canvas);
        float f2 = this.mExpandOffsetX;
        float f3 = this.mExpandOffsetY;
        float width = getWidth() - this.mExpandOffsetX;
        getHeight();
        int i2 = this.mState;
        if (i2 == 3) {
            if (this.mLoadStyle == 2) {
                onDrawCircle(canvas, true, this.mCircleReloadBitmap, this.mCirclePauseBitmap);
                return;
            }
            onDrawRoundRect(canvas, true);
            this.mTextPaint.setColor(this.mBtnTextColorChanged ? this.mBtnTextColor : this.mColorWhite);
            this.mIsChangeTextColor = false;
            Drawable drawable = this.mButtonDrawable;
            int i3 = this.mTouchModeWidth;
            int i4 = this.mTouchModeHeight;
            if (drawable == null) {
                onDrawText(canvas, f2, f3, i3, i4);
                return;
            } else {
                onDrawButtonDrawable(canvas, f2, f3, i3, i4);
                return;
            }
        }
        if (i2 == 0) {
            int i5 = this.mLoadStyle;
            if (i5 == 2) {
                onDrawCircle(canvas, false, this.mCircleLoadBitmap, this.mCirclePauseBitmap);
            } else if (i5 == 1) {
                onDrawRoundRect(canvas, true);
            } else {
                onDrawRoundRect(canvas, false);
            }
            int i6 = this.mLoadStyle;
            if (i6 == 1) {
                this.mTextPaint.setColor(this.mBtnTextColorChanged ? this.mBtnTextColor : this.mColorWhite);
            } else if (i6 == 0) {
                this.mTextPaint.setColor(this.mBtnTextColorStateList == null ? this.mColorPrimary : this.mBtnTextColor);
            }
        }
        int i7 = this.mState;
        if (i7 == 1 || i7 == 2) {
            if (this.mLoadStyle != 2) {
                if (this.mIsUpdateWithAnimation) {
                    f = this.mVisualProgress;
                    i = this.mMax;
                } else {
                    f = this.mProgress;
                    i = this.mMax;
                }
                float f4 = f / i;
                int i8 = this.mTouchModeWidth;
                this.mSpace = ((int) (f4 * (i8 - (r8 * 2)))) + this.mExpandOffsetX;
                onDrawRoundRect(canvas, false);
                canvas.save();
                if (getLayoutDirection() == 1) {
                    canvas.translate(0.0f, 0.0f);
                    canvas.clipRect((width - this.mSpace) + 0.0f, f3, width, this.mTouchModeHeight);
                    canvas.translate(-0.0f, 0.0f);
                } else {
                    canvas.clipRect(f2, f3, this.mSpace, this.mTouchModeHeight);
                }
                if (this.mLoadStyle != 2) {
                    onDrawRoundRect(canvas, true);
                    canvas.restore();
                }
                this.mIsChangeTextColor = true;
                this.mTextPaint.setColor(this.mBtnTextColorStateList == null ? this.mColorPrimary : this.mBtnTextColor);
            } else if (i7 == 1) {
                onDrawCircle(canvas, true, this.mCirclePauseBitmap, this.mCircleReloadBitmap);
            } else if (i7 == 2) {
                onDrawCircle(canvas, true, this.mCircleReloadBitmap, this.mCirclePauseBitmap);
            }
        }
        if (this.mLoadStyle != 2) {
            Drawable drawable2 = this.mButtonDrawable;
            int i9 = this.mTouchModeWidth;
            int i10 = this.mTouchModeHeight;
            if (drawable2 == null) {
                onDrawText(canvas, f2, f3, i9, i10);
            } else {
                onDrawButtonDrawable(canvas, f2, f3, i9, i10);
            }
        }
    }

    public final void onDrawButtonDrawable(Canvas canvas, float f, float f2, float f3, float f4) {
        Drawable drawable = this.mButtonDrawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.mButtonDrawable.getIntrinsicHeight();
            int i = ((int) (f3 - intrinsicWidth)) / 2;
            int i2 = ((int) (f4 - intrinsicHeight)) / 2;
            int i3 = intrinsicWidth + i;
            int i4 = intrinsicHeight + i2;
            this.mButtonDrawable.setBounds(i, i2, i3, i4);
            Drawable drawable2 = this.mButtonDrawable;
            int i5 = this.mTextColor;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable2.setColorFilter(i5, mode);
            this.mButtonDrawable.draw(canvas);
            if (this.mIsChangeTextColor) {
                canvas.save();
                this.mButtonDrawableReverseColor.setBounds(i, i2, i3, i4);
                this.mButtonDrawableReverseColor.setColorFilter(this.mSurpassProgressColor, mode);
                int layoutDirection = getLayoutDirection();
                int i6 = this.mSpace;
                if (layoutDirection == 1) {
                    canvas.clipRect(f3 - i6, f2, f3, f4);
                } else {
                    canvas.clipRect(f, f2, i6, f4);
                }
                this.mButtonDrawableReverseColor.draw(canvas);
                canvas.restore();
                this.mIsChangeTextColor = false;
            }
        }
    }

    public final void onDrawCircle(Canvas canvas, boolean z, Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == null || bitmap.isRecycled() || bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        this.mCirclePaint.setColor(this.mThemeColorStateList == null ? getCurrentColor(this.mColorPrimary) : this.mThemeColor);
        if (!z) {
            this.mCirclePaint.setColor(this.mThemeSecondaryColorStateList == null ? getCurrentColor(this.mColorSecondary) : this.mThemeSecondaryColor);
        }
        int width = (this.mTouchModeWidth - bitmap.getWidth()) / 2;
        int height = (this.mTouchModeHeight - bitmap.getHeight()) / 2;
        this.mInBitmapPaint.setAlpha(this.mCurrentInBitmapAlpha);
        this.mOutBitmapPaint.setAlpha(this.mCurrentOutBitmapAlpha);
        canvas.save();
        canvas.clipPath(this.mRoundRectPath);
        canvas.drawColor(this.mCirclePaint.getColor());
        float f = width;
        float f2 = height;
        canvas.drawBitmap(bitmap, f, f2, this.mInBitmapPaint);
        canvas.drawBitmap(bitmap2, f, f2, this.mOutBitmapPaint);
        canvas.restore();
        canvas.save();
    }

    public final void onDrawRoundRect(Canvas canvas, boolean z) {
        canvas.translate(0.0f, 0.0f);
        this.mRoundRectPaint.setColor(this.mThemeColorStateList == null ? getCurrentColor(this.mColorPrimary) : this.mThemeColor);
        if (!z) {
            this.mRoundRectPaint.setColor(this.mThemeSecondaryColorStateList == null ? getCurrentColor(this.mColorSecondary) : this.mThemeSecondaryColor);
        }
        canvas.drawPath(this.mRoundRectPath, this.mRoundRectPaint);
        canvas.translate(-0.0f, -0.0f);
    }

    public final void onDrawText(Canvas canvas, float f, float f2, float f3, float f4) {
        if (this.mTextView != null) {
            this.mTextPaint.setTextSize(this.mDefaultTextSize * this.mNarrowOffsetFont);
            float fMeasureText = this.mTextPaint.measureText(this.mTextView);
            float fM = ChangeSize$$ExternalSyntheticOutline0.m(f3 - fMeasureText, r1 * 2, 2.0f, this.mTextPadding);
            Paint.FontMetricsInt fontMetricsInt = this.mFmi;
            float f5 = ((f4 - fontMetricsInt.descent) - fontMetricsInt.ascent) / 2.0f;
            canvas.drawText(this.mTextView, fM, f5, this.mTextPaint);
            if (this.mIsChangeTextColor) {
                this.mTextPaint.setColor(this.mSurpassProgressColor);
                canvas.save();
                int layoutDirection = getLayoutDirection();
                int i = this.mSpace;
                if (layoutDirection == 1) {
                    canvas.clipRect(f3 - i, f2, f3, f4);
                } else {
                    canvas.clipRect(f, f2, i, f4);
                }
                canvas.drawText(this.mTextView, fM, f5, this.mTextPaint);
                canvas.restore();
                this.mIsChangeTextColor = false;
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setItemCount(this.mMax);
        accessibilityEvent.setCurrentItemIndex(this.mProgress);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        String str2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        int i = this.mState;
        if ((i == 0 || i == 3 || i == 2) && (str = this.mTextView) != null) {
            accessibilityNodeInfo.setContentDescription(str);
        } else {
            if (i != 1 || (str2 = this.mDownloadingContentDecrpition) == null) {
                return;
            }
            accessibilityNodeInfo.setContentDescription(str2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.mTouchModeWidth, this.mTouchModeHeight);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        updateRoundRectPath$1();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = false;
        z = false;
        z = false;
        z = false;
        int i = 1;
        if (action == 0) {
            if (this.mIsNeedVibrate) {
                performHapticFeedback(302);
            }
            if (!this.mHasBrightness) {
                ValueAnimator valueAnimator = this.mNormalAnimator;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    valueAnimator.cancel();
                }
                int i2 = this.mLoadStyle;
                if (i2 == 0 || i2 == 1) {
                    ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("brightnessHolder", 1.0f, this.mMaxBrightness), PropertyValuesHolder.ofFloat("narrowHolderX", 0.0f, getMeasuredWidth() * 0.05f), PropertyValuesHolder.ofFloat("narrowHolderY", 0.0f, getMeasuredHeight() * 0.05f), PropertyValuesHolder.ofFloat("narrowHolderFont", 1.0f, 0.92f));
                    this.mPressedAnimator = valueAnimatorOfPropertyValuesHolder;
                    valueAnimatorOfPropertyValuesHolder.setInterpolator(this.mPressAnimationInterpolator);
                    this.mPressedAnimator.setDuration(200L);
                    ValueAnimator valueAnimator2 = this.mPressedAnimator;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(z ? 1 : 0);
                    anonymousClass2.this$0 = this;
                    VarHandle.storeStoreFence();
                    valueAnimator2.addUpdateListener(anonymousClass2);
                    this.mPressedAnimator.start();
                } else if (i2 == 2) {
                    ValueAnimator valueAnimatorOfPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("circleRadiusHolder", this.mCurrentCircleRadius, this.mDefaultCircleRadius * 0.9f), PropertyValuesHolder.ofFloat("circleBrightnessHolder", this.mCurrentBrightness, this.mMaxBrightness));
                    this.mPressedAnimator = valueAnimatorOfPropertyValuesHolder2;
                    valueAnimatorOfPropertyValuesHolder2.setInterpolator(this.mPressAnimationInterpolator);
                    this.mPressedAnimator.setDuration(200L);
                    ValueAnimator valueAnimator3 = this.mPressedAnimator;
                    AnonymousClass2 anonymousClass22 = new AnonymousClass2(i);
                    anonymousClass22.this$0 = this;
                    VarHandle.storeStoreFence();
                    valueAnimator3.addUpdateListener(anonymousClass22);
                    this.mPressedAnimator.start();
                }
                this.mHasBrightness = true;
                return true;
            }
        } else {
            if (action == 1) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (x >= 0.0f && x <= this.mTouchModeWidth && y >= 0.0f && y <= this.mTouchModeHeight) {
                    z = true;
                }
                performTouchEndAnim(z);
                return true;
            }
            if (action == 3) {
                performTouchEndAnim(false);
                return true;
            }
        }
        return true;
    }

    public final void performTouchEndAnim(final boolean z) {
        if (this.mIsNeedVibrate) {
            performHapticFeedback(302);
        }
        if (this.mHasBrightness) {
            ValueAnimator valueAnimator = this.mPressedAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            int i = this.mLoadStyle;
            int i2 = 3;
            int i3 = 2;
            if (i == 0 || i == 1) {
                ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("brightnessHolder", this.mCurrentBrightness, 1.0f), PropertyValuesHolder.ofFloat("narrowHolderX", this.mExpandOffsetX, 0.0f), PropertyValuesHolder.ofFloat("narrowHolderY", this.mExpandOffsetY, 0.0f), PropertyValuesHolder.ofFloat("narrowHolderFont", this.mNarrowOffsetFont, 1.0f));
                this.mNormalAnimator = valueAnimatorOfPropertyValuesHolder;
                valueAnimatorOfPropertyValuesHolder.setInterpolator(this.mNormalAnimationInterpolator);
                this.mNormalAnimator.setDuration(340L);
                ValueAnimator valueAnimator2 = this.mNormalAnimator;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(i3);
                anonymousClass2.this$0 = this;
                VarHandle.storeStoreFence();
                valueAnimator2.addUpdateListener(anonymousClass2);
                this.mNormalAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.progressbar.COUIInstallLoadProgress.5
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        if (z) {
                            COUIInstallLoadProgress cOUIInstallLoadProgress = COUIInstallLoadProgress.this;
                            int[] iArr = COUIInstallLoadProgress.mAttrArray;
                            cOUIInstallLoadProgress.performClick();
                        }
                    }
                });
                this.mNormalAnimator.start();
            } else if (i == 2) {
                ValueAnimator valueAnimatorOfPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("circleRadiusHolder", this.mCurrentCircleRadius, this.mDefaultCircleRadius), PropertyValuesHolder.ofFloat("circleBrightnessHolder", this.mCurrentBrightness, 1.0f), PropertyValuesHolder.ofInt("circleInAlphaHolder", 0, 255), PropertyValuesHolder.ofInt("circleOutAlphaHolder", 255, 0));
                this.mNormalAnimator = valueAnimatorOfPropertyValuesHolder2;
                valueAnimatorOfPropertyValuesHolder2.setInterpolator(this.mNormalAnimationInterpolator);
                this.mNormalAnimator.setDuration(340L);
                ValueAnimator valueAnimator3 = this.mNormalAnimator;
                AnonymousClass2 anonymousClass22 = new AnonymousClass2(i2);
                anonymousClass22.this$0 = this;
                VarHandle.storeStoreFence();
                valueAnimator3.addUpdateListener(anonymousClass22);
                this.mNormalAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.progressbar.COUIInstallLoadProgress.7
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        COUIInstallLoadProgress cOUIInstallLoadProgress = COUIInstallLoadProgress.this;
                        int[] iArr = COUIInstallLoadProgress.mAttrArray;
                        cOUIInstallLoadProgress.performClick();
                    }
                });
                this.mNormalAnimator.start();
            }
            this.mHasBrightness = false;
        }
    }

    @Deprecated
    public void setBtnTextColor(int i) {
        this.mBtnTextColor = i;
        this.mBtnTextColorChanged = true;
        invalidate();
    }

    public void setBtnTextColorBySurpassProgress(int i) {
        this.mSurpassProgressColor = i;
        invalidate();
    }

    public void setBtnTextColorStateList(ColorStateList colorStateList) {
        this.mBtnTextColorStateList = colorStateList;
        if (colorStateList == null) {
            setBtnTextColor(-1);
        } else {
            setBtnTextColor(colorStateList.getDefaultColor());
        }
    }

    public void setDefaultTextSize(int i) {
        this.mDefaultTextSize = i;
    }

    public void setDisabledColor(int i) {
        this.mDisabledColor = i;
    }

    public void setDownloadingContentDecrpition(String str) {
        this.mDownloadingContentDecrpition = str;
    }

    public void setIsNeedVibrate(boolean z) {
        this.mIsNeedVibrate = z;
    }

    public void setLoadStyle(int i) {
        if (i != 2) {
            this.mLoadStyle = i;
            this.mRoundRectPaint = new Paint(1);
            if (this.mTextPaint != null || this.mDefaultTextColor == null) {
                return;
            }
            init$15();
            return;
        }
        this.mLoadStyle = 2;
        Paint paint = new Paint(1);
        this.mCirclePaint = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint(1);
        this.mInBitmapPaint = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint(1);
        this.mOutBitmapPaint = paint3;
        paint3.setAntiAlias(true);
        this.mCircleLoadBitmap = getBitmapFromVectorDrawable(R.drawable.coui_install_load_progress_circle_load);
        this.mCircleReloadBitmap = getBitmapFromVectorDrawable(R.drawable.coui_install_load_progress_circle_reload);
        this.mCirclePauseBitmap = getBitmapFromVectorDrawable(R.drawable.coui_install_load_progress_circle_pause);
        int defaultSize = getDefaultSize(getResources().getDimensionPixelSize(R.dimen.coui_install_download_progress_default_circle_radius), true);
        this.mDefaultCircleRadius = defaultSize;
        this.mCurrentCircleRadius = defaultSize;
    }

    public void setMaxBrightness(int i) {
        this.mMaxBrightness = i;
    }

    public void setText(String str) {
        if (str.equals(this.mTextView)) {
            return;
        }
        this.mTextView = str;
        if (this.mTextPaint != null) {
            addApostrophe();
        }
        invalidate();
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        if (i != 0) {
            this.mUserTextColor = i;
        }
    }

    public void setTextId(int i) {
        setText(getResources().getString(i));
    }

    public void setTextPadding(int i) {
        this.mTextPadding = i;
    }

    public void setTextSize(int i) {
        if (i != 0) {
            this.mUserTextSize = i;
        }
    }

    @Deprecated
    public void setThemeColor(int i) {
        this.mThemeColor = i;
        Bitmap bitmap = this.mCircleLoadBitmap;
        if (bitmap == null || bitmap.isRecycled()) {
            this.mCircleLoadBitmap = getBitmapFromVectorDrawable(R.drawable.coui_install_load_progress_circle_load);
        }
        this.mCircleLoadBitmap = COUITintUtil.tintBitmap(this.mCircleLoadBitmap, this.mThemeColor);
        invalidate();
    }

    public void setThemeColorStateList(ColorStateList colorStateList) {
        this.mThemeColorStateList = colorStateList;
        if (colorStateList == null) {
            setThemeColor(-1);
        } else {
            setThemeColor(colorStateList.getDefaultColor());
        }
    }

    @Deprecated
    public void setThemeSecondaryColor(int i) {
        this.mThemeSecondaryColor = i;
        invalidate();
    }

    public void setThemeSecondaryColorStateList(ColorStateList colorStateList) {
        this.mThemeSecondaryColorStateList = colorStateList;
        if (colorStateList == null) {
            setThemeSecondaryColor(-1);
        } else {
            setThemeSecondaryColor(colorStateList.getDefaultColor());
        }
    }

    public void setTouchModeHeight(int i) {
        this.mTouchModeHeight = i;
    }

    public void setTouchModeWidth(int i) {
        this.mTouchModeWidth = i;
        this.mDefaultWidth = getDefaultSize(i, false);
        if (this.mTextPaint != null) {
            addApostrophe();
        }
        requestLayout();
    }

    public final void updateRoundRectPath$1() {
        if (this.mLoadStyle == 2) {
            float f = (float) ((this.mTouchModeWidth * 1.0d) / 2.0d);
            float f2 = (float) ((this.mTouchModeHeight * 1.0d) / 2.0d);
            float f3 = this.mCurrentCircleRadius;
            COUIShapePath.getRoundRectPath(this.mRoundRectPath, new RectF(f - f3, f2 - f3, f + f3, f2 + f3), this.mCurrentRoundBorderRadius);
            return;
        }
        float f4 = this.mExpandOffsetX;
        float f5 = this.mExpandOffsetY;
        float width = getWidth() - this.mExpandOffsetX;
        float height = getHeight() - this.mExpandOffsetY;
        RectF rectF = new RectF(f4, f5, width, height);
        if (RoundCornerUtil.getSmoothStyleType() != 1) {
            COUIShapePath.getRoundRectPath(this.mRoundRectPath, rectF, ((height - f5) / 2.0f) - this.mRadiusOffset);
            return;
        }
        this.mRoundRectPath.reset();
        this.mOplusPath.addSmoothRoundRect(rectF, (getScaleY() * rectF.height()) / 2.0f, (getScaleY() * rectF.height()) / 2.0f, Path.Direction.CCW);
        invalidateOutline();
    }

    public COUIInstallLoadProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.couiInstallLoadProgressStyle);
    }

    public COUIInstallLoadProgress(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.Widget_COUI_COUILoadProgress_InstallDownload);
    }

    public COUIInstallLoadProgress(Context context) {
        this(context, null);
    }
}
