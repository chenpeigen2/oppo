package com.coui.appcompat.edittext;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.systemui.shutdown.subdisplay.ShutdownView;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUICutoutDrawable extends GradientDrawable {
    public final RectF mCutoutBounds;
    public final Paint mCutoutPaint;
    public int mSavedLayer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class COUICollapseTextHelper {
        public boolean mBoundsChanged;
        public final Rect mCollapsedBounds;
        public float mCollapsedDrawX;
        public float mCollapsedDrawY;
        public ColorStateList mCollapsedTextColor;
        public final RectF mCurrentBounds;
        public float mCurrentDrawX;
        public float mCurrentDrawY;
        public float mCurrentTextSize;
        public boolean mDrawTitle;
        public final Rect mExpandedBounds;
        public float mExpandedDrawX;
        public float mExpandedDrawY;
        public float mExpandedFraction;
        public ColorStateList mExpandedTextColor;
        public Bitmap mExpandedTitleTexture;
        public float mHintPaddingStart;
        public boolean mIsRtl;
        public Interpolator mPositionInterpolator;
        public float mScale;
        public int[] mState;
        public CharSequence mText;
        public final TextPaint mTextPaint;
        public Interpolator mTextSizeInterpolator;
        public CharSequence mTextToDraw;
        public final TextPaint mTmpPaint;
        public final COUIEditText mView;
        public int mExpandedTextGravity = 16;
        public int mCollapsedTextGravity = 16;
        public float mExpandedTextSize = 30.0f;
        public float mCollapsedTextSize = 30.0f;
        public final ArrayList mTextToDrawList = new ArrayList();
        public int mHintLines = 1;

        public COUICollapseTextHelper(COUIEditText cOUIEditText) {
            this.mView = cOUIEditText;
            TextPaint textPaint = new TextPaint(129);
            this.mTextPaint = textPaint;
            this.mTmpPaint = new TextPaint(textPaint);
            this.mCollapsedBounds = new Rect();
            this.mExpandedBounds = new Rect();
            this.mCurrentBounds = new RectF();
        }

        private int getCurrentExpandedTextColor() {
            int[] iArr = this.mState;
            ColorStateList colorStateList = this.mExpandedTextColor;
            return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
        }

        private TextDirectionHeuristic getTextDirectionHeuristic() {
            return this.mView.getLayoutDirection() == 1 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }

        public static float lerp(float f, float f2, float f3, Interpolator interpolator) {
            if (interpolator != null) {
                f3 = interpolator.getInterpolation(f3);
            }
            return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f2, f, f3, f);
        }

        private void setInterpolatedTextSize(float f) {
            calculateUsingTextSize(f);
            this.mView.postInvalidate();
        }

        public final float calculateTextWidth() {
            CharSequence charSequence = this.mTextToDraw;
            float fMeasureText = charSequence != null ? this.mTextPaint.measureText(charSequence, 0, charSequence.length()) : 0.0f;
            return (this.mHintLines <= 1 || this.mTextToDraw == null || this.mTextToDrawList.isEmpty()) ? fMeasureText : Math.max(this.mTextPaint.measureText(((CharSequence) this.mTextToDrawList.get(0)).toString()), fMeasureText);
        }

        public final void calculateUsingTextSize(float f) {
            float f2;
            boolean z;
            if (this.mText == null) {
                return;
            }
            float fWidth = this.mCollapsedBounds.width();
            float fWidth2 = this.mExpandedBounds.width();
            if (Math.abs(f - this.mCollapsedTextSize) < 0.001f) {
                f2 = this.mCollapsedTextSize;
                this.mScale = 1.0f;
            } else {
                float f3 = this.mExpandedTextSize;
                if (Math.abs(f - f3) < 0.001f) {
                    this.mScale = 1.0f;
                } else {
                    this.mScale = f / this.mExpandedTextSize;
                }
                float f4 = this.mCollapsedTextSize / this.mExpandedTextSize;
                fWidth = fWidth2 * f4 > fWidth ? Math.min(fWidth / f4, fWidth2) : fWidth2;
                f2 = f3;
            }
            if (fWidth > 0.0f) {
                z = this.mCurrentTextSize != f2 || this.mBoundsChanged;
                this.mCurrentTextSize = f2;
                this.mBoundsChanged = false;
            } else {
                z = false;
            }
            if (this.mTextToDraw == null || z) {
                this.mTextPaint.setTextSize(this.mCurrentTextSize);
                this.mTextPaint.setLinearText(this.mScale != 1.0f);
                CharSequence charSequenceEllipsize = TextUtils.ellipsize(this.mText, this.mTextPaint, fWidth - this.mHintPaddingStart, TextUtils.TruncateAt.END);
                if (!TextUtils.equals(charSequenceEllipsize, this.mTextToDraw)) {
                    this.mTextToDraw = charSequenceEllipsize;
                }
            }
            this.mIsRtl = this.mView.getLayoutDirection() == 1;
        }

        public final void draw(Canvas canvas) {
            int iSave = canvas.save();
            float lineSpacingExtra = 0.0f;
            if (this.mTextToDraw == null || !this.mDrawTitle) {
                canvas.drawText(" ", 0.0f, 0.0f, this.mTextPaint);
            } else {
                float f = this.mCurrentDrawX;
                float f2 = this.mCurrentDrawY;
                this.mTextPaint.ascent();
                this.mTextPaint.descent();
                float f3 = this.mScale;
                float lineSpacingMultiplier = 1.0f;
                if (f3 != 1.0f) {
                    canvas.scale(f3, f3, f, f2);
                }
                COUIEditText cOUIEditText = this.mView;
                if (cOUIEditText != null) {
                    lineSpacingExtra = cOUIEditText.getLineSpacingExtra();
                    lineSpacingMultiplier = cOUIEditText.getLineSpacingMultiplier();
                }
                CharSequence charSequence = this.mHintLines > 1 ? this.mText : this.mTextToDraw;
                StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.mTextPaint, (int) this.mCurrentBounds.width()).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(true).setEllipsize(TextUtils.TruncateAt.END).setTextDirection(getTextDirectionHeuristic()).setMaxLines(this.mHintLines).setLineSpacing(lineSpacingExtra, lineSpacingMultiplier).build();
                if (staticLayoutBuild != null) {
                    canvas.save();
                    float lineBaseline = f2 - staticLayoutBuild.getLineBaseline(0);
                    boolean z = this.mIsRtl;
                    RectF rectF = this.mCurrentBounds;
                    canvas.translate(z ? rectF.left - this.mHintPaddingStart : rectF.left + this.mHintPaddingStart, lineBaseline);
                    staticLayoutBuild.draw(canvas);
                    canvas.restore();
                }
            }
            canvas.restoreToCount(iSave);
        }

        public Rect getCollapsedBounds() {
            return this.mCollapsedBounds;
        }

        public ColorStateList getCollapsedTextColor() {
            return this.mCollapsedTextColor;
        }

        public int getCollapsedTextGravity() {
            return this.mCollapsedTextGravity;
        }

        public float getCollapsedTextHeight() {
            this.mTmpPaint.setTextSize(this.mCollapsedTextSize);
            boolean zEquals = Locale.getDefault().getLanguage().equals(ShutdownView.CONFIGURATION_MY);
            TextPaint textPaint = this.mTmpPaint;
            return zEquals ? (-textPaint.ascent()) * 1.3f : -textPaint.ascent();
        }

        public float getCollapsedTextSize() {
            return this.mCollapsedTextSize;
        }

        public int getCurrentCollapsedTextColor() {
            ColorStateList colorStateList = this.mCollapsedTextColor;
            if (colorStateList == null) {
                return 0;
            }
            int[] iArr = this.mState;
            return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
        }

        public Rect getExpandedBounds() {
            return this.mExpandedBounds;
        }

        public float getExpandedFraction() {
            return this.mExpandedFraction;
        }

        public ColorStateList getExpandedTextColor() {
            return this.mExpandedTextColor;
        }

        public int getExpandedTextGravity() {
            return this.mExpandedTextGravity;
        }

        public float getExpandedTextSize() {
            return this.mExpandedTextSize;
        }

        public float getExpansionFraction() {
            return this.mExpandedFraction;
        }

        public float getHintHeight() {
            this.mTmpPaint.setTextSize(this.mCollapsedTextSize);
            float fDescent = this.mTmpPaint.descent() - this.mTmpPaint.ascent();
            return Locale.getDefault().getLanguage().equals(ShutdownView.CONFIGURATION_MY) ? fDescent * 1.3f : fDescent;
        }

        public CharSequence getText() {
            return this.mText;
        }

        public final void onBoundsChanged() {
            this.mDrawTitle = this.mCollapsedBounds.width() > 0 && this.mCollapsedBounds.height() > 0 && this.mExpandedBounds.width() > 0 && this.mExpandedBounds.height() > 0;
        }

        public final void recalculate() {
            int i;
            COUIEditText cOUIEditText = this.mView;
            if (cOUIEditText.getHeight() <= 0 || cOUIEditText.getWidth() <= 0) {
                return;
            }
            float f = this.mCurrentTextSize;
            calculateUsingTextSize(this.mCollapsedTextSize);
            float fCalculateTextWidth = calculateTextWidth();
            int absoluteGravity = Gravity.getAbsoluteGravity(this.mCollapsedTextGravity, this.mIsRtl ? 1 : 0);
            if (this.mHintLines > 1) {
                boolean zEquals = Locale.getDefault().getLanguage().equals(ShutdownView.CONFIGURATION_MY);
                Rect rect = this.mCollapsedBounds;
                if (zEquals) {
                    this.mCollapsedDrawY = rect.top - (this.mTextPaint.ascent() * 1.3f);
                } else {
                    this.mCollapsedDrawY = rect.top - this.mTextPaint.ascent();
                }
            } else {
                int i2 = absoluteGravity & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
                if (i2 == 48) {
                    boolean zEquals2 = Locale.getDefault().getLanguage().equals(ShutdownView.CONFIGURATION_MY);
                    Rect rect2 = this.mCollapsedBounds;
                    if (zEquals2) {
                        this.mCollapsedDrawY = rect2.top - (this.mTextPaint.ascent() * 1.3f);
                    } else {
                        this.mCollapsedDrawY = rect2.top - this.mTextPaint.ascent();
                    }
                } else if (i2 != 80) {
                    this.mCollapsedDrawY = this.mCollapsedBounds.centerY() + (((this.mTextPaint.descent() - this.mTextPaint.ascent()) / 2.0f) - this.mTextPaint.descent());
                } else {
                    this.mCollapsedDrawY = this.mCollapsedBounds.bottom;
                }
            }
            int i3 = absoluteGravity & 8388615;
            Rect rect3 = this.mCollapsedBounds;
            if (i3 == 1) {
                this.mCollapsedDrawX = rect3.centerX() - (fCalculateTextWidth / 2.0f);
            } else if (i3 != 5) {
                this.mCollapsedDrawX = rect3.left;
            } else {
                this.mCollapsedDrawX = rect3.right - fCalculateTextWidth;
            }
            calculateUsingTextSize(this.mExpandedTextSize);
            float fCalculateTextWidth2 = calculateTextWidth();
            int absoluteGravity2 = Gravity.getAbsoluteGravity(this.mExpandedTextGravity, this.mIsRtl ? 1 : 0);
            if (this.mHintLines > 1 || (i = absoluteGravity2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 48) {
                this.mExpandedDrawY = this.mExpandedBounds.top - this.mTextPaint.ascent();
            } else if (i != 80) {
                this.mExpandedDrawY = this.mExpandedBounds.centerY() + (((this.mTextPaint.getFontMetrics().bottom - this.mTextPaint.getFontMetrics().top) / 2.0f) - this.mTextPaint.getFontMetrics().bottom);
            } else {
                this.mExpandedDrawY = this.mExpandedBounds.bottom;
            }
            int i4 = absoluteGravity2 & 8388615;
            Rect rect4 = this.mExpandedBounds;
            if (i4 == 1) {
                this.mExpandedDrawX = rect4.centerX() - (fCalculateTextWidth2 / 2.0f);
            } else if (i4 != 5) {
                this.mExpandedDrawX = rect4.left;
            } else {
                this.mExpandedDrawX = rect4.right - fCalculateTextWidth2;
            }
            Bitmap bitmap = this.mExpandedTitleTexture;
            if (bitmap != null) {
                bitmap.recycle();
                this.mExpandedTitleTexture = null;
            }
            setInterpolatedTextSize(f);
            float f2 = this.mExpandedFraction;
            this.mCurrentBounds.left = lerp(this.mExpandedBounds.left, this.mCollapsedBounds.left, f2, this.mPositionInterpolator);
            this.mCurrentBounds.top = lerp(this.mExpandedDrawY, this.mCollapsedDrawY, f2, this.mPositionInterpolator);
            this.mCurrentBounds.right = lerp(this.mExpandedBounds.right, this.mCollapsedBounds.right, f2, this.mPositionInterpolator);
            this.mCurrentBounds.bottom = lerp(this.mExpandedBounds.bottom, this.mCollapsedBounds.bottom, f2, this.mPositionInterpolator);
            this.mCurrentDrawX = lerp(this.mExpandedDrawX, this.mCollapsedDrawX, f2, this.mPositionInterpolator);
            this.mCurrentDrawY = lerp(this.mExpandedDrawY, this.mCollapsedDrawY, f2, this.mPositionInterpolator);
            setInterpolatedTextSize(lerp(this.mExpandedTextSize, this.mCollapsedTextSize, f2, this.mTextSizeInterpolator));
            ColorStateList colorStateList = this.mCollapsedTextColor;
            ColorStateList colorStateList2 = this.mExpandedTextColor;
            TextPaint textPaint = this.mTextPaint;
            if (colorStateList != colorStateList2) {
                int currentExpandedTextColor = getCurrentExpandedTextColor();
                int currentCollapsedTextColor = getCurrentCollapsedTextColor();
                float f3 = 1.0f - f2;
                textPaint.setColor(Color.argb((int) ((Color.alpha(currentCollapsedTextColor) * f2) + (Color.alpha(currentExpandedTextColor) * f3)), (int) ((Color.red(currentCollapsedTextColor) * f2) + (Color.red(currentExpandedTextColor) * f3)), (int) ((Color.green(currentCollapsedTextColor) * f2) + (Color.green(currentExpandedTextColor) * f3)), (int) ((Color.blue(currentCollapsedTextColor) * f2) + (Color.blue(currentExpandedTextColor) * f3))));
            } else {
                textPaint.setColor(getCurrentCollapsedTextColor());
            }
            cOUIEditText.postInvalidate();
        }

        public final void setCollapsedBounds(int i, int i2, int i3, int i4) {
            Rect rect = this.mCollapsedBounds;
            if (rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4) {
                return;
            }
            rect.set(i, i2, i3, i4);
            this.mBoundsChanged = true;
            onBoundsChanged();
            Log.d("COUICollapseTextHelper", "setCollapsedBounds: " + this.mCollapsedBounds);
        }

        public void setCollapsedTextColor(ColorStateList colorStateList) {
            if (this.mCollapsedTextColor != colorStateList) {
                this.mCollapsedTextColor = colorStateList;
                recalculate();
            }
        }

        public void setCollapsedTextGravity(int i) {
            if (this.mCollapsedTextGravity != i) {
                this.mCollapsedTextGravity = i;
                recalculate();
            }
        }

        public void setCollapsedTextSize(float f) {
            if (this.mCollapsedTextSize != f) {
                this.mCollapsedTextSize = f;
                recalculate();
            }
        }

        public final void setExpandedBounds(int i, int i2, int i3, int i4) {
            Rect rect = this.mExpandedBounds;
            if (rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4) {
                return;
            }
            rect.set(i, i2, i3, i4);
            this.mBoundsChanged = true;
            onBoundsChanged();
            Log.d("COUICollapseTextHelper", "setExpandedBounds: " + this.mExpandedBounds);
        }

        public void setExpandedTextColor(ColorStateList colorStateList) {
            if (this.mExpandedTextColor != colorStateList) {
                this.mExpandedTextColor = colorStateList;
                recalculate();
            }
        }

        public void setExpandedTextGravity(int i) {
            if (this.mExpandedTextGravity != i) {
                this.mExpandedTextGravity = i;
                recalculate();
            }
        }

        public void setExpandedTextSize(float f) {
            if (this.mExpandedTextSize != f) {
                this.mExpandedTextSize = f;
                recalculate();
            }
        }

        public void setExpansionFraction(float f) {
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            if (f != this.mExpandedFraction) {
                this.mExpandedFraction = f;
                this.mCurrentBounds.left = lerp(this.mExpandedBounds.left, this.mCollapsedBounds.left, f, this.mPositionInterpolator);
                this.mCurrentBounds.top = lerp(this.mExpandedDrawY, this.mCollapsedDrawY, f, this.mPositionInterpolator);
                this.mCurrentBounds.right = lerp(this.mExpandedBounds.right, this.mCollapsedBounds.right, f, this.mPositionInterpolator);
                this.mCurrentBounds.bottom = lerp(this.mExpandedBounds.bottom, this.mCollapsedBounds.bottom, f, this.mPositionInterpolator);
                this.mCurrentDrawX = lerp(this.mExpandedDrawX, this.mCollapsedDrawX, f, this.mPositionInterpolator);
                this.mCurrentDrawY = lerp(this.mExpandedDrawY, this.mCollapsedDrawY, f, this.mPositionInterpolator);
                setInterpolatedTextSize(lerp(this.mExpandedTextSize, this.mCollapsedTextSize, f, this.mTextSizeInterpolator));
                ColorStateList colorStateList = this.mCollapsedTextColor;
                ColorStateList colorStateList2 = this.mExpandedTextColor;
                TextPaint textPaint = this.mTextPaint;
                if (colorStateList != colorStateList2) {
                    int currentExpandedTextColor = getCurrentExpandedTextColor();
                    int currentCollapsedTextColor = getCurrentCollapsedTextColor();
                    float f2 = 1.0f - f;
                    textPaint.setColor(Color.argb((int) ((Color.alpha(currentCollapsedTextColor) * f) + (Color.alpha(currentExpandedTextColor) * f2)), (int) ((Color.red(currentCollapsedTextColor) * f) + (Color.red(currentExpandedTextColor) * f2)), (int) ((Color.green(currentCollapsedTextColor) * f) + (Color.green(currentExpandedTextColor) * f2)), (int) ((Color.blue(currentCollapsedTextColor) * f) + (Color.blue(currentExpandedTextColor) * f2))));
                } else {
                    textPaint.setColor(getCurrentCollapsedTextColor());
                }
                this.mView.postInvalidate();
            }
        }

        public void setHintLines(int i) {
            this.mHintLines = Math.min(3, Math.max(1, i));
        }

        public void setHintPaddingStart(float f) {
            if (f > 0.0f) {
                this.mHintPaddingStart = f;
            }
        }

        public void setPositionInterpolator(Interpolator interpolator) {
            this.mPositionInterpolator = interpolator;
            recalculate();
        }

        public final boolean setState(int[] iArr) {
            ColorStateList colorStateList;
            this.mState = iArr;
            ColorStateList colorStateList2 = this.mCollapsedTextColor;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = this.mExpandedTextColor) == null || !colorStateList.isStateful())) {
                return false;
            }
            recalculate();
            return true;
        }

        public void setText(CharSequence charSequence) {
            if (charSequence == null || !charSequence.equals(this.mText)) {
                this.mText = charSequence;
                this.mTextToDraw = null;
                this.mTextToDrawList.clear();
                Bitmap bitmap = this.mExpandedTitleTexture;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.mExpandedTitleTexture = null;
                }
                recalculate();
            }
        }

        public void setTextSizeInterpolator(Interpolator interpolator) {
            this.mTextSizeInterpolator = interpolator;
            recalculate();
        }

        public void setTypefaces(Typeface typeface) {
            COUIChangeTextUtil.adaptBoldAndMediumFont(this.mTextPaint);
            COUIChangeTextUtil.adaptBoldAndMediumFont(this.mTmpPaint);
            recalculate();
        }
    }

    public COUICutoutDrawable() {
        Paint paint = new Paint(1);
        this.mCutoutPaint = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.mCutoutBounds = new RectF();
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ((View) callback).setLayerType(2, null);
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            this.mSavedLayer = canvas2.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        }
        super.draw(canvas2);
        canvas2.drawRect(this.mCutoutBounds, this.mCutoutPaint);
        if (getCallback() instanceof View) {
            return;
        }
        canvas2.restoreToCount(this.mSavedLayer);
    }

    public RectF getCutout() {
        return this.mCutoutBounds;
    }

    public final void setCutout(float f, float f2, float f3, float f4) {
        RectF rectF = this.mCutoutBounds;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }

    public void setCutout(RectF rectF) {
        setCutout(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
